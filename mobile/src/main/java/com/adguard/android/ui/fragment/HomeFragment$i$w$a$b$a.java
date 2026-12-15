package com.adguard.android.ui.fragment;

import com.adguard.android.management.protection.PauseDuration;

/** HomeFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class HomeFragment$i$w$a$b$a {
    private HomeFragment$i$w$a$b$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[PauseDuration.values().length];

        try {
            caseByOrdinal[PauseDuration.Seconds_30.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[PauseDuration.Minutes_2.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[PauseDuration.Minutes_5.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
