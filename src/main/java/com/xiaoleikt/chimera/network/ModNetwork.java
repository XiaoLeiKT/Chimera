package com.xiaoleikt.chimera.network;

import com.xiaoleikt.chimera.Chimera;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = Chimera.MOD_ID)
public class ModNetwork {
    @SubscribeEvent
    public static void register(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(
                SkillActivatePayload.TYPE,
                SkillActivatePayload.STREAM_CODEC,
                SkillActivatePayload::handle
        );
        registrar.playToServer(
                SetCollectorPayload.TYPE,
                SetCollectorPayload.STREAM_CODEC,
                SetCollectorPayload::handle
        );
        registrar.playToServer(
                CastSlayerPayload.TYPE,
                CastSlayerPayload.STREAM_CODEC,
                CastSlayerPayload::handle
        );
        registrar.playToClient(
                AuraFlagsPayload.TYPE,
                AuraFlagsPayload.STREAM_CODEC,
                AuraFlagsPayload::handle
        );
    }
}
