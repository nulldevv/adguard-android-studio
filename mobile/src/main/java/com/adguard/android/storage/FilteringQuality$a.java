package com.adguard.android.storage;

/** FilteringQuality.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class FilteringQuality$a {
    private FilteringQuality$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[FilteringQuality.values().length];

        try {
            caseByOrdinal[FilteringQuality.Simple.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[FilteringQuality.Full.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
