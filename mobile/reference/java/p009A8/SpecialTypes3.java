package p009A8;

import p019B8.KotlinTypeRefiner;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.a, reason: use source file name */
/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SpecialTypes3 extends SpecialTypes5 {

    /* JADX INFO: renamed from: i */
    public final KotlinType4 f330i;

    /* JADX INFO: renamed from: j */
    public final KotlinType4 f331j;

    public SpecialTypes3(KotlinType4 delegate, KotlinType4 abbreviation) {
        Intrinsics3.m34267g(delegate, "delegate");
        Intrinsics3.m34267g(abbreviation, "abbreviation");
        this.f330i = delegate;
        this.f331j = abbreviation;
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: R0 */
    public KotlinType4 mo264P0(TypeAttributes2 newAttributes) {
        Intrinsics3.m34267g(newAttributes, "newAttributes");
        return new SpecialTypes3(mo328S0().mo264P0(newAttributes), this.f331j);
    }

    /* JADX INFO: renamed from: S */
    public final KotlinType4 m374S() {
        return mo328S0();
    }

    @Override // p009A8.SpecialTypes5
    /* JADX INFO: renamed from: S0 */
    public KotlinType4 mo328S0() {
        return this.f330i;
    }

    /* JADX INFO: renamed from: V0 */
    public final KotlinType4 m375V0() {
        return this.f331j;
    }

    @Override // p009A8.KotlinType4
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public SpecialTypes3 mo262N0(boolean z9) {
        return new SpecialTypes3(mo328S0().mo262N0(z9), this.f331j.mo262N0(z9));
    }

    @Override // p009A8.SpecialTypes5
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public SpecialTypes3 mo329T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType2 kotlinType2Mo486a = kotlinTypeRefiner.mo486a(mo328S0());
        Intrinsics3.m34265e(kotlinType2Mo486a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        KotlinType2 kotlinType2Mo486a2 = kotlinTypeRefiner.mo486a(this.f331j);
        Intrinsics3.m34265e(kotlinType2Mo486a2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new SpecialTypes3((KotlinType4) kotlinType2Mo486a, (KotlinType4) kotlinType2Mo486a2);
    }

    @Override // p009A8.SpecialTypes5
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public SpecialTypes3 mo321U0(KotlinType4 delegate) {
        Intrinsics3.m34267g(delegate, "delegate");
        return new SpecialTypes3(delegate, this.f331j);
    }
}
