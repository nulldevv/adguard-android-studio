package com.adguard.android.ui.fragment.protection.firewall;

import I2.W$c;

/** QuickActionsFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class QuickActionsFragment$f {
    private QuickActionsFragment$f() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[W$c.values().length];

        try {
            caseByOrdinal[W$c.HasNoAccessToWiFiDueToGlobalRule.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[W$c.HasNoAccessToCellularDueToGlobalRule.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[W$c.HasAccessToWiFiDueToGlobalRule.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[W$c.HasAccessToCellularDueToGlobalRule.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[W$c.HasNoAccessToWiFiDueToCustomRule.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[W$c.HasNoAccessToCellularDueToCustomRule.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[W$c.HasAccessToWiFiDueToCustomRule.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            caseByOrdinal[W$c.HasAccessToCellularDueToCustomRule.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            caseByOrdinal[W$c.HasAccessToCellularDueToTemporarilyUnblock.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            caseByOrdinal[W$c.HasAccessToWiFiDueToTemporarilyUnblock.ordinal()] = 10;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        a = caseByOrdinal;
    }
}
