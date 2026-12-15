package B4;

import D4.o;

/** DefaultActInflater.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class d$b {
    private d$b() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[o.values().length];

        try {
            caseByOrdinal[o.Start.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[o.End.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[o.Center.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
