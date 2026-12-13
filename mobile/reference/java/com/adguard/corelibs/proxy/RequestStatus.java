package com.adguard.corelibs.proxy;

import java.util.EnumSet;

/* JADX INFO: loaded from: classes2.dex */
public enum RequestStatus {
    NONE(0),
    MODIFIED_META(1),
    MODIFIED_CONTENT(2),
    ALLOWED(4),
    BLOCKED(8),
    FAILED(16);

    private final int rawValue;

    RequestStatus(int i10) {
        this.rawValue = i10;
    }

    public static RequestStatus exactStatus(int i10) {
        for (RequestStatus requestStatus : values()) {
            if (i10 == requestStatus.rawValue) {
                return requestStatus;
            }
        }
        return NONE;
    }

    public static EnumSet<RequestStatus> toEnumSet(int i10) {
        EnumSet<RequestStatus> enumSetNoneOf = EnumSet.noneOf(RequestStatus.class);
        for (RequestStatus requestStatus : values()) {
            int i11 = requestStatus.rawValue;
            if (i11 != 0 && (i11 & i10) != 0) {
                enumSetNoneOf.add(requestStatus);
            }
        }
        return enumSetNoneOf;
    }

    public int getRawValue() {
        return this.rawValue;
    }
}
