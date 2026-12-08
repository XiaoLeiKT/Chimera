package com.xiaoleikt.chimera.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.xiaoleikt.chimera.Chimera;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = Chimera.MOD_ID, value = Dist.CLIENT)
public class ModKeyBindings {
    public static final KeyMapping SKILL_KEY = new KeyMapping(
            "key.chimera.skill_activate",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_P,
            "key.categories.chimera"
    );

    public static final KeyMapping DEBT_COLLECTOR_KEY = new KeyMapping(
            "key.chimera.skill_hold_1",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_C,
            "key.categories.chimera"
    );

    public static final KeyMapping STATS_KEY = new KeyMapping(
            "key.chimera.stats_panel",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_I,
            "key.categories.chimera"
    );

    public static final KeyMapping SLAYER_KEY = new KeyMapping(
            "key.chimera.skill_hold_2",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_X,
            "key.categories.chimera"
    );

    @SubscribeEvent
    public static void register(final RegisterKeyMappingsEvent event) {
        event.register(SKILL_KEY);
        event.register(DEBT_COLLECTOR_KEY);
        event.register(SLAYER_KEY);
        event.register(STATS_KEY);
    }
}