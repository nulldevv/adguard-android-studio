package n3;

/** BusWrapper.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class b$b {
    private b$b() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[e.values().length];

        try {
            caseByOrdinal[e.Initialized.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[e.InProcess.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[e.Finished.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[n3.a.values().length];

        try {
            caseByOrdinal[n3.a.WithReceivedAllEvents.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[n3.a.WithReceivedLastEvent.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[n3.a.Default.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        b = caseByOrdinal;
    }
}
