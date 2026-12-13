package com.adguard.corelibs.network;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public enum Protocol {
    TCP(0),
    UDP(1),
    STUN_TURN(2),
    GQUIC(3),
    TLS(4),
    HTTP1(5),
    HTTP2(6),
    IQUIC(7),
    HTTP3(8);

    private static final Map<Integer, Protocol> map = new HashMap();
    private final int code;

    static {
        for (Protocol protocol : values()) {
            map.put(Integer.valueOf(protocol.code), protocol);
        }
    }

    Protocol(int i9) {
        this.code = i9;
    }

    public static Protocol getByCode(int i9) {
        Protocol protocol = map.get(Integer.valueOf(i9));
        if (protocol != null) {
            return protocol;
        }
        throw new IllegalArgumentException("Invalid protocol code " + i9);
    }

    public int getCode() {
        return this.code;
    }
}
