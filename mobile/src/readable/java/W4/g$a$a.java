package W4;

/** MakeRoundedExtensions.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class g$a$a {
    private g$a$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[l.values().length];

        try {
            caseByOrdinal[l.Top.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[l.Bottom.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[l.All.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
