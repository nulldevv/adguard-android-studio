package f2;

import f2.L$g;

/** TabFragment.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class L$e$a {
    private L$e$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[L$g.values().length];

        try {
            caseByOrdinal[L$g.SearchWithoutSuggestions.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[L$g.SearchWithSuggestions.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
