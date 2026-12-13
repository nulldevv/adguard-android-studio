package p009A8;

import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.Q, reason: use source file name */
/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinTypeFactory5 extends KotlinTypeFactory6 {

    /* JADX INFO: renamed from: j */
    public final TypeAttributes2 f311j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinTypeFactory5(KotlinType4 delegate, TypeAttributes2 attributes) {
        super(delegate);
        Intrinsics3.m34267g(delegate, "delegate");
        Intrinsics3.m34267g(attributes, "attributes");
        this.f311j = attributes;
    }

    @Override // p009A8.SpecialTypes5, p009A8.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo252I0() {
        return this.f311j;
    }

    @Override // p009A8.SpecialTypes5
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public KotlinTypeFactory5 mo321U0(KotlinType4 delegate) {
        Intrinsics3.m34267g(delegate, "delegate");
        return new KotlinTypeFactory5(delegate, mo252I0());
    }
}
