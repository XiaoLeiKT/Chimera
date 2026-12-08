package com.xiaoleikt.chimera.items;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

import java.util.List;

/**
 * 铁护甲维修包：长按右键持续使用。
 * 每秒：消耗 20 点自身耐久，修复身上耐久百分比最低的护甲 20 点耐久。
 */
public class IronArmorRepairKitItem extends Item {

    private static final int DURABILITY_COST = 20;

    private final String tooltipPrefix;
    private final int repairAmount;

    public IronArmorRepairKitItem(int durability, String tooltipPrefix, int repairAmount) {
        super(new Item.Properties().durability(durability));
        this.tooltipPrefix = tooltipPrefix;
        this.repairAmount = repairAmount;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.BOW;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 72000;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        // 没有可修复的护甲时不启动
        if (findLowestArmor(player) == null) {
            return InteractionResultHolder.fail(stack);
        }

        player.startUsingItem(hand);
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public void onUseTick(Level level, LivingEntity living, ItemStack stack, int remainingUseDuration) {
        if (level.isClientSide()) return;
        if (!(living instanceof Player player)) return;

        int used = getUseDuration(stack, living) - remainingUseDuration;
        if (used <= 0 || used % 20 != 0) return;

        ItemStack target = findLowestArmor(player);
        if (target == null) {
            player.stopUsingItem();
            return;
        }

        // 修复护甲
        int damage = target.getDamageValue();
        int repaired = Math.min(repairAmount, damage);
        target.setDamageValue(damage - repaired);

        // 按实际修复量消耗耐久（不浪费）
        stack.hurtAndBreak(Math.max(1, repaired), player,
                player.getUsedItemHand() == InteractionHand.MAIN_HAND
                        ? net.minecraft.world.entity.EquipmentSlot.MAINHAND
                        : net.minecraft.world.entity.EquipmentSlot.OFFHAND);

        // 音效
        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.ARMOR_EQUIP_GENERIC,
                SoundSource.PLAYERS, 1.0f, 1.0f);

        // 维修包用完或没有可修护甲 → 停止
        if (stack.getDamageValue() >= stack.getMaxDamage() - 1) {
            player.stopUsingItem();
            return;
        }

        if (findLowestArmor(player) == null) {
            player.stopUsingItem();
        }
    }

    /** 找耐久百分比最低、且未满耐久的护甲 */
    private static ItemStack findLowestArmor(Player player) {
        Inventory inventory = player.getInventory();
        ItemStack best = null;
        double bestRatio = 2.0;

        for (ItemStack armor : inventory.armor) {
            if (armor.isEmpty()) continue;
            if (!armor.isDamageableItem()) continue;

            int max = armor.getMaxDamage();
            if (max <= 0) continue;

            int damage = armor.getDamageValue();
            if (damage <= 0) continue;

            double ratio = (double) damage / (double) max;
            if (ratio < bestRatio) {
                bestRatio = ratio;
                best = armor;
            }
        }

        return best;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable(tooltipPrefix + ".desc1").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable(tooltipPrefix + ".desc2").withStyle(ChatFormatting.GRAY));
        int remaining = stack.getMaxDamage() - stack.getDamageValue();
        tooltip.add(Component.translatable(tooltipPrefix + ".desc3",
                remaining, stack.getMaxDamage()).withStyle(ChatFormatting.DARK_GREEN));

        super.appendHoverText(stack, context, tooltip, flag);
    }
}
