package l9;

/** Entities.java */
public class i$a {
    private i$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[i$b.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[i$b.ascii.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[i$b.utf.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }
    }
}
