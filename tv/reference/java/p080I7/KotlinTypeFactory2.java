package p080I7;

import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.K, reason: use source file name */
/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinTypeFactory2 extends KotlinTypeFactory6 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinTypeFactory2(KotlinType4 delegate) {
        super(delegate);
        Intrinsics.m19859f(delegate, "delegate");
    }

    @Override // p080I7.SpecialTypes5, p080I7.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo2486K0() {
        return false;
    }

    @Override // p080I7.SpecialTypes5
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public KotlinTypeFactory2 mo2551U0(KotlinType4 delegate) {
        Intrinsics.m19859f(delegate, "delegate");
        return new KotlinTypeFactory2(delegate);
    }
}
