package p434o8;

import p009A8.KotlinType4;
import p098J7.ModuleDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o8.i */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C9876i extends AbstractC9874g<Double> {
    public C9876i(double d10) {
        super(Double.valueOf(d10));
    }

    @Override // p434o8.AbstractC9874g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public KotlinType4 mo36789a(ModuleDescriptor module) {
        Intrinsics3.m34267g(module, "module");
        KotlinType4 kotlinType4M4002z = module.mo1431o().m4002z();
        Intrinsics3.m34266f(kotlinType4M4002z, "getDoubleType(...)");
        return kotlinType4M4002z;
    }

    @Override // p434o8.AbstractC9874g
    public String toString() {
        return mo36799b().doubleValue() + ".toDouble()";
    }
}
