package io.sentry.util;

/* JADX INFO: renamed from: io.sentry.util.r, reason: use source file name */
/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Platform {

    /* JADX INFO: renamed from: a */
    public static boolean f16019a;

    /* JADX INFO: renamed from: b */
    public static boolean f16020b;

    static {
        try {
            f16019a = "The Android Project".equals(System.getProperty("java.vendor"));
        } catch (Throwable unused) {
            f16019a = false;
        }
        try {
            String property = System.getProperty("java.specification.version");
            if (property != null) {
                f16020b = Double.valueOf(property).doubleValue() >= 9.0d;
            } else {
                f16020b = false;
            }
        } catch (Throwable unused2) {
            f16020b = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18577a() {
        return f16019a;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m18578b() {
        return f16020b;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m18579c() {
        return !f16019a;
    }
}
