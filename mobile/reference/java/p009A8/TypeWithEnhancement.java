package p009A8;

import p019B8.KotlinTypeRefiner;
import p401l8.DescriptorRenderer2;
import p401l8.DescriptorRenderer4;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.C, reason: use source file name */
/* JADX INFO: compiled from: TypeWithEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeWithEnhancement extends KotlinType implements TypeWithEnhancement3 {

    /* JADX INFO: renamed from: k */
    public final KotlinType f274k;

    /* JADX INFO: renamed from: l */
    public final KotlinType2 f275l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TypeWithEnhancement(KotlinType origin, KotlinType2 enhancement) {
        super(origin.m256R0(), origin.m257S0());
        Intrinsics3.m34267g(origin, "origin");
        Intrinsics3.m34267g(enhancement, "enhancement");
        this.f274k = origin;
        this.f275l = enhancement;
    }

    @Override // p009A8.TypeWithEnhancement3
    /* JADX INFO: renamed from: G */
    public KotlinType2 mo268G() {
        return this.f275l;
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: N0 */
    public KotlinType5 mo262N0(boolean z9) {
        return TypeWithEnhancement4.m602d(getOrigin().mo262N0(z9), mo268G().mo296M0().mo262N0(z9));
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: P0 */
    public KotlinType5 mo264P0(TypeAttributes2 newAttributes) {
        Intrinsics3.m34267g(newAttributes, "newAttributes");
        return TypeWithEnhancement4.m602d(getOrigin().mo264P0(newAttributes), mo268G());
    }

    @Override // p009A8.KotlinType
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo255Q0() {
        return getOrigin().mo255Q0();
    }

    @Override // p009A8.KotlinType
    /* JADX INFO: renamed from: T0 */
    public String mo258T0(DescriptorRenderer2 renderer, DescriptorRenderer4 options) {
        Intrinsics3.m34267g(renderer, "renderer");
        Intrinsics3.m34267g(options, "options");
        return options.mo34519f() ? renderer.mo34408w(mo268G()) : getOrigin().mo258T0(renderer, options);
    }

    @Override // p009A8.TypeWithEnhancement3
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public KotlinType getOrigin() {
        return this.f274k;
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public TypeWithEnhancement mo329T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType2 kotlinType2Mo486a = kotlinTypeRefiner.mo486a(getOrigin());
        Intrinsics3.m34265e(kotlinType2Mo486a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return new TypeWithEnhancement((KotlinType) kotlinType2Mo486a, kotlinTypeRefiner.mo486a(mo268G()));
    }

    @Override // p009A8.KotlinType
    public String toString() {
        return "[@EnhancedForWarnings(" + mo268G() + ")] " + getOrigin();
    }
}
