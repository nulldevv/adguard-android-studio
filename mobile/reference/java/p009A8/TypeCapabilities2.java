package p009A8;

import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.f0, reason: use source file name */
/* JADX INFO: compiled from: TypeCapabilities.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeCapabilities2 {
    /* JADX INFO: renamed from: a */
    public static final TypeCapabilities3 m440a(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        Object objMo296M0 = kotlinType2.mo296M0();
        TypeCapabilities3 typeCapabilities3 = objMo296M0 instanceof TypeCapabilities3 ? (TypeCapabilities3) objMo296M0 : null;
        if (typeCapabilities3 == null || !typeCapabilities3.mo267u0()) {
            return null;
        }
        return typeCapabilities3;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m441b(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        Object objMo296M0 = kotlinType2.mo296M0();
        TypeCapabilities3 typeCapabilities3 = objMo296M0 instanceof TypeCapabilities3 ? (TypeCapabilities3) objMo296M0 : null;
        if (typeCapabilities3 != null) {
            return typeCapabilities3.mo267u0();
        }
        return false;
    }
}
