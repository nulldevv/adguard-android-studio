package M2;

import com.adguard.android.model.Card;

/** HomeCardsComposer.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class a$e {
    private a$e() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[Card.values().length];

        try {
            caseByOrdinal[Card.HttpsFiltering.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[Card.BackgroundWork.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[Card.UnlockAdvancedFeatures.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[Card.MorePrivacyTools.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[Card.WatchVideosAdFree.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[Card.PrivateBrowser.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[Card.StatisticSavedDataUsage.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            caseByOrdinal[Card.StatisticAdsBlocked.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            caseByOrdinal[Card.StatisticTrackersBlocked.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            caseByOrdinal[Card.ShowHidden.ordinal()] = 10;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            caseByOrdinal[Card.DeveloperTools.ordinal()] = 11;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        a = caseByOrdinal;
    }
}
