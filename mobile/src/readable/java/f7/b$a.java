package f7;

/** AbstractIterator.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class b$a {
    private b$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[a0.values().length];

        try {
            caseByOrdinal[a0.Done.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[a0.Ready.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
