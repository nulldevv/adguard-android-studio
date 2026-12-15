package p6;

import o6.A;

/** AesCtrHmacStreamingKeyManager.java */
public class a$c {
    private a$c() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[A.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[A.SHA1.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[A.SHA256.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            a[A.SHA512.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
