package I4;

import y4.g;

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
        int[] caseByOrdinal = new int[g.values().length];

        try {
            caseByOrdinal[g.Default.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[g.SingleChoice.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
