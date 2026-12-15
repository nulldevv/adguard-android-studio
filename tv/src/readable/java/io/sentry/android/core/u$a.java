package io.sentry.android.core;

import io.sentry.h2;

/** AndroidLogger.java */
public class u$a {
    private u$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[h2.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[h2.INFO.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[h2.WARNING.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            a[h2.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            a[h2.FATAL.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            a[h2.DEBUG.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }
    }
}
