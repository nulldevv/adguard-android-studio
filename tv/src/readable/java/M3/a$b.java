package M3;

/** DataDeliveryBlock.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class a$b {
    private a$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[b.values().length];

        try {
            caseByOrdinal[b.GetPrimaryCached.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[b.GetPrimary.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[b.GetActual.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
