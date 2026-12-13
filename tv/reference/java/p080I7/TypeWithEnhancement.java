package p080I7;

import p089J7.KotlinTypeRefiner;
import p447t7.DescriptorRenderer2;
import p447t7.DescriptorRenderer4;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.C, reason: use source file name */
/* JADX INFO: compiled from: TypeWithEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeWithEnhancement extends KotlinType implements TypeWithEnhancement3 {

    /* JADX INFO: renamed from: k */
    public final KotlinType f2191k;

    /* JADX INFO: renamed from: l */
    public final KotlinType2 f2192l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TypeWithEnhancement(KotlinType origin, KotlinType2 enhancement) {
        super(origin.m2488R0(), origin.m2489S0());
        Intrinsics.m19859f(origin, "origin");
        Intrinsics.m19859f(enhancement, "enhancement");
        this.f2191k = origin;
        this.f2192l = enhancement;
    }

    @Override // p080I7.TypeWithEnhancement3
    /* JADX INFO: renamed from: E */
    public KotlinType2 mo2500E() {
        return this.f2192l;
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: N0 */
    public KotlinType5 mo2493N0(boolean z9) {
        return TypeWithEnhancement4.m2829d(getOrigin().mo2493N0(z9), mo2500E().mo2526M0().mo2493N0(z9));
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: P0 */
    public KotlinType5 mo2495P0(TypeAttributes2 newAttributes) {
        Intrinsics.m19859f(newAttributes, "newAttributes");
        return TypeWithEnhancement4.m2829d(getOrigin().mo2495P0(newAttributes), mo2500E());
    }

    @Override // p080I7.KotlinType
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo2487Q0() {
        return getOrigin().mo2487Q0();
    }

    @Override // p080I7.KotlinType
    /* JADX INFO: renamed from: T0 */
    public String mo2490T0(DescriptorRenderer2 renderer, DescriptorRenderer4 options) {
        Intrinsics.m19859f(renderer, "renderer");
        Intrinsics.m19859f(options, "options");
        return options.mo24918f() ? renderer.mo24807w(mo2500E()) : getOrigin().mo2490T0(renderer, options);
    }

    @Override // p080I7.TypeWithEnhancement3
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public KotlinType getOrigin() {
        return this.f2191k;
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public TypeWithEnhancement mo2559T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType2 kotlinType2Mo2713a = kotlinTypeRefiner.mo2713a(getOrigin());
        Intrinsics.m19857d(kotlinType2Mo2713a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return new TypeWithEnhancement((KotlinType) kotlinType2Mo2713a, kotlinTypeRefiner.mo2713a(mo2500E()));
    }

    @Override // p080I7.KotlinType
    public String toString() {
        return "[@EnhancedForWarnings(" + mo2500E() + ")] " + getOrigin();
    }
}
