package p080I7;

import p089J7.KotlinTypeRefiner;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.a, reason: use source file name */
/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SpecialTypes3 extends SpecialTypes5 {

    /* JADX INFO: renamed from: i */
    public final KotlinType4 f2247i;

    /* JADX INFO: renamed from: j */
    public final KotlinType4 f2248j;

    public SpecialTypes3(KotlinType4 delegate, KotlinType4 abbreviation) {
        Intrinsics.m19859f(delegate, "delegate");
        Intrinsics.m19859f(abbreviation, "abbreviation");
        this.f2247i = delegate;
        this.f2248j = abbreviation;
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: R0 */
    public KotlinType4 mo2495P0(TypeAttributes2 newAttributes) {
        Intrinsics.m19859f(newAttributes, "newAttributes");
        return new SpecialTypes3(mo2558S0().mo2495P0(newAttributes), this.f2248j);
    }

    @Override // p080I7.SpecialTypes5
    /* JADX INFO: renamed from: S0 */
    public KotlinType4 mo2558S0() {
        return this.f2247i;
    }

    /* JADX INFO: renamed from: T */
    public final KotlinType4 m2604T() {
        return mo2558S0();
    }

    /* JADX INFO: renamed from: V0 */
    public final KotlinType4 m2605V0() {
        return this.f2248j;
    }

    @Override // p080I7.KotlinType4
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public SpecialTypes3 mo2493N0(boolean z9) {
        return new SpecialTypes3(mo2558S0().mo2493N0(z9), this.f2248j.mo2493N0(z9));
    }

    @Override // p080I7.SpecialTypes5
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public SpecialTypes3 mo2559T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType2 kotlinType2Mo2713a = kotlinTypeRefiner.mo2713a(mo2558S0());
        Intrinsics.m19857d(kotlinType2Mo2713a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        KotlinType2 kotlinType2Mo2713a2 = kotlinTypeRefiner.mo2713a(this.f2248j);
        Intrinsics.m19857d(kotlinType2Mo2713a2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new SpecialTypes3((KotlinType4) kotlinType2Mo2713a, (KotlinType4) kotlinType2Mo2713a2);
    }

    @Override // p080I7.SpecialTypes5
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public SpecialTypes3 mo2551U0(KotlinType4 delegate) {
        Intrinsics.m19859f(delegate, "delegate");
        return new SpecialTypes3(delegate, this.f2248j);
    }
}
