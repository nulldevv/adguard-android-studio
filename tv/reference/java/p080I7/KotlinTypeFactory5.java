package p080I7;

import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.Q, reason: use source file name */
/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinTypeFactory5 extends KotlinTypeFactory6 {

    /* JADX INFO: renamed from: j */
    public final TypeAttributes2 f2228j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinTypeFactory5(KotlinType4 delegate, TypeAttributes2 attributes) {
        super(delegate);
        Intrinsics.m19859f(delegate, "delegate");
        Intrinsics.m19859f(attributes, "attributes");
        this.f2228j = attributes;
    }

    @Override // p080I7.SpecialTypes5, p080I7.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo2484I0() {
        return this.f2228j;
    }

    @Override // p080I7.SpecialTypes5
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public KotlinTypeFactory5 mo2551U0(KotlinType4 delegate) {
        Intrinsics.m19859f(delegate, "delegate");
        return new KotlinTypeFactory5(delegate, mo2484I0());
    }
}
