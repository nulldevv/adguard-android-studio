package com.adguard.android.ui.fragment;

import com.adguard.android.management.filtering.StealthModeLevel;
import com.adguard.android.ui.fragment.ApplySettingsFragment$f;

/** ApplySettingsFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class ApplySettingsFragment$g {
    private ApplySettingsFragment$g() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[ApplySettingsFragment$f.values().length];

        try {
            caseByOrdinal[ApplySettingsFragment$f.None.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[ApplySettingsFragment$f.High.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[ApplySettingsFragment$f.Ultimate.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[StealthModeLevel.values().length];

        try {
            caseByOrdinal[StealthModeLevel.Standard.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[StealthModeLevel.High.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[StealthModeLevel.Ultimate.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[StealthModeLevel.Custom.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        b = caseByOrdinal;
    }
}
