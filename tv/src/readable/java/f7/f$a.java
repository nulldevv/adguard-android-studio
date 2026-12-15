package f7;

/** RawProjectionComputer.kt */
public final class f$a {
    private f$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[c.values().length];

        try {
            caseByOrdinal[c.FLEXIBLE_LOWER_BOUND.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[c.FLEXIBLE_UPPER_BOUND.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[c.INFLEXIBLE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
