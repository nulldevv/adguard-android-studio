package b8;

import G7.i;

/** methodSignatureMapping.kt */
public final class q$a {
    private q$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[i.values().length];

        try {
            caseByOrdinal[i.BOOLEAN.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[i.CHAR.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[i.BYTE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[i.SHORT.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[i.INT.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[i.FLOAT.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[i.LONG.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            caseByOrdinal[i.DOUBLE.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        a = caseByOrdinal;
    }
}
