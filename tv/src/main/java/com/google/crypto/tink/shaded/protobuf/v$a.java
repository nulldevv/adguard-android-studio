package com.google.crypto.tink.shaded.protobuf;

/** FieldType.java */
public class v$a {
    private v$a() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[C.values().length];
        b = caseByOrdinal;

        try {
            caseByOrdinal[C.BYTE_STRING.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            b[C.MESSAGE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            b[C.STRING.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        caseByOrdinal = new int[v$b.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[v$b.MAP.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            a[v$b.VECTOR.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            a[v$b.SCALAR.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }
    }
}
