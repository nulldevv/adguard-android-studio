package p080I7;

import java.util.List;
import p017B7.MemberScope3;
import p116M7.InterfaceC0998g;
import p447t7.DescriptorRenderer2;
import p447t7.DescriptorRenderer4;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.A, reason: use source file name */
/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KotlinType extends KotlinType5 implements InterfaceC0998g {

    /* JADX INFO: renamed from: i */
    public final KotlinType4 f2186i;

    /* JADX INFO: renamed from: j */
    public final KotlinType4 f2187j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinType(KotlinType4 lowerBound, KotlinType4 upperBound) {
        super(null);
        Intrinsics.m19859f(lowerBound, "lowerBound");
        Intrinsics.m19859f(upperBound, "upperBound");
        this.f2186i = lowerBound;
        this.f2187j = upperBound;
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: H0 */
    public List<TypeProjection> mo2483H0() {
        return mo2487Q0().mo2483H0();
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo2484I0() {
        return mo2487Q0().mo2484I0();
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: J0 */
    public TypeConstructor mo2485J0() {
        return mo2487Q0().mo2485J0();
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo2486K0() {
        return mo2487Q0().mo2486K0();
    }

    /* JADX INFO: renamed from: Q0 */
    public abstract KotlinType4 mo2487Q0();

    /* JADX INFO: renamed from: R0 */
    public final KotlinType4 m2488R0() {
        return this.f2186i;
    }

    /* JADX INFO: renamed from: S0 */
    public final KotlinType4 m2489S0() {
        return this.f2187j;
    }

    /* JADX INFO: renamed from: T0 */
    public abstract String mo2490T0(DescriptorRenderer2 descriptorRenderer2, DescriptorRenderer4 descriptorRenderer4);

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: o */
    public MemberScope3 mo2491o() {
        return mo2487Q0().mo2491o();
    }

    public String toString() {
        return DescriptorRenderer2.f20823j.mo24807w(this);
    }
}
