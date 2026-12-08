package com.xiaoleikt.chimera.network;

import com.xiaoleikt.chimera.Chimera;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record SetCollectorPayload(int entityId) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<SetCollectorPayload> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "set_collector"));

    public static final StreamCodec<ByteBuf, SetCollectorPayload> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.VAR_INT, SetCollectorPayload::entityId,
                    SetCollectorPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(SetCollectorPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer sp) {
                Chimera.setDebtCollector(sp, payload.entityId());          // 剔烁之牙
                Chimera.castHospitableFinisher(sp, payload.entityId());    // 热情好客的多洛斯人
                Chimera.castDesolationDragon(sp);
                Chimera.castLittleIca(sp);                                  // 疗愈世间的晨曦
                Chimera.castImperatorDesignate(sp, payload.entityId());     // 荣光属于凯撒
                Chimera.castEveySummon(sp);                                 // 今夜与我同行
                Chimera.castComradeDesignate(sp, payload.entityId());       // 生生之德，品物流形
                Chimera.castKhaslana(sp);                                   // 此身为炬
                Chimera.castMemSupport(sp, payload.entityId());             // Mem
                Chimera.castHeartsDemiurge(sp);
                Chimera.castDragonCoreNova(sp);                             // Dragon Reactor Core                        // Hearts Gather as One
                Chimera.castGemNova(sp);                                    // Gem Magecraft
                Chimera.castDancePartner(sp, payload.entityId());           // Who's Afraid of Constance?
                Chimera.castRancorNova(sp);                                // Rancor: Enmity Reprisal
                Chimera.castYouthNova(sp);                                  // Youth: Halcyon Evermore
                Chimera.castSpecialGuest(sp, payload.entityId());                // Wings Heed No Borders
                Chimera.castAnteSplash(sp);                                  // Ante Up, the Abyss Answers
                Chimera.castFoundation(sp, payload.entityId());              // Grow Grace from Grit
                Chimera.castEmanator(sp, payload.entityId());                  // Work Wonders with THEM
            }
        });
    }
}