package c6;

import o6.O;

/** XChaCha20Poly1305ProtoSerialization.java */
public class K$a {
    private K$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[O.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[O.TINK.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[O.CRUNCHY.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            a[O.LEGACY.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            a[O.RAW.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }
    }
}
