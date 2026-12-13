package io.sentry.android.core.internal.util;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.d, reason: use source file name */
/* JADX INFO: compiled from: ClassUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public class ClassUtil2 {
    /* JADX INFO: renamed from: a */
    public static String m16816a(Object obj) {
        if (obj == null) {
            return null;
        }
        String canonicalName = obj.getClass().getCanonicalName();
        return canonicalName != null ? canonicalName : obj.getClass().getSimpleName();
    }
}
