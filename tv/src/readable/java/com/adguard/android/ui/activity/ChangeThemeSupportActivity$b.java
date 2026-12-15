package com.adguard.android.ui.activity;

import C1.e;

/** ChangeThemeSupportActivity.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class ChangeThemeSupportActivity$b {
    private ChangeThemeSupportActivity$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[e.values().length];

        try {
            caseByOrdinal[e.FadeOut.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[e.Slide.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[e.SlideWithLine.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
