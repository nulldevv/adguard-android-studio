package m0;

/** BundledFlmPresetMaterializer.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class d$b {
    private d$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[f.values().length];

        try {
            caseByOrdinal[f.Filters.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[f.DnsFilters.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
