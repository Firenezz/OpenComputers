package li.cil.oc.common.inventory

import net.minecraft.core.NonNullList
import net.minecraft.nbt.{CompoundTag, Tag}
import net.minecraft.world.item.ItemStack

final class CaseInventory(val size: Int) {
  private val items = NonNullList.withSize(size, ItemStack.EMPTY)

  def get(index: Int): ItemStack = items.get(index)

  def set(index: Int, stack: ItemStack): Unit = items.set(index, stack)

  def save(tag: CompoundTag): Unit = tag.putInt("size", size)

  def load(tag: CompoundTag): Unit = {
    for (i <- 0 until size) items.set(i, ItemStack.EMPTY)
  }
}
