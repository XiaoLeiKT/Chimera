package com.xiaoleikt.chimera.network;

import com.xiaoleikt.chimera.Chimera;
import com.xiaoleikt.chimera.skill.CrimsonShadowSkill;
import com.xiaoleikt.chimera.skill.PureSkySkill;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record SkillActivatePayload() implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<SkillActivatePayload> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "skill_activate"));

    public static final StreamCodec<ByteBuf, SkillActivatePayload> STREAM_CODEC =
            StreamCodec.unit(new SkillActivatePayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(SkillActivatePayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer sp) {
                com.xiaoleikt.chimera.skill.CrimsonShadowSkill.activate(sp);
                com.xiaoleikt.chimera.skill.PureSkySkill.activate(sp);
                com.xiaoleikt.chimera.skill.SunchaserSkill.activate(sp);
                com.xiaoleikt.chimera.skill.ShadowSleeveArrowSkill.activate(sp);
                com.xiaoleikt.chimera.skill.SplendorSkill.activate(sp);
                com.xiaoleikt.chimera.skill.SpikemailSkill.activate(sp);
                com.xiaoleikt.chimera.skill.BloodRageSkill.activate(sp);
                com.xiaoleikt.chimera.skill.FrostImpactSkill.activate(sp);
                com.xiaoleikt.chimera.skill.GuardianRedemptionSkill.activate(sp);
                com.xiaoleikt.chimera.skill.GuardianWolfsprintSkill.activate(sp);
                com.xiaoleikt.chimera.skill.GuardianRadianceSkill.activate(sp);
                com.xiaoleikt.chimera.skill.CrimsonShadowRedemptionSkill.activate(sp);
                com.xiaoleikt.chimera.skill.CrimsonShadowWolfsprintSkill.activate(sp);
            }
        });
    }
}