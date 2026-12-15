package S8;

/** SharedFlow.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 8, 0},
    xi = 48
)
public final class t$b {
    private t$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[R8.a.values().length];

        try {
            caseByOrdinal[R8.a.SUSPEND.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[R8.a.DROP_LATEST.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[R8.a.DROP_OLDEST.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
