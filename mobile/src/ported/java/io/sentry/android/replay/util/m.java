package io.sentry.android.replay.util;

/** Sampling.kt */
public final class m {
    private m() {}

    public static final boolean a(io.sentry.util.s item, Double item2) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        if (item2 == null) {
            return false;
        }
        double value = item2.doubleValue();
        double value2 = item.c();
        int value3 = (value == value2 ? 0 : value < value2 ? -1 : 1);
        if (value3 < 0) {
            return false;
        }
        return true;
    }
}
