package p434o8;

import p009A8.KotlinType4;
import p098J7.ModuleDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o8.u */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C9888u extends AbstractC9882o<Short> {
    public C9888u(short s10) {
        super(Short.valueOf(s10));
    }

    @Override // p434o8.AbstractC9874g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public KotlinType4 mo36789a(ModuleDescriptor module) {
        Intrinsics3.m34267g(module, "module");
        KotlinType4 kotlinType4M3975T = module.mo1431o().m3975T();
        Intrinsics3.m34266f(kotlinType4M3975T, "getShortType(...)");
        return kotlinType4M3975T;
    }

    @Override // p434o8.AbstractC9874g
    public String toString() {
        return mo36799b().intValue() + ".toShort()";
    }
}
