package I2;

import T2.h;

/** AddFilterRuleViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class f$i$a {
    private f$i$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[h.values().length];

        try {
            caseByOrdinal[h.UserRules.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[h.DnsUserRules.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
