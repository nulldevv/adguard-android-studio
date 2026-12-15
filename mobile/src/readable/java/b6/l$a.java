package b6;

import o6.O;

/** KeyTemplate.java */
public class l$a {
    private l$a() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[l$b.values().length];
        b = caseByOrdinal;

        try {
            caseByOrdinal[l$b.TINK.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            b[l$b.LEGACY.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            b[l$b.RAW.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            b[l$b.CRUNCHY.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        caseByOrdinal = new int[O.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[O.TINK.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            a[O.LEGACY.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            a[O.RAW.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            a[O.CRUNCHY.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }
    }
}
