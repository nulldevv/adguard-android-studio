package L3;

/** LinearRecyclerPackager.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class k$a {
    private k$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[q.values().length];

        try {
            caseByOrdinal[q.HORIZONTAL.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[q.VERTICAL.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
