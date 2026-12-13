package com.adguard.corelibs.proxy;

import java.util.EnumSet;

/* JADX INFO: loaded from: classes2.dex */
public enum ExecutedParentalControlActions {
    NONE(0),
    BLOCKED(1),
    MODIFIED_BY_SAFE_SEARCH(2),
    EXECUTABLE_DOWNLOAD_BLOCKED(4),
    CHECKED_BY_PARENTAL_CONTROL(8);

    private final int rawValue;

    ExecutedParentalControlActions(int i10) {
        this.rawValue = i10;
    }

    public static EnumSet<ExecutedParentalControlActions> toEnumSet(int i10) {
        EnumSet<ExecutedParentalControlActions> enumSetNoneOf = EnumSet.noneOf(ExecutedParentalControlActions.class);
        for (ExecutedParentalControlActions executedParentalControlActions : values()) {
            int i11 = executedParentalControlActions.rawValue;
            if (i11 != 0 && (i11 & i10) != 0) {
                enumSetNoneOf.add(executedParentalControlActions);
            }
        }
        return enumSetNoneOf;
    }
}
