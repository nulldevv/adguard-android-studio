package p009A8;

import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.s, reason: use source file name */
/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KotlinTypeFactory6 extends SpecialTypes5 {

    /* JADX INFO: renamed from: i */
    public final KotlinType4 f418i;

    public KotlinTypeFactory6(KotlinType4 delegate) {
        Intrinsics3.m34267g(delegate, "delegate");
        this.f418i = delegate;
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo262N0(boolean z9) {
        return z9 == mo254K0() ? this : mo328S0().mo262N0(z9).mo264P0(mo252I0());
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: R0 */
    public KotlinType4 mo264P0(TypeAttributes2 newAttributes) {
        Intrinsics3.m34267g(newAttributes, "newAttributes");
        return newAttributes != mo252I0() ? new KotlinTypeFactory5(this, newAttributes) : this;
    }

    @Override // p009A8.SpecialTypes5
    /* JADX INFO: renamed from: S0 */
    public KotlinType4 mo328S0() {
        return this.f418i;
    }
}
