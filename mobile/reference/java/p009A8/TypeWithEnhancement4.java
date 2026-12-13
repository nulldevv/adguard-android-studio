package p009A8;

import p323e7.NoWhenBranchMatchedException;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.v0, reason: use source file name */
/* JADX INFO: compiled from: TypeWithEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeWithEnhancement4 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final KotlinType2 m599a(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        if (kotlinType2 instanceof TypeWithEnhancement3) {
            return ((TypeWithEnhancement3) kotlinType2).mo268G();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinType5 m600b(KotlinType5 kotlinType5, KotlinType2 origin) {
        Intrinsics3.m34267g(kotlinType5, "<this>");
        Intrinsics3.m34267g(origin, "origin");
        return m602d(kotlinType5, m599a(origin));
    }

    /* JADX INFO: renamed from: c */
    public static final KotlinType5 m601c(KotlinType5 kotlinType5, KotlinType2 origin, Function1<? super KotlinType2, ? extends KotlinType2> transform) {
        Intrinsics3.m34267g(kotlinType5, "<this>");
        Intrinsics3.m34267g(origin, "origin");
        Intrinsics3.m34267g(transform, "transform");
        KotlinType2 kotlinType2M599a = m599a(origin);
        return m602d(kotlinType5, kotlinType2M599a != null ? transform.invoke(kotlinType2M599a) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final KotlinType5 m602d(KotlinType5 kotlinType5, KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType5, "<this>");
        if (kotlinType5 instanceof TypeWithEnhancement3) {
            return m602d(((TypeWithEnhancement3) kotlinType5).getOrigin(), kotlinType2);
        }
        if (kotlinType2 == null || Intrinsics3.m34262b(kotlinType2, kotlinType5)) {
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
