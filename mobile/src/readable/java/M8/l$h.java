package m8;

import J7.E;

/** OverridingUtil.java */
public class l$h {
    private l$h() {}

    public static final int[] a;
    public static final int[] b;
    public static final int[] c;

    static {
        int[] caseByOrdinal = new int[E.values().length];
        c = caseByOrdinal;

        try {
            caseByOrdinal[E.FINAL.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            c[E.SEALED.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            c[E.OPEN.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            c[E.ABSTRACT.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        caseByOrdinal = new int[l$i$a.values().length];
        b = caseByOrdinal;

        try {
            caseByOrdinal[l$i$a.OVERRIDABLE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            b[l$i$a.CONFLICT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            b[l$i$a.INCOMPATIBLE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        caseByOrdinal = new int[g$b.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[g$b.OVERRIDABLE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            a[g$b.CONFLICT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            a[g$b.INCOMPATIBLE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            a[g$b.UNKNOWN.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }
    }
}
