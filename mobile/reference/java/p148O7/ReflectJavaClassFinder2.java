package p148O7;

import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O7.e, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaClassFinder2 {
    /* JADX INFO: renamed from: a */
    public static final Class<?> m9304a(ClassLoader classLoader, String fqName) {
        Intrinsics3.m34267g(classLoader, "<this>");
        Intrinsics3.m34267g(fqName, "fqName");
        try {
            return Class.forName(fqName, false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
