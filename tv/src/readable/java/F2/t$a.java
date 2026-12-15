package F2;

/** Slf4jInternalLogger.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class t$a {
    private t$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[i.values().length];

        try {
            caseByOrdinal[i.Info.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[i.Warn.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[i.Error.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[i.Debug.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[i.Trace.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        a = caseByOrdinal;
    }
}
