package D7;

import A8.x0;

/** KTypeParameterImpl.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class D$a {
    private D$a() {}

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
