package com.xiaoleikt.chimera;

import net.minecraft.world.level.GameRules;

public class ModGameRules {
    public static final GameRules.Key<GameRules.BooleanValue> CHIMERA_FRIENDLY_FIRE =
            GameRules.register(
                    "chimeraFriendlyFire",
                    GameRules.Category.MISC,
                    GameRules.BooleanValue.create(false)
            );

    /** 在模组构造函数里调用一次，确保类加载 + 规则注册 */
    public static void bootstrap() {
        // 空方法 —— 只要被调用，静态初始化块就会执行
    }
}