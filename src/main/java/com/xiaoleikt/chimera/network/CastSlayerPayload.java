package com.xiaoleikt.chimera.network;

import com.xiaoleikt.chimera.Chimera;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/** X + 右键：此身为炬的陨火指令 */
public record CastSlayerPayload() implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<CastSlayerPayload> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "cast_slayer"));

    public static final StreamCodec<ByteBuf, CastSlayerPayload> STREAM_CODEC =
            StreamCodec.unit(new CastSlayerPayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(CastSlayerPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer sp) {
                Chimera.castPyricMeteors(sp);
                Chimera.castFacesOfElation(sp);   // Work Wonders with THEM
            }
        });
    }
}
