package p6;

import o6.A;

/** StreamingAeadUtil.java */
public class f$a {
    private f$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[A.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[A.SHA1.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[A.SHA224.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            a[A.SHA256.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            a[A.SHA384.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            a[A.SHA512.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }
    }
}
