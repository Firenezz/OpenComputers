package li.cil.oc.neoforge

import li.cil.oc.{OpenComputers, OpenComputersBootstrap}
import li.cil.oc.neoforge.event.NeoForgeEvents
import li.cil.oc.neoforge.init.{NeoForgeClient, NeoForgeRegistration}
import li.cil.oc.neoforge.network.NeoForgeNetwork
import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.common.Mod
import net.neoforged.fml.event.lifecycle.{FMLClientSetupEvent, FMLCommonSetupEvent}
import net.neoforged.neoforge.client.event.EntityRenderersEvent
import net.neoforged.neoforge.common.NeoForge

@Mod(OpenComputers.ID)
final class OpenComputersNeoForge(modBus: IEventBus) {
  NeoForgeRegistration.register(modBus)
  NeoForgeNetwork.register()
  modBus.addListener((_: FMLCommonSetupEvent) => OpenComputersBootstrap.setup())
  modBus.addListener((_: FMLClientSetupEvent) => NeoForgeClient.setup())
  modBus.addListener((event: EntityRenderersEvent.RegisterRenderers) => NeoForgeClient.registerRenderers(event))

  OpenComputersBootstrap.initialize()
}
