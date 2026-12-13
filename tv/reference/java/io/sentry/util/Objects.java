package io.sentry.util;

import java.util.Arrays;

/* JADX INFO: renamed from: io.sentry.util.p, reason: use source file name */
/* JADX INFO: compiled from: Objects.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Objects {
    /* JADX INFO: renamed from: a */
    public static boolean m18572a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: renamed from: b */
    public static int m18573b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    /* JADX INFO: renamed from: c */
    public static <T> T m18574c(T t9, String str) {
        if (t9 != null) {
            return t9;
        }
        throw new IllegalArgumentException(str);
    }
}
