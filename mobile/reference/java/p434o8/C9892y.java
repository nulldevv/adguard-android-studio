package p434o8;

import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p029C8.ErrorTypeKind;
import p029C8.ErrorUtils;
import p068G7.StandardNames;
import p098J7.ClassDescriptor;
import p098J7.ModuleDescriptor;
import p098J7.findClassInModule;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o8.y */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C9892y extends AbstractC9867B<Integer> {
    public C9892y(int i10) {
        super(Integer.valueOf(i10));
    }

    @Override // p434o8.AbstractC9874g
    /* JADX INFO: renamed from: a */
    public KotlinType2 mo36789a(ModuleDescriptor module) {
        Intrinsics3.m34267g(module, "module");
        ClassDescriptor classDescriptorM6987a = findClassInModule.m6987a(module, StandardNames.a.f2759C0);
        KotlinType4 kotlinType4Mo6912r = classDescriptorM6987a != null ? classDescriptorM6987a.mo6912r() : null;
        return kotlinType4Mo6912r == null ? ErrorUtils.m1470d(ErrorTypeKind.NOT_FOUND_UNSIGNED_TYPE, "UInt") : kotlinType4Mo6912r;
    }

    @Override // p434o8.AbstractC9874g
    public String toString() {
        return mo36799b().intValue() + ".toUInt()";
    }
}
