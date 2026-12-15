package O5;

import T5.j$a;

/** PolystarContent.java */
public class n$a {
    private n$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[j$a.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[j$a.STAR.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[j$a.POLYGON.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }
    }
}
