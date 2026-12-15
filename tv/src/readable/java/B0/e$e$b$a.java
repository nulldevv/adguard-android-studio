package B0;

/** SlowDownNotificationManager.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class e$e$b$a {
    private e$e$b$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[B0.e$d.values().length];

        try {
            caseByOrdinal[B0.e$d.DebugLogLevel.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[B0.e$d.HarCapturing.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[B0.e$d.PcapCapturing.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
