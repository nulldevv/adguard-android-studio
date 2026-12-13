package p080I7;

import p089J7.KotlinTypeRefiner;
import p133O6.KotlinBuiltIns;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.U, reason: use source file name */
/* JADX INFO: compiled from: StarProjectionImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class StarProjectionImpl extends TypeProjectionBase {

    /* JADX INFO: renamed from: a */
    public final KotlinType2 f2231a;

    public StarProjectionImpl(KotlinBuiltIns kotlinBuiltIns) {
        Intrinsics.m19859f(kotlinBuiltIns, "kotlinBuiltIns");
        KotlinType4 kotlinType4M4908I = kotlinBuiltIns.m4908I();
        Intrinsics.m19858e(kotlinType4M4908I, "getNullableAnyType(...)");
        this.f2231a = kotlinType4M4908I;
    }

    @Override // p080I7.TypeProjection
    /* JADX INFO: renamed from: a */
    public Variance mo2574a() {
        return Variance.OUT_VARIANCE;
    }

    @Override // p080I7.TypeProjection
    /* JADX INFO: renamed from: b */
    public boolean mo2575b() {
        return true;
    }

    @Override // p080I7.TypeProjection
    public KotlinType2 getType() {
        return this.f2231a;
    }

    @Override // p080I7.TypeProjection
    /* JADX INFO: renamed from: p */
    public TypeProjection mo2576p(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }
}
