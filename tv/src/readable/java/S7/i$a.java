package s7;

import s7.z$c;

/** GeneratedMessageLite.java */
public class i$a {
    private i$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[z$c.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[z$c.MESSAGE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[z$c.ENUM.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }
    }
}
