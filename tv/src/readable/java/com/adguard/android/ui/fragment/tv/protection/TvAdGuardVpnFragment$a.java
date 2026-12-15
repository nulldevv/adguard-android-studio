package com.adguard.android.ui.fragment.tv.protection;

import b2.c$d;

/** TvAdGuardVpnFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class TvAdGuardVpnFragment$a {
    private TvAdGuardVpnFragment$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[c$d.values().length];

        try {
            caseByOrdinal[c$d.None.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[c$d.UpdateAdGuard.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[c$d.UpdateVpn.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[c$d.Failure.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        a = caseByOrdinal;
    }
}
