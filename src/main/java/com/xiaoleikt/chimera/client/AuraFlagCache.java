package com.xiaoleikt.chimera.client;

import com.xiaoleikt.chimera.AuraFlags;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** 客户端缓存：其他玩家给予的"光环类"加成标记（位掩码） */
public final class AuraFlagCache {



    private static final Map<Integer, Integer> FLAGS = new ConcurrentHashMap<>();

    private AuraFlagCache() {
    }

    public static void set(int entityId, int flags) {
        if (flags == 0) {
            FLAGS.remove(entityId);
        } else {
            FLAGS.put(entityId, flags);
        }
    }

    public static boolean has(int entityId, int flag) {
        int value = FLAGS.getOrDefault(entityId, 0);
        return (value & flag) != 0;
    }

    public static void clearAll() {
        FLAGS.clear();
    }
}
