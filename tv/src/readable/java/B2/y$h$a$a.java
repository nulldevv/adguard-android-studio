package b2;

import P1.b;

/** TvLogInViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class y$h$a$a {
    private y$h$a$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[b.values().length];

        try {
            caseByOrdinal[b.LicenseOnly.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[b.All.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
