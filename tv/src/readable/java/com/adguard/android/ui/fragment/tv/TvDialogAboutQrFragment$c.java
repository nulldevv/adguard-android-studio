package com.adguard.android.ui.fragment.tv;

import com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$b;

/** TvDialogAboutQrFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class TvDialogAboutQrFragment$c {
    private TvDialogAboutQrFragment$c() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[TvDialogAboutQrFragment$b.values().length];

        try {
            caseByOrdinal[TvDialogAboutQrFragment$b.Acknowledgments.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[TvDialogAboutQrFragment$b.VersionHistory.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[TvDialogAboutQrFragment$b.Website.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
