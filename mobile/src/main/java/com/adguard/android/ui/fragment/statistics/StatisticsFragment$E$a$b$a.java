package com.adguard.android.ui.fragment.statistics;

import com.adguard.android.ui.fragment.statistics.StatisticsFragment$t;

/** StatisticsFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class StatisticsFragment$E$a$b$a {
    private StatisticsFragment$E$a$b$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[StatisticsFragment$t.values().length];

        try {
            caseByOrdinal[StatisticsFragment$t.Requests.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[StatisticsFragment$t.DataUsage.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[StatisticsFragment$t.Dns.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
