package N2;

import O2.m;

/** ImportViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class b$c$a$a {
    private b$c$a$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[m.values().length];

        try {
            caseByOrdinal[m.SamsungPayUsageAccess.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[m.SamsungPayAlarms.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[m.FirewallUsageAccess.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[m.WatchdogAlarms.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        a = caseByOrdinal;
    }
}
