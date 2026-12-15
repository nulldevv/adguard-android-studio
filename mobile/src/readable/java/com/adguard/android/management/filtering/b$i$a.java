package com.adguard.android.management.filtering;

import com.adguard.android.management.filtering.b$e;

/** FilteringManagerImpl.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class b$i$a {
    private b$i$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[b$e.values().length];

        try {
            caseByOrdinal[b$e.Keep.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[b$e.Overwrite.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
