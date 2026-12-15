package Q4;

/** CompositionLayer.java */
public class c$a {
    private c$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[e$b.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[e$b.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[e$b.INVERT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }
    }
}
