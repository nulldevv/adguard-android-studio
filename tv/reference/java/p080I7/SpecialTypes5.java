package p080I7;

import java.util.List;
import p017B7.MemberScope3;
import p089J7.KotlinTypeRefiner;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.r, reason: use source file name */
/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class SpecialTypes5 extends KotlinType4 {
    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: H0 */
    public List<TypeProjection> mo2483H0() {
        return mo2558S0().mo2483H0();
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo2484I0() {
        return mo2558S0().mo2484I0();
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: J0 */
    public TypeConstructor mo2485J0() {
        return mo2558S0().mo2485J0();
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo2486K0() {
        return mo2558S0().mo2486K0();
    }

    /* JADX INFO: renamed from: S0 */
    public abstract KotlinType4 mo2558S0();

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: T0 */
    public KotlinType4 mo2559T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType2 kotlinType2Mo2713a = kotlinTypeRefiner.mo2713a(mo2558S0());
        Intrinsics.m19857d(kotlinType2Mo2713a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return mo2551U0((KotlinType4) kotlinType2Mo2713a);
    }

    /* JADX INFO: renamed from: U0 */
    public abstract SpecialTypes5 mo2551U0(KotlinType4 kotlinType4);

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: o */
    public MemberScope3 mo2491o() {
        return mo2558S0().mo2491o();
    }
}
