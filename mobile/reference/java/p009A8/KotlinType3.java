package p009A8;

import p029C8.ErrorType;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.I, reason: use source file name */
/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinType3 {
    /* JADX INFO: renamed from: a */
    public static final boolean m314a(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        KotlinType5 kotlinType5Mo296M0 = kotlinType2.mo296M0();
        return (kotlinType5Mo296M0 instanceof ErrorType) || ((kotlinType5Mo296M0 instanceof KotlinType) && (((KotlinType) kotlinType5Mo296M0).mo255Q0() instanceof ErrorType));
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m315b(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        return TypeUtils.m580l(kotlinType2);
    }
}
