package A4;

/** DefaultDialogInflater.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class t$c {
    private t$c() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[D4.o.values().length];

        try {
            caseByOrdinal[D4.o.Start.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[D4.o.End.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[D4.o.Center.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
