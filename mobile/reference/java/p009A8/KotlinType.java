package p009A8;

import java.util.List;
import p049E8.InterfaceC0509g;
import p401l8.DescriptorRenderer2;
import p401l8.DescriptorRenderer4;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.A, reason: use source file name */
/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KotlinType extends KotlinType5 implements InterfaceC0509g {

    /* JADX INFO: renamed from: i */
    public final KotlinType4 f269i;

    /* JADX INFO: renamed from: j */
    public final KotlinType4 f270j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinType(KotlinType4 lowerBound, KotlinType4 upperBound) {
        super(null);
        Intrinsics3.m34267g(lowerBound, "lowerBound");
        Intrinsics3.m34267g(upperBound, "upperBound");
        this.f269i = lowerBound;
        this.f270j = upperBound;
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: H0 */
    public List<TypeProjection> mo251H0() {
        return mo255Q0().mo251H0();
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo252I0() {
        return mo255Q0().mo252I0();
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: J0 */
    public TypeConstructor mo253J0() {
        return mo255Q0().mo253J0();
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo254K0() {
        return mo255Q0().mo254K0();
    }

    /* JADX INFO: renamed from: Q0 */
    public abstract KotlinType4 mo255Q0();

    /* JADX INFO: renamed from: R0 */
    public final KotlinType4 m256R0() {
        return this.f269i;
    }

    /* JADX INFO: renamed from: S0 */
    public final KotlinType4 m257S0() {
        return this.f270j;
    }

    /* JADX INFO: renamed from: T0 */
    public abstract String mo258T0(DescriptorRenderer2 descriptorRenderer2, DescriptorRenderer4 descriptorRenderer4);

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: p */
    public MemberScope3 mo259p() {
        return mo255Q0().mo259p();
    }

    public String toString() {
        return DescriptorRenderer2.f37029j.mo34408w(this);
    }
}
