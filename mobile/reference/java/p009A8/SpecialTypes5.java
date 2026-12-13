package p009A8;

import java.util.List;
import p019B8.KotlinTypeRefiner;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.r, reason: use source file name */
/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class SpecialTypes5 extends KotlinType4 {
    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: H0 */
    public List<TypeProjection> mo251H0() {
        return mo328S0().mo251H0();
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo252I0() {
        return mo328S0().mo252I0();
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: J0 */
    public TypeConstructor mo253J0() {
        return mo328S0().mo253J0();
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo254K0() {
        return mo328S0().mo254K0();
    }

    /* JADX INFO: renamed from: S0 */
    public abstract KotlinType4 mo328S0();

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: T0 */
    public KotlinType4 mo329T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType2 kotlinType2Mo486a = kotlinTypeRefiner.mo486a(mo328S0());
        Intrinsics3.m34265e(kotlinType2Mo486a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return mo321U0((KotlinType4) kotlinType2Mo486a);
    }

    /* JADX INFO: renamed from: U0 */
    public abstract SpecialTypes5 mo321U0(KotlinType4 kotlinType4);

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: p */
    public MemberScope3 mo259p() {
        return mo328S0().mo259p();
    }
}
