package com.adguard.corelibs.proxy;

import java.util.EnumSet;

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

    ModifiedContentReason(int i) {
        this.rawValue = i;
    }

    public static EnumSet<ModifiedContentReason> toEnumSet(int i) {
        EnumSet<ModifiedContentReason> enumSetNoneOf = EnumSet.noneOf(ModifiedContentReason.class);
        for (ModifiedContentReason modifiedContentReason : values()) {
            int i2 = modifiedContentReason.rawValue;
            if (i2 != 0 && (i2 & i) != 0) {
                enumSetNoneOf.add(modifiedContentReason);
            }
        }
        return enumSetNoneOf;
    }
}
