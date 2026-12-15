package com.adguard.android.ui.activity.tv;

import com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$b;

/** TvLicenseOrTrialExpiredActivity.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class TvLicenseOrTrialExpiredActivity$c {
    private TvLicenseOrTrialExpiredActivity$c() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[TvLicenseOrTrialExpiredActivity$b.values().length];

        try {
            caseByOrdinal[TvLicenseOrTrialExpiredActivity$b.License.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[TvLicenseOrTrialExpiredActivity$b.Trial.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
