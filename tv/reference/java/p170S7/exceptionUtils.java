package p170S7;

import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: S7.d, reason: use source file name */
/* JADX INFO: compiled from: exceptionUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class exceptionUtils {
    /* JADX INFO: renamed from: a */
    public static final boolean m6171a(Throwable th) {
        Intrinsics.m19859f(th, "<this>");
        Class<?> superclass = th.getClass();
        while (!Intrinsics.m19854a(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final RuntimeException m6172b(Throwable e9) throws Throwable {
        Intrinsics.m19859f(e9, "e");
        throw e9;
    }
}
