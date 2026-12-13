package com.adguard.corelibs.logger;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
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

    NativeLoggerLogLevel(int i10) {
        this.code = i10;
    }

    public static NativeLoggerLogLevel getByCode(int i10) {
        NativeLoggerLogLevel nativeLoggerLogLevel = map.get(Integer.valueOf(i10));
        if (nativeLoggerLogLevel != null) {
            return nativeLoggerLogLevel;
        }
        throw new IllegalArgumentException("Invalid log level code " + i10);
    }

    public int getCode() {
        return this.code;
    }
}
