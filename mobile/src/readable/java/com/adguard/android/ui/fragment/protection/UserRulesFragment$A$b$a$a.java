package com.adguard.android.ui.fragment.protection;

import X2.c$h;

/** UserRulesFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class UserRulesFragment$A$b$a$a {
    private UserRulesFragment$A$b$a$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[c$h.values().length];

        try {
            caseByOrdinal[c$h.NoRules.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[c$h.AllDisabled.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[c$h.AllEnabled.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[c$h.Mixed.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        a = caseByOrdinal;
    }
}
