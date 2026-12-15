package x;

import H0.i$q;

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
        int[] caseByOrdinal = new int[i$q.values().length];

        try {
            caseByOrdinal[i$q.Monthly.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[i$q.Yearly.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
