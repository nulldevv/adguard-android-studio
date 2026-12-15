package com.adguard.android.ui.fragment.statistics;

import T2.k;

/** RequestDetailsFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class RequestDetailsFragment$a$a$b {
    private RequestDetailsFragment$a$a$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[k.values().length];

        try {
            caseByOrdinal[k.Whitelist.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[k.Block.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
