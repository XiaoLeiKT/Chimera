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
import org.joml.Vector3f;

public class BloodRageSkill {
    public static void activate(ServerPlayer player) {
        // 1. 检查饰品是否佩戴
        if (Chimera.countCharmItems(player, Moditems.Blood_Rage.get()) == 0) return;

        // 2. 检查冷却
        if (player.getCooldowns().isOnCooldown(Moditems.Blood_Rage.get())) return;

        // 3. 冷却 75 秒（吃冷却缩减），原版冷却自带遮罩
        float reduction = Chimera.getCooldownReduction(player);
        int actualCooldown = (int) (1500 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Blood_Rage.get(), actualCooldown);

        // 4. 扣除 30% 当前生命值
        float currentHealth = player.getHealth();
        float cost = currentHealth * 0.30f;
        player.setHealth(Math.max(0.5f, currentHealth - cost));

        // 5. 获得 40% 最大生命值的伤害吸收，持续 4 秒 = 80 tick
        float maxHealth = player.getMaxHealth();
        float absorptionAmount = maxHealth * 0.40f;
        // 每级吸收 = 4 点，向上取整
        int amplifier = (int) Math.ceil(absorptionAmount / 4.0) - 1;
        if (amplifier < 0) amplifier = 0;
        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 80, amplifier, false, false));

        // 6. 粒子：深红色 + 红色
        if (player.level() instanceof ServerLevel serverLevel) {
            // 深红色粒子
            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(0.5f, 0.0f, 0.0f), 1.2f),
                    player.getX(), player.getY() + 1.0, player.getZ(),
                    50, 0.5, 0.7, 0.5, 0.05
            );
            // 红色粒子
            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(1.0f, 0.1f, 0.1f), 1.0f),
                    player.getX(), player.getY() + 1.0, player.getZ(),
                    40, 0.4, 0.6, 0.4, 0.03
            );
        }

        // 7. 音效
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.WITHER_DEATH, SoundSource.PLAYERS, 0.8F, 1.2F);
    }
}