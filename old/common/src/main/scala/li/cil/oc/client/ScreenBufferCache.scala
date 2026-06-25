package li.cil.oc.client

import net.minecraft.core.BlockPos

import scala.collection.mutable

object ScreenBufferCache {
  private val cache = mutable.Map.empty[BlockPos, (Int, Int, Char)]

  def update(pos: BlockPos, width: Int, height: Int, sample: Char): Unit =
    cache(pos) = (width, height, sample)

  def get(pos: BlockPos): Option[(Int, Int, Char)] = cache.get(pos)
}
