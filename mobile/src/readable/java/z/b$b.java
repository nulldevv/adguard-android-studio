package z;

import N0.k$q;

/** AdGuardEventsPropertiesProvider.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class b$b {
    private b$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[k$q.values().length];

        try {
            caseByOrdinal[k$q.Monthly.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[k$q.Yearly.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
