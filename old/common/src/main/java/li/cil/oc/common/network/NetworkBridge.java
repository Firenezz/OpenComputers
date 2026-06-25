package li.cil.oc.common.network;

import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;

public final class NetworkBridge {
    private NetworkBridge() {
    }

    @ExpectPlatform
    public static native void sendScreenSync(ServerLevel level, BlockPos pos, int width, int height, char sample);
}
