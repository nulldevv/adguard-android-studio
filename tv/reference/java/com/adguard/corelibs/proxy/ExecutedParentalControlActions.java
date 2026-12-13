package com.adguard.corelibs.proxy;

import java.util.EnumSet;

/* JADX INFO: loaded from: classes.dex */
public enum ExecutedParentalControlActions {
    NONE(0),
    BLOCKED(1),
    MODIFIED_BY_SAFE_SEARCH(2),
    EXECUTABLE_DOWNLOAD_BLOCKED(4),
    CHECKED_BY_PARENTAL_CONTROL(8);

    private final int rawValue;

    ExecutedParentalControlActions(int i9) {
        this.rawValue = i9;
    }

    public static EnumSet<ExecutedParentalControlActions> toEnumSet(int i9) {
        EnumSet<ExecutedParentalControlActions> enumSetNoneOf = EnumSet.noneOf(ExecutedParentalControlActions.class);
        for (ExecutedParentalControlActions executedParentalControlActions : values()) {
            int i10 = executedParentalControlActions.rawValue;
            if (i10 != 0 && (i10 & i9) != 0) {
                enumSetNoneOf.add(executedParentalControlActions);
            }
        }
        return enumSetNoneOf;
    }
}
