package Q4;

import P4.h$a;

/** BaseLayer.java */
public class b$a {
    private b$a() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[h$a.values().length];
        b = caseByOrdinal;

        try {
            caseByOrdinal[h$a.MASK_MODE_NONE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            b[h$a.MASK_MODE_SUBTRACT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            b[h$a.MASK_MODE_INTERSECT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            b[h$a.MASK_MODE_ADD.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        caseByOrdinal = new int[e$a.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[e$a.SHAPE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            a[e$a.PRE_COMP.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            a[e$a.SOLID.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            a[e$a.IMAGE.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            a[e$a.NULL.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            a[e$a.TEXT.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            a[e$a.UNKNOWN.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }
    }
}
