package p205W6;

import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W6.e, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaClassFinder2 {
    /* JADX INFO: renamed from: a */
    public static final Class<?> m7373a(ClassLoader classLoader, String fqName) {
        Intrinsics.m19859f(classLoader, "<this>");
        Intrinsics.m19859f(fqName, "fqName");
        try {
            return Class.forName(fqName, false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
