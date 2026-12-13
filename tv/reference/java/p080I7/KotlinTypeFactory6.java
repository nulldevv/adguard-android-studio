package p080I7;

import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.s, reason: use source file name */
/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KotlinTypeFactory6 extends SpecialTypes5 {

    /* JADX INFO: renamed from: i */
    public final KotlinType4 f2335i;

    public KotlinTypeFactory6(KotlinType4 delegate) {
        Intrinsics.m19859f(delegate, "delegate");
        this.f2335i = delegate;
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo2493N0(boolean z9) {
        return z9 == mo2486K0() ? this : mo2558S0().mo2493N0(z9).mo2495P0(mo2484I0());
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: R0 */
    public KotlinType4 mo2495P0(TypeAttributes2 newAttributes) {
        Intrinsics.m19859f(newAttributes, "newAttributes");
        return newAttributes != mo2484I0() ? new KotlinTypeFactory5(this, newAttributes) : this;
    }

    @Override // p080I7.SpecialTypes5
    /* JADX INFO: renamed from: S0 */
    public KotlinType4 mo2558S0() {
        return this.f2335i;
    }
}
