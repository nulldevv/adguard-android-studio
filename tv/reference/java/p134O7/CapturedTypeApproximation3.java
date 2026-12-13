package p134O7;

import p080I7.KotlinType2;
import p089J7.KotlinTypeChecker;
import p160R6.TypeParameterDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: O7.c, reason: use source file name */
/* JADX INFO: compiled from: CapturedTypeApproximation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CapturedTypeApproximation3 {

    /* JADX INFO: renamed from: a */
    public final TypeParameterDescriptor f4190a;

    /* JADX INFO: renamed from: b */
    public final KotlinType2 f4191b;

    /* JADX INFO: renamed from: c */
    public final KotlinType2 f4192c;

    public CapturedTypeApproximation3(TypeParameterDescriptor typeParameter, KotlinType2 inProjection, KotlinType2 outProjection) {
        Intrinsics.m19859f(typeParameter, "typeParameter");
        Intrinsics.m19859f(inProjection, "inProjection");
        Intrinsics.m19859f(outProjection, "outProjection");
        this.f4190a = typeParameter;
        this.f4191b = inProjection;
        this.f4192c = outProjection;
    }

    /* JADX INFO: renamed from: a */
    public final KotlinType2 m4989a() {
        return this.f4191b;
    }

    /* JADX INFO: renamed from: b */
    public final KotlinType2 m4990b() {
        return this.f4192c;
    }

    /* JADX INFO: renamed from: c */
    public final TypeParameterDescriptor m4991c() {
        return this.f4190a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m4992d() {
        return KotlinTypeChecker.f2458a.mo3045c(this.f4191b, this.f4192c);
    }
}
