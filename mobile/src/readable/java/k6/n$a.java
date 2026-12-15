package k6;

import o6.A;
import o6.O;

/** HmacProtoSerialization.java */
public class n$a {
    private n$a() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[O.values().length];
        b = caseByOrdinal;

        try {
            caseByOrdinal[O.TINK.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            b[O.CRUNCHY.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            b[O.LEGACY.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            b[O.RAW.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        caseByOrdinal = new int[A.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[A.SHA1.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            a[A.SHA224.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            a[A.SHA256.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            a[A.SHA384.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            a[A.SHA512.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }
    }
}
