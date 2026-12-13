package p009A8;

import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.M, reason: use source file name */
/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinTypeFactory3 extends KotlinTypeFactory6 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinTypeFactory3(KotlinType4 delegate) {
        super(delegate);
        Intrinsics3.m34267g(delegate, "delegate");
    }

    @Override // p009A8.SpecialTypes5, p009A8.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo254K0() {
        return true;
    }

    @Override // p009A8.SpecialTypes5
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public KotlinTypeFactory3 mo321U0(KotlinType4 delegate) {
        Intrinsics3.m34267g(delegate, "delegate");
        return new KotlinTypeFactory3(delegate);
    }
}
