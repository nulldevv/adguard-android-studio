package com.adguard.android.ui.fragment.statistics;

import T2.k;

/** AddFilterRuleFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class AddFilterRuleFragment$e {
    private AddFilterRuleFragment$e() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[k.values().length];

        try {
            caseByOrdinal[k.Block.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[k.Whitelist.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
