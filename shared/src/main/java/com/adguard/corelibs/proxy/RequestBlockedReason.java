package com.adguard.corelibs.proxy;

import java.util.EnumSet;

public enum RequestBlockedReason {
    NONE(0),
    RULE(1),
    NETWORK_RULE(2),
    ESTABLISHED_QUIC(4),
    HTTP3_DISABLED(8),
    APP_REJECTED(16);

    private final int rawValue;

    RequestBlockedReason(int i) {
        this.rawValue = i;
    }

    public static EnumSet<RequestBlockedReason> toEnumSet(int i) {
        EnumSet<RequestBlockedReason> enumSetNoneOf = EnumSet.noneOf(RequestBlockedReason.class);
        for (RequestBlockedReason requestBlockedReason : values()) {
            int i2 = requestBlockedReason.rawValue;
            if (i2 != 0 && (i2 & i) != 0) {
                enumSetNoneOf.add(requestBlockedReason);
            }
        }
        return enumSetNoneOf;
    }
}
