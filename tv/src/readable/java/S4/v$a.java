package S4;

import Q4.e$b;

/** LayerParser.java */
public class v$a {
    private v$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[e$b.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[e$b.LUMA.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[e$b.LUMA_INVERTED.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }
    }
}
