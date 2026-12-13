package p080I7;

import p089J7.KotlinTypeRefiner;
import p116M7.InterfaceC0997f;
import p125N7.TypeUtils2;
import p133O6.KotlinBuiltIns;
import p447t7.DescriptorRenderer2;
import p447t7.DescriptorRenderer4;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.v, reason: use source file name */
/* JADX INFO: compiled from: dynamicTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class dynamicTypes extends KotlinType implements InterfaceC0997f {

    /* JADX INFO: renamed from: k */
    public final TypeAttributes2 f2344k;

    /* JADX WARN: Illegal instructions before constructor call */
    public dynamicTypes(KotlinBuiltIns builtIns, TypeAttributes2 attributes) {
        Intrinsics.m19859f(builtIns, "builtIns");
        Intrinsics.m19859f(attributes, "attributes");
        KotlinType4 kotlinType4M4907H = builtIns.m4907H();
        Intrinsics.m19858e(kotlinType4M4907H, "getNothingType(...)");
        KotlinType4 kotlinType4M4908I = builtIns.m4908I();
        Intrinsics.m19858e(kotlinType4M4908I, "getNullableAnyType(...)");
        super(kotlinType4M4907H, kotlinType4M4908I);
        this.f2344k = attributes;
    }

    @Override // p080I7.KotlinType, p080I7.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo2484I0() {
        return this.f2344k;
    }

    @Override // p080I7.KotlinType, p080I7.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo2486K0() {
        return false;
    }

    @Override // p080I7.KotlinType
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo2487Q0() {
        return m2489S0();
    }

    @Override // p080I7.KotlinType
    /* JADX INFO: renamed from: T0 */
    public String mo2490T0(DescriptorRenderer2 renderer, DescriptorRenderer4 options) {
        Intrinsics.m19859f(renderer, "renderer");
        Intrinsics.m19859f(options, "options");
        return "dynamic";
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public dynamicTypes mo2559T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public dynamicTypes mo2495P0(TypeAttributes2 newAttributes) {
        Intrinsics.m19859f(newAttributes, "newAttributes");
        return new dynamicTypes(TypeUtils2.m4673i(mo2487Q0()), newAttributes);
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public dynamicTypes mo2493N0(boolean z9) {
        return this;
    }
}
