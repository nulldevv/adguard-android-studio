package com.adguard.mobile.multikit.common.ui.view.construct.support;

/** Ellipsize.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class Ellipsize$Companion$b {
    private Ellipsize$Companion$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[Ellipsize.values().length];

        try {
            caseByOrdinal[Ellipsize.None.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[Ellipsize.Start.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[Ellipsize.Middle.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[Ellipsize.End.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[Ellipsize.Marquee.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        a = caseByOrdinal;
    }
}
