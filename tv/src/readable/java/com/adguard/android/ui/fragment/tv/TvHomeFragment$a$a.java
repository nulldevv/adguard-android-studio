package com.adguard.android.ui.fragment.tv;

import N0.i$d;

/** TvHomeFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class TvHomeFragment$a$a {
    private TvHomeFragment$a$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[i$d.values().length];

        try {
            caseByOrdinal[i$d.Stopped.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[i$d.Paused.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[i$d.Starting.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
