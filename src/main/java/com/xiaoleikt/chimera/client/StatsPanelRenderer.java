package com.xiaoleikt.chimera.client;

import com.xiaoleikt.chimera.Chimera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;

/** 按 I 打开的数据面板：显示在物品栏左侧，配色与原版物品栏一致 */
@EventBusSubscriber(modid = Chimera.MOD_ID, value = Dist.CLIENT)
public class StatsPanelRenderer {

    private static final int PANEL_WIDTH = 132;
    private static final int LINE_HEIGHT = 12;

    private static boolean visible = false;

    public static boolean isVisible() {
        return visible;
    }

    public static void toggle() {
        visible = !visible;
    }

    public static void show() {
        visible = true;
    }

    public static void hide() {
        visible = false;
    }

    /** 物品栏打开时按 I 也能开关面板 */
    @SubscribeEvent
    public static void onScreenKey(ScreenEvent.KeyPressed.Pre event) {
        if (!(event.getScreen() instanceof InventoryScreen)) return;

        var key = ModKeyBindings.STATS_KEY.getKey();
        if (key.getType() != com.mojang.blaze3d.platform.InputConstants.Type.KEYSYM) return;
        if (event.getKeyCode() != key.getValue()) return;

        toggle();
        event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onScreenRender(ScreenEvent.Render.Post event) {
        if (!visible) return;
        if (!(event.getScreen() instanceof InventoryScreen screen)) return;

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) return;

        // 原版物品栏 GUI 尺寸 176x166，居中显示
        int guiLeft = (screen.width - 176) / 2;
        int guiTop = (screen.height - 166) / 2;

        int panelX = guiLeft - PANEL_WIDTH - 4;
        int panelY = guiTop;

        int lines = 11;
        // 标题 1 行 + 10 行数值，底部留白
        int panelHeight = (lines + 1) * LINE_HEIGHT + 12;

        if (panelX < 2) {                       // 屏幕太窄时放到右侧
            panelX = guiLeft + 176 + 4;
        }

        GuiGraphics graphics = event.getGuiGraphics();

        // 原版风格底
        graphics.fill(panelX, panelY, panelX + PANEL_WIDTH, panelY + panelHeight, 0xFFC6C6C6);
        // 外框：上左亮、下右暗
        graphics.fill(panelX, panelY, panelX + PANEL_WIDTH, panelY + 1, 0xFFFFFFFF);
        graphics.fill(panelX, panelY, panelX + 1, panelY + panelHeight, 0xFFFFFFFF);
        graphics.fill(panelX, panelY + panelHeight - 1, panelX + PANEL_WIDTH, panelY + panelHeight, 0xFF555555);
        graphics.fill(panelX + PANEL_WIDTH - 1, panelY, panelX + PANEL_WIDTH, panelY + panelHeight, 0xFF555555);

        int textX = panelX + 6;
        int textY = panelY + 6;

        graphics.drawString(mc.font, Component.translatable("stats.chimera.title"), textX, textY, 0xFF404040, false);

        // 右上角：面板开关提示（键名跟随实际键位）
        String keyName = ModKeyBindings.STATS_KEY.getTranslatedKeyMessage().getString();
        String hint = Component.translatable("stats.chimera.hint", keyName).getString();
        graphics.drawString(mc.font, hint,
                panelX + PANEL_WIDTH - mc.font.width(hint) - 4, panelY + 4,
                0xFF707070, false);

        textY += LINE_HEIGHT;

        float health = player.getHealth();
        float maxHealth = player.getMaxHealth();
        float armor = (float) player.getAttributeValue(Attributes.ARMOR);
        float toughness = (float) player.getAttributeValue(Attributes.ARMOR_TOUGHNESS);
        float speed = (float) player.getAttributeValue(Attributes.MOVEMENT_SPEED);
        float attack = (float) player.getAttributeValue(Attributes.ATTACK_DAMAGE);
        float attackSpeed = (float) player.getAttributeValue(Attributes.ATTACK_SPEED);
        float knockbackResistance = (float) player.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE);
        float luck = (float) player.getAttributeValue(Attributes.LUCK);

        float critChance = Chimera.getCritChance(player);
        float critDamage = Chimera.getCritDamageMultiplier(player, critChance);
        float lifesteal = Chimera.getLifesteal(player);

        drawLine(graphics, mc, textX, textY, "stats.chimera.health",
                String.format("%.1f / %.1f", health, maxHealth));
        textY += LINE_HEIGHT;

        drawLine(graphics, mc, textX, textY, "stats.chimera.armor",
                String.format("%.1f", armor));
        textY += LINE_HEIGHT;

        drawLine(graphics, mc, textX, textY, "stats.chimera.toughness",
                String.format("%.1f", toughness));
        textY += LINE_HEIGHT;

        drawLine(graphics, mc, textX, textY, "stats.chimera.speed",
                String.format("%.3f", speed));
        textY += LINE_HEIGHT;

        drawLine(graphics, mc, textX, textY, "stats.chimera.attack",
                String.format("%.1f", attack));
        textY += LINE_HEIGHT;

        drawLine(graphics, mc, textX, textY, "stats.chimera.attack_speed",
                String.format("%.2f", attackSpeed));
        textY += LINE_HEIGHT;

        drawLine(graphics, mc, textX, textY, "stats.chimera.crit_chance",
                String.format("%.1f%%", critChance * 100.0f));
        textY += LINE_HEIGHT;

        drawLine(graphics, mc, textX, textY, "stats.chimera.crit_damage",
                String.format("%.0f%%", critDamage * 100.0f));
        textY += LINE_HEIGHT;

        drawLine(graphics, mc, textX, textY, "stats.chimera.lifesteal",
                String.format("%.1f%%", lifesteal * 100.0f));
        textY += LINE_HEIGHT;

        drawLine(graphics, mc, textX, textY, "stats.chimera.knockback_resistance",
                String.format("%.0f%%", knockbackResistance * 100.0f));
        textY += LINE_HEIGHT;

        drawLine(graphics, mc, textX, textY, "stats.chimera.luck",
                String.format("%.0f", luck));
    }

    private static void drawLine(GuiGraphics graphics, Minecraft mc,
                                 int x, int y, String labelKey, String value) {
        String label = Component.translatable(labelKey).getString() + "：" + value;
        graphics.drawString(mc.font, label, x, y, 0xFF404040, false);
    }
}
