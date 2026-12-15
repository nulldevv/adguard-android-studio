package N4;

/** AbstractRecyclerPackager.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class a$a {
    private a$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[R4.c.values().length];

        try {
            caseByOrdinal[R4.c.Remove.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[R4.c.Edit.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
