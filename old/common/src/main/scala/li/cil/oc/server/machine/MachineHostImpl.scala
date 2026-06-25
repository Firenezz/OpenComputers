package li.cil.oc.server.machine

import li.cil.oc.OpenComputers
import li.cil.oc.api.network.Node
import li.cil.oc.common.blockentity.CaseBlockEntity
import li.cil.oc.common.inventory.CaseInventory
import li.cil.oc.common.item.{ComponentItem, ComponentKind}
import li.cil.oc.server.network.OcNode
import net.minecraft.nbt.CompoundTag
import net.minecraft.world.item.ItemStack

import scala.jdk.CollectionConverters._

final class MachineHostImpl(
    private val blockEntity: CaseBlockEntity,
    val tier: Int,
    val inventory: CaseInventory
) {
  val node: OcNode = new OcNode("computer", li.cil.oc.api.network.Visibility.Network)
  private val runtime = new MachineRuntime(this)
  private var lastError: Option[String] = None

  def isRunning: Boolean = runtime.isRunning

  def start(): Unit = {
    if (hasRequiredComponents) runtime.start()
    else lastError = Some("missing components")
  }

  def stop(): Unit = runtime.stop()

  def update(): Unit = {
    if (runtime.isRunning && !hasRequiredComponents) stop()
  }

  def hasRequiredComponents: Boolean =
    findComponent(ComponentKind.Cpu).nonEmpty &&
      findComponent(ComponentKind.Ram).nonEmpty &&
      findComponent(ComponentKind.Hdd).nonEmpty

  def findComponent(kind: ComponentKind): Option[ItemStack] = {
    var i = 0
    while (i < inventory.size) {
      val stack = inventory.get(i)
      if (!stack.isEmpty && stack.getItem.isInstanceOf[ComponentItem]) {
        val item = stack.getItem.asInstanceOf[ComponentItem]
        if (item.kind == kind) return Some(stack)
      }
      i += 1
    }
    None
  }

  def internalComponents(): java.lang.Iterable[ItemStack] = {
    (0 until inventory.size).map(inventory.get).filter(!_.isEmpty).asJava
  }

  def load(tag: CompoundTag): Unit = {
    lastError = if (tag.contains("lastError")) Some(tag.getString("lastError")) else None
    runtime.load(tag)
  }

  def save(tag: CompoundTag): Unit = {
    lastError.foreach(tag.putString("lastError", _))
    runtime.save(tag)
  }
}
