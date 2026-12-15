package N4;

/** LinearRecyclerPackager.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class J$a {
    private J$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[T.values().length];

        try {
            caseByOrdinal[T.HORIZONTAL.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[T.VERTICAL.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
