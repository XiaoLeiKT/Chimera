package com.xiaoleikt.chimera.client;

import com.xiaoleikt.chimera.Chimera;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

import java.util.List;

/** 让饰品文本里的键位提示跟随实际键位设置 */
@EventBusSubscriber(modid = Chimera.MOD_ID, value = Dist.CLIENT)
public class KeyHintTooltips {

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        List<Component> lines = event.getToolTip();

        String cKey = ModKeyBindings.DEBT_COLLECTOR_KEY.getTranslatedKeyMessage().getString();
        String xKey = ModKeyBindings.SLAYER_KEY.getTranslatedKeyMessage().getString();
        String pKey = ModKeyBindings.SKILL_KEY.getTranslatedKeyMessage().getString();

        for (int i = 0; i < lines.size(); i++) {
            Component line = lines.get(i);
            String text = line.getString();

            String replaced = text
                    .replace("C键", cKey + "键")
                    .replace("X键", xKey + "键")
                    .replace("P键", pKey + "键")
                    .replace("Hold C and right-click", "Hold " + cKey + " and right-click")
                    .replace("Hold C + right-click", "Hold " + cKey + " + right-click")
                    .replace("Hold X and right-click", "Hold " + xKey + " and right-click")
                    .replace("Hold X + right-click", "Hold " + xKey + " + right-click")
                    .replace("Hold P and right-click", "Hold " + pKey + " and right-click");

            if (!replaced.equals(text)) {
                MutableComponent rebuilt = Component.literal(replaced).withStyle(line.getStyle());
                lines.set(i, rebuilt);
            }
        }
    }
}
