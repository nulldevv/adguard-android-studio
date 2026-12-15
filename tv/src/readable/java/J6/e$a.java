package J6;

import I6.q;

/** KClassifiers.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class e$a {
    private e$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[q.values().length];

        try {
            caseByOrdinal[q.INVARIANT.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[q.IN.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[q.OUT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
