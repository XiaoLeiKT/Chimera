package com.xiaoleikt.chimera.skill;

import com.xiaoleikt.chimera.Chimera;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.core.particles.DustParticleOptions;
import org.joml.Vector3f;
import top.theillusivec4.curios.api.CuriosApi;

public class PureSkySkill {
    public static void activate(ServerPlayer player) {
        // 检查佩戴
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        boolean hasItem = false;
        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            if (stacks.getStackInSlot(i).is(com.xiaoleikt.chimera.item.Moditems.Pure_Sky.get())) {
                hasItem = true;
                break;
            }
        }
        if (!hasItem) return;

        // 冷却检查
        if (player.getCooldowns().isOnCooldown(com.xiaoleikt.chimera.item.Moditems.Pure_Sky.get())) return;

        // 抗性提升 II 持续 3 秒（amplifier = 1）
        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 1, false, false));

        // 粒子：深蓝色 + 白色
        if (player.level() instanceof ServerLevel serverLevel) {
            for (int i = 0; i < 60; i++) {
                double angle = Math.random() * Math.PI * 2;
                double radius = Math.random() * 1.5;
                double x = player.getX() + Math.cos(angle) * radius;
                double z = player.getZ() + Math.sin(angle) * radius;
                double y = player.getY() + Math.random() * 2.0;
                // 深蓝色
                serverLevel.sendParticles(
                        new DustParticleOptions(new Vector3f(0.0f, 0.15f, 0.6f), 1.0f),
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
                SoundEvents.SPLASH_POTION_BREAK, SoundSource.PLAYERS, 1.0F, 1.0F);

        // 冷却
        float reduction = Chimera.getCooldownReduction(player);
        int actualCooldown = (int) (1500 * (1.0f - reduction)); // 75 秒
        player.getCooldowns().addCooldown(com.xiaoleikt.chimera.item.Moditems.Pure_Sky.get(), actualCooldown);
    }
}