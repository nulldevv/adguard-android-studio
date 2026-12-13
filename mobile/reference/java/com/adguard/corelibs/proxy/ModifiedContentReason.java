package com.adguard.corelibs.proxy;

import java.util.EnumSet;

/* JADX INFO: loaded from: classes2.dex */
public enum ModifiedContentReason {
    NONE(0),
    REPLACE_RULE(1),
    HTML_ELEM_REMOVED(2),
    COSMETIC_RULE(4),
    HLS_RULE(8),
    JSONPRUNE_RULE(16),
    XMLPRUNE_RULE(32),
    SERVICE_WORKER_INJECT(64);

    private final int rawValue;

    ModifiedContentReason(int i10) {
        this.rawValue = i10;
    }

    public static EnumSet<ModifiedContentReason> toEnumSet(int i10) {
        EnumSet<ModifiedContentReason> enumSetNoneOf = EnumSet.noneOf(ModifiedContentReason.class);
        for (ModifiedContentReason modifiedContentReason : values()) {
            int i11 = modifiedContentReason.rawValue;
            if (i11 != 0 && (i11 & i10) != 0) {
                enumSetNoneOf.add(modifiedContentReason);
            }
        }
        return enumSetNoneOf;
    }
}
