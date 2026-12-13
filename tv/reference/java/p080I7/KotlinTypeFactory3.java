package p080I7;

import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.M, reason: use source file name */
/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinTypeFactory3 extends KotlinTypeFactory6 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinTypeFactory3(KotlinType4 delegate) {
        super(delegate);
        Intrinsics.m19859f(delegate, "delegate");
    }

    @Override // p080I7.SpecialTypes5, p080I7.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo2486K0() {
        return true;
    }

    @Override // p080I7.SpecialTypes5
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public KotlinTypeFactory3 mo2551U0(KotlinType4 delegate) {
        Intrinsics.m19859f(delegate, "delegate");
        return new KotlinTypeFactory3(delegate);
    }
}
