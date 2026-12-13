package p109K8;

import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K8.d, reason: use source file name */
/* JADX INFO: compiled from: exceptionUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class exceptionUtils {
    /* JADX INFO: renamed from: a */
    public static final boolean m7245a(Throwable th) {
        Intrinsics3.m34267g(th, "<this>");
        Class<?> superclass = th.getClass();
        while (!Intrinsics3.m34262b(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final RuntimeException m7246b(Throwable e10) throws Throwable {
        Intrinsics3.m34267g(e10, "e");
        throw e10;
    }
}
