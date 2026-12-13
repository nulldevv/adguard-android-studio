package p080I7;

import p376m6.NoWhenBranchMatchedException;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.v0, reason: use source file name */
/* JADX INFO: compiled from: TypeWithEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeWithEnhancement4 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final KotlinType2 m2826a(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        if (kotlinType2 instanceof TypeWithEnhancement3) {
            return ((TypeWithEnhancement3) kotlinType2).mo2500E();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinType5 m2827b(KotlinType5 kotlinType5, KotlinType2 origin) {
        Intrinsics.m19859f(kotlinType5, "<this>");
        Intrinsics.m19859f(origin, "origin");
        return m2829d(kotlinType5, m2826a(origin));
    }

    /* JADX INFO: renamed from: c */
    public static final KotlinType5 m2828c(KotlinType5 kotlinType5, KotlinType2 origin, Function1<? super KotlinType2, ? extends KotlinType2> transform) {
        Intrinsics.m19859f(kotlinType5, "<this>");
        Intrinsics.m19859f(origin, "origin");
        Intrinsics.m19859f(transform, "transform");
        KotlinType2 kotlinType2M2826a = m2826a(origin);
        return m2829d(kotlinType5, kotlinType2M2826a != null ? transform.invoke(kotlinType2M2826a) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final KotlinType5 m2829d(KotlinType5 kotlinType5, KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType5, "<this>");
        if (kotlinType5 instanceof TypeWithEnhancement3) {
            return m2829d(((TypeWithEnhancement3) kotlinType5).getOrigin(), kotlinType2);
        }
        if (kotlinType2 == null || Intrinsics.m19854a(kotlinType2, kotlinType5)) {
            return kotlinType5;
        }
        if (kotlinType5 instanceof KotlinType4) {
            return new TypeWithEnhancement2((KotlinType4) kotlinType5, kotlinType2);
        }
        if (kotlinType5 instanceof KotlinType) {
            return new TypeWithEnhancement((KotlinType) kotlinType5, kotlinType2);
        }
        throw new NoWhenBranchMatchedException();
    }
}
