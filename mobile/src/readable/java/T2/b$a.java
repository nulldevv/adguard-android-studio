package t2;

import com.adguard.android.model.filter.FilterGroup;

/** FilterGroupExtensions.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class b$a {
    private b$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[FilterGroup.values().length];

        try {
            caseByOrdinal[FilterGroup.Ads.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[FilterGroup.Privacy.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[FilterGroup.Social.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[FilterGroup.Annoyances.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[FilterGroup.Security.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[FilterGroup.Language.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[FilterGroup.Other.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            caseByOrdinal[FilterGroup.Custom.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        a = caseByOrdinal;
    }
}
