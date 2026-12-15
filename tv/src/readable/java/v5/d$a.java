package v5;

/** Code128Writer.java */
public class d$a {
    private d$a() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[d$c$a.values().length];
        b = caseByOrdinal;

        try {
            caseByOrdinal[d$c$a.A.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            b[d$c$a.B.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            b[d$c$a.C.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        caseByOrdinal = new int[d$c$b.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[d$c$b.A.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            a[d$c$b.B.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            a[d$c$b.C.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            a[d$c$b.SHIFT.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }
    }
}
