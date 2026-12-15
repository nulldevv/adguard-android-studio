package com.adguard.android.ui.fragment.protection.firewall;

import i2.j;

/** FirewallGlobalRulesFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class FirewallGlobalRulesFragment$a {
    private FirewallGlobalRulesFragment$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[j.values().length];

        try {
            caseByOrdinal[j.On.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[j.Off.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[j.OnNeutral.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[j.OffNeutral.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        a = caseByOrdinal;
    }
}
