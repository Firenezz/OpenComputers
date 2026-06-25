package li.cil.oc.neoforge;

import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.fml.loading.FMLEnvironment;

import java.nio.file.Path;

public final class PlatformImpl {
    private PlatformImpl() {
    }

    public static Path configDirectory() {
        return FMLPaths.CONFIGDIR.get().resolve("opencomputers");
    }

    public static boolean isPhysicalClient() {
        return FMLEnvironment.dist.isClient();
    }
}
