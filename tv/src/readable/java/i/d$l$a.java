package i;

import S2.f;

/** ApplicationUpdateManager.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class d$l$a {
    private d$l$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[f.values().length];

        try {
            caseByOrdinal[f.InProgress.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[f.Canceled.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[f.Done.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
