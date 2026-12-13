package com.adguard.corelibs.tcpip;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum ConnectionRequestResultType {
    REJECT(1),
    REDIRECT(2),
    BYPASS(3),
    DROP(4),
    UNREACHABLE(5),
    UNREACHABLE_PROHIBITED(6);

    private static final Map<Integer, ConnectionRequestResultType> valueByCode = new HashMap();
    private final int code;

    static {
        for (ConnectionRequestResultType connectionRequestResultType : values()) {
            valueByCode.put(Integer.valueOf(connectionRequestResultType.code), connectionRequestResultType);
        }
    }

    ConnectionRequestResultType(int i10) {
        this.code = i10;
    }

    public static ConnectionRequestResultType getByCode(int i10) {
        return valueByCode.get(Integer.valueOf(i10));
    }

    public int getCode() {
        return this.code;
    }
}
