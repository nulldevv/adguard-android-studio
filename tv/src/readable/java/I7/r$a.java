package i7;

/** typeEnhancement.kt */
public final class r$a {
    private r$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[h.values().length];

        try {
            caseByOrdinal[h.NULLABLE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[h.NOT_NULL.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
    }
}
