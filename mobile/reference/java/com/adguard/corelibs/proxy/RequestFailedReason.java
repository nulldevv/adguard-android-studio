package com.adguard.corelibs.proxy;

import java.util.EnumSet;

/* JADX INFO: loaded from: classes2.dex */
public enum RequestFailedReason {
    NONE(0),
    UNKNOWN_CA(1),
    CLIENT_CERT(2),
    LOCAL_TLS_ERROR(4),
    REMOTE_TLS_ERROR(8);

    private final int rawValue;

    RequestFailedReason(int i10) {
        this.rawValue = i10;
    }

    public static EnumSet<RequestFailedReason> toEnumSet(int i10) {
        EnumSet<RequestFailedReason> enumSetNoneOf = EnumSet.noneOf(RequestFailedReason.class);
        for (RequestFailedReason requestFailedReason : values()) {
            int i11 = requestFailedReason.rawValue;
            if (i11 != 0 && (i11 & i10) != 0) {
                enumSetNoneOf.add(requestFailedReason);
            }
        }
        return enumSetNoneOf;
    }
}
