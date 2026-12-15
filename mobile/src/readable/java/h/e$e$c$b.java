package h;

import F3.j;

/** CRLiteManager.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class e$e$c$b {
    private e$e$c$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[j.values().length];

        try {
            caseByOrdinal[j.Unavailable.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[j.Connecting.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[j.Available.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
