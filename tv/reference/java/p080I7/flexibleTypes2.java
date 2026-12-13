package p080I7;

import p376m6.NoWhenBranchMatchedException;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.D, reason: use source file name */
/* JADX INFO: compiled from: flexibleTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class flexibleTypes2 {
    /* JADX INFO: renamed from: a */
    public static final KotlinType m2503a(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        KotlinType5 kotlinType5Mo2526M0 = kotlinType2.mo2526M0();
        Intrinsics.m19857d(kotlinType5Mo2526M0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return (KotlinType) kotlinType5Mo2526M0;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m2504b(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        return kotlinType2.mo2526M0() instanceof KotlinType;
    }

    /* JADX INFO: renamed from: c */
    public static final KotlinType4 m2505c(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        KotlinType5 kotlinType5Mo2526M0 = kotlinType2.mo2526M0();
        if (kotlinType5Mo2526M0 instanceof KotlinType) {
            return ((KotlinType) kotlinType5Mo2526M0).m2488R0();
        }
        if (kotlinType5Mo2526M0 instanceof KotlinType4) {
            return (KotlinType4) kotlinType5Mo2526M0;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: d */
    public static final KotlinType4 m2506d(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        KotlinType5 kotlinType5Mo2526M0 = kotlinType2.mo2526M0();
        if (kotlinType5Mo2526M0 instanceof KotlinType) {
            return ((KotlinType) kotlinType5Mo2526M0).m2489S0();
        }
        if (kotlinType5Mo2526M0 instanceof KotlinType4) {
            return (KotlinType4) kotlinType5Mo2526M0;
        }
        throw new NoWhenBranchMatchedException();
    }
}
