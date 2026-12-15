package S4;

import T4.c$b;

/** JsonUtils.java */
public class s$a {
    private s$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[c$b.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[c$b.NUMBER.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[c$b.BEGIN_ARRAY.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            a[c$b.BEGIN_OBJECT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
