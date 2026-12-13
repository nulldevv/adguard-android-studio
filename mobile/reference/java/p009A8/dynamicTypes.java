package p009A8;

import p019B8.KotlinTypeRefiner;
import p049E8.InterfaceC0508f;
import p059F8.TypeUtils2;
import p068G7.KotlinBuiltIns;
import p401l8.DescriptorRenderer2;
import p401l8.DescriptorRenderer4;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.v, reason: use source file name */
/* JADX INFO: compiled from: dynamicTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class dynamicTypes extends KotlinType implements InterfaceC0508f {

    /* JADX INFO: renamed from: k */
    public final TypeAttributes2 f427k;

    /* JADX WARN: Illegal instructions before constructor call */
    public dynamicTypes(KotlinBuiltIns builtIns, TypeAttributes2 attributes) {
        Intrinsics3.m34267g(builtIns, "builtIns");
        Intrinsics3.m34267g(attributes, "attributes");
        KotlinType4 kotlinType4M3966H = builtIns.m3966H();
        Intrinsics3.m34266f(kotlinType4M3966H, "getNothingType(...)");
        KotlinType4 kotlinType4M3967I = builtIns.m3967I();
        Intrinsics3.m34266f(kotlinType4M3967I, "getNullableAnyType(...)");
        super(kotlinType4M3966H, kotlinType4M3967I);
        this.f427k = attributes;
    }

    @Override // p009A8.KotlinType, p009A8.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo252I0() {
        return this.f427k;
    }

    @Override // p009A8.KotlinType, p009A8.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo254K0() {
        return false;
    }

    @Override // p009A8.KotlinType
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo255Q0() {
        return m257S0();
    }

    @Override // p009A8.KotlinType
    /* JADX INFO: renamed from: T0 */
    public String mo258T0(DescriptorRenderer2 renderer, DescriptorRenderer4 options) {
        Intrinsics3.m34267g(renderer, "renderer");
        Intrinsics3.m34267g(options, "options");
        return "dynamic";
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public dynamicTypes mo329T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public dynamicTypes mo264P0(TypeAttributes2 newAttributes) {
        Intrinsics3.m34267g(newAttributes, "newAttributes");
        return new dynamicTypes(TypeUtils2.m3302i(mo255Q0()), newAttributes);
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public dynamicTypes mo262N0(boolean z9) {
        return this;
    }
}
