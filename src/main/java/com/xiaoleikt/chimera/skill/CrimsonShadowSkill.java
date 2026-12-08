package com.xiaoleikt.chimera.skill;

import com.xiaoleikt.chimera.Chimera;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.particles.DustParticleOptions;
import org.joml.Vector3f;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.List;

public class CrimsonShadowSkill {
    public static void activate(ServerPlayer player) {
        // 检查佩戴
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        boolean hasItem = false;
        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            if (stacks.getStackInSlot(i).is(com.xiaoleikt.chimera.item.Moditems.Crimson_Shadow_Radiance.get())) {
                hasItem = true;
                break;
            }
        }
        if (!hasItem) return;

        // 检查冷却
        if (player.getCooldowns().isOnCooldown(com.xiaoleikt.chimera.item.Moditems.Crimson_Shadow_Radiance.get())) return;

        // 4 格范围内的生物
        AABB area = player.getBoundingBox().inflate(4.0);
        List<LivingEntity> targets = player.level().getEntitiesOfClass(
                LivingEntity.class, area,
                e -> e != player && e.isAlive() && e.distanceTo(player) <= 4.0
        );

        float damage = player.getMaxHealth() * 0.03f;

        // 先判断命中（玩家要过滤掉）
        boolean hitAny = false;
        for (LivingEntity t : targets) {
            if (!Chimera.isAoeTargetValid(player, t)) continue;
            hitAny = true;
            break;
        }

        for (LivingEntity target : targets) {
            // 如果是玩家 → 检查游戏规则
            if (!Chimera.isAoeTargetValid(player, target)) continue;

            target.hurt(player.damageSources().playerAttack(player), damage);
            // 减速 50%（缓慢 IV 持续 2 秒）
            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 4, false, false));
            // 发光 4 秒
            target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 80, 0, false, false));
        }

        // 粒子（以玩家为中心 4 格半径大量白色粒子）
        if (player.level() instanceof ServerLevel serverLevel) {
            for (int i = 0; i < 200; i++) {
                double angle = Math.random() * Math.PI * 2;
                double radius = Math.random() * 4.0;
                double x = player.getX() + Math.cos(angle) * radius;
                double z = player.getZ() + Math.sin(angle) * radius;
                double y = player.getY() + Math.random() * 2.0;
                serverLevel.sendParticles(
                        new DustParticleOptions(new Vector3f(1.0f, 1.0f, 1.0f), 1.0f),
                        x, y, z,
                        1, 0, 0, 0, 0
                );
            }
        }

        // 音效
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.ENCHANTMENT_TABLE_USE, SoundSource.PLAYERS, 1.0F, 1.0F);

        // 冷却：命中 100%，未命中返还 75%
        float reduction = getCooldownReduction(player);
        int baseCooldown = 1500; // 75 秒
        int actualCooldown;
        if (hitAny) {
            actualCooldown = (int) (baseCooldown * (1.0f - reduction));
        } else {
            actualCooldown = (int) (baseCooldown * 0.25f * (1.0f - reduction));
        }
        player.getCooldowns().addCooldown(com.xiaoleikt.chimera.item.Moditems.Crimson_Shadow_Radiance.get(), actualCooldown);
    }

    private static float getCooldownReduction(ServerPlayer player) {
        return Chimera.getCooldownReduction(player);
    }
}