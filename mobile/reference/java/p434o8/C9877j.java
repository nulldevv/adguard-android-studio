package p434o8;

import ch.qos.logback.core.CoreConstants;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p029C8.ErrorTypeKind;
import p029C8.ErrorUtils;
import p098J7.ClassDescriptor;
import p098J7.ModuleDescriptor;
import p098J7.findClassInModule;
import p323e7.Tuples;
import p323e7.Tuples3;
import p368i8.ClassId;
import p368i8.Name2;
import p412m8.DescriptorUtils;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o8.j */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C9877j extends AbstractC9874g<Tuples<? extends ClassId, ? extends Name2>> {

    /* JADX INFO: renamed from: b */
    public final ClassId f38848b;

    /* JADX INFO: renamed from: c */
    public final Name2 f38849c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9877j(ClassId enumClassId, Name2 enumEntryName) {
        super(Tuples3.m27680a(enumClassId, enumEntryName));
        Intrinsics3.m34267g(enumClassId, "enumClassId");
        Intrinsics3.m34267g(enumEntryName, "enumEntryName");
        this.f38848b = enumClassId;
        this.f38849c = enumEntryName;
    }

    @Override // p434o8.AbstractC9874g
    /* JADX INFO: renamed from: a */
    public KotlinType2 mo36789a(ModuleDescriptor module) {
        Intrinsics3.m34267g(module, "module");
        ClassDescriptor classDescriptorM6987a = findClassInModule.m6987a(module, this.f38848b);
        KotlinType4 kotlinType4Mo6912r = null;
        if (classDescriptorM6987a != null) {
            if (!DescriptorUtils.m35166A(classDescriptorM6987a)) {
                classDescriptorM6987a = null;
            }
            if (classDescriptorM6987a != null) {
                kotlinType4Mo6912r = classDescriptorM6987a.mo6912r();
            }
        }
        if (kotlinType4Mo6912r != null) {
            return kotlinType4Mo6912r;
        }
        ErrorTypeKind errorTypeKind = ErrorTypeKind.ERROR_ENUM_TYPE;
        String string = this.f38848b.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        String string2 = this.f38849c.toString();
        Intrinsics3.m34266f(string2, "toString(...)");
        return ErrorUtils.m1470d(errorTypeKind, string, string2);
    }

    /* JADX INFO: renamed from: c */
    public final Name2 m36806c() {
        return this.f38849c;
    }

    @Override // p434o8.AbstractC9874g
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f38848b.m29860j());
        sb.append(CoreConstants.DOT);
        sb.append(this.f38849c);
        return sb.toString();
    }
}
