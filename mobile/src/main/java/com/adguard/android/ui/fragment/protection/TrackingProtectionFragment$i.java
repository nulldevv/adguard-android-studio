package com.adguard.android.ui.fragment.protection;

import com.adguard.android.management.filtering.StealthModeLevel;

/** TrackingProtectionFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class TrackingProtectionFragment$i {
    private TrackingProtectionFragment$i() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[StealthModeLevel.values().length];

        try {
            caseByOrdinal[StealthModeLevel.Standard.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[StealthModeLevel.High.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[StealthModeLevel.Ultimate.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[StealthModeLevel.Custom.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        a = caseByOrdinal;
    }
}
