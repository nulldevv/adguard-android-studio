package io.sentry.util;

/* JADX INFO: renamed from: io.sentry.util.t, reason: use source file name */
/* JADX INFO: compiled from: SampleRateUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SampleRateUtils {
    /* JADX INFO: renamed from: a */
    public static boolean m18585a(Double d9) {
        return m18586b(d9, true);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m18586b(Double d9, boolean z9) {
        if (d9 == null) {
            return z9;
        }
        return !d9.isNaN() && d9.doubleValue() >= 0.0d && d9.doubleValue() <= 1.0d;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m18587c(Double d9) {
        return m18586b(d9, true);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m18588d(Double d9) {
        return m18589e(d9, true);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m18589e(Double d9, boolean z9) {
        return m18586b(d9, z9);
    }
}
