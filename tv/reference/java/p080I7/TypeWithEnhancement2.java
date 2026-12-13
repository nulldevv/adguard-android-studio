package p080I7;

import p089J7.KotlinTypeRefiner;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.S, reason: use source file name */
/* JADX INFO: compiled from: TypeWithEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeWithEnhancement2 extends SpecialTypes5 implements TypeWithEnhancement3 {

    /* JADX INFO: renamed from: i */
    public final KotlinType4 f2229i;

    /* JADX INFO: renamed from: j */
    public final KotlinType2 f2230j;

    public TypeWithEnhancement2(KotlinType4 delegate, KotlinType2 enhancement) {
        Intrinsics.m19859f(delegate, "delegate");
        Intrinsics.m19859f(enhancement, "enhancement");
        this.f2229i = delegate;
        this.f2230j = enhancement;
    }

    @Override // p080I7.TypeWithEnhancement3
    /* JADX INFO: renamed from: E */
    public KotlinType2 mo2500E() {
        return this.f2230j;
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo2493N0(boolean z9) {
        KotlinType5 kotlinType5M2829d = TypeWithEnhancement4.m2829d(getOrigin().mo2493N0(z9), mo2500E().mo2526M0().mo2493N0(z9));
        Intrinsics.m19857d(kotlinType5M2829d, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (KotlinType4) kotlinType5M2829d;
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: R0 */
    public KotlinType4 mo2495P0(TypeAttributes2 newAttributes) {
        Intrinsics.m19859f(newAttributes, "newAttributes");
        KotlinType5 kotlinType5M2829d = TypeWithEnhancement4.m2829d(getOrigin().mo2495P0(newAttributes), mo2500E());
        Intrinsics.m19857d(kotlinType5M2829d, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (KotlinType4) kotlinType5M2829d;
    }

    @Override // p080I7.SpecialTypes5
    /* JADX INFO: renamed from: S0 */
    public KotlinType4 mo2558S0() {
        return this.f2229i;
    }

    @Override // p080I7.TypeWithEnhancement3
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public KotlinType4 getOrigin() {
        return mo2558S0();
    }

    @Override // p080I7.SpecialTypes5
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public TypeWithEnhancement2 mo2559T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType2 kotlinType2Mo2713a = kotlinTypeRefiner.mo2713a(mo2558S0());
        Intrinsics.m19857d(kotlinType2Mo2713a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new TypeWithEnhancement2((KotlinType4) kotlinType2Mo2713a, kotlinTypeRefiner.mo2713a(mo2500E()));
    }

    @Override // p080I7.SpecialTypes5
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public TypeWithEnhancement2 mo2551U0(KotlinType4 delegate) {
        Intrinsics.m19859f(delegate, "delegate");
        return new TypeWithEnhancement2(delegate, mo2500E());
    }

    @Override // p080I7.KotlinType4
    public String toString() {
        return "[@EnhancedForWarnings(" + mo2500E() + ")] " + getOrigin();
    }
}
