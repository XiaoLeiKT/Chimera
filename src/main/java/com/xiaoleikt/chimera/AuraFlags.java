package com.xiaoleikt.chimera;

/** 光环类加成标记位（位掩码），服务端 → 客户端同步 */
public final class AuraFlags {

    /** 与祂共演：好活当赏期间暴击伤害 +40% */
    public static final int WONDERS_CRIT_DAMAGE = 1;
    /** 吞纳沙砾：好活当赏期间攻击额外 40% */
    public static final int GRIT_BONUS_ATTACK = 1 << 1;
    /** 吞纳沙砾：好活当赏期间低血量减伤 30% */
    public static final int GRIT_DAMAGE_REDUCE = 1 << 2;

    private AuraFlags() {
    }
}