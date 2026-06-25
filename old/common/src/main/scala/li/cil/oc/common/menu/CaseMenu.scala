package li.cil.oc.common.menu

import li.cil.oc.common.blockentity.CaseBlockEntity
import net.minecraft.network.FriendlyByteBuf
import net.minecraft.world.entity.player.{Inventory, Player}
import net.minecraft.world.flag.FeatureFlags
import net.minecraft.world.inventory.{AbstractContainerMenu, MenuType, Slot}
import net.minecraft.world.item.ItemStack
import net.minecraft.world.{SimpleContainer}

object ModMenus {
  final val Case = "case"
}

final class CaseMenu(
    containerId: Int,
    private val playerInventory: Inventory,
    private val caseEntity: CaseBlockEntity
) extends AbstractContainerMenu(CaseMenu.TYPE, containerId) {

  private val container = new SimpleContainer(caseEntity.inventory.size) {
    override def getItem(index: Int): ItemStack = caseEntity.inventory.get(index)
    override def setItem(index: Int, stack: ItemStack): Unit = {
      caseEntity.inventory.set(index, stack)
      setChanged()
    }
    override def stillValid(player: Player): Boolean = caseEntity.isUsableByPlayer(player)
  }

  var i = 0
  while (i < caseEntity.inventory.size) {
    addSlot(new Slot(container, i, 80 + i * 18, 35))
    i += 1
  }

  var row = 0
  while (row < 3) {
    var col = 0
    while (col < 9) {
      addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18))
      col += 1
    }
    row += 1
  }

  var col = 0
  while (col < 9) {
    addSlot(new Slot(playerInventory, col, 8 + col * 18, 142))
    col += 1
  }

  override def quickMoveStack(player: Player, index: Int): ItemStack = ItemStack.EMPTY

  override def stillValid(player: Player): Boolean =
    caseEntity != null && caseEntity.isUsableByPlayer(player)
}

object CaseMenu {
  var TYPE: MenuType[CaseMenu] = _

  def register(): MenuType[CaseMenu] = {
    TYPE = new MenuType((id, inv) => new CaseMenu(id, inv, null.asInstanceOf[CaseBlockEntity]), FeatureFlags.DEFAULT_FLAGS)
    TYPE
  }
}
