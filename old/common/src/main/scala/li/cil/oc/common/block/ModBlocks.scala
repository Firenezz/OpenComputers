package li.cil.oc.common.block

import com.mojang.serialization.MapCodec
import li.cil.oc.common.blockentity.CaseBlockEntity
import net.minecraft.core.BlockPos
import net.minecraft.world.entity.player.Player
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.{BaseEntityBlock, RenderShape}
import net.minecraft.world.phys.BlockHitResult
import net.minecraft.world.{InteractionHand, InteractionResult}

abstract class OcEntityBlock(properties: BlockBehaviour.Properties) extends BaseEntityBlock(properties) {
  override def getRenderShape(state: BlockState): RenderShape = RenderShape.MODEL

  override def useWithoutItem(
      state: BlockState,
      level: net.minecraft.world.level.Level,
      pos: BlockPos,
      player: Player,
      hit: BlockHitResult
  ): InteractionResult = {
    if (!level.isClientSide) {
      level.getBlockEntity(pos) match {
        case caseEntity: CaseBlockEntity =>
          player.openMenu(caseEntity)
          InteractionResult.CONSUME
        case _ => InteractionResult.PASS
      }
    } else InteractionResult.SUCCESS
  }
}

final class CaseBlock(val tier: Int, properties: BlockBehaviour.Properties) extends OcEntityBlock(properties) {
  override def newBlockEntity(pos: BlockPos, state: BlockState): BlockEntity =
    new CaseBlockEntity(pos, state, tier)

  override def codec(): MapCodec[_ <: BaseEntityBlock] =
    BlockBehaviour.simpleCodec((props: BlockBehaviour.Properties) => new CaseBlock(0, props))
}

final class ScreenBlock(val tier: Int, properties: BlockBehaviour.Properties) extends OcEntityBlock(properties) {
  override def newBlockEntity(pos: BlockPos, state: BlockState): BlockEntity =
    new li.cil.oc.common.blockentity.ScreenBlockEntity(pos, state, tier)

  override def codec(): MapCodec[_ <: BaseEntityBlock] =
    BlockBehaviour.simpleCodec((props: BlockBehaviour.Properties) => new ScreenBlock(0, props))
}

final class KeyboardBlock(properties: BlockBehaviour.Properties) extends OcEntityBlock(properties) {
  override def newBlockEntity(pos: BlockPos, state: BlockState): BlockEntity =
    new li.cil.oc.common.blockentity.KeyboardBlockEntity(pos, state)

  override def codec(): MapCodec[_ <: BaseEntityBlock] =
    BlockBehaviour.simpleCodec((props: BlockBehaviour.Properties) => new KeyboardBlock(props))
}

final class DiskDriveBlock(properties: BlockBehaviour.Properties) extends OcEntityBlock(properties) {
  override def newBlockEntity(pos: BlockPos, state: BlockState): BlockEntity =
    new li.cil.oc.common.blockentity.DiskDriveBlockEntity(pos, state)

  override def codec(): MapCodec[_ <: BaseEntityBlock] =
    BlockBehaviour.simpleCodec((props: BlockBehaviour.Properties) => new DiskDriveBlock(props))
}

final class CableBlock(properties: BlockBehaviour.Properties) extends OcEntityBlock(properties) {
  override def getRenderShape(state: BlockState): RenderShape = RenderShape.MODEL

  override def newBlockEntity(pos: BlockPos, state: BlockState): BlockEntity =
    new li.cil.oc.common.blockentity.CableBlockEntity(pos, state)

  override def codec(): MapCodec[_ <: BaseEntityBlock] =
    BlockBehaviour.simpleCodec((props: BlockBehaviour.Properties) => new CableBlock(props))
}

final class CapacitorBlock(properties: BlockBehaviour.Properties) extends OcEntityBlock(properties) {
  override def newBlockEntity(pos: BlockPos, state: BlockState): BlockEntity =
    new li.cil.oc.common.blockentity.CapacitorBlockEntity(pos, state)

  override def codec(): MapCodec[_ <: BaseEntityBlock] =
    BlockBehaviour.simpleCodec((props: BlockBehaviour.Properties) => new CapacitorBlock(props))
}
