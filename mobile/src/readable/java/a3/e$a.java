package a3;

/** GeneralDatePrettyPrinter.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class e$a {
    private e$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[b.values().length];

        try {
            caseByOrdinal[b.Full.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[b.MonthAndDay.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[b.Date.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
