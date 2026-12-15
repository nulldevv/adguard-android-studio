package com.adguard.android.ui.activity;

import com.adguard.android.storage.Theme;

/** PrivateBrowserActivity.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class PrivateBrowserActivity$b {
    private PrivateBrowserActivity$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[Theme.values().length];

        try {
            caseByOrdinal[Theme.Light.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[Theme.Dark.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[Theme.System.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[Theme.SystemDynamic.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        a = caseByOrdinal;
    }
}
