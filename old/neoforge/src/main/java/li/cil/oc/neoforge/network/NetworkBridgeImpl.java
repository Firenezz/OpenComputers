package li.cil.oc.neoforge.network;

import li.cil.oc.neoforge.network.NeoForgeNetwork;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;

public final class NetworkBridgeImpl {
    private NetworkBridgeImpl() {
    }

    public static void sendScreenSync(ServerLevel level, BlockPos pos, int width, int height, char sample) {
        NeoForgeNetwork.sendScreenSync(level, pos, width, height, sample);
    }
}
