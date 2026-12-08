package com.xiaoleikt.chimera.skill;

import com.xiaoleikt.chimera.Chimera;
import com.xiaoleikt.chimera.item.Moditems;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import org.joml.Vector3f;

public class SpikemailSkill {
    public static void activate(ServerPlayer player) {
        // 1. 检查饰品是否佩戴
        if (Chimera.countCharmItems(player, Moditems.Spikemail.get()) == 0) return;

        // 2. 检查冷却
        if (player.getCooldowns().isOnCooldown(Moditems.Spikemail.get())) return;

        // 3. 冷却 60 秒（吃冷却缩减），原版冷却自带遮罩
        float reduction = Chimera.getCooldownReduction(player);
        int actualCooldown = (int) (1200 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Spikemail.get(), actualCooldown);

        // 4. 反刺状态 3 秒 = 60 tick
        long currentTime = player.level().getGameTime();
        player.getPersistentData().putLong("spikemail_reflect_end", currentTime + 60);

        // 5. 粒子效果：红白粒子
        if (player.level() instanceof ServerLevel serverLevel) {
            // 红色粒子
            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(1.0f, 0.0f, 0.0f), 1.0f),
                    player.getX(), player.getY() + 1.0, player.getZ(),
                    40, 0.4, 0.6, 0.4, 0.05
            );
            // 白色粒子
            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(1.0f, 1.0f, 1.0f), 1.0f),
                    player.getX(), player.getY() + 1.0, player.getZ(),
                    30, 0.3, 0.5, 0.3, 0.02
            );
        }

        // 6. 音效
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.ARROW_SHOOT, SoundSource.PLAYERS, 1.0F, 1.0F);
    }
}