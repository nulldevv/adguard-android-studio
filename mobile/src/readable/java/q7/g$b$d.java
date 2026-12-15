package q7;

/** FileTreeWalk.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class g$b$d {
    private g$b$d() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[h.values().length];

        try {
            caseByOrdinal[h.TOP_DOWN.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[h.BOTTOM_UP.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
