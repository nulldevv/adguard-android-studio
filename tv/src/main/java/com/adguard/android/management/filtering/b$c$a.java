package com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class b$c$a {
    private b$c$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[StealthModeLevel.values().length];

        try {
            caseByOrdinal[StealthModeLevel.Standard.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[StealthModeLevel.High.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[StealthModeLevel.Ultimate.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[StealthModeLevel.Custom.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        a = caseByOrdinal;
    }
}
