package com.adguard.android.ui.activity;

import com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$b;

/** LicenseOrTrialExpiredActivity.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class LicenseOrTrialExpiredActivity$d {
    private LicenseOrTrialExpiredActivity$d() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[LicenseOrTrialExpiredActivity$b.values().length];

        try {
            caseByOrdinal[LicenseOrTrialExpiredActivity$b.License.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[LicenseOrTrialExpiredActivity$b.Trial.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
