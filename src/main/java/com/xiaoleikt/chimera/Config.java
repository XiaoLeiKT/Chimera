package com.xiaoleikt.chimera;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    /** 是否在 HUD 显示本模组施加的所有状态效果图标 */
    public static final ModConfigSpec.BooleanValue SHOW_ALL_EFFECTS = BUILDER
            .comment("Show icons for all Chimera mob effects on the HUD (default: false)")
            .define("showAllEffects", false);

    static final ModConfigSpec SPEC = BUILDER.build();
}
