package li.cil.oc;

import dev.architectury.injectables.annotations.ExpectPlatform;

import java.nio.file.Path;

public final class Platform {
    private Platform() {
    }

    @ExpectPlatform
    public static native Path configDirectory();

    @ExpectPlatform
    public static native boolean isPhysicalClient();
}
