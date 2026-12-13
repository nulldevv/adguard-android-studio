package p080I7;

import p169S6.Annotations2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.f0, reason: use source file name */
/* JADX INFO: compiled from: TypeCapabilities.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeCapabilities2 {
    /* JADX INFO: renamed from: a */
    public static final TypeCapabilities3 m2669a(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        Annotations2 annotations2Mo2526M0 = kotlinType2.mo2526M0();
        TypeCapabilities3 typeCapabilities3 = annotations2Mo2526M0 instanceof TypeCapabilities3 ? (TypeCapabilities3) annotations2Mo2526M0 : null;
        if (typeCapabilities3 == null || !typeCapabilities3.mo2499y0()) {
            return null;
        }
        return typeCapabilities3;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m2670b(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        Annotations2 annotations2Mo2526M0 = kotlinType2.mo2526M0();
        TypeCapabilities3 typeCapabilities3 = annotations2Mo2526M0 instanceof TypeCapabilities3 ? (TypeCapabilities3) annotations2Mo2526M0 : null;
        if (typeCapabilities3 != null) {
            return typeCapabilities3.mo2499y0();
        }
        return false;
    }
}
