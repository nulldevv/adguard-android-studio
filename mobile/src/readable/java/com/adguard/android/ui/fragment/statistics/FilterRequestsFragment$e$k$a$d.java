package com.adguard.android.ui.fragment.statistics;

import G.e;

/** FilterRequestsFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class FilterRequestsFragment$e$k$a$d {
    private FilterRequestsFragment$e$k$a$d() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[e.values().length];

        try {
            caseByOrdinal[e.Firewall.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[e.Connection.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
