package X2;

/** UserRulesViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class c$f$a {
    private c$f$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[X2.a.values().length];

        try {
            caseByOrdinal[X2.a.HttpsFilter.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[X2.a.DnsFilter.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
