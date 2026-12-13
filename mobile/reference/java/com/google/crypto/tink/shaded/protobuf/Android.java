package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d, reason: use source file name */
/* JADX INFO: compiled from: Android.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Android {

    /* JADX INFO: renamed from: a */
    public static boolean f26181a;

    /* JADX INFO: renamed from: b */
    public static final Class<?> f26182b = m25183a("libcore.io.Memory");

    /* JADX INFO: renamed from: c */
    public static final boolean f26183c;

    static {
        f26183c = (f26181a || m25183a("org.robolectric.Robolectric") == null) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static <T> Class<T> m25183a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Class<?> m25184b() {
        return f26182b;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m25185c() {
        return f26181a || !(f26182b == null || f26183c);
    }
}
