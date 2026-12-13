package com.adguard.corelibs.proxy;

import java.util.EnumSet;

/* JADX INFO: loaded from: classes.dex */
public enum RequestBlockedReason {
    NONE(0),
    RULE(1),
    NETWORK_RULE(2),
    ESTABLISHED_QUIC(4),
    HTTP3_DISABLED(8),
    APP_REJECTED(16);

    private final int rawValue;

    RequestBlockedReason(int i9) {
        this.rawValue = i9;
    }

    public static EnumSet<RequestBlockedReason> toEnumSet(int i9) {
        EnumSet<RequestBlockedReason> enumSetNoneOf = EnumSet.noneOf(RequestBlockedReason.class);
        for (RequestBlockedReason requestBlockedReason : values()) {
            int i10 = requestBlockedReason.rawValue;
            if (i10 != 0 && (i10 & i9) != 0) {
                enumSetNoneOf.add(requestBlockedReason);
            }
        }
        return enumSetNoneOf;
    }
}
