package com.xiaoleikt.chimera.skill;

import com.xiaoleikt.chimera.Chimera;
import com.xiaoleikt.chimera.item.Moditems;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import org.joml.Vector3f;

public class GuardianWolfsprintSkill {
    public static void activate(ServerPlayer player) {
        // 1. 检查饰品是否佩戴
        if (Chimera.countCharmItems(player, Moditems.Guardian_Wolfsprint.get()) == 0) return;

        // 2. 检查冷却
        if (player.getCooldowns().isOnCooldown(Moditems.Guardian_Wolfsprint.get())) return;

        // 3. 冷却 90 秒（吃冷却缩减），原版冷却自带遮罩
        float reduction = Chimera.getCooldownReduction(player);
        int actualCooldown = (int) (1800 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Guardian_Wolfsprint.get(), actualCooldown);

        // 4. 速度 V（amplifier 4），持续 5 秒（100 tick）
        // 给自己
        player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 4, false, false));

        // 给 3 格内友方（玩家 + 自己驯服的生物）
        for (var ally : Chimera.getAllies(player, 3.0)) {
            if (ally == player) continue;
            ally.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 4, false, false), player);
        }

        // 5. 黑黄粒子
        if (player.level() instanceof ServerLevel serverLevel) {
            // 黑色粒子
            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(0.05f, 0.05f, 0.05f), 1.2f),
                    player.getX(), player.getY() + 1.0, player.getZ(),
                    60, 2.0, 0.6, 2.0, 0.05
            );
            // 黄色粒子
            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(1.0f, 1.0f, 0.2f), 1.0f),
                    player.getX(), player.getY() + 1.0, player.getZ(),
                    40, 1.5, 0.5, 1.5, 0.03
            );
        }

        // 6. 狼嚎叫音效
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.WOLF_HOWL, SoundSource.PLAYERS, 1.0F, 1.0F);
    }
}