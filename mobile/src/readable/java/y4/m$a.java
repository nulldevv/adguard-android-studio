package y4;

/** NavigationBackStack.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class m$a {
    private m$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[n.values().length];

        try {
            caseByOrdinal[n.Default.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[n.ClearTop.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
