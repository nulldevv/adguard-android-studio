package V1;

import I2.T$d;

/** BasePaywallFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class e$b {
    private e$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[T$d.values().length];

        try {
            caseByOrdinal[T$d.FreeTrialUnavailable.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[T$d.FreeTrialAvailable.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[T$d.Trial.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[T$d.Paid.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[T$d.ExpiredLicenseOrSubscription.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        a = caseByOrdinal;
    }
}
