package com.adguard.android.ui.fragment.tv;

import com.adguard.android.storage.LogLevel;

/** TvGeneralSettingsFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class TvGeneralSettingsFragment$a {
    private TvGeneralSettingsFragment$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[LogLevel.values().length];

        try {
            caseByOrdinal[LogLevel.Default.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[LogLevel.Debug.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
