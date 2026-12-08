package com.xiaoleikt.chimera.client;

import com.xiaoleikt.chimera.Chimera;
import com.xiaoleikt.chimera.network.CastSlayerPayload;
import com.xiaoleikt.chimera.network.SetCollectorPayload;
import com.xiaoleikt.chimera.network.SkillActivatePayload;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.EntityHitResult;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = Chimera.MOD_ID, value = Dist.CLIENT)
public class ModClientEvents {

    private static boolean collectorSent = false;
    private static boolean slayerSent = false;

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        var mcStats = Minecraft.getInstance();

        while (ModKeyBindings.STATS_KEY.consumeClick()) {
            if (mcStats.screen == null && mcStats.player != null) {
                StatsPanelRenderer.show();
                mcStats.setScreen(new net.minecraft.client.gui.screens.inventory.InventoryScreen(mcStats.player));
            }
        }
        while (ModKeyBindings.SKILL_KEY.consumeClick()) {
            PacketDistributor.sendToServer(new SkillActivatePayload());
        }

        var mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) {
            collectorSent = false;
            return;
        }

        // 按住 C + 右键 → 发包（准星有生物带实体 id，没有则带 -1）
        LivingEntity target = null;
        if (mc.hitResult instanceof EntityHitResult hit
                && hit.getEntity() instanceof LivingEntity living
                && living != mc.player) {
            target = living;
        }

        boolean holding = ModKeyBindings.DEBT_COLLECTOR_KEY.isDown()
                && mc.options.keyUse.isDown();

        if (holding && !collectorSent) {
            collectorSent = true;
            int entityId = target != null ? target.getId() : -1;
            PacketDistributor.sendToServer(new SetCollectorPayload(entityId));
        } else if (!holding) {
            collectorSent = false;
        }

        // X + 右键：陨火指令（不需要准星对准生物）
        boolean slayerHolding = ModKeyBindings.SLAYER_KEY.isDown() && mc.options.keyUse.isDown();

        if (slayerHolding && !slayerSent) {
            slayerSent = true;
            PacketDistributor.sendToServer(new CastSlayerPayload());
        } else if (!slayerHolding) {
            slayerSent = false;
        }
    }
}
