package io.sentry.android.core.internal.gestures;

import io.sentry.android.core.internal.gestures.g$b;

/** SentryGestureListener.java */
public class g$a {
    private g$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[g$b.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[g$b.Click.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[g$b.Scroll.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            a[g$b.Swipe.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            a[g$b.Unknown.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }
    }
}
