package com.xiaoleikt.chimera;

import com.mojang.serialization.Codec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class ModAttachments {

    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, Chimera.MOD_ID);

    /** 【新蕊】层数（跟着玩家走，死亡保留） */
    public static final Supplier<AttachmentType<Integer>> NEW_BUD =
            ATTACHMENT_TYPES.register("new_bud", () ->
                    AttachmentType.builder(() -> 0)
                            .serialize(Codec.INT)
                            .copyOnDeath()
                            .build());

    /** 【新蕊】小数累积（吸收不足 1 点的伤害） */
    public static final Supplier<AttachmentType<Float>> BUD_ACCUM =
            ATTACHMENT_TYPES.register("bud_accum", () ->
                    AttachmentType.builder(() -> 0.0f)
                            .serialize(Codec.FLOAT)
                            .copyOnDeath()
                            .build());

    public static void register(IEventBus modEventBus) {
        ATTACHMENT_TYPES.register(modEventBus);
    }
}