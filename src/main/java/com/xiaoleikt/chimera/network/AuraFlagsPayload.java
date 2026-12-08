package com.xiaoleikt.chimera.network;

import com.xiaoleikt.chimera.Chimera;
import com.xiaoleikt.chimera.client.AuraFlagCache;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/** 服务端 → 客户端：同步"光环类"加成标记（位掩码），供属性面板等客户端逻辑使用 */
public record AuraFlagsPayload(int entityId, int flags) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<AuraFlagsPayload> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "aura_flags"));

    public static final StreamCodec<ByteBuf, AuraFlagsPayload> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.VAR_INT, AuraFlagsPayload::entityId,
                    ByteBufCodecs.VAR_INT, AuraFlagsPayload::flags,
                    AuraFlagsPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(AuraFlagsPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> AuraFlagCache.set(payload.entityId(), payload.flags()));
    }
}
