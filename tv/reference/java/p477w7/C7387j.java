package p477w7;

import ch.qos.logback.core.CoreConstants;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p098K7.ErrorTypeKind;
import p098K7.ErrorUtils;
import p160R6.ClassDescriptor;
import p160R6.ModuleDescriptor;
import p160R6.findClassInModule;
import p376m6.Tuples;
import p376m6.Tuples3;
import p417q7.ClassId;
import p417q7.Name2;
import p457u7.DescriptorUtils;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w7.j */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C7387j extends AbstractC7384g<Tuples<? extends ClassId, ? extends Name2>> {

    /* JADX INFO: renamed from: b */
    public final ClassId f21296b;

    /* JADX INFO: renamed from: c */
    public final Name2 f21297c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7387j(ClassId enumClassId, Name2 enumEntryName) {
        super(Tuples3.m21624a(enumClassId, enumEntryName));
        Intrinsics.m19859f(enumClassId, "enumClassId");
        Intrinsics.m19859f(enumEntryName, "enumEntryName");
        this.f21296b = enumClassId;
        this.f21297c = enumEntryName;
    }

    @Override // p477w7.AbstractC7384g
    /* JADX INFO: renamed from: a */
    public KotlinType2 mo25646a(ModuleDescriptor module) {
        Intrinsics.m19859f(module, "module");
        ClassDescriptor classDescriptorM5866a = findClassInModule.m5866a(module, this.f21296b);
        KotlinType4 kotlinType4Mo1936r = null;
        if (classDescriptorM5866a != null) {
            if (!DescriptorUtils.m25293A(classDescriptorM5866a)) {
                classDescriptorM5866a = null;
            }
            if (classDescriptorM5866a != null) {
                kotlinType4Mo1936r = classDescriptorM5866a.mo1936r();
            }
        }
        if (kotlinType4Mo1936r != null) {
            return kotlinType4Mo1936r;
        }
        ErrorTypeKind errorTypeKind = ErrorTypeKind.ERROR_ENUM_TYPE;
        String string = this.f21296b.toString();
        Intrinsics.m19858e(string, "toString(...)");
        String string2 = this.f21297c.toString();
        Intrinsics.m19858e(string2, "toString(...)");
        return ErrorUtils.m3455d(errorTypeKind, string, string2);
    }

    /* JADX INFO: renamed from: c */
    public final Name2 m25663c() {
        return this.f21297c;
    }

    @Override // p477w7.AbstractC7384g
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f21296b.m23557j());
        sb.append(CoreConstants.DOT);
        sb.append(this.f21297c);
        return sb.toString();
    }
}
