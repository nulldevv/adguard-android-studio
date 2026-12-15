package A5;

/** MinimalEncoder.java */
public class f$a {
    private f$a() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[z5.b.values().length];
        b = caseByOrdinal;

        try {
            caseByOrdinal[z5.b.KANJI.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            b[z5.b.ALPHANUMERIC.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            b[z5.b.NUMERIC.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            b[z5.b.BYTE.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            b[z5.b.ECI.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        caseByOrdinal = new int[f$d.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[f$d.SMALL.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            a[f$d.MEDIUM.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            a[f$d.LARGE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }
    }
}
