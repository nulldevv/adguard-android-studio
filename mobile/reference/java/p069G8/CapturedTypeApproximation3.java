package p069G8;

import p009A8.KotlinType2;
import p019B8.KotlinTypeChecker;
import p098J7.TypeParameterDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G8.c, reason: use source file name */
/* JADX INFO: compiled from: CapturedTypeApproximation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CapturedTypeApproximation3 {

    /* JADX INFO: renamed from: a */
    public final TypeParameterDescriptor f2856a;

    /* JADX INFO: renamed from: b */
    public final KotlinType2 f2857b;

    /* JADX INFO: renamed from: c */
    public final KotlinType2 f2858c;

    public CapturedTypeApproximation3(TypeParameterDescriptor typeParameter, KotlinType2 inProjection, KotlinType2 outProjection) {
        Intrinsics3.m34267g(typeParameter, "typeParameter");
        Intrinsics3.m34267g(inProjection, "inProjection");
        Intrinsics3.m34267g(outProjection, "outProjection");
        this.f2856a = typeParameter;
        this.f2857b = inProjection;
        this.f2858c = outProjection;
    }

    /* JADX INFO: renamed from: a */
    public final KotlinType2 m4048a() {
        return this.f2857b;
    }

    /* JADX INFO: renamed from: b */
    public final KotlinType2 m4049b() {
        return this.f2858c;
    }

    /* JADX INFO: renamed from: c */
    public final TypeParameterDescriptor m4050c() {
        return this.f2856a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m4051d() {
        return KotlinTypeChecker.f560a.mo858b(this.f2857b, this.f2858c);
    }
}
