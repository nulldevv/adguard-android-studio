package p080I7;

import p098K7.ErrorType;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.I, reason: use source file name */
/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinType3 {
    /* JADX INFO: renamed from: a */
    public static final boolean m2544a(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        KotlinType5 kotlinType5Mo2526M0 = kotlinType2.mo2526M0();
        return (kotlinType5Mo2526M0 instanceof ErrorType) || ((kotlinType5Mo2526M0 instanceof KotlinType) && (((KotlinType) kotlinType5Mo2526M0).mo2487Q0() instanceof ErrorType));
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m2545b(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        return TypeUtils.m2807l(kotlinType2);
    }
}
