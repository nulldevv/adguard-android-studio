package p434o8;

import p009A8.KotlinType4;
import p098J7.ModuleDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o8.r */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C9885r extends AbstractC9882o<Long> {
    public C9885r(long j10) {
        super(Long.valueOf(j10));
    }

    @Override // p434o8.AbstractC9874g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public KotlinType4 mo36789a(ModuleDescriptor module) {
        Intrinsics3.m34267g(module, "module");
        KotlinType4 kotlinType4M3964F = module.mo1431o().m3964F();
        Intrinsics3.m34266f(kotlinType4M3964F, "getLongType(...)");
        return kotlinType4M3964F;
    }

    @Override // p434o8.AbstractC9874g
    public String toString() {
        return mo36799b().longValue() + ".toLong()";
    }
}
