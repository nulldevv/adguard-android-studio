package X4;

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
        int[] caseByOrdinal = new int[X4.a.values().length];

        try {
            caseByOrdinal[X4.a.Normal.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[X4.a.GrayedOut.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
