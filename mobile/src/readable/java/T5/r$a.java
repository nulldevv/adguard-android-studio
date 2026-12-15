package T5;

/** ShapeStroke.java */
public class r$a {
    private r$a() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[r$c.values().length];
        b = caseByOrdinal;

        try {
            caseByOrdinal[r$c.BEVEL.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            b[r$c.MITER.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            b[r$c.ROUND.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        caseByOrdinal = new int[r$b.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[r$b.BUTT.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            a[r$b.ROUND.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            a[r$b.UNKNOWN.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }
    }
}
