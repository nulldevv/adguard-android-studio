package e1;

/** PeriodicStatisticsMergeJobFactory.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class a$c {
    private a$c() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[b.values().length];

        try {
            caseByOrdinal[b.MergeStatistics.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[b.Unknown.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
