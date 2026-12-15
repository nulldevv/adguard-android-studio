package D;

import D.b$e;
import D.b$f;

/** PermissionsProvider.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class b$g {
    private b$g() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[b$e.values().length];

        try {
            caseByOrdinal[b$e.TrafficFiltering.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[b$e.HttpsFiltering.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[b$e.AdBlocking.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[b$f.values().length];

        try {
            caseByOrdinal[b$f.Problematic.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[b$f.Default.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        b = caseByOrdinal;
    }
}
