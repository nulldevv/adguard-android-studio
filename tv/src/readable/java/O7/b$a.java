package O7;

import I7.x0;

/** CapturedTypeApproximation.kt */
public final class b$a {
    private b$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[x0.values().length];

        try {
            caseByOrdinal[x0.INVARIANT.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[x0.IN_VARIANCE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[x0.OUT_VARIANCE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
