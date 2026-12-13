package com.adguard.corelibs.proxy;

import java.util.EnumSet;

public enum RequestFailedReason {
    NONE(0),
    UNKNOWN_CA(1),
    CLIENT_CERT(2),
    LOCAL_TLS_ERROR(4),
    REMOTE_TLS_ERROR(8);

    private final int rawValue;

    RequestFailedReason(int i) {
        this.rawValue = i;
    }

    public static EnumSet<RequestFailedReason> toEnumSet(int i) {
        EnumSet<RequestFailedReason> enumSetNoneOf = EnumSet.noneOf(RequestFailedReason.class);
        for (RequestFailedReason requestFailedReason : values()) {
            int i2 = requestFailedReason.rawValue;
            if (i2 != 0 && (i2 & i) != 0) {
                enumSetNoneOf.add(requestFailedReason);
            }
        }
        return enumSetNoneOf;
    }
}
