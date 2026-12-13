package p477w7;

import p080I7.KotlinType4;
import p160R6.ModuleDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w7.v */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C7399v extends AbstractC7384g<String> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7399v(String value) {
        super(value);
        Intrinsics.m19859f(value, "value");
    }

    @Override // p477w7.AbstractC7384g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public KotlinType4 mo25646a(ModuleDescriptor module) {
        Intrinsics.m19859f(module, "module");
        KotlinType4 kotlinType4M4919W = module.mo3424n().m4919W();
        Intrinsics.m19858e(kotlinType4M4919W, "getStringType(...)");
        return kotlinType4M4919W;
    }

    @Override // p477w7.AbstractC7384g
    public String toString() {
        return '\"' + mo25656b() + '\"';
    }
}
