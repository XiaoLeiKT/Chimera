package com.xiaoleikt.chimera;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;


public class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, Chimera.MOD_ID);

    public static final DeferredHolder<MobEffect, MobEffect> HUNTING =
            EFFECTS.register("hunting", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x8B0000) {
                @Override
                public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
                    return duration % 20 == 0;
                }

                @Override
                public boolean applyEffectTick(LivingEntity entity, int amplifier) {
                    entity.invulnerableTime = 0;   // 清空无敌帧，让本次伤害必定生效
                    Chimera.hurtThroughArmor(entity, 1.0F);
                    return true;
                }
            });

    public static final DeferredHolder<MobEffect, MobEffect> GUERRILLA_HUNTING =
            EFFECTS.register("guerrilla_hunting", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x8B0000) {
                @Override
                public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
                    return duration % 20 == 0;
                }

                @Override
                public boolean applyEffectTick(LivingEntity entity, int amplifier) {
                    entity.invulnerableTime = 0;
                    Chimera.hurtThroughArmor(entity, 2.0F);
                    return true;
                }
            });

    public static final DeferredHolder<MobEffect, MobEffect> CHASING_HUNTING =
            EFFECTS.register("chasing_hunting", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x8B0000) {
                @Override
                public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
                    return duration % 20 == 0;
                }

                @Override
                public boolean applyEffectTick(LivingEntity entity, int amplifier) {
                    entity.invulnerableTime = 0;
                    Chimera.hurtThroughArmor(entity, 3.0F);
                    return true;
                }
            });

    public static final DeferredHolder<MobEffect, MobEffect> GRIEVOUS_WOUNDS =
            EFFECTS.register("grievous_wounds", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x4A0000) {
                // 不需要 applyEffectTick，靠事件拦截回血
            });

    public static final DeferredHolder<MobEffect, MobEffect> MALFUNCTION =
            EFFECTS.register("malfunction", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x3366AA) {
                // 只做标记，逻辑在事件里处理
            });

    // 净魔标记：每层无视 4 点护甲，最多 6 层
    public static final DeferredHolder<MobEffect, MobEffect> PURIFICATION =
            EFFECTS.register("purification", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x6A4FB6) {
                // 只做标记，逻辑在事件里处理
            });

    // 折磨：每秒造成目标当前生命值 3% 的伤害
    public static final DeferredHolder<MobEffect, MobEffect> AGONY =
            EFFECTS.register("agony", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x4B0082) {
                @Override
                public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
                    return duration % 20 == 0;
                }

                @Override
                public boolean applyEffectTick(LivingEntity entity, int amplifier) {
                    entity.invulnerableTime = 0;   // 清空无敌帧
                    float damage = entity.getHealth() * 0.03f;
                    Chimera.hurtThroughArmor(entity, damage);
                    return true;
                }
            });

    public static final DeferredHolder<MobEffect, MobEffect> GREED_HUNTING =
            EFFECTS.register("greed_hunting", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x8B0000) {
                @Override
                public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
                    return duration % 20 == 0;
                }

                @Override
                public boolean applyEffectTick(LivingEntity entity, int amplifier) {
                    entity.invulnerableTime = 0;
                    Chimera.hurtThroughArmor(entity, 4.0F);
                    return true;
                }
            });

    public static final DeferredHolder<MobEffect, MobEffect> SHOCK =
            EFFECTS.register("shock", () -> new MobEffect(MobEffectCategory.HARMFUL, 0xFFFF00) { // 黄色药水颜色
                @Override
                public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
                    // 频率逻辑：等级越高，间隔越短
                    // 1级(amplifier=0)：20 tick（1秒）
                    // 2级(amplifier=1)：10 tick（0.5秒）
                    // 3级(amplifier=2)：5 tick（0.25秒）
                    // 最低保底为 1 tick（每 tick 劈一次，防卡死）
                    int tickInterval = Math.max(1, 20 >> amplifier);
                    return duration % tickInterval == 0;
                }

                @Override
                public boolean applyEffectTick(LivingEntity entity, int amplifier) {
                    // 只有在服务端才生成实体
                    if (entity.level() instanceof ServerLevel serverLevel) {
                        // 在实体当前位置生成一道真实的闪电
                        var bolt = net.minecraft.world.entity.EntityType.LIGHTNING_BOLT.create(serverLevel);
                        if (bolt != null) {
                            bolt.moveTo(entity.position());
                            // bolt.setVisualOnly(true); // 如果不想造成真实伤害/点燃，取消注释这行
                            serverLevel.addFreshEntity(bolt);
                        }
                    }
                    return true;
                }
            });

    // 冻结：移速、攻击力、挖掘速度全部压到 0；身周持续飘落蓝白雪花
    public static final DeferredHolder<MobEffect, MobEffect> FREEZE =
            EFFECTS.register("freeze", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x88DDFF) { // 冰蓝色
                {
                    // 移速 -100% → 0
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "freeze_movement_speed"),
                            -1.00,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                    // 攻击力 -100% → 0
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "freeze_attack_damage"),
                            -1.00,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                    // 挖掘速度 -100% → 0
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.BLOCK_BREAK_SPEED,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "freeze_block_break_speed"),
                            -1.00,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                }

                // 每 2 tick 触发一次（每秒 10 次），控制粒子密度
                @Override
                public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
                    return duration % 2 == 0;
                }

                // 挂上效果瞬间，先炸一小团雪花
                @Override
                public void onEffectStarted(LivingEntity entity, int amplifier) {
                    if (entity.level() instanceof ServerLevel serverLevel) {
                        serverLevel.sendParticles(
                                net.minecraft.core.particles.ParticleTypes.SNOWFLAKE,
                                entity.getX(), entity.getY() + entity.getBbHeight() * 0.7, entity.getZ(),
                                16, 0.6, 0.6, 0.6, 0.02);
                    }
                }

                // 持续飘落：雪花（自带重力）+ 蓝白尘埃
                @Override
                public boolean applyEffectTick(LivingEntity entity, int amplifier) {
                    if (entity.level() instanceof ServerLevel serverLevel) {
                        double x = entity.getX();
                        double y = entity.getY() + entity.getBbHeight() * 0.6;
                        double z = entity.getZ();

                        // 雪花：从头顶上方缓缓落下（SnowflakeParticle 自带 gravity=0.225）
                        serverLevel.sendParticles(
                                net.minecraft.core.particles.ParticleTypes.SNOWFLAKE,
                                x, y + 0.9, z,
                                3, 0.45, 0.35, 0.45, 0.0);

                        // 蓝白尘埃：贴着身体微微浮动
                        serverLevel.sendParticles(
                                new net.minecraft.core.particles.DustParticleOptions(new org.joml.Vector3f(0.62f, 0.85f, 1.0f), 0.9f),
                                x, y, z,
                                2, 0.40, 0.45, 0.40, 0.01);
                    }
                    return true;
                }
            });

    public static final DeferredHolder<MobEffect, MobEffect> WEIGHTLESS =
            EFFECTS.register("weightless", () -> new MobEffect(MobEffectCategory.HARMFUL, 0xE0E0E0) {
                {
                    // 护甲值降低 40%（ADD_MULTIPLIED_TOTAL 是按最终总值乘算）
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "weightless_armor_debuff"),
                            -0.40,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                    // 速度降低 5%
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "weightless_speed_debuff"),
                            -0.05,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                }
            });

    // 攻击力降低 10%
    public static final DeferredHolder<MobEffect, MobEffect> BUG_ATK =
            EFFECTS.register("bug_atk", () -> new MobEffect(MobEffectCategory.HARMFUL, 0xFF5555) { // 暗红色
                {
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "bug_atk_debuff"),
                            -0.10,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                }
            });

    // 护甲值降低 12%
    public static final DeferredHolder<MobEffect, MobEffect> BUG_DEF =
            EFFECTS.register("bug_def", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x888888) { // 灰色
                {
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "bug_def_debuff"),
                            -0.12,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                }
            });

    // 速度降低 6%
    public static final DeferredHolder<MobEffect, MobEffect> BUG_SPD =
            EFFECTS.register("bug_spd", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x5555FF) { // 浅蓝色
                {
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "bug_spd_debuff"),
                            -0.06,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                }
            });

    public static final DeferredHolder<MobEffect, MobEffect> AMPLIFICATION =
            EFFECTS.register("amplification", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFFAA00) { // 金黄色代表增益
                {
                    // 攻击力增加 80%（按最终总值乘算）
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "amplification_atk_buff"),
                            0.80,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                }
            });

    public static final DeferredHolder<MobEffect, MobEffect> ABYSS_FLOWER =
            EFFECTS.register("abyss_flower", () -> new MobEffect(MobEffectCategory.HARMFUL, 0xFFFFFF) { // 纯白色
                // 纯标记效果，不需要实现 applyEffectTick，也不需要修改属性
            });

    public static final DeferredHolder<MobEffect, MobEffect> LIGHTNING_LORD =
            EFFECTS.register("lightning_lord", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0x8A2BE2) { // 雷电紫
                // 纯标记效果，不需要实现 applyEffectTick，也不需要修改属性
            });

    public static final DeferredHolder<MobEffect, MobEffect> MISFORTUNE_AVOIDANCE =
            EFFECTS.register("misfortune_avoidance", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0x00FFFF) { // 青色代表护盾感
                // 纯标记效果，减伤逻辑在 Chimera.java 的事件里实现
            });

    public static final DeferredHolder<MobEffect, MobEffect> SOULSTEEL_SYNC =
            EFFECTS.register("soulsteel_sync", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFFCC33) { // 剑金色
                // 纯标记效果：暴击率/暴击伤害不是原版属性，
                // 加成逻辑在 Chimera.getCritChance() 与 Chimera.onCriticalHit() 里实现
            });

    public static final DeferredHolder<MobEffect, MobEffect> INVIGORATION =
            EFFECTS.register("invigoration", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0x66DD88) { // 生命绿
                // 纯标记效果：受击回血逻辑在 Chimera.onInvigorationHurt 里实现
            });

    // 转魄：移速 +100%（走属性）；暴击率 +50%（暴击不是原版属性，逻辑在 Chimera.getCritChance）
    public static final DeferredHolder<MobEffect, MobEffect> SPECTRAL_TRANSMIGRATION =
            EFFECTS.register("spectral_transmigration", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xB388FF) { // 幽魂紫
                {
                    // 移速 +100% → 最终速度 ×2
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "spectral_transmigration_movement_speed"),
                            1.00,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                }
                // 暴击率 +50% 不是属性，写在 Chimera.getCritChance() 里
            });

    // 月色：暴击伤害每级 +44%（暴击不是原版属性，逻辑在 Chimera.onCriticalHit）
    public static final DeferredHolder<MobEffect, MobEffect> MOONLIGHT =
            EFFECTS.register("moonlight", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xCFE8FF) { // 月白色
                // 纯标记效果：加成写在 Chimera.onCriticalHit() 里
            });

    // 亢心：造成的伤害 +10%（不是原版属性，逻辑在 Chimera.onRighteousHeartDamage）
    public static final DeferredHolder<MobEffect, MobEffect> RIGHTEOUS_HEART =
            EFFECTS.register("righteous_heart", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFFB74D) { // 琥珀金
                // 纯标记效果：加成写在 Chimera.onRighteousHeartDamage() 里
            });

    // 禳命：佩戴者与 5 格内队友攻击时回血（逻辑在 Chimera.onDivineProvisionHeal）
    public static final DeferredHolder<MobEffect, MobEffect> DIVINE_PROVISION =
            EFFECTS.register("divine_provision", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFFF1A8) { // 淡金
                // 纯标记效果：回复逻辑写在 Chimera.onDivineProvisionHeal() 里
            });

    // 灼烧：让目标持续燃烧
    public static final DeferredHolder<MobEffect, MobEffect> BURN =
            EFFECTS.register("burn", () -> new MobEffect(MobEffectCategory.HARMFUL, 0xFF6600) { // 橙红
                @Override
                public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
                    // 每秒刷新一次
                    return duration % 20 == 0;
                }

                @Override
                public boolean applyEffectTick(LivingEntity entity, int amplifier) {
                    // 只在服务端点火
                    if (entity.level() instanceof ServerLevel) {
                        // 每次给 2 秒的火：配合每秒刷新，效果期间一直烧
                        entity.igniteForSeconds(2.0F);
                        entity.invulnerableTime = 0;
                    }
                    return true;
                }
            });

    // 烬煨：受到的伤害提高 15%，每级额外 +5%（逻辑在 Chimera.onAshenRoastHurt）
    public static final DeferredHolder<MobEffect, MobEffect> ASHEN_ROAST =
            EFFECTS.register("ashen_roast", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x8B4513) { // 烬褐
                // 纯标记效果：易伤逻辑写在 Chimera.onAshenRoastHurt() 里
            });

    // 雷狩·伤害强化：造成的伤害 +60%（逻辑在 Chimera.onThunderhuntDamage）
    public static final DeferredHolder<MobEffect, MobEffect> THUNDERHUNT_DAMAGE =
            EFFECTS.register("thunderhunt_damage", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0x66CCFF) { // 雷蓝
                // 纯标记效果：加成写在 Chimera.onThunderhuntDamage() 里
            });

    // 坚垣筹码：纯标记效果（护盾由 Chimera.grantFortifiedWager 发放，免疫逻辑在 Chimera 里）
    public static final DeferredHolder<MobEffect, MobEffect> FORTIFIED_WAGER =
            EFFECTS.register("fortified_wager", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xC8B6FF) { // 淡紫
            });

    // 幻相：受到的伤害每级 +4%（逻辑在 Chimera.onFigmentHurt）
    public static final DeferredHolder<MobEffect, MobEffect> FIGMENT =
            EFFECTS.register("figment", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x9C8CD8) { // 灰紫
                // 纯标记效果：易伤逻辑写在 Chimera.onFigmentHurt() 里
            });

    // 风化：每秒受到"施加者攻击力"的伤害（施加者需存在；指令赋予没有施加者 → 无伤害）
    public static final DeferredHolder<MobEffect, MobEffect> WIND_SHEAR =
            EFFECTS.register("wind_shear", () -> new MobEffect(MobEffectCategory.HARMFUL, 0xD8E8E0) { // 风白
                @Override
                public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
                    return duration % 20 == 0;   // 每秒一次
                }

                @Override
                public boolean applyEffectTick(LivingEntity entity, int amplifier) {
                    if (!(entity.level() instanceof ServerLevel serverLevel)) return true;

                    var data = entity.getPersistentData();
                    if (!data.hasUUID("wind_shear_source")) return true;

                    // 施加者必须还在当前维度
                    var applier = serverLevel.getEntity(data.getUUID("wind_shear_source"));
                    if (!(applier instanceof LivingEntity source)) return true;

                    float amount = (float) source.getAttributeValue(
                            net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
                    if (amount <= 0.0F) return true;

                    // 过护甲，且不触发"攻击时"类被动
                    Chimera.hurtThroughArmor(entity, amount, source instanceof Player p ? p : null);

                    // 每秒受击音效（item.axe.scrape）
                    serverLevel.playSound(null,
                            entity.getX(), entity.getY(), entity.getZ(),
                            net.minecraft.sounds.SoundEvents.SHULKER_BULLET_HURT,
                            net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);

                    return true;
                }
            });

    // 裂伤：每秒受到自身生命上限 11% 的伤害
    public static final DeferredHolder<MobEffect, MobEffect> BLEED =
            EFFECTS.register("bleed", () -> new MobEffect(MobEffectCategory.HARMFUL, 0xC2185B) { // 血红
                @Override
                public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
                    return duration % 20 == 0;   // 每秒一次
                }

                @Override
                public boolean applyEffectTick(LivingEntity entity, int amplifier) {
                    if (!(entity.level() instanceof ServerLevel serverLevel)) return true;

                    // 伤害 = 自身生命上限 × 11%（过护甲）
                    float damage = entity.getMaxHealth() * 0.11f;
                    Chimera.hurtThroughArmor(entity, damage);

                    // 每秒受击音效（block.tuff.hit）
                    serverLevel.playSound(null,
                            entity.getX(), entity.getY(), entity.getZ(),
                            net.minecraft.sounds.SoundEvents.DEEPSLATE_BREAK,
                            net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);

                    return true;
                }
            });

    /** 持续伤害（Damage Over Time）效果标签：触电、灼烧、裂伤、风化，以及以后加进来的 */
    public static final net.minecraft.tags.TagKey<MobEffect> DOT_TAG =
            net.minecraft.tags.TagKey.create(
                    Registries.MOB_EFFECT,
                    net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "dot"));

    /** 这个效果是否属于"持续伤害" */
    public static boolean isDot(net.minecraft.core.Holder<MobEffect> effect) {
        return effect.is(DOT_TAG);
    }

    /** 实体身上是否有任意一个"持续伤害"效果 */
    public static boolean hasDot(LivingEntity entity) {
        for (var inst : entity.getActiveEffects()) {
            if (inst.getEffect().is(DOT_TAG)) return true;
        }
        return false;
    }

    /** 实体身上"持续伤害"效果的**种类数**（同类叠等级只算 1 个） */
    public static int countDot(LivingEntity entity) {
        int count = 0;
        for (var inst : entity.getActiveEffects()) {
            if (inst.getEffect().is(DOT_TAG)) count++;
        }
        return count;
    }

    // 奥迹：每秒受到施加者 240% 攻击力伤害（无视 20% 护甲，每级 +12%），并溅射 2 格内非友方
    public static final DeferredHolder<MobEffect, MobEffect> ARCANA =
            EFFECTS.register("arcana", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x8E44AD) { // 紫
                @Override
                public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
                    return duration % 20 == 0;   // 每秒一次
                }

                @Override
                public boolean applyEffectTick(LivingEntity entity, int amplifier) {
                    if (!(entity.level() instanceof ServerLevel serverLevel)) return true;

                    var data = entity.getPersistentData();
                    if (!data.hasUUID("arcana_source")) return true;

                    var applierEntity = serverLevel.getEntity(data.getUUID("arcana_source"));
                    if (!(applierEntity instanceof LivingEntity applier)) return true;

                    int level = Math.min(amplifier + 1, 50);   // 最高 50 级

                    float attack = (float) applier.getAttributeValue(
                            net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

                    // 240% 攻击力 × (1 + 12% 基础 + 12%×等级)
                    float multiplier = 1.0f + 0.12f + 0.12f * level;
                    float damage = attack * 2.4f * multiplier;

                    // 1. 主伤害：过护甲，但无视目标 20% 护甲值
                    Chimera.hurtThroughArmorWithPen(entity, damage, 0.20f, applier instanceof Player p ? p : null);

                    // 2. 溅射：目标 2 格内的非友方（排除目标、施法者、玩家与驯服生物）
                    for (var other : serverLevel.getEntitiesOfClass(
                            net.minecraft.world.entity.LivingEntity.class,
                            entity.getBoundingBox().inflate(2.0))) {
                        if (!other.isAlive()) continue;
                        if (other == entity || other == applier) continue;
                        if (other.distanceToSqr(entity) > 4.0) continue;
                        if (other instanceof net.minecraft.world.entity.player.Player) continue;
                        if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                                && ownable.getOwner() != null) continue;

                        Chimera.hurtThroughArmor(other, attack * 1.8f, applier instanceof Player p ? p : null);
                    }

                    // 3. 紫绿色粒子
                    serverLevel.sendParticles(
                            new net.minecraft.core.particles.DustParticleOptions(
                                    new org.joml.Vector3f(0.55f, 0.85f, 0.25f), 1.0f),   // 绿
                            entity.getX(), entity.getY() + entity.getBbHeight() * 0.5, entity.getZ(),
                            25, 0.4, 0.6, 0.4, 0.03);
                    serverLevel.sendParticles(
                            new net.minecraft.core.particles.DustParticleOptions(
                                    new org.joml.Vector3f(0.6f, 0.25f, 0.8f), 1.0f),     // 紫
                            entity.getX(), entity.getY() + entity.getBbHeight() * 0.5, entity.getZ(),
                            25, 0.4, 0.6, 0.4, 0.03);

                    // 4. 等级减半（最小 1 级）；延迟 1 tick 处理，避免在效果迭代中修改 activeEffects
                    serverLevel.getServer().tell(new net.minecraft.server.TickTask(1, () -> {
                        if (!entity.isAlive()) return;

                        MobEffectInstance current = entity.getEffect(ModEffects.ARCANA);
                        if (current == null) return;

                        int now = Math.min(current.getAmplifier() + 1, 50);
                        int next = Math.max(1, now / 2);
                        if (next >= now) return;

                        int remain = current.getDuration();
                        entity.removeEffect(ModEffects.ARCANA);
                        // 重新挂上时把施加者带上，这样 arcana_source 不会被清空
                        entity.addEffect(new MobEffectInstance(
                                ModEffects.ARCANA, remain, next - 1, false, false), applier);
                    }));

                    return true;
                }
            });

    // 集真赤：每级使造成的伤害提高 20%（逻辑在 Chimera.onCrimsonKnotDamage）
    public static final DeferredHolder<MobEffect, MobEffect> CRIMSON_KNOT =
            EFFECTS.register("crimson_knot", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xDC143C) { // 绯红
                // 纯标记效果：加成写在 Chimera.onCrimsonKnotDamage() 里
            });

    // 完全燃烧：移速 +160%，身上冒淡绿/淡青粒子（攻击效果在 Chimera 里）
    public static final DeferredHolder<MobEffect, MobEffect> COMPLETE_COMBUSTION =
            EFFECTS.register("complete_combustion", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0x66E0B0) {
                {
                    // 移速 +160%
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "complete_combustion_speed"),
                            1.60,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                    // 护甲值 +30%（只在完全燃烧期间生效）
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "complete_combustion_armor"),
                            0.30,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                }

                @Override
                public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
                    return duration % 4 == 0;   // 每 4 tick 冒一次粒子
                }

                @Override
                public boolean applyEffectTick(LivingEntity entity, int amplifier) {
                    if (!(entity.level() instanceof ServerLevel serverLevel)) return true;

                    double x = entity.getX();
                    double y = entity.getY() + entity.getBbHeight() * 0.5;
                    double z = entity.getZ();

                    // 淡绿
                    serverLevel.sendParticles(
                            new net.minecraft.core.particles.DustParticleOptions(
                                    new org.joml.Vector3f(0.6f, 1.0f, 0.6f), 1.0f),
                            x, y, z, 3, 0.4, 0.6, 0.4, 0.02);
                    // 淡青
                    serverLevel.sendParticles(
                            new net.minecraft.core.particles.DustParticleOptions(
                                    new org.joml.Vector3f(0.6f, 0.95f, 1.0f), 1.0f),
                            x, y, z, 3, 0.4, 0.6, 0.4, 0.02);

                    return true;
                }
            });

    // 收债人标记：移速 +30%（由「剔烁之牙」施加）
    public static final DeferredHolder<MobEffect, MobEffect> DEBT_COLLECTOR =
            EFFECTS.register("debt_collector", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0x9B4DCA) {
                {
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "debt_collector_speed"),
                            0.30,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                }
            });

    // 绝命对峙：持有者只攻击佩戴者；对佩戴者伤害 +30%（逻辑在 Chimera 里）
    public static final DeferredHolder<MobEffect, MobEffect> STANDOFF =
            EFFECTS.register("standoff", () -> new MobEffect(MobEffectCategory.HARMFUL, 0xC0392B) { // 暗红
                // 纯标记效果
            });

    // 云火昭：护甲 -40%；受到"无视护甲"的伤害时额外吃 100% 攻击者攻击力（逻辑在 Chimera）
    public static final DeferredHolder<MobEffect, MobEffect> CLOUDFLAME_LUSTER =
            EFFECTS.register("cloudflame_luster", () -> new MobEffect(MobEffectCategory.HARMFUL, 0xE8B4FF) { // 淡紫
                {
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "cloudflame_luster_armor"),
                            -0.40,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                }
            });

    // 倾诉之肉身：暴击率 +20%（逻辑在 Chimera.getCritChance）
    public static final DeferredHolder<MobEffect, MobEffect> SORROWING_BODY =
            EFFECTS.register("sorrowing_body", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xC9A0DC) { // 灰紫
                // 纯标记效果
            });

    // 解读：目标每级受到的"佩戴者伤害" +8%（逻辑在 Chimera 里，等级 1~42）
    public static final DeferredHolder<MobEffect, MobEffect> INTERPRETATION =
            EFFECTS.register("interpretation", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x8E44AD) { // 紫
                // 纯标记效果
            });

    // 间隙织线：目标标记（永久，同时只能有一个；逻辑在 Chimera 里）
    public static final DeferredHolder<MobEffect, MobEffect> SEAMED_STITCH =
            EFFECTS.register("seamed_stitch", () -> new MobEffect(MobEffectCategory.HARMFUL, 0xE8D060) { // 淡黄
                // 纯标记效果
            });

    // 忆灵链接：忆灵存在期间佩戴者移速 +35%（不可见）
    public static final DeferredHolder<MobEffect, MobEffect> SPIRIT_LINK =
            EFFECTS.register("spirit_link", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xE8D060) {
                {
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "spirit_link_speed"),
                            0.35,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                }
            });

    // 血仇：移速 +100%，护甲归零，生命上限 +50%（获得瞬间固定，之后不再随上限变化）
    public static final DeferredHolder<MobEffect, MobEffect> VENDETTA =
            EFFECTS.register("vendetta", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xB22222) { // 血红
                {
                    // 移速 +100%
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "vendetta_speed"),
                            1.00,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                    // 护甲强制归零（×0）
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "vendetta_armor_zero"),
                            -1.00,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                }

                @Override
                public void onEffectStarted(LivingEntity entity, int amplifier) {
                    if (entity.level().isClientSide()) return;

                    var healthAttr = entity.getAttribute(
                            net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH);
                    if (healthAttr == null) return;

                    // 在"获得效果的这一刻"按当前上限的 50% 固定一个固定值加成
                    double bonus = entity.getAttributeValue(
                            net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH) * 0.5;

                    healthAttr.addOrUpdateTransientModifier(new AttributeModifier(
                            vendettaHealthId(entity),
                            bonus,
                            AttributeModifier.Operation.ADD_VALUE
                    ));
                }
            });

    /** 每个实体独立的生命上限修饰符 ID */
    public static net.minecraft.resources.ResourceLocation vendettaHealthId(LivingEntity entity) {
        return net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                Chimera.MOD_ID, "vendetta_health_" + entity.getUUID());
    }

    // 弱点：护甲值每级 -20%（5 级时 -100%，护甲归零）
    public static final DeferredHolder<MobEffect, MobEffect> WEAKNESS =
            EFFECTS.register("weakness", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x9AA0A6) { // 灰
                {
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "weakness_armor"),
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL,
                            amplifier -> -0.20 * (amplifier + 1)   // 1级 -20%，2级 -40%……5级 -100%
                    );
                }
            });

    // 质性揭露：纯标记效果（每次被佩戴者攻击时触发，逻辑在 Chimera.onBaredQualityHit）
    public static final DeferredHolder<MobEffect, MobEffect> BARED_QUALITY =
            EFFECTS.register("bared_quality", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x8B6C42) { // 褐
                // 无自身逻辑
            });

    // 老主顾：纯标记效果（供以后的饰品/机制判定用，无自身逻辑）
    public static final DeferredHolder<MobEffect, MobEffect> REGULAR_CUSTOMER =
            EFFECTS.register("regular_customer", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xD4A017) { // 金
                // 无自身逻辑
            });

    // 遐蝶·伤害强化：每级造成的伤害 +20%
    public static final DeferredHolder<MobEffect, MobEffect> CASTORICE_DAMAGE_BOOST =
            EFFECTS.register("castorice_damage_boost", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xC77DFF) { // 蝶紫
                // 纯标记效果：加成写在 Chimera.onCastoriceDamageBoost() 里
            });

    // 遗世冥域·蚀甲：护甲 -20%（隐藏标记，由主效果每秒挂给范围内生物）
    public static final DeferredHolder<MobEffect, MobEffect> LOST_NETHERLAND_MARK =
            EFFECTS.register("lost_netherland_mark", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x7B2FBE) {
                {
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "lost_netherland_armor"),
                            -0.20,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                }
            });

    // 遗世冥域：自身 5 格内漂浮紫色/末影粒子，并使范围内生物护甲 -20%
    public static final DeferredHolder<MobEffect, MobEffect> LOST_NETHERLAND =
            EFFECTS.register("lost_netherland", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0x7B2FBE) { // 紫
                @Override
                public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
                    return duration % 10 == 0;   // 每 0.5 秒
                }

                @Override
                public boolean applyEffectTick(LivingEntity entity, int amplifier) {
                    if (!(entity.level() instanceof ServerLevel level)) return true;

                    double x = entity.getX();
                    double y = entity.getY() + entity.getBbHeight() * 0.5;
                    double z = entity.getZ();

                    // 紫色粒子
                    level.sendParticles(
                            new net.minecraft.core.particles.DustParticleOptions(
                                    new org.joml.Vector3f(0.6f, 0.2f, 0.9f), 1.2f),
                            x, y, z, 12, 5.0, 2.0, 5.0, 0.02);

                    // 末影粒子
                    level.sendParticles(net.minecraft.core.particles.ParticleTypes.PORTAL,
                            x, y, z, 18, 5.0, 2.0, 5.0, 0.6);

                    // 范围内生物：护甲 -20%（排除自身、队友与任何宠物）
                    var holder = entity instanceof net.minecraft.world.entity.player.Player p ? p : null;

                    for (var target : level.getEntitiesOfClass(LivingEntity.class,
                            entity.getBoundingBox().inflate(5.0))) {
                        if (!target.isAlive()) continue;
                        if (target == entity) continue;                        // 不削自己
                        if (target.distanceToSqr(entity) > 25.0) continue;
                        if (Chimera.isTamed(target)) continue;                 // 任何有主人的生物都不削

                        if (holder != null
                                && Chimera.getAllies(holder, 5.0).contains(target)) {
                            continue;                                          // 队友（其他玩家）
                        }

                        target.addEffect(new MobEffectInstance(
                                LOST_NETHERLAND_MARK, 40, 0, false, false));
                    }

                    return true;
                }
            });

    // 震彻寂壤的怒啸：每级造成的伤害 +10%
    public static final DeferredHolder<MobEffect, MobEffect> ROAR_RUMBLES_REALM =
            EFFECTS.register("roar_rumbles_realm", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xE07A2F) { // 橙
                // 纯标记效果：加成写在 Chimera.onRoarRumblesDamage() 里
            });

    // 雨过天晴：生命上限 +30% + 60 点
    public static final DeferredHolder<MobEffect, MobEffect> AFTER_RAIN =
            EFFECTS.register("after_rain", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0x7FC8F8) { // 雨蓝
                {
                    // 上限 +30%（乘算）
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "after_rain_health_pct"),
                            0.30,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                    // 上限 +60（固定值）
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "after_rain_health_flat"),
                            60.0,
                            AttributeModifier.Operation.ADD_VALUE
                    );
                }

                @Override
                public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
                    return duration % 20 == 0;   // 每秒扩散一次
                }

                @Override
                public boolean applyEffectTick(LivingEntity entity, int amplifier) {
                    if (!(entity.level() instanceof ServerLevel)) return true;

                    // 只有"本体"向外扩散；转发出去的（ambient）不再二次扩散，避免队友互相无限续期
                    MobEffectInstance self = entity.getEffect(AFTER_RAIN);
                    if (self != null && self.isAmbient()) return true;

                    if (!(entity instanceof net.minecraft.world.entity.player.Player holder)) return true;

                    for (var ally : Chimera.getAllies(holder, 5.0)) {
                        if (ally == holder) continue;
                        if (ally.distanceToSqr(holder) > 25.0) continue;

                        // 已有效果且剩余时间充足 → 跳过。
                        // 每次 addEffect 刷新都会让属性修饰符被移除再添加，太频繁会让客户端闪"受伤"
                        MobEffectInstance cur = ally.getEffect(AFTER_RAIN);
                        if (cur != null && cur.getDuration() > 60) continue;

                        // 转发给队友：ambient=true 表示"来自光环"
                        ally.addEffect(new MobEffectInstance(AFTER_RAIN, 200, amplifier, true, true), holder);
                    }

                    return true;
                }
            });

    // 小伊卡·强化：每级使小伊卡造成的伤害 +80%（逻辑在 Chimera 里）
    public static final DeferredHolder<MobEffect, MobEffect> LITTLE_ICA_ENHANCEMENT =
            EFFECTS.register("little_ica_enhancement", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0x5FD3D3) { // 青
                // 纯标记效果
            });

    // 海妖之歌：标记 + 每秒额外伤害（逻辑在本效果 tick 里，施加者记在 siren_owner）
    public static final DeferredHolder<MobEffect, MobEffect> SIREN_SONG =
            EFFECTS.register("siren_song", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x2E8B8B) { // 海青
                @Override
                public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
                    return duration % 20 == 0;
                }

                @Override
                public boolean applyEffectTick(LivingEntity entity, int amplifier) {
                    if (!(entity.level() instanceof ServerLevel serverLevel)) return true;

                    var data = entity.getPersistentData();
                    if (!data.hasUUID("siren_owner")) return true;

                    var ownerEntity = serverLevel.getEntity(data.getUUID("siren_owner"));
                    if (!(ownerEntity instanceof LivingEntity owner)) return true;

                    float attack = (float) owner.getAttributeValue(
                            net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
                    if (attack <= 0.0f) return true;

                    float damage;

                    if (entity.hasEffect(BLEED)) {
                        // 裂伤：20% 自身生命上限，但不超过施加者 25% 攻击力
                        damage = Math.min(entity.getMaxHealth() * 0.20f, attack * 0.25f);
                    } else if (entity.hasEffect(SHOCK)
                            || entity.hasEffect(BURN)
                            || entity.hasEffect(WIND_SHEAR)) {
                        // 风化 / 灼烧 / 触电：25% 施加者攻击力
                        damage = attack * 0.25f;
                    } else {
                        return true;
                    }

                    Chimera.hurtThroughArmor(entity, damage,
                            owner instanceof net.minecraft.world.entity.player.Player p ? p : null);
                    return true;
                }
            });

    // 军功：攻击力 + 佩戴者攻击力的 24%（由持有者 tick 维护修饰符）
    public static final DeferredHolder<MobEffect, MobEffect> MILITARY_MERIT =
            EFFECTS.register("military_merit", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xD4AF37) { // 金
                @Override
                public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
                    return duration % 20 == 0;
                }

                @Override
                public boolean applyEffectTick(LivingEntity entity, int amplifier) {
                    if (!(entity.level() instanceof ServerLevel serverLevel)) return true;

                    var data = entity.getPersistentData();
                    if (!data.hasUUID("imperator_owner")) return true;

                    var ownerEntity = serverLevel.getEntity(data.getUUID("imperator_owner"));
                    if (!(ownerEntity instanceof LivingEntity owner)) return true;

                    float bonus = (float) owner.getAttributeValue(
                            net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE) * 0.24f;
                    if (bonus <= 0.0f) return true;

                    var attr = entity.getAttribute(
                            net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
                    if (attr == null) return true;

                    attr.addOrUpdateTransientModifier(new net.minecraft.world.entity.ai.attributes.AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                    Chimera.MOD_ID, "imperator_merit_bonus"),
                            bonus,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_VALUE));
                    return true;
                }
            });

    // 爵位：视为同时持有【军功】；暴击伤害 +72%、攻击无视 10% 护甲（逻辑在 Chimera 里）
    public static final DeferredHolder<MobEffect, MobEffect> PEERAGE =
            EFFECTS.register("peerage", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFFD966) { // 亮金
                // 纯标记效果
            });

    // 长夜月·暴伤强化：暴击伤害 +60%（逻辑在 getCritDamageMultiplier）
    public static final DeferredHolder<MobEffect, MobEffect> EVERNIGHT_CRIT_DMG =
            EFFECTS.register("evernight_crit_dmg", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0x8E6BD6) {
                // 纯标记效果
            });

    // 长夜月·团队暴伤强化：暴击伤害 +24%
    public static final DeferredHolder<MobEffect, MobEffect> EVERNIGHT_TEAM_CRIT_DMG =
            EFFECTS.register("evernight_team_crit_dmg", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xA98BE0) {
                // 纯标记效果
            });

    // 至暗之谜：范围内敌人受伤 +30%，佩戴者与长夜伤害 +60%，免疫 debuff
    public static final DeferredHolder<MobEffect, MobEffect> DARKEST_RIDDLE =
            EFFECTS.register("darkest_riddle", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0x5B2C8F) { // 深紫
                // 纯标记效果，逻辑在 Chimera 里
            });

    // 同袍：被指定的同伴（标记效果）
    public static final DeferredHolder<MobEffect, MobEffect> COMRADE =
            EFFECTS.register("comrade", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xD4AF37) { // 金
                // 纯标记效果，逻辑在 Chimera 里
            });

    // 白厄·爆伤强化：暴击伤害 +30%
    public static final DeferredHolder<MobEffect, MobEffect> PHAINON_CRIT_DMG =
            EFFECTS.register("phainon_crit_dmg", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xE8D8A0) {
                // 纯标记效果
            });

    // 卡厄斯兰那：变身状态（攻击力 +80%、生命上限 +270%）
    public static final DeferredHolder<MobEffect, MobEffect> KHASLANA =
            EFFECTS.register("khaslana", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFFC300) { // 金
                {
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "khaslana_attack"),
                            0.80,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "khaslana_health"),
                            2.70,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                }
            });

    // 弑魂之炽：每级减伤 75%，每级反击伤害 +20%
    public static final DeferredHolder<MobEffect, MobEffect> SOUL_BLAZE =
            EFFECTS.register("soul_blaze", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xB02A2A) {
                // 纯标记效果，逻辑在 Chimera 里
            });

    // 迷迷·爆伤强化：暴击伤害 +（佩戴者暴伤 × 12% + 24%），数值缓存在玩家数据里
    public static final DeferredHolder<MobEffect, MobEffect> MEM_CRIT_DMG =
            EFFECTS.register("mem_crit_dmg", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xF5A8C8) {
                // 纯标记效果
            });

    // 迷迷的声援：移速 +100%，造成伤害时追加 28% 真实伤害
    public static final DeferredHolder<MobEffect, MobEffect> MEM_SUPPORT =
            EFFECTS.register("mem_support", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFF8FC8) {
                {
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "mem_support_speed"),
                            1.0,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                }
            });

    // Cyrene: Damage Boost (伤害 +20%)
    public static final DeferredHolder<MobEffect, MobEffect> CYRENE_BOOST =
            EFFECTS.register("cyrene_boost", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xE6B8FF) {
                // 纯标记效果
            });

    // Cyrene: Domain (每次造成伤害追加 24% 真实伤害)
    public static final DeferredHolder<MobEffect, MobEffect> CYRENE_DOMAIN =
            EFFECTS.register("cyrene_domain", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xD9A6FF) {
                // 纯标记效果
            });

    // Eternal Burning (永续的燃烧): +16% crit rate
    public static final DeferredHolder<MobEffect, MobEffect> ETERNAL_BURNING =
            EFFECTS.register("eternal_burning", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFF7A00) {
                // 纯标记效果
            });
    // Truth (真知): attack +60%, damage +40%
    public static final DeferredHolder<MobEffect, MobEffect> TRUTH =
            EFFECTS.register("truth", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xC8FFC8) {
                {
                    this.addAttributeModifier(
                            net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "truth_attack"),
                            0.60,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    );
                }
            });

    // This Ode, to All Lives (伤害 +40%)
    public static final DeferredHolder<MobEffect, MobEffect> THIS_ODE =
            EFFECTS.register("this_ode", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFFC8E6) {
                // 纯标记效果
            });

    // Saber: Damage Boost (伤害 +60%)
    public static final DeferredHolder<MobEffect, MobEffect> SABER_DAMAGE_BOOST =
            EFFECTS.register("saber_damage_boost", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xA8E6E0) {
                // 纯标记效果
            });

    // Rin Tohsaka: Crit DMG Boost (暴击伤害 +70%)
    public static final DeferredHolder<MobEffect, MobEffect> RIN_CRIT_DMG =
            EFFECTS.register("rin_crit_dmg", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xE04A6A) {
                // 纯标记效果
            });

    // King's Burden (王来背负): +20% damage dealt
    public static final DeferredHolder<MobEffect, MobEffect> KING_BURDEN =
            EFFECTS.register("king_burden", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFFD24A) {
                // 纯标记效果
            });

    // King's Acknowledgement (王来承认): attacks ignore 30% armor
    public static final DeferredHolder<MobEffect, MobEffect> KING_ACKNOWLEDGEMENT =
            EFFECTS.register("king_acknowledgement", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFFE680) {
                // 纯标记效果
            });

    // Dance Partners (共舞者): 被指定的同伴，佩戴者与其攻击无视 60% 护甲
    public static final DeferredHolder<MobEffect, MobEffect> DANCE_PARTNER =
            EFFECTS.register("dance_partner", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0x9B59D0) {
                // 纯标记效果
            });

    // Certified Banger (好活当赏): 可复用的状态标记
    public static final DeferredHolder<MobEffect, MobEffect> CERTIFIED_BANGER =
            EFFECTS.register("certified_banger", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFF9AD5) {
                // 纯标记效果
            });

    // Yao Guang: RES PEN Boost (爻光·穿透强化): attacks ignore 20% armor
    public static final DeferredHolder<MobEffect, MobEffect> YAO_GUANG_PEN =
            EFFECTS.register("yao_guang_pen", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFFF3B0) {
                // 纯标记效果
            });

    // Sinister Star Whisper (凶星低语): +16% damage taken
    public static final DeferredHolder<MobEffect, MobEffect> SINISTER_WHISPER =
            EFFECTS.register("sinister_whisper", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x7A4FBF) {
                // 纯标记效果
            });

    // Bait (饲饵): 被标记的目标，护甲值降低 40%
    public static final DeferredHolder<MobEffect, MobEffect> BAIT =
            EFFECTS.register("bait", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x8B3A62) {
                // 纯标记效果，护甲在代码里真实降低
            });

    // Godmode Player (无敌玩家): 隐藏分达到 60 后激活
    public static final DeferredHolder<MobEffect, MobEffect> GODMODE_PLAYER =
            EFFECTS.register("godmode_player", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0x00E5FF) {
                // 纯标记效果
            });

    // Balefire Bind (煞火缠身): 护甲 -30%，受到伤害 +50%
    public static final DeferredHolder<MobEffect, MobEffect> BALEFIRE_BIND =
            EFFECTS.register("balefire_bind", () -> new MobEffect(MobEffectCategory.HARMFUL, 0xFF4500) {
                // 纯标记效果
            });

    // Infinite Fury (无量忿怒)
    public static final DeferredHolder<MobEffect, MobEffect> INFINITE_FURY =
            EFFECTS.register("infinite_fury", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFF2200) {
                // 纯标记效果
            });

    // Taunt (嘲讽)
    public static final DeferredHolder<MobEffect, MobEffect> TAUNT =
            EFFECTS.register("taunt", () -> new MobEffect(MobEffectCategory.HARMFUL, 0xC03030) {
                // 纯标记效果
            });

    // Starblazer Visioscape (拓星视界): 无视 20% 护甲、暴击伤害 +80%
    public static final DeferredHolder<MobEffect, MobEffect> STARBLAZER_VISIOSCAPE =
            EFFECTS.register("starblazer_visioscape", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFFD24A) {
                // 纯标记效果
            });

    // Navigator's Semaphore (领航旗语): 伤害 +20%
    public static final DeferredHolder<MobEffect, MobEffect> NAVIGATORS_SEMAPHORE =
            EFFECTS.register("navigators_semaphore", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xF2C14E) {
                // 纯标记效果
            });

    // Companion Protocol: Verdict (同行协议：裁决): 伤害 +200%
    public static final DeferredHolder<MobEffect, MobEffect> PROTOCOL_VERDICT =
            EFFECTS.register("protocol_verdict", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFFB030) {
                // 纯标记效果
            });

    // Companion Protocol: Decimation (同行协议：歼破): 暴击伤害 +200%
    public static final DeferredHolder<MobEffect, MobEffect> PROTOCOL_DECIMATION =
            EFFECTS.register("protocol_decimation", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFF7A1A) {
                // 纯标记效果
            });

    // Fever (气氛爆发)
    public static final DeferredHolder<MobEffect, MobEffect> FEVER =
            EFFECTS.register("fever", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0x4FC3F7) {
                // 纯标记效果
            });

    // Special Guest (特邀嘉宾)
    public static final DeferredHolder<MobEffect, MobEffect> SPECIAL_GUEST =
            EFFECTS.register("special_guest", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0x81D4FA) {
                // 纯标记效果
            });

    // Foundation of Aesthetics (美学底本): 移速 +30%
    public static final DeferredHolder<MobEffect, MobEffect> FOUNDATION_AESTHETICS =
            EFFECTS.register("foundation_aesthetics", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFFE680) {
                // 纯标记效果
            });

    // Emanator of Elation (「欢愉」令使)
    public static final DeferredHolder<MobEffect, MobEffect> EMANATOR_OF_ELATION =
            EFFECTS.register("emanator_of_elation", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0xFFC83D) {
                // 纯标记效果
            });

    // Faces of Elation (欢愉万相)
    public static final DeferredHolder<MobEffect, MobEffect> FACES_OF_ELATION =
            EFFECTS.register("faces_of_elation", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0x9AE6FF) {
                // 纯标记效果
            });

    public static void register(IEventBus eventBus) {
        EFFECTS.register(eventBus);
    }
}
