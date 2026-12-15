package com.adguard.android.ui.fragment.protection;

import y4.o;

/** UserRulesFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class UserRulesFragment$s$a {
    private UserRulesFragment$s$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[o.values().length];

        try {
            caseByOrdinal[o.Granted.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[o.Denied.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[o.DeniedForever.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
