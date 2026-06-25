package li.cil.oc.neoforge.network;

import dev.architectury.networking.NetworkManager;
import li.cil.oc.OpenComputers;
import li.cil.oc.client.ScreenBufferCache;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public final class NeoForgeNetwork {
    private NeoForgeNetwork() {
    }

    public static void register() {
        NetworkManager.registerReceiver(
                NetworkManager.Side.S2C,
                ScreenSyncPayload.TYPE,
                ScreenSyncPayload.STREAM_CODEC,
                (payload, context) -> context.queue(() -> ScreenSyncPayload.handleClient(context.getPlayer(), payload))
        );
        OpenComputers.log().info("Registered network payloads.");
    }

    public static void sendScreenSync(ServerLevel level, BlockPos pos, int width, int height, char sample) {
        ScreenSyncPayload payload = new ScreenSyncPayload(pos, width, height, sample);
        for (ServerPlayer player : level.players()) {
            if (player.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) < 64 * 64) {
                NetworkManager.sendToPlayer(player, payload);
            }
        }
    }

    public record ScreenSyncPayload(BlockPos pos, int width, int height, char sampleChar) implements CustomPacketPayload {
        public static final Type<ScreenSyncPayload> TYPE = new Type<>(
                ResourceLocation.fromNamespaceAndPath(OpenComputers.ID, "screen_sync")
        );

        public static final StreamCodec<FriendlyByteBuf, ScreenSyncPayload> STREAM_CODEC = StreamCodec.of(
                (buf, payload) -> {
                    buf.writeBlockPos(payload.pos);
                    buf.writeVarInt(payload.width);
                    buf.writeVarInt(payload.height);
                    buf.writeChar(payload.sampleChar);
                },
                buf -> new ScreenSyncPayload(buf.readBlockPos(), buf.readVarInt(), buf.readVarInt(), buf.readChar())
        );

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }

        public static void handleClient(Player player, ScreenSyncPayload payload) {
            ScreenBufferCache.update(payload.pos(), payload.width(), payload.height(), payload.sampleChar());
        }
    }
}
