package li.cil.oc.neoforge

import li.cil.oc.OpenComputers
import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.common.Mod
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent

@Mod(OpenComputers.ID)
final class OpenComputersNeoForge(modBus: IEventBus) {
  modBus.addListener((_: FMLCommonSetupEvent) => OpenComputers.init())
}
