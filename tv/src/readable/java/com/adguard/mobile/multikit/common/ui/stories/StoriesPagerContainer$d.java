package com.adguard.mobile.multikit.common.ui.stories;

import com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$b;

/** StoriesPagerContainer.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class StoriesPagerContainer$d {
    private StoriesPagerContainer$d() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[StoriesPagerContainer$b.values().length];

        try {
            caseByOrdinal[StoriesPagerContainer$b.Horizontal.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[StoriesPagerContainer$b.Boundary.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[StoriesPagerContainer$b.Vertical.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
