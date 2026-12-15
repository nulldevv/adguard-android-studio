package b6;

import o6.F;

/** KeysetHandle.java */
public class n$a {
    private n$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[F.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[F.ENABLED.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[F.DISABLED.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            a[F.DESTROYED.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
