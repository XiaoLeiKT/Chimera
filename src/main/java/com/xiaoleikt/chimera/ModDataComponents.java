package com.xiaoleikt.chimera;

import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModDataComponents {
    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENT_TYPES =
            DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, Chimera.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> KILL_STACKS =
            DATA_COMPONENT_TYPES.register("kill_stacks", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> ATTACK_STACKS =
            DATA_COMPONENT_TYPES.register("attack_stacks", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> DEFENSE_STACKS =
            DATA_COMPONENT_TYPES.register("defense_stacks", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> RESOLVE_STACKS =
            DATA_COMPONENT_TYPES.register("resolve_stacks", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> VICTORY_STACKS =
            DATA_COMPONENT_TYPES.register("victory_stacks", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> FLOWER_STACKS =
            DATA_COMPONENT_TYPES.register("flower_stacks", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> SHUHU_STACKS =
            DATA_COMPONENT_TYPES.register("shuhu_stacks", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> BLEAK_CHARGES =
            DATA_COMPONENT_TYPES.register("bleak_charges", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> CRESCENT_STACKS =
            DATA_COMPONENT_TYPES.register("crescent_stacks", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> MIST_STACKS =
            DATA_COMPONENT_TYPES.register("mist_stacks", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> ASCENSION_STACKS =
            DATA_COMPONENT_TYPES.register("ascension_stacks", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> BLIND_BET_STACKS =
            DATA_COMPONENT_TYPES.register("blind_bet_stacks", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> REMNANT_DREAM_STACKS =
            DATA_COMPONENT_TYPES.register("remnant_dream_stacks", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> CRIMSON_KNOT_STACKS =
            DATA_COMPONENT_TYPES.register("crimson_knot_stacks", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> EMPOWERED_CHARGES =
            DATA_COMPONENT_TYPES.register("empowered_charges", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> FANG_CHARGES =
            DATA_COMPONENT_TYPES.register("fang_charges", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> PLEDGE_STACKS =
            DATA_COMPONENT_TYPES.register("pledge_stacks", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<String>> COLLECTOR_NAME =
            DATA_COMPONENT_TYPES.register("collector_name", () ->
                    DataComponentType.<String>builder()
                            .persistent(Codec.STRING)
                            .networkSynchronized(ByteBufCodecs.STRING_UTF8)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> UPPER_HAND_STACKS =
            DATA_COMPONENT_TYPES.register("upper_hand_stacks", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> NINJA_CHARGES =
            DATA_COMPONENT_TYPES.register("ninja_charges", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> NINJA_EMPOWERED =
            DATA_COMPONENT_TYPES.register("ninja_empowered", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Float>> GOLDEN_ROSE_HP =
            DATA_COMPONENT_TYPES.register("golden_rose_hp", () ->
                    DataComponentType.<Float>builder()
                            .persistent(Codec.FLOAT)
                            .networkSynchronized(ByteBufCodecs.FLOAT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Float>> GOLDEN_ROSE_MAX =
            DATA_COMPONENT_TYPES.register("golden_rose_max", () ->
                    DataComponentType.<Float>builder()
                            .persistent(Codec.FLOAT)
                            .networkSynchronized(ByteBufCodecs.FLOAT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> BLOOD_CHARGES =
            DATA_COMPONENT_TYPES.register("blood_charges", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Float>> HOSPITABLE_RECORDED =
            DATA_COMPONENT_TYPES.register("hospitable_recorded", () ->
                    DataComponentType.<Float>builder()
                            .persistent(Codec.FLOAT)
                            .networkSynchronized(ByteBufCodecs.FLOAT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> NEW_BUD_STACKS =
            DATA_COMPONENT_TYPES.register("new_bud_stacks", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Float>> DRAGON_HP =
            DATA_COMPONENT_TYPES.register("dragon_hp", () ->
                    DataComponentType.<Float>builder()
                            .persistent(Codec.FLOAT)
                            .networkSynchronized(ByteBufCodecs.FLOAT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Float>> DRAGON_MAX =
            DATA_COMPONENT_TYPES.register("dragon_max", () ->
                    DataComponentType.<Float>builder()
                            .persistent(Codec.FLOAT)
                            .networkSynchronized(ByteBufCodecs.FLOAT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Float>> ICA_HP =
            DATA_COMPONENT_TYPES.register("ica_hp", () ->
                    DataComponentType.<Float>builder()
                            .persistent(Codec.FLOAT)
                            .networkSynchronized(ByteBufCodecs.FLOAT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Float>> ICA_MAX =
            DATA_COMPONENT_TYPES.register("ica_max", () ->
                    DataComponentType.<Float>builder()
                            .persistent(Codec.FLOAT)
                            .networkSynchronized(ByteBufCodecs.FLOAT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Float>> ICA_ACC =
            DATA_COMPONENT_TYPES.register("ica_acc", () ->
                    DataComponentType.<Float>builder()
                            .persistent(Codec.FLOAT)
                            .networkSynchronized(ByteBufCodecs.FLOAT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> IMPERATOR_CHARGES =
            DATA_COMPONENT_TYPES.register("imperator_charges", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> EVERNIGHT_ESSENCE =
            DATA_COMPONENT_TYPES.register("evernight_essence", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Float>> EVEY_HP =
            DATA_COMPONENT_TYPES.register("evey_hp", () ->
                    DataComponentType.<Float>builder()
                            .persistent(Codec.FLOAT)
                            .networkSynchronized(ByteBufCodecs.FLOAT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Float>> EVEY_MAX =
            DATA_COMPONENT_TYPES.register("evey_max", () ->
                    DataComponentType.<Float>builder()
                            .persistent(Codec.FLOAT)
                            .networkSynchronized(ByteBufCodecs.FLOAT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> DRAGON_SPIRIT =
            DATA_COMPONENT_TYPES.register("dragon_spirit", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> PYRIC_EMBERS =
            DATA_COMPONENT_TYPES.register("pyric_embers", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> KHASLANA_WOUNDS =
            DATA_COMPONENT_TYPES.register("khaslana_wounds", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Float>> MEM_HP =
            DATA_COMPONENT_TYPES.register("mem_hp", () ->
                    DataComponentType.<Float>builder()
                            .persistent(Codec.FLOAT)
                            .networkSynchronized(ByteBufCodecs.FLOAT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Float>> MEM_MAX =
            DATA_COMPONENT_TYPES.register("mem_max", () ->
                    DataComponentType.<Float>builder()
                            .persistent(Codec.FLOAT)
                            .networkSynchronized(ByteBufCodecs.FLOAT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> MEM_CHARGE =
            DATA_COMPONENT_TYPES.register("mem_charge", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> HEARTS_MEMORY =
            DATA_COMPONENT_TYPES.register("hearts_memory", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Float>> DEMIURGE_HP =
            DATA_COMPONENT_TYPES.register("demiurge_hp", () ->
                    DataComponentType.<Float>builder()
                            .persistent(Codec.FLOAT)
                            .networkSynchronized(ByteBufCodecs.FLOAT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Float>> DEMIURGE_MAX =
            DATA_COMPONENT_TYPES.register("demiurge_max", () ->
                    DataComponentType.<Float>builder()
                            .persistent(Codec.FLOAT)
                            .networkSynchronized(ByteBufCodecs.FLOAT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> LINKAGE_FLAGS =
            DATA_COMPONENT_TYPES.register("linkage_flags", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> CORE_RESONANCE =
            DATA_COMPONENT_TYPES.register("core_resonance", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> GEM_ENERGY =
            DATA_COMPONENT_TYPES.register("gem_energy", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> GEM_LINKAGE =
            DATA_COMPONENT_TYPES.register("gem_linkage", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> KING_AMUSEMENT =
            DATA_COMPONENT_TYPES.register("king_amusement", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> KING_ATTACK_COUNT =
            DATA_COMPONENT_TYPES.register("king_attack_count", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> KING_LINKAGE =
            DATA_COMPONENT_TYPES.register("king_linkage", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> RANCOR_CHARGES =
            DATA_COMPONENT_TYPES.register("rancor_charges", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> GLUTTONY_STACKS =
            DATA_COMPONENT_TYPES.register("gluttony_stacks", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> HIDDEN_MMR =
            DATA_COMPONENT_TYPES.register("hidden_mmr", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> KARMA_CHARGES =
            DATA_COMPONENT_TYPES.register("karma_charges", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> ATMOSPHERE =
            DATA_COMPONENT_TYPES.register("atmosphere", () ->
                    DataComponentType.<Integer>builder().persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT).build());

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> SONGSTER_COUNT =
            DATA_COMPONENT_TYPES.register("songster_count", () ->
                    DataComponentType.<Integer>builder().persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT).build());

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> SONGSTER_HP =
            DATA_COMPONENT_TYPES.register("songster_hp", () ->
                    DataComponentType.<Integer>builder().persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT).build());

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> SONGSTER_MAX =
            DATA_COMPONENT_TYPES.register("songster_max", () ->
                    DataComponentType.<Integer>builder().persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT).build());

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> FERVOR =
            DATA_COMPONENT_TYPES.register("fervor", () ->
                    DataComponentType.<Integer>builder().persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT).build());

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> REPELLENCY =
            DATA_COMPONENT_TYPES.register("repellency", () ->
                    DataComponentType.<Integer>builder().persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT).build());

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> WILLPOWER =
            DATA_COMPONENT_TYPES.register("willpower", () ->
                    DataComponentType.<Integer>builder().persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT).build());

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> WONDERS_RECORD =
            DATA_COMPONENT_TYPES.register("wonders_record", () ->
                    DataComponentType.<Integer>builder().persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT).build());

    public static void register(IEventBus eventBus) {
        DATA_COMPONENT_TYPES.register(eventBus);
    }
}