package p477w7;

import p080I7.KotlinType4;
import p160R6.ModuleDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w7.d */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C7381d extends AbstractC7392o<Byte> {
    public C7381d(byte b9) {
        super(Byte.valueOf(b9));
    }

    @Override // p477w7.AbstractC7384g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public KotlinType4 mo25646a(ModuleDescriptor module) {
        Intrinsics.m19859f(module, "module");
        KotlinType4 kotlinType4M4937t = module.mo3424n().m4937t();
        Intrinsics.m19858e(kotlinType4M4937t, "getByteType(...)");
        return kotlinType4M4937t;
    }

    @Override // p477w7.AbstractC7384g
    public String toString() {
        return mo25656b().intValue() + ".toByte()";
    }
}
