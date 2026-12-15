package com.adguard.android.ui.fragment.tv.user_rules;

import c2.a;

/** TvAboutRuleSyntaxFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class TvAboutRuleSyntaxFragment$b {
    private TvAboutRuleSyntaxFragment$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[c2.a.values().length];

        try {
            caseByOrdinal[c2.a.HttpsFilter.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[c2.a.DnsFilter.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
