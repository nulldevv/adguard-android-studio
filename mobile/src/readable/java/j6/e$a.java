package j6;

import o6.O;
import o6.E$c;

/** LegacyProtoKey.java */
public class e$a {
    private e$a() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[E$c.values().length];
        b = caseByOrdinal;

        try {
            caseByOrdinal[E$c.SYMMETRIC.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            b[E$c.ASYMMETRIC_PRIVATE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        caseByOrdinal = new int[O.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[O.TINK.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            a[O.LEGACY.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            a[O.RAW.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            a[O.CRUNCHY.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }
    }
}
