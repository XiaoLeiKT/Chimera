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

public class GuardianRadianceSkill {
    public static void activate(ServerPlayer player) {
        // 1. 检查饰品是否佩戴
        if (Chimera.countCharmItems(player, Moditems.Guardian_Radiance.get()) == 0) return;

        // 2. 检查冷却
        if (player.getCooldowns().isOnCooldown(Moditems.Guardian_Radiance.get())) return;

        // 3. 冷却 75 秒（吃冷却缩减），原版冷却自带遮罩
        float reduction = Chimera.getCooldownReduction(player);
        int actualCooldown = (int) (1500 * (1.0f - reduction));

        // 4. 粒子：白色（大量）
        if (player.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(1.0f, 1.0f, 1.0f), 1.5f),
                    player.getX(), player.getY() + 1.0, player.getZ(),
                    100, 4.0, 1.0, 4.0, 0.1
            );
        }

        // 5. 附魔台音效
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.ENCHANTMENT_TABLE_USE, SoundSource.PLAYERS, 1.0F, 1.0F);

        // 6. 以玩家为中心，半径 4 格范围
        AABB area = new AABB(
                player.getX() - 4.0, player.getY() - 4.0, player.getZ() - 4.0,
                player.getX() + 4.0, player.getY() + 4.0, player.getZ() + 4.0
        );

        var nearbyEntities = player.level().getEntitiesOfClass(LivingEntity.class, area);

        float damage = player.getMaxHealth() * 0.03f;
        boolean hitAny = false;

        for (LivingEntity entity : nearbyEntities) {
            // 排除玩家自己
            if (entity == player) continue;

            // 如果是玩家 → 检查游戏规则
            if (!Chimera.isAoeTargetValid(player, entity)) continue;

            hitAny = true;

            // 伤害：3% 玩家最大生命值（通过护甲计算）
            Chimera.hurtThroughArmor(entity, damage, player);

            // 缓慢 III（amplifier 2），持续 2 秒（40 tick）
            entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 2, false, false));

            // 发光 4 秒（80 tick）
            entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 80, 0, false, false));
        }

        // 7. 命中判定
        if (hitAny) {
            // 命中：进入完整冷却
            player.getCooldowns().addCooldown(Moditems.Guardian_Radiance.get(), actualCooldown);
        } else {
            // 未命中：返还 75% 冷却 → 实际只走 25%
            int refundedCooldown = (int) (actualCooldown * 0.25f);
            player.getCooldowns().addCooldown(Moditems.Guardian_Radiance.get(), refundedCooldown);
        }
    }
}