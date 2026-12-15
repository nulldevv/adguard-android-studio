package a8;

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
        int[] caseByOrdinal = new int[Z7.a.values().length];

        try {
            caseByOrdinal[Z7.a.SUSPEND.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[Z7.a.DROP_LATEST.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[Z7.a.DROP_OLDEST.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
