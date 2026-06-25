package li.cil.oc.common.item

sealed trait ComponentKind

object ComponentKind {
  case object Cpu extends ComponentKind
  case object Ram extends ComponentKind
  case object Hdd extends ComponentKind
  case object Eeprom extends ComponentKind
}
