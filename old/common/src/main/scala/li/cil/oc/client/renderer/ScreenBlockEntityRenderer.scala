package li.cil.oc.client.renderer

import com.mojang.blaze3d.vertex.PoseStack
import li.cil.oc.client.ScreenBufferCache
import li.cil.oc.common.blockentity.ScreenBlockEntity
import net.minecraft.client.gui.Font
import net.minecraft.client.renderer.MultiBufferSource
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider

final class ScreenBlockEntityRenderer(context: BlockEntityRendererProvider.Context)
    extends BlockEntityRenderer[ScreenBlockEntity] {
  private val font: Font = context.getFont

  override def render(
      entity: ScreenBlockEntity,
      partialTick: Float,
      poseStack: PoseStack,
      bufferSource: MultiBufferSource,
      packedLight: Int,
      packedOverlay: Int
  ): Unit = {
    val sample = ScreenBufferCache.get(entity.getBlockPos).map(_._3).getOrElse(' ')
    poseStack.pushPose()
    poseStack.translate(0.5, 0.75, 0.01)
    font.drawInBatch(
      sample.toString,
      -2,
      -4,
      0x00E0E0E0,
      false,
      poseStack.last().pose(),
      bufferSource,
      Font.DisplayMode.NORMAL,
      0,
      packedLight
    )
    poseStack.popPose()
  }
}
