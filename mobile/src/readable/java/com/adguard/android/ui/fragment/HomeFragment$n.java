package com.adguard.android.ui.fragment;

import com.adguard.android.model.Card;
import z1.i;

/** HomeFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class HomeFragment$n {
    private HomeFragment$n() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[Card.values().length];

        try {
            caseByOrdinal[Card.BackgroundWork.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[Card.UnlockAdvancedFeatures.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[Card.MorePrivacyTools.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[Card.WatchVideosAdFree.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[Card.StatisticAdsBlocked.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[Card.StatisticTrackersBlocked.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[Card.StatisticSavedDataUsage.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[i.values().length];

        try {
            caseByOrdinal[i.Production.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            caseByOrdinal[i.Beta.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            caseByOrdinal[i.RC.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            caseByOrdinal[i.Nightly.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        b = caseByOrdinal;
    }
}
