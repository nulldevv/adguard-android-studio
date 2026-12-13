package p434o8;

import p009A8.KotlinType4;
import p098J7.ModuleDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o8.v */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C9889v extends AbstractC9874g<String> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9889v(String value) {
        super(value);
        Intrinsics3.m34267g(value, "value");
    }

    @Override // p434o8.AbstractC9874g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public KotlinType4 mo36789a(ModuleDescriptor module) {
        Intrinsics3.m34267g(module, "module");
        KotlinType4 kotlinType4M3978W = module.mo1431o().m3978W();
        Intrinsics3.m34266f(kotlinType4M3978W, "getStringType(...)");
        return kotlinType4M3978W;
    }

    @Override // p434o8.AbstractC9874g
    public String toString() {
        return '\"' + mo36799b() + '\"';
    }
}
