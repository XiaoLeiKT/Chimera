package com.xiaoleikt.chimera.skill;

import com.xiaoleikt.chimera.Chimera;
import com.xiaoleikt.chimera.item.Moditems;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import org.joml.Vector3f;
import top.theillusivec4.curios.api.CuriosApi;

public class SunchaserSkill {
    public static void activate(ServerPlayer player) {
        // 检查佩戴
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        boolean hasItem = false;
        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            if (stacks.getStackInSlot(i).is(Moditems.Sunchaser.get())) {
                hasItem = true;
                break;
            }
        }
        if (!hasItem) return;

        // 冷却检查
        if (player.getCooldowns().isOnCooldown(Moditems.Sunchaser.get())) return;

        // 记录 buff 结束时间（5 秒 = 100 tick）
        long currentTime = player.level().getGameTime();
        player.getPersistentData().putLong("sunchaser_buff_end", currentTime + 100);

        // 攻击距离 +13 格
        var rangeAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ENTITY_INTERACTION_RANGE);
        if (rangeAttr != null) {
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "sunchaser_chase_range");
            rangeAttr.removeModifier(id);
            rangeAttr.addTransientModifier(new AttributeModifier(id, 13.0, AttributeModifier.Operation.ADD_VALUE));
        }

        // 移速 +20%
        var speedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (speedAttr != null) {
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "sunchaser_chase_speed");
            speedAttr.removeModifier(id);
            speedAttr.addTransientModifier(new AttributeModifier(id, 0.20, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
        }

        // 粒子：黄白色
        if (player.level() instanceof ServerLevel serverLevel) {
            for (int i = 0; i < 60; i++) {
                double angle = Math.random() * Math.PI * 2;
                double radius = Math.random() * 1.5;
                double x = player.getX() + Math.cos(angle) * radius;
                double z = player.getZ() + Math.sin(angle) * radius;
                double y = player.getY() + Math.random() * 2.0;
                // 黄色
                serverLevel.sendParticles(
                        new DustParticleOptions(new Vector3f(1.0f, 0.9f, 0.2f), 1.0f),
                        x, y, z, 1, 0, 0, 0, 0
                );
                // 白色
                serverLevel.sendParticles(
                        new DustParticleOptions(new Vector3f(1.0f, 1.0f, 1.0f), 1.0f),
                        x, y, z, 1, 0, 0, 0, 0
                );
            }
        }

        // 音效
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.BEACON_ACTIVATE, SoundSource.PLAYERS, 1.0F, 1.0F);

        // 冷却
        float reduction = Chimera.getCooldownReduction(player);
        int actualCooldown = (int) (1500 * (1.0f - reduction)); // 75 秒
        player.getCooldowns().addCooldown(Moditems.Sunchaser.get(), actualCooldown);
    }
}