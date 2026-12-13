package com.adguard.corelibs.logger;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public enum NativeLoggerLogLevel {
    ERROR(0),
    WARN(1),
    INFO(2),
    DEBUG(3),
    TRACE(4);

    private static final Map<Integer, NativeLoggerLogLevel> map = new HashMap();
    private final int code;

    static {
        for (NativeLoggerLogLevel nativeLoggerLogLevel : values()) {
            map.put(Integer.valueOf(nativeLoggerLogLevel.code), nativeLoggerLogLevel);
        }
    }

    NativeLoggerLogLevel(int i9) {
        this.code = i9;
    }

    public static NativeLoggerLogLevel getByCode(int i9) {
        NativeLoggerLogLevel nativeLoggerLogLevel = map.get(Integer.valueOf(i9));
        if (nativeLoggerLogLevel != null) {
            return nativeLoggerLogLevel;
        }
        throw new IllegalArgumentException("Invalid log level code " + i9);
    }

    public int getCode() {
        return this.code;
    }
}
