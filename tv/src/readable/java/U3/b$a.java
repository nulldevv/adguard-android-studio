package U3;

/** ViewColorStrategyExtensions.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class b$a {
    private b$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[U3.a.values().length];

        try {
            caseByOrdinal[U3.a.Normal.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[U3.a.GrayedOut.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
