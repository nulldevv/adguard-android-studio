package p477w7;

import p080I7.KotlinType4;
import p160R6.ModuleDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w7.r */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C7395r extends AbstractC7392o<Long> {
    public C7395r(long j9) {
        super(Long.valueOf(j9));
    }

    @Override // p477w7.AbstractC7384g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public KotlinType4 mo25646a(ModuleDescriptor module) {
        Intrinsics.m19859f(module, "module");
        KotlinType4 kotlinType4M4905F = module.mo3424n().m4905F();
        Intrinsics.m19858e(kotlinType4M4905F, "getLongType(...)");
        return kotlinType4M4905F;
    }

    @Override // p477w7.AbstractC7384g
    public String toString() {
        return mo25656b().longValue() + ".toLong()";
    }
}
