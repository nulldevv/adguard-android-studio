package A7;

/** TypesJVM.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class u$a {
    private u$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[q.values().length];

        try {
            caseByOrdinal[q.IN.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[q.INVARIANT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[q.OUT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
