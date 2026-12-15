package W5;

/** JsonUtils.java */
public class s$a {
    private s$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[X5.c$b.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[X5.c$b.NUMBER.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[X5.c$b.BEGIN_ARRAY.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            a[X5.c$b.BEGIN_OBJECT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
