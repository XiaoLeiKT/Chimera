package com.xiaoleikt.chimera.item;

import com.xiaoleikt.chimera.Chimera;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;
import net.minecraft.world.item.TooltipFlag;
import java.util.List;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;


public class Moditems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(Chimera.MOD_ID);

    public static class CurioItem extends Item implements ICurioItem {
        public CurioItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            net.minecraft.resources.ResourceLocation uniqueId = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                    Chimera.MOD_ID,
                    "iron_sword_attack_damage_" + slotContext.index()
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            uniqueId,
                            2.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );
            return map;
        }
    }

    public static class DaggerItem extends Item implements ICurioItem {
        public DaggerItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            net.minecraft.resources.ResourceLocation uniqueId = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                    Chimera.MOD_ID,
                    "dagger_attack_speed_" + slotContext.index()
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            uniqueId,
                            0.1,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );
            return map;
        }
    }

    public static class BoxingGlovesItem extends Item implements ICurioItem {
        public BoxingGlovesItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 暴击率不走属性系统，所以这里返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.boxing_gloves").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }

    }

    public static class VampiricScytheItem extends Item implements ICurioItem {
        public VampiricScytheItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 吸血效果不通过属性系统实现，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.vampiric_scythe").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class ThunderclapBrandItem extends Item implements ICurioItem {
        public ThunderclapBrandItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            net.minecraft.resources.ResourceLocation uniqueId = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                    Chimera.MOD_ID,
                    "thunderclap_brand_attack_damage_" + slotContext.index()
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            uniqueId,
                            3.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.thunderclap_brand").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class StormSwordItem extends Item implements ICurioItem {
        public StormSwordItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            net.minecraft.resources.ResourceLocation uniqueId = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                    Chimera.MOD_ID,
                    "storm_sword_attack_damage_" + slotContext.index()
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            uniqueId,
                            7.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );
            return map;
        }
    }

    public static class CoronaItem extends Item implements ICurioItem {
        public CoronaItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "corona_attack_damage_" + slotContext.index()),
                            3.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "corona_max_health_" + slotContext.index()),
                            22.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }
    }

    public static class BerserkerFuryItem extends Item implements ICurioItem {
        public BerserkerFuryItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "berserker_fury_attack_speed_" + slotContext.index()),
                            0.15,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "berserker_fury_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }
    }

    public static class ResilientAgateItem extends Item implements ICurioItem {
        public ResilientAgateItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "resilient_agate_max_health_" + slotContext.index()),
                            15.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }
    }

    public static class PlumeOfEnchantmentItem extends Item implements ICurioItem {
        public PlumeOfEnchantmentItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "plume_of_enchantment_move_speed_" + slotContext.index()),
                            0.05,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }
    }

    // 在 Moditems.java 中添加
    public static class FamousBladeSimingItem extends Item implements ICurioItem {
        public FamousBladeSimingItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // 攻击力 +7.5
            map.put(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "famous_blade_attack_damage_" + slotContext.index()),
                            7.5, AttributeModifier.Operation.ADD_VALUE));

            // 生命值 +25
            map.put(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "famous_blade_max_health_" + slotContext.index()),
                            25.0, AttributeModifier.Operation.ADD_VALUE));

            // 攻击速度 +15%
            map.put(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "famous_blade_attack_speed_" + slotContext.index()),
                            0.15, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));

            return map;
        }

        // 添加Tooltip提示
        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.famous_blade_siming.passive").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.famous_blade_siming.desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class FlowbornCrystalItem extends Item implements ICurioItem {
        public FlowbornCrystalItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 冷却缩减不通过属性系统实现，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.flowborn_crystal").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class SwiftstrikeLanceItem extends Item implements ICurioItem {
        public SwiftstrikeLanceItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "swiftstrike_lance_attack_damage_" + slotContext.index()),
                            3.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "swiftstrike_lance_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }
    }

    public static class SpellTomeItem extends Item implements ICurioItem {
        public SpellTomeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "spell_tome_attack_damage_" + slotContext.index()),
                            3.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }
    }

    public static class SapphireItem extends Item implements ICurioItem {
        public SapphireItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "sapphire_max_health_" + slotContext.index()),
                            20.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }
    }

    public static class MysticPageItem extends Item implements ICurioItem {
        public MysticPageItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 吸血效果不通过属性系统实现，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.mystic_page").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class ClothJerkinItem extends Item implements ICurioItem {
        public ClothJerkinItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "cloth_jerkin_armor_" + slotContext.index()),
                            2.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }
    }

    public static class AntiMagicCloakItem extends Item implements ICurioItem {
        public AntiMagicCloakItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "anti_magic_cloak_armor_toughness_" + slotContext.index()),
                            2.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }
    }

    public static class LightfootShoesItem extends Item implements ICurioItem {
        public LightfootShoesItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "lightfoot_shoes_move_speed_" + slotContext.index()),
                            0.15,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }
    }

    public static class HuntingKnifeItem extends Item implements ICurioItem {
        public HuntingKnifeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.hunting_knife.passive").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.hunting_knife.desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class KnowledgeGemItem extends Item implements ICurioItem {
        public KnowledgeGemItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 被动效果不通过属性系统实现，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.knowledge_gem.passive").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.knowledge_gem.line1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.knowledge_gem.line2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class MeteorItem extends Item implements ICurioItem {
        public MeteorItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "meteor_attack_damage_" + slotContext.index()),
                            3.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.meteor").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class SwiftstrikeSpearItem extends Item implements ICurioItem {
        public SwiftstrikeSpearItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "swiftstrike_spear_attack_damage_" + slotContext.index()),
                            3.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "swiftstrike_spear_attack_speed_" + slotContext.index()),
                            0.15,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }
    }

    public static class ForgedSteelBladeItem extends Item implements ICurioItem {
        public ForgedSteelBladeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "forged_steel_blade_attack_speed_" + slotContext.index()),
                            0.15,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "forged_steel_blade_max_health_" + slotContext.index()),
                            22.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }
    }

    public static class BloodsoulItem extends Item implements ICurioItem {
        public BloodsoulItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "bloodsoul_attack_damage_" + slotContext.index()),
                            3.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.bloodsoul").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class CloudPiercerItem extends Item implements ICurioItem {
        public CloudPiercerItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "cloud_piercer_attack_speed_" + slotContext.index()),
                            0.15,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.cloud_piercer").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class SageCodexItem extends Item implements ICurioItem {
        public SageCodexItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "sage_codex_attack_damage_" + slotContext.index()),
                            6.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.sage_codex").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class GrandStaffItem extends Item implements ICurioItem {
        public GrandStaffItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "grand_staff_attack_damage_" + slotContext.index()),
                            12.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }
    }

    public static class BloodClanGrimoireItem extends Item implements ICurioItem {
        public BloodClanGrimoireItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "blood_clan_grimoire_attack_damage_" + slotContext.index()),
                            6.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.blood_clan_grimoire").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class StoneOfSorceryItem extends Item implements ICurioItem {
        public StoneOfSorceryItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "stone_of_sorcery_attack_damage_" + slotContext.index()),
                            6.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "stone_of_sorcery_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }
    }

    public static class CloudspiritWoodItem extends Item implements ICurioItem {
        public CloudspiritWoodItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "cloudspirit_wood_attack_damage_" + slotContext.index()),
                            6.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "cloudspirit_wood_max_health_" + slotContext.index()),
                            22.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }
    }

    public static class SwiftArmorItem extends Item implements ICurioItem {
        public SwiftArmorItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "swift_armor_max_health_" + slotContext.index()),
                            22.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.swift_armor").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class BeltOfStrengthItem extends Item implements ICurioItem {
        public BeltOfStrengthItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "belt_of_strength_max_health_" + slotContext.index()),
                            45.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }
    }

    public static class ClandestineCapeItem extends Item implements ICurioItem {
        public ClandestineCapeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "clandestine_cape_armor_toughness_" + slotContext.index()),
                            3.75,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "clandestine_cape_max_health_" + slotContext.index()),
                            22.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }
    }

    public static class FrostholdTargeItem extends Item implements ICurioItem {
        public FrostholdTargeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "frosthold_targe_armor_" + slotContext.index()),
                            3.75,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.frosthold_targe").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class GuardianArmorItem extends Item implements ICurioItem {
        public GuardianArmorItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "guardian_armor_armor_" + slotContext.index()),
                            3.75,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "guardian_armor_max_health_" + slotContext.index()),
                            22.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }
    }

    public static class AgateHeartMirrorItem extends Item implements ICurioItem {
        public AgateHeartMirrorItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "agate_heart_mirror_max_health_" + slotContext.index()),
                            22.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "agate_heart_mirror_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }
    }

    public static class NettleGauntletItem extends Item implements ICurioItem {
        public NettleGauntletItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "nettle_gauntlet_armor_" + slotContext.index()),
                            3.75,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "nettle_gauntlet_attack_damage_" + slotContext.index()),
                            3.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }
    }

    public static class HeavenAndEarthStoneItem extends Item implements ICurioItem {
        public HeavenAndEarthStoneItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "heaven_and_earth_stone_armor_" + slotContext.index()),
                            3.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "heaven_and_earth_stone_armor_toughness_" + slotContext.index()),
                            3.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }
    }

    public static class BootsOfFortitudeItem extends Item implements ICurioItem {
        public BootsOfFortitudeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "boots_of_fortitude_move_speed_" + slotContext.index()),
                            0.25,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "boots_of_fortitude_armor_" + slotContext.index()),
                            2.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "boots_of_fortitude_armor_toughness_" + slotContext.index()),
                            1.25,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.boots_of_fortitude.passive").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.boots_of_fortitude.desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class BootsOfResistanceItem extends Item implements ICurioItem {
        public BootsOfResistanceItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "boots_of_resistance_move_speed_" + slotContext.index()),
                            0.25,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "boots_of_resistance_armor_" + slotContext.index()),
                            1.25,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "boots_of_resistance_armor_toughness_" + slotContext.index()),
                            2.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.boots_of_resistance.passive").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.boots_of_resistance.desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class BootsOfTranquilityItem extends Item implements ICurioItem {
        public BootsOfTranquilityItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "boots_of_tranquility_move_speed_" + slotContext.index()),
                            0.25,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.boots_of_tranquility.base").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.boots_of_tranquility.passive").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.boots_of_tranquility.desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class BootsOfTheArcaneItem extends Item implements ICurioItem {
        public BootsOfTheArcaneItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "boots_of_the_arcane_move_speed_" + slotContext.index()),
                            0.25,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "boots_of_the_arcane_max_health_" + slotContext.index()),
                            20.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "boots_of_the_arcane_attack_damage_" + slotContext.index()),
                            12.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.boots_of_the_arcane.passive").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.boots_of_the_arcane.desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class RapidBootsItem extends Item implements ICurioItem {
        public RapidBootsItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "rapid_boots_move_speed_" + slotContext.index()),
                            0.25,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "rapid_boots_attack_speed_" + slotContext.index()),
                            0.20,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.rapid_boots.passive").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.rapid_boots.desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class BootsOfDeftnessItem extends Item implements ICurioItem {
        public BootsOfDeftnessItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "boots_of_deftness_move_speed_" + slotContext.index()),
                            0.35,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "boots_of_deftness_max_health_" + slotContext.index()),
                            15.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.boots_of_deftness.passive").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.boots_of_deftness.desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class GuerrillaMacheteItem extends Item implements ICurioItem {
        public GuerrillaMacheteItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.KILL_STACKS.get(), 0);
            double totalAttack = 4.0 + stacks * 0.6;

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "guerrilla_machete_attack_damage_" + slotContext.index()),
                            totalAttack,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.KILL_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.guerrilla_machete.hunting").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.guerrilla_machete.hunting_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.guerrilla_machete.reward").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.guerrilla_machete.reward_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.guerrilla_machete.stacks", stacks).withStyle(ChatFormatting.YELLOW));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class ChasingBladeItem extends Item implements ICurioItem {
        public ChasingBladeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.KILL_STACKS.get(), 0);
            double totalAttack = 2.5 + stacks * 0.3;

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "chasing_blade_attack_damage_" + slotContext.index()),
                            totalAttack,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.KILL_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.chasing_blade.hunting").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.chasing_blade.hunting_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.chasing_blade.reward").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.chasing_blade.reward_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.chasing_blade.stacks", stacks).withStyle(ChatFormatting.YELLOW));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class PatrolAxeItem extends Item implements ICurioItem {
        public PatrolAxeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.KILL_STACKS.get(), 0);
            double totalHealth = 20.0 + stacks * 15.0;

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "patrol_axe_max_health_" + slotContext.index()),
                            totalHealth,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.KILL_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.patrol_axe.hunting").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.patrol_axe.hunting_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.patrol_axe.reward").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.patrol_axe.reward_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.patrol_axe.stacks", stacks).withStyle(ChatFormatting.YELLOW));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class HonorGuardItem extends Item implements ICurioItem {
        public HonorGuardItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "honor_guard_max_health_" + slotContext.index()),
                            45.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "honor_guard_attack_damage_" + slotContext.index()),
                            3.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "honor_guard_move_speed_" + slotContext.index()),
                            0.05,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "honor_guard_armor_" + slotContext.index()),
                            1.8,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "honor_guard_armor_toughness_" + slotContext.index()),
                            1.8,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.honor_guard.guardian").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.honor_guard.guardian_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.honor_guard.guerrilla").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.honor_guard.guerrilla_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.honor_guard.guerrilla_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class ExtremeShadowItem extends Item implements ICurioItem {
        public ExtremeShadowItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "extreme_shadow_max_health_" + slotContext.index()),
                            45.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "extreme_shadow_attack_damage_" + slotContext.index()),
                            3.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "extreme_shadow_move_speed_" + slotContext.index()),
                            0.05,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "extreme_shadow_attack_speed_" + slotContext.index()),
                            0.12,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.extreme_shadow.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.extreme_shadow.swift").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.extreme_shadow.swift_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.extreme_shadow.guerrilla").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.extreme_shadow.guerrilla_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.extreme_shadow.guerrilla_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class CrimsonShadowRadianceItem extends Item implements ICurioItem {
        public CrimsonShadowRadianceItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "crimson_shadow_max_health_" + slotContext.index()),
                            100.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "crimson_shadow_attack_damage_" + slotContext.index()),
                            5.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "crimson_shadow_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "crimson_shadow_attack_speed_" + slotContext.index()),
                            0.20,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow.active").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow.active_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow.active_desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow.swift").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow.swift_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow.guerrilla").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow.guerrilla_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow.guerrilla_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class StarbreakerItem extends Item implements ICurioItem {
        public StarbreakerItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "starbreaker_attack_damage_" + slotContext.index()),
                            9.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "starbreaker_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "starbreaker_max_health_" + slotContext.index()),
                            35.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.starbreaker.passive").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.starbreaker.desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class DemonsbaneItem extends Item implements ICurioItem {
        public DemonsbaneItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "demonsbane_attack_damage_" + slotContext.index()),
                            9.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "demonsbane_armor_toughness_" + slotContext.index()),
                            3.75,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "demonsbane_max_health_" + slotContext.index()),
                            35.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.demonsbane.passive").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.demonsbane.desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class DeepfrostSiegeItem extends Item implements ICurioItem {
        public DeepfrostSiegeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "deepfrost_siege_attack_damage_" + slotContext.index()),
                            7.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "deepfrost_siege_attack_speed_" + slotContext.index()),
                            0.25,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "deepfrost_siege_max_health_" + slotContext.index()),
                            37.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.deepfrost_siege.frost").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.deepfrost_siege.frost_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.deepfrost_siege.frostbite").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.deepfrost_siege.frostbite_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class MortalReminderItem extends Item implements ICurioItem {
        public MortalReminderItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "mortal_reminder_attack_damage_" + slotContext.index()),
                            7.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "mortal_reminder_attack_speed_" + slotContext.index()),
                            0.30,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.mortal_reminder.lifesteal").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.mortal_reminder.revive").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.mortal_reminder.revive_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.mortal_reminder.grievous").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.mortal_reminder.grievous_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class PureSkyItem extends Item implements ICurioItem {
        public PureSkyItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "pure_sky_attack_damage_" + slotContext.index()),
                            8.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "pure_sky_armor_" + slotContext.index()),
                            3.75,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.pure_sky.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.pure_sky.active").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.pure_sky.active_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.pure_sky.malfunction").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.pure_sky.malfunction_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class DoomsdayItem extends Item implements ICurioItem {
        public DoomsdayItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "doomsday_max_health_" + slotContext.index()),
                            25.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "doomsday_attack_damage_" + slotContext.index()),
                            4.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "doomsday_attack_speed_" + slotContext.index()),
                            0.20,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.doomsday.lifesteal").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.doomsday.ruin").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.doomsday.ruin_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class BloodweeperItem extends Item implements ICurioItem {
        public BloodweeperItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "bloodweeper_attack_damage_" + slotContext.index()),
                            8.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "bloodweeper_max_health_" + slotContext.index()),
                            25.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.bloodweeper.lifesteal").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.bloodweeper.overflow").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.bloodweeper.overflow_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class EternityBladeItem extends Item implements ICurioItem {
        public EternityBladeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "eternity_blade_attack_damage_" + slotContext.index()),
                            12.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.eternity_blade.crit").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.eternity_blade.infinity").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.eternity_blade.infinity_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.eternity_blade.infinity_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class MasterSwordItem extends Item implements ICurioItem {
        public MasterSwordItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "master_sword_attack_damage_" + slotContext.index()),
                            5.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "master_sword_max_health_" + slotContext.index()),
                            30.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "master_sword_attack_speed_" + slotContext.index()),
                            0.15,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.master_sword.crit").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.master_sword.smite").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.master_sword.smite_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class SparkforgedDaggerItem extends Item implements ICurioItem {
        public SparkforgedDaggerItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "sparkforged_dagger_attack_damage_" + slotContext.index()),
                            4.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "sparkforged_dagger_attack_speed_" + slotContext.index()),
                            0.35,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "sparkforged_dagger_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.sparkforged_dagger.arc").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.sparkforged_dagger.arc_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class ShadowBladeItem extends Item implements ICurioItem {
        public ShadowBladeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "shadow_blade_attack_damage_" + slotContext.index()),
                            4.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "shadow_blade_attack_speed_" + slotContext.index()),
                            0.35,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "shadow_blade_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.shadow_blade.crit").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.shadow_blade.storm").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.shadow_blade.storm_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class AxeOfTormentItem extends Item implements ICurioItem {
        public AxeOfTormentItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "axe_of_torment_attack_damage_" + slotContext.index()),
                            8.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "axe_of_torment_max_health_" + slotContext.index()),
                            25.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.axe_of_torment.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.axe_of_torment.cleave").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.axe_of_torment.cleave_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class FellTheMightyItem extends Item implements ICurioItem {
        public FellTheMightyItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "fell_the_mighty_attack_damage_" + slotContext.index()),
                            15.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.fell_the_mighty.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.fell_the_mighty.overlord").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.fell_the_mighty.overlord_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class SunchaserItem extends Item implements ICurioItem {
        public SunchaserItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "sunchaser_attack_damage_" + slotContext.index()),
                            9.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "sunchaser_attack_speed_" + slotContext.index()),
                            0.20,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "sunchaser_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.sunchaser.crit").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.sunchaser.chase").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.sunchaser.chase_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class DaybreakerOfVirtueItem extends Item implements ICurioItem {
        public DaybreakerOfVirtueItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "daybreaker_attack_damage_" + slotContext.index()),
                            12.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "daybreaker_attack_speed_" + slotContext.index()),
                            0.30,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.daybreaker.crit").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.daybreaker.armor_break").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.daybreaker.armor_break_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class WindchaserItem extends Item implements ICurioItem {
        public WindchaserItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "windchaser_attack_damage_" + slotContext.index()),
                            5.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "windchaser_max_health_" + slotContext.index()),
                            30.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "windchaser_attack_speed_" + slotContext.index()),
                            0.30,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.windchaser.passive").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.windchaser.desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class ShadowSleeveArrowItem extends Item implements ICurioItem {
        public ShadowSleeveArrowItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "shadow_sleeve_arrow_attack_damage_" + slotContext.index()),
                            4.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "shadow_sleeve_arrow_attack_speed_" + slotContext.index()),
                            0.20,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "shadow_sleeve_arrow_max_health_" + slotContext.index()),
                            32.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.shadow_sleeve_arrow.crit").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.shadow_sleeve_arrow.traceless").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.shadow_sleeve_arrow.traceless_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.shadow_sleeve_arrow.traceless_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class SplendorItem extends Item implements ICurioItem {
        public SplendorItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "splendor_attack_damage_" + slotContext.index()),
                            16.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.splendor.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.splendor.lifesteal").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.splendor.moon_guard").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.splendor.moon_guard_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.splendor.moon_guard_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class BlazingDominatorItem extends Item implements ICurioItem {
        public BlazingDominatorItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "blazing_dominator_attack_damage_" + slotContext.index()),
                            15.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "blazing_dominator_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.blazing_dominator.lifesteal").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.blazing_dominator.mana_shield").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.blazing_dominator.mana_shield_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.blazing_dominator.mana_shield_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class TwilightStreamItem extends Item implements ICurioItem {
        public TwilightStreamItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +16 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "twilight_stream_attack_damage_" + slotContext.index()),
                            16.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +25 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "twilight_stream_max_health_" + slotContext.index()),
                            25.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +10% 冷却缩减不走属性系统，在 getCooldownReduction 里统计
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.twilight_stream.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.twilight_stream.purification").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.twilight_stream.purification_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class GoldenBladeItem extends Item implements ICurioItem {
        public GoldenBladeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +21 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "golden_blade_attack_damage_" + slotContext.index()),
                            21.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +20% 攻速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "golden_blade_attack_speed_" + slotContext.index()),
                            0.20,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            // +7.5% 移速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "golden_blade_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.golden_blade.holy_sword").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.golden_blade.holy_sword_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.golden_blade.holy_sword_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class NightmaresFangItem extends Item implements ICurioItem {
        public NightmaresFangItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +22 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "nightmares_fang_attack_damage_" + slotContext.index()),
                            22.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +7.5% 移速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "nightmares_fang_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            // +7.5% 冷却缩减不走属性系统，在 getCooldownReduction 里统计
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.nightmares_fang.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.nightmares_fang.grievous").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.nightmares_fang.grievous_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class HolyGrailItem extends Item implements ICurioItem {
        public HolyGrailItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +15 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "holy_grail_attack_damage_" + slotContext.index()),
                            15.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +25 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "holy_grail_max_health_" + slotContext.index()),
                            25.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +15% 冷却缩减不走属性系统，在 getCooldownReduction 里统计
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.holy_grail.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.holy_grail.mana_spring").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.holy_grail.mana_spring_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.holy_grail.mana_spring_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class VoidStaffItem extends Item implements ICurioItem {
        public VoidStaffItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +21 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "void_staff_attack_damage_" + slotContext.index()),
                            21.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +25 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "void_staff_max_health_" + slotContext.index()),
                            25.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +5% 冷却缩减不走属性系统，在 getCooldownReduction 里统计
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.void_staff.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.void_staff.annihilation").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.void_staff.annihilation_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class SavantsWrathItem extends Item implements ICurioItem {
        public SavantsWrathItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +21 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "savants_wrath_attack_damage_" + slotContext.index()),
                            21.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // 被动-毁灭：攻击力提升 30%（乘算在总攻击力上）
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "savants_wrath_destruction_" + slotContext.index()),
                            0.30,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.savants_wrath.destruction").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.savants_wrath.destruction_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class ScepterOfReverberationItem extends Item implements ICurioItem {
        public ScepterOfReverberationItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +22 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "scepter_reverberation_attack_damage_" + slotContext.index()),
                            22.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +7.5% 移速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "scepter_reverberation_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.scepter_reverberation.reverberation").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.scepter_reverberation.reverberation_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.scepter_reverberation.reverberation_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class MaskOfAgonyItem extends Item implements ICurioItem {
        public MaskOfAgonyItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +10 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "mask_of_agony_attack_damage_" + slotContext.index()),
                            10.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +45 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "mask_of_agony_max_health_" + slotContext.index()),
                            45.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +7.5% 冷却缩减不走属性系统，在 getCooldownReduction 里统计
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.mask_of_agony.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.mask_of_agony.torment").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.mask_of_agony.torment_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class StaveOfSorceryItem extends Item implements ICurioItem {
        public StaveOfSorceryItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +18 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "stave_of_sorcery_attack_damage_" + slotContext.index()),
                            18.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +45 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "stave_of_sorcery_max_health_" + slotContext.index()),
                            45.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +7.5% 移速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "stave_of_sorcery_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.stave_of_sorcery.smite").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.stave_of_sorcery.smite_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class ProphecyOfTimeItem extends Item implements ICurioItem {
        public ProphecyOfTimeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +14 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "prophecy_of_time_attack_damage_" + slotContext.index()),
                            14.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +67.5 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "prophecy_of_time_max_health_" + slotContext.index()),
                            67.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +2.5 护甲值（被动-预言）
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "prophecy_of_time_armor_" + slotContext.index()),
                            2.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +2.5 护甲韧性（被动-预言）
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "prophecy_of_time_armor_toughness_" + slotContext.index()),
                            2.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.prophecy_of_time.hero_reward").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.prophecy_of_time.hero_reward_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.prophecy_of_time.hero_reward_desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.prophecy_of_time.prophecy").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.prophecy_of_time.prophecy_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class BreakthroughRobeItem extends Item implements ICurioItem {
        public BreakthroughRobeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +14 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "breakthrough_robe_attack_damage_" + slotContext.index()),
                            14.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +45 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "breakthrough_robe_max_health_" + slotContext.index()),
                            45.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // 破茧（动态攻击力）和 净魔（护甲穿透）在事件/ tick 里实现
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.breakthrough_robe.silk").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.breakthrough_robe.silk_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.breakthrough_robe.purification").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.breakthrough_robe.purification_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class TomeOfWisdomItem extends Item implements ICurioItem {
        public TomeOfWisdomItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +35 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "tome_of_wisdom_attack_damage_" + slotContext.index()),
                            35.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +10% 冷却缩减不走属性系统，在 getCooldownReduction 里统计
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.tome_of_wisdom.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.tome_of_wisdom.inscription").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.tome_of_wisdom.inscription_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.tome_of_wisdom.inscription_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class InsatiableTomeItem extends Item implements ICurioItem {
        public InsatiableTomeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +16 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "insatiable_tome_attack_damage_" + slotContext.index()),
                            16.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +37.5 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "insatiable_tome_max_health_" + slotContext.index()),
                            37.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +24% 吸血走 onLivingDamagePost，+CDR 走 getCooldownReduction
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.insatiable_tome.lifesteal").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.insatiable_tome.devour").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.insatiable_tome.devour_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class FrostStaffItem extends Item implements ICurioItem {
        public FrostStaffItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +18 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "frost_staff_attack_damage_" + slotContext.index()),
                            18.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +25 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "frost_staff_max_health_" + slotContext.index()),
                            25.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +7.5% 冷却缩减不走属性系统，在 getCooldownReduction 里统计
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.frost_staff.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.frost_staff.freeze").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.frost_staff.freeze_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.frost_staff.frostbite").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.frost_staff.frostbite_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class SpikemailItem extends Item implements ICurioItem {
        public SpikemailItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +4.5 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "spikemail_attack_damage_" + slotContext.index()),
                            4.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +7.5 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "spikemail_armor_" + slotContext.index()),
                            7.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +35 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "spikemail_max_health_" + slotContext.index()),
                            35.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.spikemail.active").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.spikemail.active_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.spikemail.active_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class BloodRageItem extends Item implements ICurioItem {
        public BloodRageItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +7.5 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "blood_rage_attack_damage_" + slotContext.index()),
                            7.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +45 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "blood_rage_max_health_" + slotContext.index()),
                            45.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.blood_rage.active").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.blood_rage.active_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.blood_rage.active_desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.blood_rage.rage").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.blood_rage.rage_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class FrostImpactItem extends Item implements ICurioItem {
        public FrostImpactItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +3.75 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "frost_impact_armor_" + slotContext.index()),
                            3.75,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +47.5 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "frost_impact_max_health_" + slotContext.index()),
                            47.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // 被动-冰甲：+10% 护甲韧性
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "frost_impact_armor_toughness_" + slotContext.index()),
                            0.10,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    )
            );

            // +7.5% 冷却缩减不走属性系统，在 getCooldownReduction 里统计
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.frost_impact.active").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.frost_impact.active_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.frost_impact.active_desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.frost_impact.ice_armor").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.frost_impact.ice_armor_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class DragonsRageItem extends Item implements ICurioItem {
        public DragonsRageItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +55 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "dragons_rage_max_health_" + slotContext.index()),
                            55.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +3.75 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "dragons_rage_armor_" + slotContext.index()),
                            3.75,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +3.75 护甲韧性
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "dragons_rage_armor_toughness_" + slotContext.index()),
                            3.75,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.dragons_rage.smite").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.dragons_rage.smite_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.dragons_rage.smite_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class RedLotusCapeItem extends Item implements ICurioItem {
        public RedLotusCapeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +6 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "red_lotus_cape_armor_" + slotContext.index()),
                            6.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +67.5 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "red_lotus_cape_max_health_" + slotContext.index()),
                            67.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.red_lotus_cape.karma").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.red_lotus_cape.karma_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.red_lotus_cape.grievous").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.red_lotus_cape.grievous_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class OverlordsPlatemailItem extends Item implements ICurioItem {
        public OverlordsPlatemailItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +90 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "overlords_platemail_max_health_" + slotContext.index()),
                            90.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +4.5 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "overlords_platemail_armor_" + slotContext.index()),
                            4.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +2.25 护甲韧性
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "overlords_platemail_armor_toughness_" + slotContext.index()),
                            2.25,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // 被动-天命：+4% 最大生命值（乘算）
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "overlords_platemail_destiny_" + slotContext.index()),
                            0.04,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.overlords_platemail.destiny").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.overlords_platemail.destiny_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.overlords_platemail.recovery").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.overlords_platemail.recovery_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class DawnlightItem extends Item implements ICurioItem {
        public DawnlightItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +45 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "dawnlight_max_health_" + slotContext.index()),
                            45.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +5.25 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "dawnlight_armor_" + slotContext.index()),
                            5.25,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +10% 冷却缩减不走属性系统，在 getCooldownReduction 里统计
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.dawnlight.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.dawnlight.first_light").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.dawnlight.first_light_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.dawnlight.first_light_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class OminousPremonitionItem extends Item implements ICurioItem {
        public OminousPremonitionItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +7.5 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "ominous_premonition_armor_" + slotContext.index()),
                            7.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +60 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "ominous_premonition_max_health_" + slotContext.index()),
                            60.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.ominous_premonition.cold_iron").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.ominous_premonition.cold_iron_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class EyeOfThePhoenixItem extends Item implements ICurioItem {
        public EyeOfThePhoenixItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +2.25 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "eye_of_phoenix_armor_" + slotContext.index()),
                            2.25,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +4.5 护甲韧性
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "eye_of_phoenix_armor_toughness_" + slotContext.index()),
                            4.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +67.5 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "eye_of_phoenix_max_health_" + slotContext.index()),
                            67.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.eye_of_the_phoenix.bloodline").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.eye_of_the_phoenix.bloodline_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class SirensCloakItem extends Item implements ICurioItem {
        public SirensCloakItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +7.5 护甲韧性
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "sirens_cloak_armor_toughness_" + slotContext.index()),
                            7.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +55 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "sirens_cloak_max_health_" + slotContext.index()),
                            55.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // 被动-魔女（动态护甲）和 被动-迷雾（吸收）在 tick 里实现
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.sirens_cloak.mist").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.sirens_cloak.mist_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.sirens_cloak.witch").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.sirens_cloak.witch_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class GlacialBucklerItem extends Item implements ICurioItem {
        public GlacialBucklerItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +6 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "glacial_buckler_armor_" + slotContext.index()),
                            6.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +30 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "glacial_buckler_max_health_" + slotContext.index()),
                            30.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +20% 冷却缩减不走属性系统，在 getCooldownReduction 里统计
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.glacial_buckler.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.glacial_buckler.heart_of_ice").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.glacial_buckler.heart_of_ice_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.glacial_buckler.heart_of_ice_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class SagesSanctuaryItem extends Item implements ICurioItem {
        public SagesSanctuaryItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +3.75 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "sages_sanctuary_armor_" + slotContext.index()),
                            3.75,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +3.75 护甲韧性
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "sages_sanctuary_armor_toughness_" + slotContext.index()),
                            3.75,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +45 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "sages_sanctuary_max_health_" + slotContext.index()),
                            45.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +5% 冷却缩减不走属性系统，在 getCooldownReduction 里统计
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.sages_sanctuary.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.sages_sanctuary.revive").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.sages_sanctuary.revive_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.sages_sanctuary.revive_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class CuirassOfSavageryItem extends Item implements ICurioItem {
        public CuirassOfSavageryItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +5.25 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "cuirass_of_savagery_armor_" + slotContext.index()),
                            5.25,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +50 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "cuirass_of_savagery_max_health_" + slotContext.index()),
                            50.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +3.5 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "cuirass_of_savagery_attack_damage_" + slotContext.index()),
                            3.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.cuirass_of_savagery.defiance").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.cuirass_of_savagery.defiance_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class LongnightGuardianItem extends Item implements ICurioItem {
        public LongnightGuardianItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +2.25 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "longnight_guardian_armor_" + slotContext.index()),
                            2.25,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +4.5 护甲韧性
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "longnight_guardian_armor_toughness_" + slotContext.index()),
                            4.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +45 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "longnight_guardian_max_health_" + slotContext.index()),
                            45.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +7.5% 移速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "longnight_guardian_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.longnight_guardian.guardian").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.longnight_guardian.guardian_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class IceMarkGripItem extends Item implements ICurioItem {
        public IceMarkGripItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +7.5 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "ice_mark_grip_armor_" + slotContext.index()),
                            7.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +5.5 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "ice_mark_grip_attack_damage_" + slotContext.index()),
                            5.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +10% 冷却缩减不走属性系统，在 getCooldownReduction 里统计
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.ice_mark_grip.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.ice_mark_grip.smite").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.ice_mark_grip.smite_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class RuneSwordItem extends Item implements ICurioItem {
        public RuneSwordItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // 读取当前层数
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.KILL_STACKS.get(), 0);
            double totalAttack = 13.0 + stacks * 0.6;

            // +13 攻击力（+ 每层 +0.6）
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "rune_sword_attack_damage_" + slotContext.index()),
                            totalAttack,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +5% 移速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "rune_sword_move_speed_" + slotContext.index()),
                            0.05,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            // +10% 冷却缩减 + 每层 +0.2% 在 getCooldownReduction 里统计
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.KILL_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.rune_sword.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.rune_sword.hunting").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.rune_sword.hunting_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.rune_sword.reward").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.rune_sword.reward_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.rune_sword.stacks", stacks).withStyle(ChatFormatting.YELLOW));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class GreedsBiteItem extends Item implements ICurioItem {
        public GreedsBiteItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // 读取当前层数
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.KILL_STACKS.get(), 0);
            double totalAttack = 9.0 + stacks * 0.3;

            // +9 攻击力（+ 每层 +0.3）
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "greeds_bite_attack_damage_" + slotContext.index()),
                            totalAttack,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +5% 移速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "greeds_bite_move_speed_" + slotContext.index()),
                            0.05,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.KILL_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.greeds_bite.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.greeds_bite.hunting").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.greeds_bite.hunting_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.greeds_bite.reward").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.greeds_bite.reward_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.greeds_bite.stacks", stacks).withStyle(ChatFormatting.YELLOW));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class GiantsGripItem extends Item implements ICurioItem {
        public GiantsGripItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // 读取当前层数
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.KILL_STACKS.get(), 0);
            double totalHealth = 60.0 + stacks * 3.0;

            // +60 生命值（+ 每层 +3）
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "giants_grip_max_health_" + slotContext.index()),
                            totalHealth,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +5% 移速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "giants_grip_move_speed_" + slotContext.index()),
                            0.05,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.KILL_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.giants_grip.cooldown").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.giants_grip.hunting").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.giants_grip.hunting_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.giants_grip.reward").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.giants_grip.reward_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.giants_grip.stacks", stacks).withStyle(ChatFormatting.YELLOW));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class GuardianRedemptionItem extends Item implements ICurioItem {
        public GuardianRedemptionItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +100 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "guardian_redemption_max_health_" + slotContext.index()),
                            100.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +7.5% 移速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "guardian_redemption_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            // +5 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "guardian_redemption_attack_damage_" + slotContext.index()),
                            5.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +3.25 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "guardian_redemption_armor_" + slotContext.index()),
                            3.25,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +3.25 护甲韧性
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "guardian_redemption_armor_toughness_" + slotContext.index()),
                            3.25,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;

        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.guardian_redemption.active").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_redemption.active_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_redemption.active_desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_redemption.guardian").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_redemption.guardian_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_redemption.guerrilla").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_redemption.guerrilla_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_redemption.guerrilla_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class GuardianWolfsprintItem extends Item implements ICurioItem {
        public GuardianWolfsprintItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +100 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "guardian_wolfsprint_max_health_" + slotContext.index()),
                            100.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +7.5% 移速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "guardian_wolfsprint_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            // +5 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "guardian_wolfsprint_attack_damage_" + slotContext.index()),
                            5.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +3.25 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "guardian_wolfsprint_armor_" + slotContext.index()),
                            3.25,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +3.25 护甲韧性
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "guardian_wolfsprint_armor_toughness_" + slotContext.index()),
                            3.25,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;

        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.guardian_wolfsprint.active").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_wolfsprint.active_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_wolfsprint.active_desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_wolfsprint.guardian").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_wolfsprint.guardian_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_wolfsprint.guerrilla").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_wolfsprint.guerrilla_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_wolfsprint.guerrilla_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class GuardianRadianceItem extends Item implements ICurioItem {
        public GuardianRadianceItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +100 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "guardian_radiance_max_health_" + slotContext.index()),
                            100.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +7.5% 移速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "guardian_radiance_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            // +5 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "guardian_radiance_attack_damage_" + slotContext.index()),
                            5.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +3.25 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "guardian_radiance_armor_" + slotContext.index()),
                            3.25,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +3.25 护甲韧性
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "guardian_radiance_armor_toughness_" + slotContext.index()),
                            3.25,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;

        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.guardian_radiance.active").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_radiance.active_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_radiance.active_desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_radiance.guardian").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_radiance.guardian_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_radiance.guerrilla").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_radiance.guerrilla_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.guardian_radiance.guerrilla_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class CrimsonShadowRedemptionItem extends Item implements ICurioItem {
        public CrimsonShadowRedemptionItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +100 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "crimson_shadow_redemption_max_health_" + slotContext.index()),
                            100.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +7.5% 移速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "crimson_shadow_redemption_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            // +5 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "crimson_shadow_redemption_attack_damage_" + slotContext.index()),
                            5.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +20% 攻速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "crimson_shadow_redemption_attack_speed_" + slotContext.index()),
                            0.20,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow_redemption.active").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow_redemption.active_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow_redemption.active_desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow_redemption.swift").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow_redemption.swift_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow_redemption.guerrilla").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow_redemption.guerrilla_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow_redemption.guerrilla_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class CrimsonShadowWolfsprintItem extends Item implements ICurioItem {
        public CrimsonShadowWolfsprintItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +100 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "crimson_shadow_wolfsprint_max_health_" + slotContext.index()),
                            100.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +7.5% 移速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "crimson_shadow_wolfsprint_move_speed_" + slotContext.index()),
                            0.075,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            // +5 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "crimson_shadow_wolfsprint_attack_damage_" + slotContext.index()),
                            5.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +20% 攻速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "crimson_shadow_wolfsprint_attack_speed_" + slotContext.index()),
                            0.20,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;

        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow_wolfsprint.active").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow_wolfsprint.active_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow_wolfsprint.active_desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow_wolfsprint.swift").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow_wolfsprint.swift_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow_wolfsprint.guerrilla").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow_wolfsprint.guerrilla_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.crimson_shadow_wolfsprint.guerrilla_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class WarmogsArmorItem extends Item implements ICurioItem {
        public WarmogsArmorItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +50 生命值（固定值）
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "warmogs_armor_max_health_" + slotContext.index()),
                            50.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // 被动 - 狂徒之心：+18% 最大生命值（乘算在总生命值上）
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "warmogs_armor_passive_health_" + slotContext.index()),
                            0.18,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.warmogs_armor.passive_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class SpearOfShojinItem extends Item implements ICurioItem {
        public SpearOfShojinItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +3 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "spear_of_shojin_attack_damage_" + slotContext.index()),
                            3.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.spear_of_shojin.passive_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class GiantSlayerItem extends Item implements ICurioItem {
        public GiantSlayerItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +3 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "giant_slayer_attack_damage_" + slotContext.index()),
                            3.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +15% 攻速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "giant_slayer_attack_speed_" + slotContext.index()),
                            0.15,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.giant_slayer.passive_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class SteraksGageItem extends Item implements ICurioItem {
        public SteraksGageItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +4.5 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "steraks_gage_attack_damage_" + slotContext.index()),
                            4.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +15 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "steraks_gage_max_health_" + slotContext.index()),
                            15.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.steraks_gage.passive_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class SteadfastHeartItem extends Item implements ICurioItem {
        public SteadfastHeartItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +12.5 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "steadfast_heart_max_health_" + slotContext.index()),
                            12.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +0.5 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "steadfast_heart_armor_" + slotContext.index()),
                            0.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +20% 暴击率走 getCritChance()，不走属性系统

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.steadfast_heart.crit").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.steadfast_heart.passive_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class KrakensWrathItem extends Item implements ICurioItem {
        public KrakensWrathItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +1 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "krakens_wrath_attack_damage_" + slotContext.index()),
                            1.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +0.5 护甲韧性
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "krakens_wrath_armor_toughness_" + slotContext.index()),
                            0.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +10% 攻速（基础）
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "krakens_wrath_attack_speed_" + slotContext.index()),
                            0.10,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            // 15 层后的额外 +15% 攻速 + 每层 3.5% 攻击力 → 走 PlayerTickEvent 动态挂载

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.ATTACK_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.krakens_wrath.passive_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.krakens_wrath.stacks", stacks).withStyle(ChatFormatting.YELLOW));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class HandOfJusticeItem extends Item implements ICurioItem {
        public HandOfJusticeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 暴击率走 getCritChance()，攻击力加成走 PlayerTickEvent 动态挂载，吸血走 onLivingDamagePost
        // 所以属性系统这里返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.hand_of_justice.crit").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.hand_of_justice.passive_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.hand_of_justice.passive_desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.hand_of_justice.passive_desc3").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class DragonsClawItem extends Item implements ICurioItem {
        public DragonsClawItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +1.5 护甲韧性
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "dragons_claw_armor_toughness_" + slotContext.index()),
                            1.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // 被动：+6% 最大生命值（乘算）
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "dragons_claw_max_health_" + slotContext.index()),
                            0.06,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.dragons_claw.passive_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class BloodthirsterItem extends Item implements ICurioItem {
        public BloodthirsterItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +3.6 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "bloodthirster_attack_damage_" + slotContext.index()),
                            3.6,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +0.5 护甲韧性
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "bloodthirster_armor_toughness_" + slotContext.index()),
                            0.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +20% 吸血走 onLivingDamagePost 和噬神转化
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.bloodthirster.lifesteal").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.bloodthirster.passive_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class CrownguardItem extends Item implements ICurioItem {
        public CrownguardItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +15 生命值（固定基础）
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "crownguard_max_health_" + slotContext.index()),
                            15.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // 每层加成的护甲/韧性/生命值 → 走 PlayerTickEvent 动态挂载（因为要实时跟层数走）

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.DEFENSE_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.crownguard.passive_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.crownguard.stacks", stacks).withStyle(ChatFormatting.YELLOW));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class ProtectorsVowItem extends Item implements ICurioItem {
        public ProtectorsVowItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +0.625 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "protectors_vow_armor_" + slotContext.index()),
                            0.625,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +0.625 护甲韧性
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "protectors_vow_armor_toughness_" + slotContext.index()),
                            0.625,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.protectors_vow.passive_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class TitansResolveItem extends Item implements ICurioItem {
        public TitansResolveItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +0.5 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "titans_resolve_armor_" + slotContext.index()),
                            0.5,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +10% 攻速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "titans_resolve_attack_speed_" + slotContext.index()),
                            0.10,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            // 每层 4% 攻击力 + 满层的 10% 攻击力 → 走 PlayerTickEvent 动态挂载
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.RESOLVE_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.titans_resolve.passive_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.titans_resolve.stacks", stacks).withStyle(ChatFormatting.YELLOW));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class RadiantWarmogsArmorItem extends Item implements ICurioItem {
        public RadiantWarmogsArmorItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +60 生命值（固定值）
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_warmogs_armor_max_health_" + slotContext.index()),
                            60.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // 被动：+36% 最大生命值（乘算在总生命值上）
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_warmogs_armor_passive_health_" + slotContext.index()),
                            0.36,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.radiant_warmogs_armor.passive_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }

    }

    public static class RadiantSpearOfShojinItem extends Item implements ICurioItem {
        public RadiantSpearOfShojinItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +6 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_spear_of_shojin_attack_damage_" + slotContext.index()),
                            6.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.radiant_spear_of_shojin.passive_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class RadiantGiantSlayerItem extends Item implements ICurioItem {
        public RadiantGiantSlayerItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +6 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_giant_slayer_attack_damage_" + slotContext.index()),
                            6.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +30% 攻速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_giant_slayer_attack_speed_" + slotContext.index()),
                            0.30,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.radiant_giant_slayer.passive_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class RadiantSteraksGageItem extends Item implements ICurioItem {
        public RadiantSteraksGageItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +30 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_steraks_gage_max_health_" + slotContext.index()),
                            30.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +9 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_steraks_gage_attack_damage_" + slotContext.index()),
                            9.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.radiant_steraks_gage.passive_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class RadiantSteadfastHeartItem extends Item implements ICurioItem {
        public RadiantSteadfastHeartItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +25 生命值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_steadfast_heart_max_health_" + slotContext.index()),
                            25.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +1 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_steadfast_heart_armor_" + slotContext.index()),
                            1.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +40% 暴击率走 getCritChance()，不走属性系统

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.radiant_steadfast_heart.crit").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.radiant_steadfast_heart.passive_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class RadiantKrakensWrathItem extends Item implements ICurioItem {
        public RadiantKrakensWrathItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +2 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_krakens_wrath_attack_damage_" + slotContext.index()),
                            2.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +1 护甲韧性
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_krakens_wrath_armor_toughness_" + slotContext.index()),
                            1.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +20% 攻速（基础）
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_krakens_wrath_attack_speed_" + slotContext.index()),
                            0.20,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            // 每层 7% 攻击力 + 满层额外 30% 攻速 → 走 PlayerTickEvent 动态挂载

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.ATTACK_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.radiant_krakens_wrath.passive_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.radiant_krakens_wrath.stacks", stacks).withStyle(ChatFormatting.YELLOW));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class RadiantHandOfJusticeItem extends Item implements ICurioItem {
        public RadiantHandOfJusticeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 暴击率走 getCritChance()，攻击力加成走 PlayerTickEvent，吸血走 onLivingDamagePost
        // 所以属性系统这里返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.radiant_hand_of_justice.crit").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.radiant_hand_of_justice.passive_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.radiant_hand_of_justice.passive_desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.radiant_hand_of_justice.passive_desc3").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class RadiantDragonsClawItem extends Item implements ICurioItem {
        public RadiantDragonsClawItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +3 护甲韧性
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_dragons_claw_armor_toughness_" + slotContext.index()),
                            3.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // 被动：+28% 最大生命值（乘算）
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_dragons_claw_max_health_" + slotContext.index()),
                            0.28,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.radiant_dragons_claw.passive_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class RadiantBloodthirsterItem extends Item implements ICurioItem {
        public RadiantBloodthirsterItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +6 攻击力
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_bloodthirster_attack_damage_" + slotContext.index()),
                            6.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +1 护甲韧性
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_bloodthirster_armor_toughness_" + slotContext.index()),
                            1.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +40% 吸血走 onLivingDamagePost 和噬神转化
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.radiant_bloodthirster.lifesteal").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.radiant_bloodthirster.passive_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class RadiantProtectorsVowItem extends Item implements ICurioItem {
        public RadiantProtectorsVowItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +1.25 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_protectors_vow_armor_" + slotContext.index()),
                            1.25,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +1.25 护甲韧性
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_protectors_vow_armor_toughness_" + slotContext.index()),
                            1.25,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.radiant_protectors_vow.passive_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class RadiantTitansResolveItem extends Item implements ICurioItem {
        public RadiantTitansResolveItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();

            // +1 护甲值
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_titans_resolve_armor_" + slotContext.index()),
                            1.0,
                            AttributeModifier.Operation.ADD_VALUE
                    )
            );

            // +20% 攻速
            map.put(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "radiant_titans_resolve_attack_speed_" + slotContext.index()),
                            0.20,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                    )
            );

            // 每层 8% 攻击力 + 满层额外 20% 攻击力 → 走 PlayerTickEvent 动态挂载
            return map;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.RESOLVE_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.radiant_titans_resolve.passive_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.radiant_titans_resolve.stacks", stacks).withStyle(ChatFormatting.YELLOW));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class TalentCoreItem extends Item {
        public TalentCoreItem() {
            super(new Item.Properties().stacksTo(64)); // 合成材料，可堆叠 64
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.talent_core").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class VictoryRushItem extends Item implements ICurioItem {
        public VictoryRushItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.VICTORY_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.victory_rush.passive_desc").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.victory_rush.stacks", stacks).withStyle(ChatFormatting.YELLOW));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class TimeDistortionItem extends Item implements ICurioItem {
        public TimeDistortionItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            // 改成两行文本
            tooltip.add(Component.translatable("tooltip.chimera.time_distortion.passive_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.time_distortion.passive_desc2").withStyle(ChatFormatting.GRAY));

            // 【失重】效果说明
            tooltip.add(Component.translatable("tooltip.chimera.time_distortion.weightless").withStyle(ChatFormatting.YELLOW));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class GentleButCruelItem extends Item implements ICurioItem {
        public GentleButCruelItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.gentle_but_cruel.passive_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class AwaitingSystemResponseItem extends Item implements ICurioItem {
        public AwaitingSystemResponseItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.awaiting_system_response.passive_desc").withStyle(ChatFormatting.GRAY));

            // 【缺陷】效果说明
            tooltip.add(Component.translatable("tooltip.chimera.awaiting_system_response.bug").withStyle(ChatFormatting.LIGHT_PURPLE));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class LeadingTheWayItem extends Item implements ICurioItem {
        public LeadingTheWayItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.leading_the_way.passive_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class ResurgenceItem extends Item implements ICurioItem {
        public ResurgenceItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.resurgence.passive_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.resurgence.passive_desc2").withStyle(ChatFormatting.GRAY));

            // 【增幅】效果说明
            tooltip.add(Component.translatable("tooltip.chimera.resurgence.amplification").withStyle(ChatFormatting.LIGHT_PURPLE));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class UnyieldingWillItem extends Item implements ICurioItem {
        public UnyieldingWillItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.unyielding_will.passive_desc").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class BecauseWereFamilyItem extends Item implements ICurioItem {
        public BecauseWereFamilyItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.because_were_family.passive_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.because_were_family.passive_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class TrotterMarketItem extends Item implements ICurioItem {
        public TrotterMarketItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.trotter_market.passive_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.trotter_market.passive_desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.trotter_market.passive_desc3").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class CycleOfLifeItem extends Item implements ICurioItem {
        public CycleOfLifeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.FLOWER_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.cycle_of_life.passive_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.cycle_of_life.passive_desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.cycle_of_life.stacks", stacks).withStyle(ChatFormatting.YELLOW));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class PranaExtirpatedItem extends Item implements ICurioItem {
        public PranaExtirpatedItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.prana_extirpated.passive_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.prana_extirpated.passive_desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class ShuhusGiftItem extends Item implements ICurioItem {
        public ShuhusGiftItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.SHUHU_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.shuhus_gift.passive_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.shuhus_gift.passive_desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.shuhus_gift.stacks", stacks).withStyle(ChatFormatting.YELLOW));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class BleakBreedsBlissItem extends Item implements ICurioItem {
        public BleakBreedsBlissItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int charges = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.BLEAK_CHARGES.get(), 1);

            tooltip.add(Component.translatable("tooltip.chimera.bleak_breeds_bliss.passive_desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.bleak_breeds_bliss.passive_desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.bleak_breeds_bliss.passive_desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.bleak_breeds_bliss.charges", charges).withStyle(ChatFormatting.YELLOW));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class OneWithTheSwordItem extends Item implements ICurioItem {
        public OneWithTheSwordItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.one_with_the_sword.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.one_with_the_sword.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.one_with_the_sword.desc3").withStyle(ChatFormatting.GRAY));

            // 【智剑连心】效果说明
            tooltip.add(Component.translatable("tooltip.chimera.one_with_the_sword.soulsteel").withStyle(ChatFormatting.AQUA));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class GourdfulOfElixirItem extends Item implements ICurioItem {
        public GourdfulOfElixirItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.gourdful_of_elixir.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.gourdful_of_elixir.desc2").withStyle(ChatFormatting.GRAY));

            // 【生息】效果说明
            tooltip.add(Component.translatable("tooltip.chimera.gourdful_of_elixir.invigoration").withStyle(ChatFormatting.AQUA));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class CrescentTransmigrationItem extends Item implements ICurioItem {
        public CrescentTransmigrationItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.CRESCENT_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.crescent_transmigration.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.crescent_transmigration.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.crescent_transmigration.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.crescent_transmigration.desc4").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.crescent_transmigration.desc5").withStyle(ChatFormatting.GRAY));

            // 【转魄】效果说明
            tooltip.add(Component.translatable("tooltip.chimera.crescent_transmigration.transmigration").withStyle(ChatFormatting.AQUA));

            // 【月色】效果说明
            tooltip.add(Component.translatable("tooltip.chimera.crescent_transmigration.moonlight").withStyle(ChatFormatting.AQUA));

            tooltip.add(Component.translatable("tooltip.chimera.crescent_transmigration.stacks", stacks).withStyle(ChatFormatting.YELLOW));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class RighteousHeartItem extends Item implements ICurioItem {
        public RighteousHeartItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.righteous_heart.desc1").withStyle(ChatFormatting.GRAY));

            // 【亢心】效果说明
            tooltip.add(Component.translatable("tooltip.chimera.righteous_heart.effect").withStyle(ChatFormatting.YELLOW));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class PossessionItem extends Item implements ICurioItem {
        public PossessionItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.possession.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.possession.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.possession.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.possession.desc4").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class QuartetFinesseItem extends Item implements ICurioItem {
        public QuartetFinesseItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.quartet_finesse.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.quartet_finesse.desc2").withStyle(ChatFormatting.GRAY));

            // 【烬煨】效果说明
            tooltip.add(Component.translatable("tooltip.chimera.quartet_finesse.ashen_roast").withStyle(ChatFormatting.RED));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class ThunderhuntItem extends Item implements ICurioItem {
        public ThunderhuntItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.thunderhunt.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.thunderhunt.desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class FlashforgeItem extends Item implements ICurioItem {
        public FlashforgeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.flashforge.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.flashforge.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.flashforge.desc3").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class MistdanceManifestItem extends Item implements ICurioItem {
        public MistdanceManifestItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.MIST_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.mistdance.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.mistdance.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.mistdance.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.mistdance.desc4").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.mistdance.desc5").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.mistdance.stacks", stacks).withStyle(ChatFormatting.YELLOW));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class SublimeObjectItem extends Item implements ICurioItem {
        public SublimeObjectItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.ASCENSION_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.sublime_object.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.sublime_object.stacks", stacks).withStyle(ChatFormatting.YELLOW));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class SomatotypicalHelixItem extends Item implements ICurioItem {
        public SomatotypicalHelixItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.somatotypical_helix.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.somatotypical_helix.desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class ShotLoadedRightItem extends Item implements ICurioItem {
        public ShotLoadedRightItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int blind = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.BLIND_BET_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.shot_loaded_right.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.shot_loaded_right.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.shot_loaded_right.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.shot_loaded_right.desc4").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.shot_loaded_right.stacks", blind).withStyle(ChatFormatting.YELLOW));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class CogitoErgoSumItem extends Item implements ICurioItem {
        public CogitoErgoSumItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.cogito.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.cogito.desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class RedHerringItem extends Item implements ICurioItem {
        public RedHerringItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.red_herring.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.red_herring.desc2").withStyle(ChatFormatting.GRAY));

            // 【幻相】效果说明
            tooltip.add(Component.translatable("tooltip.chimera.red_herring.figment").withStyle(ChatFormatting.LIGHT_PURPLE));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class LoomOfFatesCapriceItem extends Item implements ICurioItem {
        public LoomOfFatesCapriceItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.loom_of_fates.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.loom_of_fates.desc2").withStyle(ChatFormatting.GRAY));

            // 【奥迹】效果说明（效果本身在游戏里不显示描述，只能写在这里）
            tooltip.add(Component.translatable("tooltip.chimera.loom_of_fates.arcana1").withStyle(ChatFormatting.DARK_PURPLE));
            tooltip.add(Component.translatable("tooltip.chimera.loom_of_fates.arcana2").withStyle(ChatFormatting.DARK_PURPLE));
            tooltip.add(Component.translatable("tooltip.chimera.loom_of_fates.arcana3").withStyle(ChatFormatting.DARK_PURPLE));
            tooltip.add(Component.translatable("tooltip.chimera.loom_of_fates.arcana4").withStyle(ChatFormatting.DARK_PURPLE));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class AtopRainleafHangsOnenessItem extends Item implements ICurioItem {
        public AtopRainleafHangsOnenessItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int dream = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.REMNANT_DREAM_STACKS.get(), 0);
            int knot = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.CRIMSON_KNOT_STACKS.get(), 0);
            int charges = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.EMPOWERED_CHARGES.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.atop_rainleaf.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.atop_rainleaf.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.atop_rainleaf.desc3").withStyle(ChatFormatting.GRAY));

            // 【集真赤】效果说明
            tooltip.add(Component.translatable("tooltip.chimera.atop_rainleaf.crimson_knot").withStyle(ChatFormatting.DARK_PURPLE));

            tooltip.add(Component.translatable("tooltip.chimera.atop_rainleaf.dream", dream).withStyle(ChatFormatting.YELLOW));
            tooltip.add(Component.translatable("tooltip.chimera.atop_rainleaf.knot", knot).withStyle(ChatFormatting.YELLOW));
            tooltip.add(Component.translatable("tooltip.chimera.atop_rainleaf.charges", charges).withStyle(ChatFormatting.RED));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class TonalResonanceItem extends Item implements ICurioItem {
        public TonalResonanceItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.tonal_resonance.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.tonal_resonance.desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class ChrysalidPyronexusItem extends Item implements ICurioItem {
        public ChrysalidPyronexusItem() {
            super(new Item.Properties().stacksTo(1));
        }

        // 无基础属性，返回空
        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.chrysalid.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.chrysalid.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.chrysalid.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.chrysalid.desc4").withStyle(ChatFormatting.GRAY));

            // 【完全燃烧】效果说明
            tooltip.add(Component.translatable("tooltip.chimera.chrysalid.combustion1").withStyle(ChatFormatting.GREEN));
            tooltip.add(Component.translatable("tooltip.chimera.chrysalid.combustion2").withStyle(ChatFormatting.GREEN));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class FangOfFlareFlayingItem extends Item implements ICurioItem {
        public FangOfFlareFlayingItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int charges = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.FANG_CHARGES.get(), 0);
            int pledge = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.PLEDGE_STACKS.get(), 0);
            String collector = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.COLLECTOR_NAME.get(), "无");

            tooltip.add(Component.translatable("tooltip.chimera.fang_flare.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.fang_flare.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.fang_flare.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.fang_flare.desc4").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.fang_flare.collector", collector).withStyle(ChatFormatting.LIGHT_PURPLE));
            tooltip.add(Component.translatable("tooltip.chimera.fang_flare.charges", charges).withStyle(ChatFormatting.YELLOW));
            tooltip.add(Component.translatable("tooltip.chimera.fang_flare.pledge", pledge).withStyle(ChatFormatting.GOLD));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class FivePeasInAPodItem extends Item implements ICurioItem {
        public FivePeasInAPodItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int stacks = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.UPPER_HAND_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.five_peas.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.five_peas.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.five_peas.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.five_peas.desc4").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.five_peas.stacks", stacks).withStyle(ChatFormatting.GOLD));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class NinjaTechEnduranceGaugeItem extends Item implements ICurioItem {
        public NinjaTechEnduranceGaugeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int charges = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.NINJA_CHARGES.get(), 0);
            int empowered = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.NINJA_EMPOWERED.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.ninja_gauge.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.ninja_gauge.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.ninja_gauge.desc3").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.ninja_gauge.charges", charges).withStyle(ChatFormatting.YELLOW));
            tooltip.add(Component.translatable("tooltip.chimera.ninja_gauge.empowered", empowered).withStyle(ChatFormatting.RED));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class FortuneFollowsItem extends Item implements ICurioItem {
        public FortuneFollowsItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.fortune_follows.desc1").withStyle(ChatFormatting.GRAY));

            // 【云火昭】效果说明
            tooltip.add(Component.translatable("tooltip.chimera.fortune_follows.cloudflame1").withStyle(ChatFormatting.RED));
            tooltip.add(Component.translatable("tooltip.chimera.fortune_follows.cloudflame2").withStyle(ChatFormatting.RED));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class SorrowingBodyItem extends Item implements ICurioItem {
        public SorrowingBodyItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.sorrowing_body.desc1").withStyle(ChatFormatting.GRAY));

            // 【倾诉之肉身】效果说明
            tooltip.add(Component.translatable("tooltip.chimera.sorrowing_body.effect").withStyle(ChatFormatting.YELLOW));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class HandThemOverItem extends Item implements ICurioItem {
        public HandThemOverItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.hand_them_over.desc1").withStyle(ChatFormatting.GRAY));

            // 【解读】效果说明
            tooltip.add(Component.translatable("tooltip.chimera.hand_them_over.effect1").withStyle(ChatFormatting.DARK_PURPLE));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class SwordDanceOfTheGoldenRoseItem extends Item implements ICurioItem {
        public SwordDanceOfTheGoldenRoseItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            float hp = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.GOLDEN_ROSE_HP.get(), 0.0f);
            float max = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.GOLDEN_ROSE_MAX.get(), 0.0f);

            tooltip.add(Component.translatable("tooltip.chimera.golden_rose.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.golden_rose.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.golden_rose.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.golden_rose.desc4").withStyle(ChatFormatting.GRAY));

            // 忆灵-衣匠：活着显示血量，死了显示空行
            if (max > 0.0f && hp > 0.0f) {
                int hpInt = (int) Math.ceil(hp);
                int maxInt = (int) Math.ceil(max);
                int pct = (int) Math.round(hp / max * 100.0);
                tooltip.add(Component.translatable("tooltip.chimera.golden_rose.spirit", hpInt, maxInt, pct)
                        .withStyle(ChatFormatting.YELLOW));
            } else {
                tooltip.add(Component.literal(""));
            }

            tooltip.add(Component.translatable("tooltip.chimera.golden_rose.stitch").withStyle(ChatFormatting.DARK_PURPLE));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class BusyAsTribbieItem extends Item implements ICurioItem {
        public BusyAsTribbieItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.busy_tribbie.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.busy_tribbie.desc2").withStyle(ChatFormatting.GRAY));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class BloodForBloodItem extends Item implements ICurioItem {
        public BloodForBloodItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int charges = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.BLOOD_CHARGES.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.blood_for_blood.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.blood_for_blood.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.blood_for_blood.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.blood_for_blood.desc4").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.blood_for_blood.desc5").withStyle(ChatFormatting.GRAY));

            // 【血仇】效果说明
            tooltip.add(Component.translatable("tooltip.chimera.blood_for_blood.vendetta1").withStyle(ChatFormatting.RED));
            tooltip.add(Component.translatable("tooltip.chimera.blood_for_blood.vendetta2").withStyle(ChatFormatting.RED));

            tooltip.add(Component.translatable("tooltip.chimera.blood_for_blood.charges", charges).withStyle(ChatFormatting.YELLOW));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class TetradWisdomReignsThriceItem extends Item implements ICurioItem {
        public TetradWisdomReignsThriceItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.tetrad_wisdom.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.tetrad_wisdom.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.tetrad_wisdom.desc3").withStyle(ChatFormatting.GRAY));

            // 效果说明
            tooltip.add(Component.translatable("tooltip.chimera.tetrad_wisdom.weakness").withStyle(ChatFormatting.GREEN));
            tooltip.add(Component.translatable("tooltip.chimera.tetrad_wisdom.bared").withStyle(ChatFormatting.GREEN));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class TheHospitableDolosianItem extends Item implements ICurioItem {
        public TheHospitableDolosianItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            float recorded = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.HOSPITABLE_RECORDED.get(), 0.0f);

            tooltip.add(Component.translatable("tooltip.chimera.hospitable.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.hospitable.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.hospitable.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.hospitable.desc4").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.hospitable.recorded",
                    (int) Math.floor(recorded)).withStyle(ChatFormatting.GOLD));

            tooltip.add(Component.translatable("tooltip.chimera.hospitable.customer").withStyle(ChatFormatting.GREEN));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class DesolationAcrossPalmsItem extends Item implements ICurioItem {
        public DesolationAcrossPalmsItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int bud = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.NEW_BUD_STACKS.get(), 0);
            float hp = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.DRAGON_HP.get(), 0.0f);
            float max = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.DRAGON_MAX.get(), 0.0f);

            tooltip.add(Component.translatable("tooltip.chimera.desolation.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.desolation.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.desolation.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.desolation.desc4").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.desolation.desc5").withStyle(ChatFormatting.GRAY));

            // 死龙血量
            if (max > 0.0f && hp > 0.0f) {
                int hpInt = (int) Math.ceil(hp);
                int maxInt = (int) Math.ceil(max);
                int pct = (int) Math.round(hp / max * 100.0);
                tooltip.add(Component.translatable("tooltip.chimera.desolation.dragon", hpInt, maxInt, pct)
                        .withStyle(ChatFormatting.LIGHT_PURPLE));
            } else {
                tooltip.add(Component.literal(""));
            }

            tooltip.add(Component.translatable("tooltip.chimera.desolation.netherland").withStyle(ChatFormatting.DARK_PURPLE));

            // 另外两个效果说明
            tooltip.add(Component.translatable("tooltip.chimera.desolation.castorice").withStyle(ChatFormatting.LIGHT_PURPLE));
            tooltip.add(Component.translatable("tooltip.chimera.desolation.roar").withStyle(ChatFormatting.GOLD));

            tooltip.add(Component.translatable("tooltip.chimera.desolation.bud", bud).withStyle(ChatFormatting.YELLOW));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class WondersThemItem extends Item implements ICurioItem {
        public WondersThemItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int will = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.WILLPOWER.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.wonders.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.wonders.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.wonders.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.wonders.desc4").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.wonders.desc5").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.wonders.desc6").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.wonders.desc7").withStyle(ChatFormatting.GRAY));

            int record = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.WONDERS_RECORD.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.wonders.willpower", will).withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.wonders.record", record).withStyle(ChatFormatting.RED));
            tooltip.add(Component.translatable("tooltip.chimera.wonders.emanator").withStyle(ChatFormatting.YELLOW));
            tooltip.add(Component.translatable("tooltip.chimera.wonders.faces").withStyle(ChatFormatting.AQUA));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class GrowGraceItem extends Item implements ICurioItem {
        public GrowGraceItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int repellency = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.REPELLENCY.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.grit.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.grit.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.grit.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.grit.desc4").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.grit.desc5").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.grit.desc6").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.grit.desc7").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.grit.desc8").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.grit.repellency", repellency).withStyle(ChatFormatting.AQUA));
            tooltip.add(Component.translatable("tooltip.chimera.grit.foundation").withStyle(ChatFormatting.GOLD));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class AnteUpItem extends Item implements ICurioItem {
        public AnteUpItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int fervor = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.FERVOR.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.ante.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.ante.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.ante.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.ante.desc4").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.ante.desc5").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.ante.desc6").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.ante.fervor", fervor).withStyle(ChatFormatting.GOLD));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class WingsItem extends Item implements ICurioItem {
        public WingsItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int atmosphere = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.ATMOSPHERE.get(), 0);
            int count = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.SONGSTER_COUNT.get(), 0);
            int hp = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.SONGSTER_HP.get(), 0);
            int max = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.SONGSTER_MAX.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.wings.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.wings.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.wings.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.wings.desc5").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.wings.desc6").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.wings.desc7").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.wings.atmosphere", atmosphere).withStyle(ChatFormatting.AQUA));

            // 一行显示三只乐手（到齐的点亮）+ 血量
            net.minecraft.network.chat.MutableComponent birds = Component.empty();
            birds.append(Component.translatable("tooltip.chimera.wings.bessie")
                    .withStyle(count >= 1 ? ChatFormatting.LIGHT_PURPLE : ChatFormatting.DARK_GRAY));
            birds.append(Component.literal("/").withStyle(ChatFormatting.DARK_GRAY));
            birds.append(Component.translatable("tooltip.chimera.wings.drummie")
                    .withStyle(count >= 2 ? ChatFormatting.GOLD : ChatFormatting.DARK_GRAY));
            birds.append(Component.literal("/").withStyle(ChatFormatting.DARK_GRAY));
            birds.append(Component.translatable("tooltip.chimera.wings.paddie")
                    .withStyle(count >= 3 ? ChatFormatting.AQUA : ChatFormatting.DARK_GRAY));

            if (count >= 3) {
                birds.append(Component.literal("：" + hp + " / " + max)
                        .withStyle(ChatFormatting.LIGHT_PURPLE));
            }

            tooltip.add(birds);


            tooltip.add(Component.translatable("tooltip.chimera.wings.fever").withStyle(ChatFormatting.AQUA));
            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class FireFarFaringItem extends Item implements ICurioItem {
        public FireFarFaringItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.faring.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.faring.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.faring.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.faring.desc4").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.faring.starblazer").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.faring.semaphore").withStyle(ChatFormatting.YELLOW));
            tooltip.add(Component.translatable("tooltip.chimera.faring.verdict").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.faring.decimation").withStyle(ChatFormatting.RED));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class KarmaDueItem extends Item implements ICurioItem {
        public KarmaDueItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int charges = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.KARMA_CHARGES.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.karma.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.karma.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.karma.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.karma.desc4").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.karma.desc5").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.karma.desc6").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.karma.charges", charges).withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.karma.balefire").withStyle(ChatFormatting.RED));
            tooltip.add(Component.translatable("tooltip.chimera.karma.fury").withStyle(ChatFormatting.DARK_RED));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class CarryWinItem extends Item implements ICurioItem {
        public CarryWinItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        /** 淡青 → 深紫 循环流动色 */
        private static int flowColor(int offset, long time) {
            float t = (float) (((time / 8L) % 100L) / 100.0);
            // 三角波：0→1→0
            float wave = t < 0.5f ? t * 2.0f : (1.0f - t) * 2.0f;
            float charOffset = (offset % 10) / 10.0f;
            float mix = (wave + charOffset) % 1.0f;

            int r = (int) (0x00 + (0x8A - 0x00) * mix);
            int g = (int) (0xE5 + (0x2B - 0xE5) * mix);
            int b = (int) (0xFF + (0xE2 - 0xFF) * mix);
            return (r << 16) | (g << 8) | b;
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int mmr = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.HIDDEN_MMR.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.carry.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.carry.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.carry.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.carry.desc4").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.carry.desc5").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.carry.desc6").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.carry.mmr", mmr).withStyle(ChatFormatting.AQUA));

            if (mmr >= 60) {
                long time = System.currentTimeMillis();
                String text = Component.translatable("tooltip.chimera.carry.godmode").getString();

                net.minecraft.network.chat.MutableComponent line = Component.empty();
                for (int i = 0; i < text.length(); i++) {
                    line.append(Component.literal(String.valueOf(text.charAt(i)))
                            .withStyle(net.minecraft.network.chat.Style.EMPTY.withColor(flowColor(i, time))));
                }
                tooltip.add(line);
            } else {
                tooltip.add(Component.translatable("tooltip.chimera.carry.godmode").withStyle(ChatFormatting.DARK_GRAY));
            }

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class YouthHalcyonItem extends Item implements ICurioItem {
        public YouthHalcyonItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.youth.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.youth.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.youth.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.youth.desc4").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.youth.desc5").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.youth.fox").withStyle(ChatFormatting.LIGHT_PURPLE));
            tooltip.add(Component.translatable("tooltip.chimera.youth.banger").withStyle(ChatFormatting.LIGHT_PURPLE));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class RancorItem extends Item implements ICurioItem {
        public RancorItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int charges = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.RANCOR_CHARGES.get(), 0);
            int gluttony = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.GLUTTONY_STACKS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.rancor.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.rancor.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.rancor.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.rancor.desc4").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.rancor.bait").withStyle(ChatFormatting.DARK_PURPLE));
            tooltip.add(Component.translatable("tooltip.chimera.rancor.charges", charges).withStyle(ChatFormatting.LIGHT_PURPLE));
            tooltip.add(Component.translatable("tooltip.chimera.rancor.gluttony", gluttony).withStyle(ChatFormatting.LIGHT_PURPLE));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class BeholdWhereverLightItem extends Item implements ICurioItem {
        public BeholdWhereverLightItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.behold.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.behold.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.behold.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.behold.desc4").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.behold.yao").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.behold.banger").withStyle(ChatFormatting.LIGHT_PURPLE));
            tooltip.add(Component.translatable("tooltip.chimera.behold.whisper").withStyle(ChatFormatting.DARK_PURPLE));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class SleightOfSparxHandItem extends Item implements ICurioItem {
        public SleightOfSparxHandItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.sparx.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.sparx.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.sparx.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.sparx.desc4").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.sparx.banger").withStyle(ChatFormatting.LIGHT_PURPLE));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class WhoIsAfraidItem extends Item implements ICurioItem {
        public WhoIsAfraidItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.constance.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.constance.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.constance.desc3").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.constance.partner").withStyle(ChatFormatting.LIGHT_PURPLE));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class AmuseMeItem extends Item implements ICurioItem {
        public AmuseMeItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int amusement = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.KING_AMUSEMENT.get(), 0);
            int linkage = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.KING_LINKAGE.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.king.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.king.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.king.desc3").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.king.burden").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.king.acknowledgement").withStyle(ChatFormatting.YELLOW));
            tooltip.add(Component.translatable("tooltip.chimera.king.amusement", amusement).withStyle(ChatFormatting.GOLD));

            tooltip.add(Component.translatable("tooltip.chimera.king.linkage")
                    .withStyle(linkage != 0 ? ChatFormatting.GOLD : ChatFormatting.DARK_GRAY));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class GemMagecraftItem extends Item implements ICurioItem {
        public GemMagecraftItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int energy = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.GEM_ENERGY.get(), 20);

            tooltip.add(Component.translatable("tooltip.chimera.gem.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.gem.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.gem.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.gem.desc4").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.gem.rin").withStyle(ChatFormatting.LIGHT_PURPLE));
            tooltip.add(Component.translatable("tooltip.chimera.gem.energy", energy).withStyle(ChatFormatting.LIGHT_PURPLE));

            int linkage = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.GEM_LINKAGE.get(), 0);
            tooltip.add(Component.translatable("tooltip.chimera.gem.linkage")
                    .withStyle(linkage != 0 ? ChatFormatting.RED : ChatFormatting.DARK_GRAY));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class MindsEyeTrueItem extends Item implements ICurioItem {
        public MindsEyeTrueItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.minds_eye.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.minds_eye.desc2").withStyle(ChatFormatting.GRAY));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class DragonReactorCoreItem extends Item implements ICurioItem {
        public DragonReactorCoreItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int resonance = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.CORE_RESONANCE.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.dragon_core.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.dragon_core.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.dragon_core.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.dragon_core.desc4").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.dragon_core.desc5").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.dragon_core.saber").withStyle(ChatFormatting.AQUA));
            tooltip.add(Component.translatable("tooltip.chimera.dragon_core.resonance", resonance).withStyle(ChatFormatting.AQUA));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class HeartsGatherAsOneItem extends Item implements ICurioItem {
        public HeartsGatherAsOneItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int memory = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.HEARTS_MEMORY.get(), 0);
            float hp = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.DEMIURGE_HP.get(), 0.0f);
            float max = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.DEMIURGE_MAX.get(), 0.0f);
            int flags = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.LINKAGE_FLAGS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.hearts.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.hearts.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.hearts.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.hearts.desc4").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.hearts.desc5").withStyle(ChatFormatting.GRAY));

            if (max > 0.0f && hp > 0.0f) {
                int pct = (int) Math.round(hp / max * 100.0);
                tooltip.add(Component.translatable("tooltip.chimera.hearts.demiurge",
                        (int) Math.ceil(hp), (int) Math.ceil(max), pct).withStyle(ChatFormatting.LIGHT_PURPLE));
            }

            tooltip.add(Component.translatable("tooltip.chimera.hearts.memory", memory).withStyle(ChatFormatting.LIGHT_PURPLE));
            tooltip.add(Component.translatable("tooltip.chimera.hearts.boost").withStyle(ChatFormatting.LIGHT_PURPLE));
            tooltip.add(Component.translatable("tooltip.chimera.hearts.domain").withStyle(ChatFormatting.LIGHT_PURPLE));
            tooltip.add(Component.translatable("tooltip.chimera.hearts.ode").withStyle(ChatFormatting.LIGHT_PURPLE));

            // 联动诗篇：需按住 Shift 显示
            boolean shift = false;
            if (net.neoforged.fml.loading.FMLEnvironment.dist == net.neoforged.api.distmarker.Dist.CLIENT) {
                shift = net.minecraft.client.gui.screens.Screen.hasShiftDown();
            }

            if (!shift) {
                tooltip.add(Component.translatable("tooltip.chimera.hearts.shift_hint").withStyle(ChatFormatting.DARK_GRAY));
            } else {
                tooltip.add(Component.translatable("tooltip.chimera.hearts.linkage_header").withStyle(ChatFormatting.GOLD));

                for (int i = 0; i < 14; i++) {
                    boolean active = (flags & (1 << i)) != 0;
                    ChatFormatting color = active ? linkageColor(i) : ChatFormatting.DARK_GRAY;
                    tooltip.add(Component.translatable("tooltip.chimera.hearts.link" + (i + 1)).withStyle(color));
                }
            }

            super.appendHoverText(stack, context, tooltip, flag);
        }

        private static ChatFormatting linkageColor(int index) {
            return switch (index) {
                case 0 -> ChatFormatting.GOLD;          // 创世
                case 1 -> ChatFormatting.GOLD;          // 浪漫
                case 2 -> ChatFormatting.RED;           // 门径（淡红）
                case 3 -> ChatFormatting.RED;           // 纷争
                case 4 -> ChatFormatting.DARK_PURPLE;   // 生死
                case 5 -> ChatFormatting.GREEN;         // 理性（淡绿）
                case 6 -> ChatFormatting.LIGHT_PURPLE;  // 天空（粉）
                case 7 -> ChatFormatting.BLUE;          // 诡计
                case 8 -> ChatFormatting.GOLD;          // 负世
                case 9 -> ChatFormatting.DARK_BLUE;     // 海洋
                case 10 -> ChatFormatting.DARK_AQUA;    // 律法（青）
                case 11 -> ChatFormatting.LIGHT_PURPLE; // 岁月（淡紫）
                case 12 -> ChatFormatting.YELLOW;       // 大地
                default -> ChatFormatting.LIGHT_PURPLE; // 真我
            };
        }
    }

    public static class AlmightyCompanionItem extends Item implements ICurioItem {
        public AlmightyCompanionItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            float hp = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.MEM_HP.get(), 0.0f);
            float max = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.MEM_MAX.get(), 0.0f);
            int charge = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.MEM_CHARGE.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.mem.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.mem.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.mem.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.mem.desc4").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.mem.desc5").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.mem.charge_cast").withStyle(ChatFormatting.GRAY));

            if (max > 0.0f && hp > 0.0f) {
                tooltip.add(Component.translatable("tooltip.chimera.mem.hp",
                        (int) Math.ceil(hp), (int) Math.ceil(max), charge).withStyle(ChatFormatting.LIGHT_PURPLE));
            }

            tooltip.add(Component.translatable("tooltip.chimera.mem.crit").withStyle(ChatFormatting.LIGHT_PURPLE));
            tooltip.add(Component.translatable("tooltip.chimera.mem.support").withStyle(ChatFormatting.LIGHT_PURPLE));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class PyricCorpusItem extends Item implements ICurioItem {
        public PyricCorpusItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int embers = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.PYRIC_EMBERS.get(), 0);
            int wounds = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.KHASLANA_WOUNDS.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.pyric.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.pyric.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.pyric.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.pyric.desc3b").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.pyric.desc4").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.pyric.desc5").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.pyric.desc6").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.pyric.desc7").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.pyric.phainon").withStyle(ChatFormatting.YELLOW));
            tooltip.add(Component.translatable("tooltip.chimera.pyric.khaslana").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.pyric.soul").withStyle(ChatFormatting.RED));

            tooltip.add(Component.translatable("tooltip.chimera.pyric.embers", embers).withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.pyric.wounds", wounds).withStyle(ChatFormatting.DARK_RED));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class OfVirtueFormsUnfoldItem extends Item implements ICurioItem {
        public OfVirtueFormsUnfoldItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int dragon = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.DRAGON_SPIRIT.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.of_virtue.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.of_virtue.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.of_virtue.desc3").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.of_virtue.dragon", dragon).withStyle(ChatFormatting.YELLOW));
            tooltip.add(Component.translatable("tooltip.chimera.of_virtue.comrade").withStyle(ChatFormatting.GOLD));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class WithMeThisNightItem extends Item implements ICurioItem {
        public WithMeThisNightItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int essence = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.EVERNIGHT_ESSENCE.get(), 0);
            float hp = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.EVEY_HP.get(), 0.0f);
            float max = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.EVEY_MAX.get(), 0.0f);

            tooltip.add(Component.translatable("tooltip.chimera.with_me.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.with_me.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.with_me.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.with_me.desc4").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.with_me.desc5").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.with_me.cast").withStyle(ChatFormatting.GRAY));

            if (max > 0.0f && hp > 0.0f) {
                int hpInt = (int) Math.ceil(hp);
                int maxInt = (int) Math.ceil(max);
                int pct = (int) Math.round(hp / max * 100.0);
                tooltip.add(Component.translatable("tooltip.chimera.with_me.evey", hpInt, maxInt, pct)
                        .withStyle(ChatFormatting.AQUA));
            } else {
                tooltip.add(Component.literal(""));
            }

            tooltip.add(Component.translatable("tooltip.chimera.with_me.essence", essence).withStyle(ChatFormatting.LIGHT_PURPLE));

            tooltip.add(Component.translatable("tooltip.chimera.with_me.crit").withStyle(ChatFormatting.LIGHT_PURPLE));
            tooltip.add(Component.translatable("tooltip.chimera.with_me.team_crit").withStyle(ChatFormatting.LIGHT_PURPLE));
            tooltip.add(Component.translatable("tooltip.chimera.with_me.riddle").withStyle(ChatFormatting.DARK_PURPLE));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class AveImperatorItem extends Item implements ICurioItem {
        public AveImperatorItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            int charges = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.IMPERATOR_CHARGES.get(), 0);

            tooltip.add(Component.translatable("tooltip.chimera.imperator.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.imperator.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.imperator.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.imperator.desc4").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.imperator.desc5").withStyle(ChatFormatting.GRAY));

            tooltip.add(Component.translatable("tooltip.chimera.imperator.merit").withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.chimera.imperator.peerage").withStyle(ChatFormatting.YELLOW));

            tooltip.add(Component.translatable("tooltip.chimera.imperator.charges", charges).withStyle(ChatFormatting.GOLD));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class TheSirensSingItem extends Item implements ICurioItem {
        public TheSirensSingItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.chimera.sirens.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.sirens.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.sirens.desc3").withStyle(ChatFormatting.GRAY));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

    public static class FirstLightHealsTheWorldItem extends Item implements ICurioItem {
        public FirstLightHealsTheWorldItem() {
            super(new Item.Properties().stacksTo(1));
        }

        @Override
        public com.google.common.collect.Multimap<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, net.minecraft.resources.ResourceLocation id, ItemStack stack) {
            return com.google.common.collect.LinkedHashMultimap.create();
        }

        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            float hp = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.ICA_HP.get(), 0.0f);
            float max = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.ICA_MAX.get(), 0.0f);

            tooltip.add(Component.translatable("tooltip.chimera.first_light.desc1").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.first_light.desc2").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.first_light.desc3").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.first_light.desc4").withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.chimera.first_light.desc5").withStyle(ChatFormatting.GRAY));

            // 小伊卡血量
            if (max > 0.0f && hp > 0.0f) {
                int hpInt = (int) Math.ceil(hp);
                int maxInt = (int) Math.ceil(max);
                int pct = (int) Math.round(hp / max * 100.0);
                tooltip.add(Component.translatable("tooltip.chimera.first_light.ica", hpInt, maxInt, pct)
                        .withStyle(ChatFormatting.AQUA));
            } else {
                tooltip.add(Component.literal(""));
            }

            // 【雨过天晴】效果说明
            tooltip.add(Component.translatable("tooltip.chimera.first_light.after_rain").withStyle(ChatFormatting.AQUA));

            // 【小伊卡·强化】效果说明
            tooltip.add(Component.translatable("tooltip.chimera.first_light.ica_buff").withStyle(ChatFormatting.GREEN));

            // 累计治疗量（决定小伊卡协战伤害）
            float acc = stack.getOrDefault(com.xiaoleikt.chimera.ModDataComponents.ICA_ACC.get(), 0.0f);
            tooltip.add(Component.translatable("tooltip.chimera.first_light.acc",
                    (int) Math.floor(acc)).withStyle(ChatFormatting.YELLOW));

            super.appendHoverText(stack, context, tooltip, flag);
        }
    }

        // 在文件末尾注册
        public static final DeferredItem<Item> Iron_Sword =
                ITEMS.register("basic/iron_sword", CurioItem::new);
        public static final DeferredItem<Item> Dagger =
                ITEMS.register("basic/dagger", DaggerItem::new);
        public static final DeferredItem<Item> Boxing_Gloves =
                ITEMS.register("basic/boxing_gloves", BoxingGlovesItem::new);
        public static final DeferredItem<Item> Vampiric_Scythe =
                ITEMS.register("basic/vampiric_scythe", VampiricScytheItem::new);
        public static final DeferredItem<Item> Thunderclap_Brand =
                ITEMS.register("basic/thunderclap_brand", ThunderclapBrandItem::new);
        public static final DeferredItem<Item> Resilient_Agate =
                ITEMS.register("basic/resilient_agate", ResilientAgateItem::new);
        public static final DeferredItem<Item> Plume_Of_Enchantment =
                ITEMS.register("basic/plume_of_enchantment", PlumeOfEnchantmentItem::new);
        public static final DeferredItem<Item> Flowborn_Crystal =
                ITEMS.register("basic/flowborn_crystal", FlowbornCrystalItem::new);
        public static final DeferredItem<Item> Swiftstrike_Lance =
                   ITEMS.register("basic/swiftstrike_lance", SwiftstrikeLanceItem::new);
        public static final DeferredItem<Item> Spell_Tome =
                ITEMS.register("basic/spell_tome", SpellTomeItem::new);
        public static final DeferredItem<Item> Sapphire =
                ITEMS.register("basic/sapphire", SapphireItem::new);
        public static final DeferredItem<Item> Mystic_Page =
                ITEMS.register("basic/mystic_page", MysticPageItem::new);
        public static final DeferredItem<Item> Cloth_Jerkin =
                ITEMS.register("basic/cloth_jerkin", ClothJerkinItem::new);
        public static final DeferredItem<Item> Anti_Magic_Cloak =
                ITEMS.register("basic/anti_magic_cloak", AntiMagicCloakItem::new);
        public static final DeferredItem<Item> Lightfoot_Shoes =
                ITEMS.register("basic/lightfoot_shoes", LightfootShoesItem::new);
        public static final DeferredItem<Item> Hunting_Knife =
                ITEMS.register("basic/hunting_knife", HuntingKnifeItem::new);
        public static final DeferredItem<Item> Knowledge_Gem =
                ITEMS.register("basic/knowledge_gem", KnowledgeGemItem::new);
        public static final DeferredItem<Item> Storm_Sword =
                ITEMS.register("intermediate/storm_sword", StormSwordItem::new);
        public static final DeferredItem<Item> Corona =
                ITEMS.register("intermediate/corona", CoronaItem::new);
        public static final DeferredItem<Item> Berserker_Fury =
                ITEMS.register("intermediate/berserker_fury", BerserkerFuryItem::new);
        public static final DeferredItem<Item> Meteor =
                ITEMS.register("intermediate/meteor", MeteorItem::new);
        public static final DeferredItem<Item> Swiftstrike_Spear =
                ITEMS.register("intermediate/swiftstrike_spear", SwiftstrikeSpearItem::new);
        public static final DeferredItem<Item> Forged_Steel_Blade =
                ITEMS.register("intermediate/forged_steel_blade", ForgedSteelBladeItem::new);
        public static final DeferredItem<Item> Bloodsoul =
                ITEMS.register("intermediate/bloodsoul", BloodsoulItem::new);
        public static final DeferredItem<Item> Cloud_Piercer =
                ITEMS.register("intermediate/cloud_piercer", CloudPiercerItem::new);
        public static final DeferredItem<Item> Sage_Codex =
                ITEMS.register("intermediate/sage_codex", SageCodexItem::new);
        public static final DeferredItem<Item> Grand_Staff =
                ITEMS.register("intermediate/grand_staff", GrandStaffItem::new);
        public static final DeferredItem<Item> Blood_Clan_Grimoire =
                ITEMS.register("intermediate/blood_clan_grimoire", BloodClanGrimoireItem::new);
        public static final DeferredItem<Item> Stone_Of_Sorcery =
                ITEMS.register("intermediate/stone_of_sorcery", StoneOfSorceryItem::new);
        public static final DeferredItem<Item> Cloudspirit_Wood =
                ITEMS.register("intermediate/cloudspirit_wood", CloudspiritWoodItem::new);
        public static final DeferredItem<Item> Swift_Armor =
                ITEMS.register("intermediate/swift_armor", SwiftArmorItem::new);
        public static final DeferredItem<Item> Belt_Of_Strength =
                ITEMS.register("intermediate/belt_of_strength", BeltOfStrengthItem::new);
        public static final DeferredItem<Item> Clandestine_Cape =
                ITEMS.register("intermediate/clandestine_cape", ClandestineCapeItem::new);
        public static final DeferredItem<Item> Frosthold_Targe =
                ITEMS.register("intermediate/frosthold_targe", FrostholdTargeItem::new);
        public static final DeferredItem<Item> Guardian_Armor =
                ITEMS.register("intermediate/guardian_armor", GuardianArmorItem::new);
        public static final DeferredItem<Item> Agate_Heart_Mirror =
                ITEMS.register("intermediate/agate_heart_mirror", AgateHeartMirrorItem::new);
        public static final DeferredItem<Item> Nettle_Gauntlet =
                ITEMS.register("intermediate/nettle_gauntlet", NettleGauntletItem::new);
        public static final DeferredItem<Item> Heaven_And_Earth_Stone =
                ITEMS.register("intermediate/heaven_and_earth_stone", HeavenAndEarthStoneItem::new);
        public static final DeferredItem<Item> Boots_Of_Fortitude =
                ITEMS.register("intermediate/boots_of_fortitude", BootsOfFortitudeItem::new);
        public static final DeferredItem<Item> Boots_Of_Resistance =
                ITEMS.register("intermediate/boots_of_resistance", BootsOfResistanceItem::new);
        public static final DeferredItem<Item> Boots_Of_Tranquility =
                ITEMS.register("intermediate/boots_of_tranquility", BootsOfTranquilityItem::new);
        public static final DeferredItem<Item> Boots_Of_The_Arcane =
                ITEMS.register("intermediate/boots_of_the_arcane", BootsOfTheArcaneItem::new);
        public static final DeferredItem<Item> Rapid_Boots =
                ITEMS.register("intermediate/rapid_boots", RapidBootsItem::new);
        public static final DeferredItem<Item> Boots_Of_Deftness =
                ITEMS.register("intermediate/boots_of_deftness", BootsOfDeftnessItem::new);
        public static final DeferredItem<Item> Guerrilla_Machete =
                ITEMS.register("intermediate/guerrilla_machete", GuerrillaMacheteItem::new);
        public static final DeferredItem<Item> Chasing_Blade =
                ITEMS.register("intermediate/chasing_blade", ChasingBladeItem::new);
        public static final DeferredItem<Item> Patrol_Axe =
                ITEMS.register("intermediate/patrol_axe", PatrolAxeItem::new);
        public static final DeferredItem<Item> Honor_Guard =
                ITEMS.register("intermediate/honor_guard", HonorGuardItem::new);
        public static final DeferredItem<Item> Extreme_Shadow =
                ITEMS.register("intermediate/extreme_shadow", ExtremeShadowItem::new);
        public static final DeferredItem<Item> Famous_Blade_Siming =
                ITEMS.register("advanced/famous_blade_siming", FamousBladeSimingItem::new);
        public static final DeferredItem<Item> Crimson_Shadow_Radiance =
                ITEMS.register("advanced/crimson_shadow_radiance", CrimsonShadowRadianceItem::new);
        public static final DeferredItem<Item> Starbreaker =
                ITEMS.register("advanced/starbreaker", StarbreakerItem::new);
        public static final DeferredItem<Item> Demonsbane =
                ITEMS.register("advanced/demonsbane", DemonsbaneItem::new);
        public static final DeferredItem<Item> Deepfrost_Siege =
                ITEMS.register("advanced/deepfrost_siege", DeepfrostSiegeItem::new);
        public static final DeferredItem<Item> Pure_Sky =
                ITEMS.register("advanced/pure_sky", PureSkyItem::new);
        public static final DeferredItem<Item> Doomsday =
                ITEMS.register("advanced/doomsday", DoomsdayItem::new);
        public static final DeferredItem<Item> Bloodweeper =
                ITEMS.register("advanced/bloodweeper", BloodweeperItem::new);
        public static final DeferredItem<Item> Eternity_Blade =
                ITEMS.register("advanced/eternity_blade", EternityBladeItem::new);
        public static final DeferredItem<Item> Master_Sword =
                ITEMS.register("advanced/master_sword", MasterSwordItem::new);
        public static final DeferredItem<Item> Sparkforged_Dagger =
                ITEMS.register("advanced/sparkforged_dagger", SparkforgedDaggerItem::new);
        public static final DeferredItem<Item> Shadow_Blade =
                ITEMS.register("advanced/shadow_blade", ShadowBladeItem::new);
        public static final DeferredItem<Item> Axe_Of_Torment =
                ITEMS.register("advanced/axe_of_torment", AxeOfTormentItem::new);
        public static final DeferredItem<Item> Fell_The_Mighty =
                ITEMS.register("advanced/fell_the_mighty", FellTheMightyItem::new);
        public static final DeferredItem<Item> Sunchaser =
                ITEMS.register("advanced/sunchaser", SunchaserItem::new);
        public static final DeferredItem<Item> Daybreaker_Of_Virtue =
                ITEMS.register("advanced/daybreaker_of_virtue", DaybreakerOfVirtueItem::new);
        public static final DeferredItem<Item> Windchaser =
                ITEMS.register("advanced/windchaser", WindchaserItem::new);
        public static final DeferredItem<Item> Shadow_Sleeve_Arrow =
                ITEMS.register("advanced/shadow_sleeve_arrow", ShadowSleeveArrowItem::new);
        public static final DeferredItem<Item> Splendor =
                ITEMS.register("advanced/splendor", SplendorItem::new);
        public static final DeferredItem<Item> Blazing_Dominator =
                ITEMS.register("advanced/blazing_dominator", BlazingDominatorItem::new);
        public static final DeferredItem<Item> Twilight_Stream =
                ITEMS.register("advanced/twilight_stream", TwilightStreamItem::new);
        public static final DeferredItem<Item> Golden_Blade =
                ITEMS.register("advanced/golden_blade", GoldenBladeItem::new);
        public static final DeferredItem<Item> Nightmares_Fang =
                ITEMS.register("advanced/nightmares_fang", NightmaresFangItem::new);
        public static final DeferredItem<Item> Holy_Grail =
                ITEMS.register("advanced/holy_grail", HolyGrailItem::new);
        public static final DeferredItem<Item> Void_Staff =
                ITEMS.register("advanced/void_staff", VoidStaffItem::new);
        public static final DeferredItem<Item> Savants_Wrath =
                ITEMS.register("advanced/savants_wrath", SavantsWrathItem::new);
        public static final DeferredItem<Item> Scepter_Of_Reverberation =
                ITEMS.register("advanced/scepter_of_reverberation", ScepterOfReverberationItem::new);
        public static final DeferredItem<Item> Mask_Of_Agony =
                ITEMS.register("advanced/mask_of_agony", MaskOfAgonyItem::new);
        public static final DeferredItem<Item> Stave_Of_Sorcery =
                ITEMS.register("advanced/stave_of_sorcery", StaveOfSorceryItem::new);
        public static final DeferredItem<Item> Prophecy_Of_Time =
                ITEMS.register("advanced/prophecy_of_time", ProphecyOfTimeItem::new);
        public static final DeferredItem<Item> Breakthrough_Robe =
                ITEMS.register("advanced/breakthrough_robe", BreakthroughRobeItem::new);
        public static final DeferredItem<Item> Tome_Of_Wisdom =
                ITEMS.register("advanced/tome_of_wisdom", TomeOfWisdomItem::new);
        public static final DeferredItem<Item> Insatiable_Tome =
                ITEMS.register("advanced/insatiable_tome", InsatiableTomeItem::new);
        public static final DeferredItem<Item> Frost_Staff =
                ITEMS.register("advanced/frost_staff", FrostStaffItem::new);
        public static final DeferredItem<Item> Spikemail =
                ITEMS.register("advanced/spikemail", SpikemailItem::new);
        public static final DeferredItem<Item> Blood_Rage =
                ITEMS.register("advanced/blood_rage", BloodRageItem::new);
        public static final DeferredItem<Item> Frost_Impact =
                ITEMS.register("advanced/frost_impact", FrostImpactItem::new);
        public static final DeferredItem<Item> Dragons_Rage =
                ITEMS.register("advanced/dragons_rage", DragonsRageItem::new);
        public static final DeferredItem<Item> Red_Lotus_Cape =
                ITEMS.register("advanced/red_lotus_cape", RedLotusCapeItem::new);
        public static final DeferredItem<Item> Overlords_Platemail =
                ITEMS.register("advanced/overlords_platemail", OverlordsPlatemailItem::new);
        public static final DeferredItem<Item> Dawnlight =
                ITEMS.register("advanced/dawnlight", DawnlightItem::new);
        public static final DeferredItem<Item> Ominous_Premonition =
                ITEMS.register("advanced/ominous_premonition", OminousPremonitionItem::new);
        public static final DeferredItem<Item> Eye_Of_The_Phoenix =
                ITEMS.register("advanced/eye_of_the_phoenix", EyeOfThePhoenixItem::new);
        public static final DeferredItem<Item> Sirens_Cloak =
                ITEMS.register("advanced/sirens_cloak", SirensCloakItem::new);
        public static final DeferredItem<Item> Glacial_Buckler =
                ITEMS.register("advanced/glacial_buckler", GlacialBucklerItem::new);
        public static final DeferredItem<Item> Sages_Sanctuary =
                ITEMS.register("advanced/sages_sanctuary", SagesSanctuaryItem::new);
        public static final DeferredItem<Item> Cuirass_Of_Savagery =
                ITEMS.register("advanced/cuirass_of_savagery", CuirassOfSavageryItem::new);
        public static final DeferredItem<Item> Longnight_Guardian =
                ITEMS.register("advanced/longnight_guardian", LongnightGuardianItem::new);
        public static final DeferredItem<Item> Ice_Mark_Grip =
                ITEMS.register("advanced/ice_mark_grip", IceMarkGripItem::new);
        public static final DeferredItem<Item> Rune_Sword =
                ITEMS.register("advanced/rune_sword", RuneSwordItem::new);
        public static final DeferredItem<Item> Greeds_Bite =
                ITEMS.register("advanced/greeds_bite", GreedsBiteItem::new);
        public static final DeferredItem<Item> Giants_Grip =
                ITEMS.register("advanced/giants_grip", GiantsGripItem::new);
        public static final DeferredItem<Item> Guardian_Redemption =
                ITEMS.register("advanced/guardian_redemption", GuardianRedemptionItem::new);
        public static final DeferredItem<Item> Guardian_Wolfsprint =
                ITEMS.register("advanced/guardian_wolfsprint", GuardianWolfsprintItem::new);
        public static final DeferredItem<Item> Guardian_Radiance =
                ITEMS.register("advanced/guardian_radiance", GuardianRadianceItem::new);
        public static final DeferredItem<Item> Crimson_Shadow_Redemption =
                ITEMS.register("advanced/crimson_shadow_redemption", CrimsonShadowRedemptionItem::new);
        public static final DeferredItem<Item> Crimson_Shadow_Wolfsprint =
                ITEMS.register("advanced/crimson_shadow_wolfsprint", CrimsonShadowWolfsprintItem::new);
        public static final DeferredItem<Item> Mortal_Reminder =
                ITEMS.register("advanced/mortal_reminder", MortalReminderItem::new);
        public static final DeferredItem<Item> Warmogs_Armor =
                ITEMS.register("advanced/warmogs_armor", WarmogsArmorItem::new);
        public static final DeferredItem<Item> Spear_Of_Shojin =
                ITEMS.register("intermediate/spear_of_shojin", SpearOfShojinItem::new);
        public static final DeferredItem<Item> Giant_Slayer =
                ITEMS.register("intermediate/giant_slayer", GiantSlayerItem::new);
        public static final DeferredItem<Item> Steraks_Gage =
                ITEMS.register("intermediate/steraks_gage", SteraksGageItem::new);
        public static final DeferredItem<Item> Steadfast_Heart =
                ITEMS.register("intermediate/steadfast_heart", SteadfastHeartItem::new);
        public static final DeferredItem<Item> Krakens_Wrath =
                ITEMS.register("intermediate/krakens_wrath", KrakensWrathItem::new);
        public static final DeferredItem<Item> Hand_Of_Justice =
                ITEMS.register("intermediate/hand_of_justice", HandOfJusticeItem::new);
        public static final DeferredItem<Item> Dragons_Claw =
                ITEMS.register("intermediate/dragons_claw", DragonsClawItem::new);
        public static final DeferredItem<Item> Bloodthirster =
                ITEMS.register("intermediate/bloodthirster", BloodthirsterItem::new);
        public static final DeferredItem<Item> Crownguard =
                ITEMS.register("intermediate/crownguard", CrownguardItem::new);
        public static final DeferredItem<Item> Protectors_Vow =
                ITEMS.register("intermediate/protectors_vow", ProtectorsVowItem::new);
        public static final DeferredItem<Item> Titans_Resolve =
                ITEMS.register("intermediate/titans_resolve", TitansResolveItem::new);
        public static final DeferredItem<Item> Radiant_Warmogs_Armor =
                ITEMS.register("advanced/radiant_warmogs_armor", RadiantWarmogsArmorItem::new);
        public static final DeferredItem<Item> Radiant_Spear_Of_Shojin =
                ITEMS.register("advanced/radiant_spear_of_shojin", RadiantSpearOfShojinItem::new);
        public static final DeferredItem<Item> Radiant_Giant_Slayer =
                ITEMS.register("advanced/radiant_giant_slayer", RadiantGiantSlayerItem::new);
        public static final DeferredItem<Item> Radiant_Steraks_Gage =
                ITEMS.register("advanced/radiant_steraks_gage", RadiantSteraksGageItem::new);
        public static final DeferredItem<Item> Radiant_Steadfast_Heart =
                ITEMS.register("advanced/radiant_steadfast_heart", RadiantSteadfastHeartItem::new);
        public static final DeferredItem<Item> Radiant_Krakens_Wrath =
                ITEMS.register("advanced/radiant_krakens_wrath", RadiantKrakensWrathItem::new);
        public static final DeferredItem<Item> Radiant_Hand_Of_Justice =
                ITEMS.register("advanced/radiant_hand_of_justice", RadiantHandOfJusticeItem::new);
        public static final DeferredItem<Item> Radiant_Dragons_Claw =
                ITEMS.register("advanced/radiant_dragons_claw", RadiantDragonsClawItem::new);
        public static final DeferredItem<Item> Radiant_Bloodthirster =
                ITEMS.register("advanced/radiant_bloodthirster", RadiantBloodthirsterItem::new);
        public static final DeferredItem<Item> Radiant_Protectors_Vow =
                ITEMS.register("advanced/radiant_protectors_vow", RadiantProtectorsVowItem::new);
        public static final DeferredItem<Item> Radiant_Titans_Resolve =
                ITEMS.register("advanced/radiant_titans_resolve", RadiantTitansResolveItem::new);
        public static final DeferredItem<Item> Talent_Core =
                ITEMS.register("basic/talent_core", TalentCoreItem::new);
        public static final DeferredItem<Item> Victory_Rush =
                ITEMS.register("advanced/victory_rush", VictoryRushItem::new);
        public static final DeferredItem<Item> Time_Distortion =
                ITEMS.register("advanced/time_distortion", TimeDistortionItem::new);
        public static final DeferredItem<Item> Gentle_But_Cruel =
                ITEMS.register("advanced/gentle_but_cruel", GentleButCruelItem::new);
        public static final DeferredItem<Item> Awaiting_System_Response =
                ITEMS.register("advanced/awaiting_system_response", AwaitingSystemResponseItem::new);
        public static final DeferredItem<Item> Leading_The_Way =
                ITEMS.register("advanced/leading_the_way", LeadingTheWayItem::new);
        public static final DeferredItem<Item> Resurgence =
                ITEMS.register("advanced/resurgence", ResurgenceItem::new);
        public static final DeferredItem<Item> Unyielding_Will =
                ITEMS.register("advanced/unyielding_will", UnyieldingWillItem::new);
        public static final DeferredItem<Item> Because_Were_Family =
                ITEMS.register("advanced/because_were_family", BecauseWereFamilyItem::new);
        public static final DeferredItem<Item> Trotter_Market =
                ITEMS.register("advanced/trotter_market", TrotterMarketItem::new);
        public static final DeferredItem<Item> Cycle_Of_Life =
                ITEMS.register("advanced/cycle_of_life", CycleOfLifeItem::new);
        public static final DeferredItem<Item> Prana_Extirpated =
                ITEMS.register("advanced/prana_extirpated", PranaExtirpatedItem::new);
        public static final DeferredItem<Item> Shuhus_Gift =
                ITEMS.register("advanced/shuhus_gift", ShuhusGiftItem::new);
        public static final DeferredItem<Item> Bleak_Breeds_Bliss =
                ITEMS.register("advanced/bleak_breeds_bliss", BleakBreedsBlissItem::new);
        public static final DeferredItem<Item> One_With_The_Sword =
            ITEMS.register("advanced/one_with_the_sword", OneWithTheSwordItem::new);
        public static final DeferredItem<Item> Gourdful_Of_Elixir =
            ITEMS.register("advanced/gourdful_of_elixir", GourdfulOfElixirItem::new);
    public static final DeferredItem<Item> Crescent_Transmigration =
            ITEMS.register("advanced/crescent_transmigration", CrescentTransmigrationItem::new);
    public static final DeferredItem<Item> Righteous_Heart =
            ITEMS.register("advanced/righteous_heart", RighteousHeartItem::new);
    public static final DeferredItem<Item> Possession =
            ITEMS.register("advanced/possession_ethereal_metaflow", PossessionItem::new);
    public static final DeferredItem<Item> Quartet_Finesse =
            ITEMS.register("advanced/quartet_finesse", QuartetFinesseItem::new);
    public static final DeferredItem<Item> Thunderhunt =
            ITEMS.register("advanced/thunderhunt", ThunderhuntItem::new);
    public static final DeferredItem<Item> Flashforge =
            ITEMS.register("advanced/flashforge", FlashforgeItem::new);
    public static final DeferredItem<Item> Mistdance_Manifest =
            ITEMS.register("advanced/mistdance_manifest", MistdanceManifestItem::new);
    public static final DeferredItem<Item> Sublime_Object =
            ITEMS.register("advanced/sublime_object", SublimeObjectItem::new);
    public static final DeferredItem<Item> Somatotypical_Helix =
            ITEMS.register("advanced/somatotypical_helix", SomatotypicalHelixItem::new);
    public static final DeferredItem<Item> Shot_Loaded_Right =
            ITEMS.register("advanced/shot_loaded_right", ShotLoadedRightItem::new);
    public static final DeferredItem<Item> Cogito_Ergo_Sum =
            ITEMS.register("advanced/cogito_ergo_sum", CogitoErgoSumItem::new);
    public static final DeferredItem<Item> Red_Herring =
            ITEMS.register("advanced/red_herring", RedHerringItem::new);
    public static final DeferredItem<Item> Loom_Of_Fates_Caprice =
            ITEMS.register("advanced/loom_of_fates_caprice", LoomOfFatesCapriceItem::new);
    public static final DeferredItem<Item> Atop_Rainleaf_Hangs_Oneness =
            ITEMS.register("advanced/atop_rainleaf_hangs_oneness", AtopRainleafHangsOnenessItem::new);
    public static final DeferredItem<Item> Tonal_Resonance =
            ITEMS.register("advanced/tonal_resonance", TonalResonanceItem::new);
    public static final DeferredItem<Item> Chrysalid_Pyronexus =
            ITEMS.register("advanced/chrysalid_pyronexus", ChrysalidPyronexusItem::new);
    public static final DeferredItem<Item> Fang_Of_Flare_Flaying =
            ITEMS.register("advanced/fang_of_flare_flaying", FangOfFlareFlayingItem::new);
    public static final DeferredItem<Item> Five_Peas_In_A_Pod =
            ITEMS.register("advanced/five_peas_in_a_pod", FivePeasInAPodItem::new);
    public static final DeferredItem<Item> Ninja_Tech_Endurance_Gauge =
            ITEMS.register("advanced/ninja_tech_endurance_gauge", NinjaTechEnduranceGaugeItem::new);
    public static final DeferredItem<Item> Fortune_Follows_Where_Virtue_Spreads =
            ITEMS.register("advanced/fortune_follows_where_virtue_spreads", FortuneFollowsItem::new);
    public static final DeferredItem<Item> The_Sorrowing_Body =
            ITEMS.register("advanced/the_sorrowing_body", SorrowingBodyItem::new);
    public static final DeferredItem<Item> Hand_Them_Over =
            ITEMS.register("advanced/hand_them_over", HandThemOverItem::new);
    public static final DeferredItem<Item> Sword_Dance_Of_The_Golden_Rose =
            ITEMS.register("advanced/sword_dance_of_the_golden_rose", SwordDanceOfTheGoldenRoseItem::new);
    public static final DeferredItem<Item> Busy_As_Tribbie =
            ITEMS.register("advanced/busy_as_tribbie", BusyAsTribbieItem::new);
    public static final DeferredItem<Item> Blood_For_Blood =
            ITEMS.register("advanced/blood_for_blood", BloodForBloodItem::new);
    public static final DeferredItem<Item> Tetrad_Wisdom_Reigns_Thrice =
            ITEMS.register("advanced/tetrad_wisdom_reigns_thrice", TetradWisdomReignsThriceItem::new);
    public static final DeferredItem<Item> The_Hospitable_Dolosian =
            ITEMS.register("advanced/the_hospitable_dolosian", TheHospitableDolosianItem::new);
    public static final DeferredItem<Item> Desolation_Across_Palms =
            ITEMS.register("advanced/desolation_across_palms", DesolationAcrossPalmsItem::new);
    public static final DeferredItem<Item> First_Light_Heals_The_World =
            ITEMS.register("advanced/first_light_heals_the_world", FirstLightHealsTheWorldItem::new);
    public static final DeferredItem<Item> The_Sirens_Sing =
            ITEMS.register("advanced/the_sirens_sing", TheSirensSingItem::new);
    public static final DeferredItem<Item> Ave_Imperator =
            ITEMS.register("advanced/ave_imperator", AveImperatorItem::new);
    public static final DeferredItem<Item> With_Me_This_Night =
            ITEMS.register("advanced/with_me_this_night", WithMeThisNightItem::new);
    public static final DeferredItem<Item> Of_Virtue_Forms_Unfold =
            ITEMS.register("advanced/of_virtue_forms_unfold", OfVirtueFormsUnfoldItem::new);
    public static final DeferredItem<Item> Pyric_Corpus =
            ITEMS.register("advanced/pyric_corpus", PyricCorpusItem::new);
    public static final DeferredItem<Item> Almighty_Companion =
            ITEMS.register("advanced/almighty_companion", AlmightyCompanionItem::new);

    public static final DeferredItem<Item> Hearts_Gather_As_One =
            ITEMS.register("advanced/hearts_gather_as_one", HeartsGatherAsOneItem::new);
    public static final DeferredItem<Item> Dragon_Reactor_Core =
            ITEMS.register("advanced/dragon_reactor_core", DragonReactorCoreItem::new);
    public static final DeferredItem<Item> Minds_Eye_True =
            ITEMS.register("advanced/minds_eye_true", MindsEyeTrueItem::new);
    public static final DeferredItem<Item> Gem_Magecraft =
            ITEMS.register("advanced/gem_magecraft", GemMagecraftItem::new);
    public static final DeferredItem<Item> Amuse_Me_To_The_Fullest =
            ITEMS.register("advanced/amuse_me_to_the_fullest", AmuseMeItem::new);
    public static final DeferredItem<Item> Who_Is_Afraid_Of_Constance =
            ITEMS.register("advanced/who_is_afraid_of_constance", WhoIsAfraidItem::new);
    public static final DeferredItem<Item> Sleight_Of_Sparx_Hand =
            ITEMS.register("advanced/sleight_of_sparx_hand", SleightOfSparxHandItem::new);
    public static final DeferredItem<Item> Behold_Wherever_Light_Unfolds =
            ITEMS.register("advanced/behold_wherever_light_unfolds", BeholdWhereverLightItem::new);
    public static final DeferredItem<Item> Rancor_Enmity_Reprisal =
            ITEMS.register("advanced/rancor_enmity_reprisal", RancorItem::new);
    public static final DeferredItem<Item> Youth_Halcyon_Evermore =
            ITEMS.register("advanced/youth_halcyon_evermore", YouthHalcyonItem::new);
    public static final DeferredItem<Item> Carry_Win =
            ITEMS.register("advanced/carry_win", CarryWinItem::new);
    public static final DeferredItem<Item> Karma_Due =
            ITEMS.register("advanced/karma_due", KarmaDueItem::new);
    public static final DeferredItem<Item> Of_Fire_And_Far_Faring =
            ITEMS.register("advanced/of_fire_and_far_faring", FireFarFaringItem::new);
    public static final DeferredItem<Item> Wings_Heed_No_Borders =
            ITEMS.register("advanced/wings_heed_no_borders", WingsItem::new);
    public static final DeferredItem<Item> Ante_Up_The_Abyss =
            ITEMS.register("advanced/ante_up_the_abyss", AnteUpItem::new);
    public static final DeferredItem<Item> Grow_Grace_From_Grit =
            ITEMS.register("advanced/grow_grace_from_grit", GrowGraceItem::new);
    public static final DeferredItem<Item> Wonders_Them =
            ITEMS.register("advanced/wonders_them", WondersThemItem::new);
    public static final DeferredItem<Item> Iron_Armor_Repair_Kit =
            ITEMS.register("items/iron_armor_repair_kit", () -> new com.xiaoleikt.chimera.items.IronArmorRepairKitItem(900, "tooltip.chimera.repair_kit", 20));

    public static final DeferredItem<Item> Golden_Armor_Repair_Kit =
            ITEMS.register("items/golden_armor_repair_kit", () -> new com.xiaoleikt.chimera.items.IronArmorRepairKitItem(1400, "tooltip.chimera.repair_kit_gold", 40));

    public static final DeferredItem<Item> Diamond_Armor_Repair_Kit =
            ITEMS.register("items/diamond_armor_repair_kit", () -> new com.xiaoleikt.chimera.items.IronArmorRepairKitItem(1900, "tooltip.chimera.repair_kit_diamond", 80));

    public static final DeferredItem<Item> Netherite_Armor_Repair_Kit =
            ITEMS.register("items/netherite_armor_repair_kit", () -> new com.xiaoleikt.chimera.items.IronArmorRepairKitItem(2100, "tooltip.chimera.repair_kit_netherite", 160));

        public static void register(IEventBus eventBus) {
            ITEMS.register(eventBus);
        }
    }



