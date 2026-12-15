package I3;

import z3.e;

/** DialogViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class g$a {
    private g$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[e.values().length];

        try {
            caseByOrdinal[e.Default.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[e.SingleChoice.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
