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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import org.joml.Vector3f;

public class FrostImpactSkill {
    public static void activate(ServerPlayer player) {
        // 1. 检查饰品是否佩戴
        if (Chimera.countCharmItems(player, Moditems.Frost_Impact.get()) == 0) return;

        // 2. 检查冷却
        if (player.getCooldowns().isOnCooldown(Moditems.Frost_Impact.get())) return;

        // 3. 冷却 75 秒（吃冷却缩减），原版冷却自带遮罩
        float reduction = Chimera.getCooldownReduction(player);
        int actualCooldown = (int) (1500 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Frost_Impact.get(), actualCooldown);

        // 4. 粒子：蓝黑
        if (player.level() instanceof ServerLevel serverLevel) {
            // 蓝色粒子
            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(0.2f, 0.2f, 0.9f), 1.2f),
                    player.getX(), player.getY() + 0.1, player.getZ(),
                    90, 2.0, 0.3, 2.0, 0.1
            );
            // 黑色/深灰粒子
            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(0.05f, 0.05f, 0.05f), 1.0f),
                    player.getX(), player.getY() + 0.1, player.getZ(),
                    80, 1.5, 0.2, 1.5, 0.08
            );
        }

        // 5. 音效
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.GLASS_BREAK, SoundSource.PLAYERS, 1.0F, 1.0F);

        // 6. 以玩家为中心，半径 2 格的范围
        AABB area = new AABB(
                player.getX() - 2.0, player.getY() - 2.0, player.getZ() - 2.0,
                player.getX() + 2.0, player.getY() + 2.0, player.getZ() + 2.0
        );

        var nearbyEntities = player.level().getEntitiesOfClass(LivingEntity.class, area);

        for (LivingEntity entity : nearbyEntities) {
            // 排除玩家自己
            if (entity == player) continue;

            // 如果是玩家 → 检查游戏规则
            if (!Chimera.isAoeTargetValid(player, entity)) continue;

            // 施加缓慢 V 持续 3 秒（amplifier = 4 = 缓慢 V）
            entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 4, false, false));

            // 20 点伤害（通过护甲计算）
            Chimera.hurtThroughArmor(entity, 20.0F, player);
        }
    }
}