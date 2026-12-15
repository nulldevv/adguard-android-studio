package u5;

/** MinimalEncoder.java */
public class k$a {
    private k$a() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[m.values().length];
        b = caseByOrdinal;

        try {
            caseByOrdinal[m.FORCE_SQUARE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            b[m.FORCE_RECTANGLE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        caseByOrdinal = new int[k$d.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[k$d.ASCII.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            a[k$d.B256.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            a[k$d.C40.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            a[k$d.TEXT.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            a[k$d.X12.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            a[k$d.EDF.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }
    }
}
