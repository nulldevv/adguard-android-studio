package X2;

import X2.c$d;

/** Printer.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class c$e {
    private c$e() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[c$d.values().length];

        try {
            caseByOrdinal[c$d.Start.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[c$d.Center.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
