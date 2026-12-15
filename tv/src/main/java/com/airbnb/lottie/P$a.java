package com.airbnb.lottie;

/** RenderMode.java */
public class P$a {
    private P$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[P.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[P.HARDWARE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[P.SOFTWARE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            a[P.AUTOMATIC.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
