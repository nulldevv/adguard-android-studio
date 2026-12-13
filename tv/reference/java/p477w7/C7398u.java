package p477w7;

import p080I7.KotlinType4;
import p160R6.ModuleDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w7.u */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C7398u extends AbstractC7392o<Short> {
    public C7398u(short s9) {
        super(Short.valueOf(s9));
    }

    @Override // p477w7.AbstractC7384g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public KotlinType4 mo25646a(ModuleDescriptor module) {
        Intrinsics.m19859f(module, "module");
        KotlinType4 kotlinType4M4916T = module.mo3424n().m4916T();
        Intrinsics.m19858e(kotlinType4M4916T, "getShortType(...)");
        return kotlinType4M4916T;
    }

    @Override // p477w7.AbstractC7384g
    public String toString() {
        return mo25656b().intValue() + ".toShort()";
    }
}
