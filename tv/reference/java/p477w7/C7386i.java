package p477w7;

import p080I7.KotlinType4;
import p160R6.ModuleDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w7.i */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C7386i extends AbstractC7384g<Double> {
    public C7386i(double d9) {
        super(Double.valueOf(d9));
    }

    @Override // p477w7.AbstractC7384g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public KotlinType4 mo25646a(ModuleDescriptor module) {
        Intrinsics.m19859f(module, "module");
        KotlinType4 kotlinType4M4943z = module.mo3424n().m4943z();
        Intrinsics.m19858e(kotlinType4M4943z, "getDoubleType(...)");
        return kotlinType4M4943z;
    }

    @Override // p477w7.AbstractC7384g
    public String toString() {
        return mo25656b().doubleValue() + ".toDouble()";
    }
}
