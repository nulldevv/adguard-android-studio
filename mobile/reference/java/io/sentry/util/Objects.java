package io.sentry.util;

import java.util.Arrays;

/* JADX INFO: renamed from: io.sentry.util.p, reason: use source file name */
/* JADX INFO: compiled from: Objects.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Objects {
    /* JADX INFO: renamed from: a */
    public static boolean m32752a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: renamed from: b */
    public static int m32753b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    /* JADX INFO: renamed from: c */
    public static <T> T m32754c(T t10, String str) {
        if (t10 != null) {
            return t10;
        }
        throw new IllegalArgumentException(str);
    }
}
