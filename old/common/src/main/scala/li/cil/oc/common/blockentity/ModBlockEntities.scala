package li.cil.oc.common.blockentity

import li.cil.oc.OpenComputers
import li.cil.oc.common.inventory.CaseInventory
import li.cil.oc.common.menu.CaseMenu
import li.cil.oc.common.network.NetworkBridge
import li.cil.oc.common.text.TextBuffer
import li.cil.oc.server.machine.MachineHostImpl
import li.cil.oc.server.network.OcNode
import net.minecraft.core.{BlockPos, Direction, HolderLookup}
import net.minecraft.nbt.CompoundTag
import net.minecraft.network.chat.Component
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.MenuProvider
import net.minecraft.world.entity.player.{Inventory, Player}
import net.minecraft.world.inventory.AbstractContainerMenu
import net.minecraft.world.level.block.entity.{BlockEntity, BlockEntityType}
import net.minecraft.world.level.block.state.BlockState

import scala.jdk.CollectionConverters._

abstract class OcBlockEntity(entityType: BlockEntityType[_], pos: BlockPos, state: BlockState)
    extends BlockEntity(entityType, pos, state) {
  protected def serverLevel: Option[ServerLevel] =
    if (level != null && !level.isClientSide) Some(level.asInstanceOf[ServerLevel]) else None
}

final class CaseBlockEntity(pos: BlockPos, state: BlockState, val tier: Int)
    extends OcBlockEntity(ModBlockEntityTypes.caseType, pos, state)
    with MenuProvider {
  val inventory = new CaseInventory(4)
  val host = new MachineHostImpl(this, tier, inventory)
  private var tickCounter = 0

  override def getDisplayName: Component = Component.translatable("block.opencomputers.case1")

  override def createMenu(containerId: Int, playerInventory: Inventory, player: Player): AbstractContainerMenu =
    new CaseMenu(containerId, playerInventory, this)

  def isUsableByPlayer(player: Player): Boolean =
    player.distanceToSqr(worldPosition.getX + 0.5, worldPosition.getY + 0.5, worldPosition.getZ + 0.5) <= 64

  override def loadAdditional(tag: CompoundTag, registries: HolderLookup.Provider): Unit = {
    super.loadAdditional(tag, registries)
    inventory.load(tag.getCompound("inventory"))
    host.load(tag.getCompound("machine"))
  }

  override def saveAdditional(tag: CompoundTag, registries: HolderLookup.Provider): Unit = {
    super.saveAdditional(tag, registries)
    val inventoryTag = new CompoundTag()
    inventory.save(inventoryTag)
    tag.put("inventory", inventoryTag)
    val machineTag = new CompoundTag()
    host.save(machineTag)
    tag.put("machine", machineTag)
  }

  def serverTick(): Unit = {
    tickCounter += 1
    if (tickCounter % 20 == 0) host.update()
    setChanged()
  }
}

final class ScreenBlockEntity(pos: BlockPos, state: BlockState, val tier: Int)
    extends OcBlockEntity(ModBlockEntityTypes.screenType, pos, state) {
  val buffer = new TextBuffer(50, 16)
  var linkedNode: Option[OcNode] = None

  def syncToClients(): Unit = {
    serverLevel.foreach(level => NetworkBridge.sendScreenSync(level, worldPosition, buffer.width, buffer.height, buffer.charAt(0, 0)))
  }
}

final class KeyboardBlockEntity(pos: BlockPos, state: BlockState)
    extends OcBlockEntity(ModBlockEntityTypes.keyboardType, pos, state) {
  var linkedScreen: Option[BlockPos] = None
}

final class DiskDriveBlockEntity(pos: BlockPos, state: BlockState)
    extends OcBlockEntity(ModBlockEntityTypes.diskDriveType, pos, state) {
  var media: Option[net.minecraft.world.item.ItemStack] = None
}

final class CableBlockEntity(pos: BlockPos, state: BlockState)
    extends OcBlockEntity(ModBlockEntityTypes.cableType, pos, state) {
  val node = new OcNode("cable", li.cil.oc.api.network.Visibility.Network)

  override def setRemoved(): Unit = {
    node.remove()
    super.setRemoved()
  }
}

final class CapacitorBlockEntity(pos: BlockPos, state: BlockState)
    extends OcBlockEntity(ModBlockEntityTypes.capacitorType, pos, state) {
  private var energy = 0.0
  private val capacity = li.cil.oc.Settings.get.capacitorCapacity(0)
  val node = new OcNode("capacitor", li.cil.oc.api.network.Visibility.Network)

  def getEnergy: Double = energy
  def getCapacity: Double = capacity

  def receiveEnergy(amount: Double, simulate: Boolean): Double = {
    val accepted = math.min(amount, capacity - energy)
    if (!simulate) energy += accepted
    accepted
  }

  def extractEnergy(amount: Double, simulate: Boolean): Double = {
    val extracted = math.min(amount, energy)
    if (!simulate) energy -= extracted
    extracted
  }

  override def loadAdditional(tag: CompoundTag, registries: HolderLookup.Provider): Unit = {
    super.loadAdditional(tag, registries)
    energy = tag.getDouble("energy")
  }

  override def saveAdditional(tag: CompoundTag, registries: HolderLookup.Provider): Unit = {
    super.saveAdditional(tag, registries)
    tag.putDouble("energy", energy)
  }

  override def setRemoved(): Unit = {
    node.remove()
    super.setRemoved()
  }
}
