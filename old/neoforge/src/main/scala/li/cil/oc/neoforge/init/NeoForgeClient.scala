package li.cil.oc.neoforge.init

import li.cil.oc.client.renderer.ScreenBlockEntityRenderer
import li.cil.oc.neoforge.event.NeoForgeEvents
import net.neoforged.neoforge.client.event.EntityRenderersEvent
import net.neoforged.neoforge.common.NeoForge

object NeoForgeClient {
  def setup(): Unit = {
    NeoForge.EVENT_BUS.register(NeoForgeEvents.Client)
  }

  def registerRenderers(event: EntityRenderersEvent.RegisterRenderers): Unit = {
    event.registerBlockEntityRenderer(
      NeoForgeRegistration.SCREEN_BLOCK_ENTITY.get(),
      new ScreenBlockEntityRenderer(_)
    )
  }
}
