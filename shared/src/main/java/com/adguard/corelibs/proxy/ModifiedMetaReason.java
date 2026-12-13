package com.adguard.corelibs.proxy;

import java.util.EnumSet;

public enum ModifiedMetaReason {
    NONE(0),
    CSP_RULE(1),
    COOKIE_RULE(2),
    STEALTHMODE(4),
    PARENTAL_CONTROL(8),
    REMOVEHEADER_RULE(16),
    REMOVEPARAM_RULE(32),
    PERMISSIONS_RULE(64),
    REFERRERPOLICY_RULE(128),
    URLTRANSFORM_RULE(256);

    private final int rawValue;

    ModifiedMetaReason(int i) {
        this.rawValue = i;
    }

    public static EnumSet<ModifiedMetaReason> toEnumSet(int i) {
        EnumSet<ModifiedMetaReason> enumSetNoneOf = EnumSet.noneOf(ModifiedMetaReason.class);
        for (ModifiedMetaReason modifiedMetaReason : values()) {
            int i2 = modifiedMetaReason.rawValue;
            if (i2 != 0 && (i2 & i) != 0) {
                enumSetNoneOf.add(modifiedMetaReason);
            }
        }
        return enumSetNoneOf;
    }
}
