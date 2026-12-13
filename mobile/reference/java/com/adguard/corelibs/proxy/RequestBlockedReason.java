package com.adguard.corelibs.proxy;

import java.util.EnumSet;

/* JADX INFO: loaded from: classes2.dex */
public enum RequestBlockedReason {
    NONE(0),
    RULE(1),
    NETWORK_RULE(2),
    ESTABLISHED_QUIC(4),
    HTTP3_DISABLED(8),
    APP_REJECTED(16);

    private final int rawValue;

    RequestBlockedReason(int i10) {
        this.rawValue = i10;
    }

    public static EnumSet<RequestBlockedReason> toEnumSet(int i10) {
        EnumSet<RequestBlockedReason> enumSetNoneOf = EnumSet.noneOf(RequestBlockedReason.class);
        for (RequestBlockedReason requestBlockedReason : values()) {
            int i11 = requestBlockedReason.rawValue;
            if (i11 != 0 && (i11 & i10) != 0) {
                enumSetNoneOf.add(requestBlockedReason);
            }
        }
        return enumSetNoneOf;
    }
}
