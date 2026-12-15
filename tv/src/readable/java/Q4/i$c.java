package Q4;

/** TextLayer.java */
public class i$c {
    private i$c() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[N4.b$a.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[N4.b$a.LEFT_ALIGN.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[N4.b$a.RIGHT_ALIGN.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            a[N4.b$a.CENTER.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
