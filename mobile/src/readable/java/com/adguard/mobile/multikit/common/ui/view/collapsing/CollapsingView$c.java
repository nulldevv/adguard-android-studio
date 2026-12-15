package com.adguard.mobile.multikit.common.ui.view.collapsing;

import com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy;

/** CollapsingView.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class CollapsingView$c {
    private CollapsingView$c() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[CollapsingView$FadeStrategy.values().length];

        try {
            caseByOrdinal[CollapsingView$FadeStrategy.NoFade.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[CollapsingView$FadeStrategy.FadeInFadeOut.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[CollapsingView$FadeStrategy.FadeInNotTouchableFadeOut.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
