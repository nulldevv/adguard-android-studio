package b6;

import o6.O;

/** CryptoFormat.java */
public class d$a {
    private d$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[O.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[O.LEGACY.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[O.CRUNCHY.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            a[O.TINK.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            a[O.RAW.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }
    }
}
