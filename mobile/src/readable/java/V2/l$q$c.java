package V2;

import G.n$d;

/** RecentActivityViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class l$q$c {
    private l$q$c() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[n$d.values().length];

        try {
            caseByOrdinal[n$d.Success.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[n$d.Fail.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[n$d.Final.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
