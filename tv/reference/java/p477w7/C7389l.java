package p477w7;

import p080I7.KotlinType4;
import p160R6.ModuleDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w7.l */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C7389l extends AbstractC7384g<Float> {
    public C7389l(float f9) {
        super(Float.valueOf(f9));
    }

    @Override // p477w7.AbstractC7384g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public KotlinType4 mo25646a(ModuleDescriptor module) {
        Intrinsics.m19859f(module, "module");
        KotlinType4 kotlinType4M4900B = module.mo3424n().m4900B();
        Intrinsics.m19858e(kotlinType4M4900B, "getFloatType(...)");
        return kotlinType4M4900B;
    }

    @Override // p477w7.AbstractC7384g
    public String toString() {
        return mo25656b().floatValue() + ".toFloat()";
    }
}
