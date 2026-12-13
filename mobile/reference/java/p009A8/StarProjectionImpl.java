package p009A8;

import p019B8.KotlinTypeRefiner;
import p068G7.KotlinBuiltIns;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.U, reason: use source file name */
/* JADX INFO: compiled from: StarProjectionImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class StarProjectionImpl extends TypeProjectionBase {

    /* JADX INFO: renamed from: a */
    public final KotlinType2 f314a;

    public StarProjectionImpl(KotlinBuiltIns kotlinBuiltIns) {
        Intrinsics3.m34267g(kotlinBuiltIns, "kotlinBuiltIns");
        KotlinType4 kotlinType4M3967I = kotlinBuiltIns.m3967I();
        Intrinsics3.m34266f(kotlinType4M3967I, "getNullableAnyType(...)");
        this.f314a = kotlinType4M3967I;
    }

    @Override // p009A8.TypeProjection
    /* JADX INFO: renamed from: a */
    public Variance mo344a() {
        return Variance.OUT_VARIANCE;
    }

    @Override // p009A8.TypeProjection
    /* JADX INFO: renamed from: b */
    public boolean mo345b() {
        return true;
    }

    @Override // p009A8.TypeProjection
    public KotlinType2 getType() {
        return this.f314a;
    }

    @Override // p009A8.TypeProjection
    /* JADX INFO: renamed from: q */
    public TypeProjection mo346q(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }
}
