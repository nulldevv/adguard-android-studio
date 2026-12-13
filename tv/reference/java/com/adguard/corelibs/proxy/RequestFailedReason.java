package com.adguard.corelibs.proxy;

import java.util.EnumSet;

/* JADX INFO: loaded from: classes.dex */
public enum RequestFailedReason {
    NONE(0),
    UNKNOWN_CA(1),
    CLIENT_CERT(2),
    LOCAL_TLS_ERROR(4),
    REMOTE_TLS_ERROR(8);

    private final int rawValue;

    RequestFailedReason(int i9) {
        this.rawValue = i9;
    }

    public static EnumSet<RequestFailedReason> toEnumSet(int i9) {
        EnumSet<RequestFailedReason> enumSetNoneOf = EnumSet.noneOf(RequestFailedReason.class);
        for (RequestFailedReason requestFailedReason : values()) {
            int i10 = requestFailedReason.rawValue;
            if (i10 != 0 && (i10 & i9) != 0) {
                enumSetNoneOf.add(requestFailedReason);
            }
        }
        return enumSetNoneOf;
    }
}
