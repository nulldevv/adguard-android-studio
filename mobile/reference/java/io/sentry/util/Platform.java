package io.sentry.util;

/* JADX INFO: renamed from: io.sentry.util.r, reason: use source file name */
/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Platform {

    /* JADX INFO: renamed from: a */
    public static boolean f35871a;

    /* JADX INFO: renamed from: b */
    public static boolean f35872b;

    static {
        try {
            f35871a = "The Android Project".equals(System.getProperty("java.vendor"));
        } catch (Throwable unused) {
            f35871a = false;
        }
        try {
            String property = System.getProperty("java.specification.version");
            if (property != null) {
                f35872b = Double.valueOf(property).doubleValue() >= 9.0d;
            } else {
                f35872b = false;
            }
        } catch (Throwable unused2) {
            f35872b = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m32757a() {
        return f35871a;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m32758b() {
        return f35872b;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m32759c() {
        return !f35871a;
    }
}
