package com.adguard.android.ui.fragment.tv;

import H0.i$m;
import H0.i$q;
import H0.i$r;

/** TvAboutLicenseFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class TvAboutLicenseFragment$b {
    private TvAboutLicenseFragment$b() {}

    public static final int[] a;
    public static final int[] b;
    public static final int[] c;

    static {
        int[] caseByOrdinal = new int[i$q.values().length];

        try {
            caseByOrdinal[i$q.Monthly.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[i$q.Yearly.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[i$r.values().length];

        try {
            caseByOrdinal[i$r.Unknown.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[i$r.Personal.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[i$r.Family.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[i$r.Standard.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[i$r.Beta.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            caseByOrdinal[i$r.Bonus.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            caseByOrdinal[i$r.Custom.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        b = caseByOrdinal;
        caseByOrdinal = new int[i$m.values().length];

        try {
            caseByOrdinal[i$m.Unknown.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            caseByOrdinal[i$m.Personal.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            caseByOrdinal[i$m.Family.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        try {
            caseByOrdinal[i$m.Standard.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError13) {
        }

        try {
            caseByOrdinal[i$m.Beta.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError14) {
        }

        try {
            caseByOrdinal[i$m.Bonus.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError15) {
        }

        try {
            caseByOrdinal[i$m.Custom.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError16) {
        }

        c = caseByOrdinal;
    }
}
