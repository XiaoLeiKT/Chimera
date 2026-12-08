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

public class GuardianRedemptionSkill {
    public static void activate(ServerPlayer player) {
        // 1. 检查饰品是否佩戴
        if (Chimera.countCharmItems(player, Moditems.Guardian_Redemption.get()) == 0) return;

        // 2. 检查冷却
        if (player.getCooldowns().isOnCooldown(Moditems.Guardian_Redemption.get())) return;

        // 3. 冷却 60 秒（吃冷却缩减），原版冷却自带遮罩
        float reduction = Chimera.getCooldownReduction(player);
        int actualCooldown = (int) (1200 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Guardian_Redemption.get(), actualCooldown);

        // 4. 吸收量：24 + 10% 佩戴者最大生命值
        float absorptionAmount = 24.0f + player.getMaxHealth() * 0.10f;
        int amplifier = (int) Math.ceil(absorptionAmount / 4.0) - 1;
        if (amplifier < 0) amplifier = 0;

        // 5. 给自己
        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 80, amplifier, false, false));

        // 6. 给 3 格内友方（玩家 + 自己驯服的生物）
        for (var ally : Chimera.getAllies(player, 3.0)) {
            if (ally == player) continue;
            ally.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 80, amplifier, false, false), player);
        }

        // 7. 白绿粒子
        if (player.level() instanceof ServerLevel serverLevel) {
            // 白色粒子
            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(1.0f, 1.0f, 1.0f), 1.2f),
                    player.getX(), player.getY() + 1.0, player.getZ(),
                    60, 2.0, 0.6, 2.0, 0.05
            );
            // 绿色粒子
            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(0.2f, 1.0f, 0.2f), 1.0f),
                    player.getX(), player.getY() + 1.0, player.getZ(),
                    40, 1.5, 0.5, 1.5, 0.03
            );
        }

        // 8. 附魔台音效
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.ENCHANTMENT_TABLE_USE, SoundSource.PLAYERS, 1.0F, 1.0F);
    }
}