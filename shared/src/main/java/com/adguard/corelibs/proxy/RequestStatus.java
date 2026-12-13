package com.adguard.corelibs.proxy;

import java.util.EnumSet;

public enum RequestStatus {
    NONE(0),
    MODIFIED_META(1),
    MODIFIED_CONTENT(2),
    ALLOWED(4),
    BLOCKED(8),
    FAILED(16);

    private final int rawValue;

    RequestStatus(int i) {
        this.rawValue = i;
    }

    public static RequestStatus exactStatus(int i) {
        for (RequestStatus requestStatus : values()) {
            if (i == requestStatus.rawValue) {
                return requestStatus;
            }
        }
        return NONE;
    }

    public static EnumSet<RequestStatus> toEnumSet(int i) {
        EnumSet<RequestStatus> enumSetNoneOf = EnumSet.noneOf(RequestStatus.class);
        for (RequestStatus requestStatus : values()) {
            int i2 = requestStatus.rawValue;
            if (i2 != 0 && (i2 & i) != 0) {
                enumSetNoneOf.add(requestStatus);
            }
        }
        return enumSetNoneOf;
    }

    public int getRawValue() {
        return this.rawValue;
    }
}
