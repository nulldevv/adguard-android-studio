package p009A8;

import p019B8.KotlinTypeRefiner;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.S, reason: use source file name */
/* JADX INFO: compiled from: TypeWithEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeWithEnhancement2 extends SpecialTypes5 implements TypeWithEnhancement3 {

    /* JADX INFO: renamed from: i */
    public final KotlinType4 f312i;

    /* JADX INFO: renamed from: j */
    public final KotlinType2 f313j;

    public TypeWithEnhancement2(KotlinType4 delegate, KotlinType2 enhancement) {
        Intrinsics3.m34267g(delegate, "delegate");
        Intrinsics3.m34267g(enhancement, "enhancement");
        this.f312i = delegate;
        this.f313j = enhancement;
    }

    @Override // p009A8.TypeWithEnhancement3
    /* JADX INFO: renamed from: G */
    public KotlinType2 mo268G() {
        return this.f313j;
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo262N0(boolean z9) {
        KotlinType5 kotlinType5M602d = TypeWithEnhancement4.m602d(getOrigin().mo262N0(z9), mo268G().mo296M0().mo262N0(z9));
        Intrinsics3.m34265e(kotlinType5M602d, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (KotlinType4) kotlinType5M602d;
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: R0 */
    public KotlinType4 mo264P0(TypeAttributes2 newAttributes) {
        Intrinsics3.m34267g(newAttributes, "newAttributes");
        KotlinType5 kotlinType5M602d = TypeWithEnhancement4.m602d(getOrigin().mo264P0(newAttributes), mo268G());
        Intrinsics3.m34265e(kotlinType5M602d, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (KotlinType4) kotlinType5M602d;
    }

    @Override // p009A8.SpecialTypes5
    /* JADX INFO: renamed from: S0 */
    public KotlinType4 mo328S0() {
        return this.f312i;
    }

    @Override // p009A8.TypeWithEnhancement3
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public KotlinType4 getOrigin() {
        return mo328S0();
    }

    @Override // p009A8.SpecialTypes5
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public TypeWithEnhancement2 mo329T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType2 kotlinType2Mo486a = kotlinTypeRefiner.mo486a(mo328S0());
        Intrinsics3.m34265e(kotlinType2Mo486a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new TypeWithEnhancement2((KotlinType4) kotlinType2Mo486a, kotlinTypeRefiner.mo486a(mo268G()));
    }

    @Override // p009A8.SpecialTypes5
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public TypeWithEnhancement2 mo321U0(KotlinType4 delegate) {
        Intrinsics3.m34267g(delegate, "delegate");
        return new TypeWithEnhancement2(delegate, mo268G());
    }

    @Override // p009A8.KotlinType4
    public String toString() {
        return "[@EnhancedForWarnings(" + mo268G() + ")] " + getOrigin();
    }
}
