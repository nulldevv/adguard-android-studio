package p477w7;

import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p098K7.ErrorTypeKind;
import p098K7.ErrorUtils;
import p133O6.StandardNames;
import p160R6.ClassDescriptor;
import p160R6.ModuleDescriptor;
import p160R6.findClassInModule;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w7.y */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C7402y extends AbstractC7377B<Integer> {
    public C7402y(int i9) {
        super(Integer.valueOf(i9));
    }

    @Override // p477w7.AbstractC7384g
    /* JADX INFO: renamed from: a */
    public KotlinType2 mo25646a(ModuleDescriptor module) {
        Intrinsics.m19859f(module, "module");
        ClassDescriptor classDescriptorM5866a = findClassInModule.m5866a(module, StandardNames.a.f4093C0);
        KotlinType4 kotlinType4Mo1936r = classDescriptorM5866a != null ? classDescriptorM5866a.mo1936r() : null;
        return kotlinType4Mo1936r == null ? ErrorUtils.m3455d(ErrorTypeKind.NOT_FOUND_UNSIGNED_TYPE, "UInt") : kotlinType4Mo1936r;
    }

    @Override // p477w7.AbstractC7384g
    public String toString() {
        return mo25656b().intValue() + ".toUInt()";
    }
}
