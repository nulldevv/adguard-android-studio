package p009A8;

import p323e7.NoWhenBranchMatchedException;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.D, reason: use source file name */
/* JADX INFO: compiled from: flexibleTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class flexibleTypes2 {
    /* JADX INFO: renamed from: a */
    public static final KotlinType m271a(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        KotlinType5 kotlinType5Mo296M0 = kotlinType2.mo296M0();
        Intrinsics3.m34265e(kotlinType5Mo296M0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return (KotlinType) kotlinType5Mo296M0;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m272b(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        return kotlinType2.mo296M0() instanceof KotlinType;
    }

    /* JADX INFO: renamed from: c */
    public static final KotlinType4 m273c(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        KotlinType5 kotlinType5Mo296M0 = kotlinType2.mo296M0();
        if (kotlinType5Mo296M0 instanceof KotlinType) {
            return ((KotlinType) kotlinType5Mo296M0).m256R0();
        }
        if (kotlinType5Mo296M0 instanceof KotlinType4) {
            return (KotlinType4) kotlinType5Mo296M0;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: d */
    public static final KotlinType4 m274d(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        KotlinType5 kotlinType5Mo296M0 = kotlinType2.mo296M0();
        if (kotlinType5Mo296M0 instanceof KotlinType) {
            return ((KotlinType) kotlinType5Mo296M0).m257S0();
        }
        if (kotlinType5Mo296M0 instanceof KotlinType4) {
            return (KotlinType4) kotlinType5Mo296M0;
        }
        throw new NoWhenBranchMatchedException();
    }
}
