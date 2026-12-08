package com.xiaoleikt.chimera.skill;

import com.xiaoleikt.chimera.Chimera;
import com.xiaoleikt.chimera.item.Moditems;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import org.joml.Vector3f;
import top.theillusivec4.curios.api.CuriosApi;

public class ShadowSleeveArrowSkill {
    public static void activate(ServerPlayer player) {
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        boolean hasItem = false;
        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            if (stacks.getStackInSlot(i).is(Moditems.Shadow_Sleeve_Arrow.get())) {
                hasItem = true;
                break;
            }
        }
        if (!hasItem) return;

        if (player.getCooldowns().isOnCooldown(Moditems.Shadow_Sleeve_Arrow.get())) return;

        // 隐身效果持续 3 秒
        player.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 60, 0, false, false));

        // 记录 buff 结束时间（用于每秒回血和移速移除）
        long currentTime = player.level().getGameTime();
        player.getPersistentData().putLong("shadow_sleeve_arrow_buff_end", currentTime + 60);

        // 移速 +30%
        var speedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (speedAttr != null) {
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "shadow_sleeve_arrow_traceless_speed");
            speedAttr.removeModifier(id);
            speedAttr.addTransientModifier(new AttributeModifier(id, 0.30, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
        }

        // 粒子：灰白色
        if (player.level() instanceof ServerLevel serverLevel) {
            for (int i = 0; i < 60; i++) {
                double angle = Math.random() * Math.PI * 2;
                double radius = Math.random() * 1.5;
                double x = player.getX() + Math.cos(angle) * radius;
                double z = player.getZ() + Math.sin(angle) * radius;
                double y = player.getY() + Math.random() * 2.0;
                serverLevel.sendParticles(
                        new DustParticleOptions(new Vector3f(0.8f, 0.8f, 0.8f), 1.0f),
                        x, y, z, 1, 0, 0, 0, 0
                );
                serverLevel.sendParticles(
                        new DustParticleOptions(new Vector3f(1.0f, 1.0f, 1.0f), 1.0f),
                        x, y, z, 1, 0, 0, 0, 0
                );
            }
        }

        // 音效
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.CAT_AMBIENT, SoundSource.PLAYERS, 1.0F, 1.0F);

        // 冷却
        float reduction = Chimera.getCooldownReduction(player);
        int actualCooldown = (int) (1500 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Shadow_Sleeve_Arrow.get(), actualCooldown);
    }
}