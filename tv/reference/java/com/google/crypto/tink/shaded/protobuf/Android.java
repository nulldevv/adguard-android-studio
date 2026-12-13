package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d, reason: use source file name */
/* JADX INFO: compiled from: Android.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Android {

    /* JADX INFO: renamed from: a */
    public static boolean f11794a;

    /* JADX INFO: renamed from: b */
    public static final Class<?> f11795b = m13204a("libcore.io.Memory");

    /* JADX INFO: renamed from: c */
    public static final boolean f11796c;

    static {
        f11796c = (f11794a || m13204a("org.robolectric.Robolectric") == null) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static <T> Class<T> m13204a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Class<?> m13205b() {
        return f11795b;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m13206c() {
        return f11794a || !(f11795b == null || f11796c);
    }
}
