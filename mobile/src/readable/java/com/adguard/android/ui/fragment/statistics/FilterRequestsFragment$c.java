package com.adguard.android.ui.fragment.statistics;

import G.f;
import G.g;
import V2.o;

/** FilterRequestsFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class FilterRequestsFragment$c {
    private FilterRequestsFragment$c() {}

    public static final int[] a;
    public static final int[] b;
    public static final int[] c;

    static {
        int[] caseByOrdinal = new int[g.values().length];

        try {
            caseByOrdinal[g.Regular.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[g.Blocked.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[g.Failed.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[g.Modified.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[g.Whitelisted.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[g.Bypassed.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[g.MetaModified.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[f.values().length];

        try {
            caseByOrdinal[f.FirstParty.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            caseByOrdinal[f.ThirdParty.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        b = caseByOrdinal;
        caseByOrdinal = new int[o.values().length];

        try {
            caseByOrdinal[o.All.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            caseByOrdinal[o.None.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            caseByOrdinal[o.Partial.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        c = caseByOrdinal;
    }
}
