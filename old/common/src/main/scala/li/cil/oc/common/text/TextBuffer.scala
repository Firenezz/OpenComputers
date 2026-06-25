package li.cil.oc.common.text

import li.cil.oc.util.PackedColor

import scala.collection.mutable

final class TextBuffer(val width: Int, val height: Int) {
  private val chars = Array.fill(width * height)(' ': Char)
  private val foreground = Array.fill(width * height)(PackedColor.SingleColorForeground)
  private val background = Array.fill(width * height)(PackedColor.SingleColorBackground)
  val dirty = mutable.BitSet.empty

  def set(col: Int, row: Int, value: Char, fg: Int, bg: Int): Unit = {
    if (col < 0 || col >= width || row < 0 || row >= height) return
    val index = row * width + col
    var changed = false
    if (chars(index) != value) {
      chars(index) = value
      changed = true
    }
    if (foreground(index) != fg) {
      foreground(index) = fg
      changed = true
    }
    if (background(index) != bg) {
      background(index) = bg
      changed = true
    }
    if (changed) dirty += index
  }

  def fill(value: Char, fg: Int, bg: Int): Unit = {
    var i = 0
    while (i < chars.length) {
      chars(i) = value
      foreground(i) = fg
      background(i) = bg
      i += 1
    }
    dirty ++= chars.indices
  }

  def charAt(col: Int, row: Int): Char = chars(row * width + col)

  def foregroundAt(col: Int, row: Int): Int = foreground(row * width + col)

  def backgroundAt(col: Int, row: Int): Int = background(row * width + col)

  def copyFrom(other: TextBuffer): Unit = {
    System.arraycopy(other.chars, 0, chars, 0, chars.length)
    System.arraycopy(other.foreground, 0, foreground, 0, foreground.length)
    System.arraycopy(other.background, 0, background, 0, background.length)
    dirty ++= chars.indices
  }

  def consumeDirty(): scala.collection.mutable.BitSet = {
    val result = dirty.clone()
    dirty.clear()
    result
  }
}
