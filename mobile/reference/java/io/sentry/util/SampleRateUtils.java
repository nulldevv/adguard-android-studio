package io.sentry.util;

/* JADX INFO: renamed from: io.sentry.util.t, reason: use source file name */
/* JADX INFO: compiled from: SampleRateUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SampleRateUtils {
    /* JADX INFO: renamed from: a */
    public static boolean m32765a(Double d10) {
        return m32766b(d10, true);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m32766b(Double d10, boolean z9) {
        if (d10 == null) {
            return z9;
        }
        return !d10.isNaN() && d10.doubleValue() >= 0.0d && d10.doubleValue() <= 1.0d;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m32767c(Double d10) {
        return m32766b(d10, true);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m32768d(Double d10) {
        return m32769e(d10, true);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m32769e(Double d10, boolean z9) {
        return m32766b(d10, z9);
    }
}
