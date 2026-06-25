package li.cil.oc.common.blockentity

import net.minecraft.world.level.block.entity.BlockEntityType

object ModBlockEntityTypes {
  var caseType: BlockEntityType[CaseBlockEntity] = _
  var screenType: BlockEntityType[ScreenBlockEntity] = _
  var keyboardType: BlockEntityType[KeyboardBlockEntity] = _
  var diskDriveType: BlockEntityType[DiskDriveBlockEntity] = _
  var cableType: BlockEntityType[CableBlockEntity] = _
  var capacitorType: BlockEntityType[CapacitorBlockEntity] = _
}
