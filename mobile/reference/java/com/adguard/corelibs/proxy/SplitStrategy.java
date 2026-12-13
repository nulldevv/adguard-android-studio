package com.adguard.corelibs.proxy;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum SplitStrategy {
    TCP_FIXED(0),
    FIXED(1),
    SNI_START(2),
    SNI_END(3),
    SNI_MIDDLE(4),
    SNI_RANDOM(5);

    private static final Map<Integer, SplitStrategy> map = new HashMap();
    private final int code;

    static {
        for (SplitStrategy splitStrategy : values()) {
            map.put(Integer.valueOf(splitStrategy.code), splitStrategy);
        }
    }

    SplitStrategy(int i10) {
        this.code = i10;
    }

    public static SplitStrategy fromCode(int i10) {
        return map.getOrDefault(Integer.valueOf(i10), TCP_FIXED);
    }

    public int getCode() {
        return this.code;
    }
}
