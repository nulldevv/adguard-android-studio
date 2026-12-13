package p088I7;

import java.util.Collection;
import p068G7.KotlinBuiltIns;
import p068G7.StandardNames;
import p098J7.ClassDescriptor;
import p334f7.Collections4;
import p334f7.Sets2;
import p334f7.SetsJVM;
import p368i8.ClassId;
import p368i8.FqName;
import p412m8.DescriptorUtils;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: I7.d, reason: use source file name */
/* JADX INFO: compiled from: JavaToKotlinClassMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaToKotlinClassMapper {

    /* JADX INFO: renamed from: a */
    public static final JavaToKotlinClassMapper f5470a = new JavaToKotlinClassMapper();

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ ClassDescriptor m6397f(JavaToKotlinClassMapper javaToKotlinClassMapper, FqName fqName, KotlinBuiltIns kotlinBuiltIns, Integer num, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            num = null;
        }
        return javaToKotlinClassMapper.m6402e(fqName, kotlinBuiltIns, num);
    }

    /* JADX INFO: renamed from: a */
    public final ClassDescriptor m6398a(ClassDescriptor mutable) {
        Intrinsics3.m34267g(mutable, "mutable");
        FqName fqNameM6391o = JavaToKotlinClassMap.f5450a.m6391o(DescriptorUtils.m35191m(mutable));
        if (fqNameM6391o != null) {
            ClassDescriptor classDescriptorM3991o = DescriptorUtils2.m37637j(mutable).m3991o(fqNameM6391o);
            Intrinsics3.m34266f(classDescriptorM3991o, "getBuiltInClassByFqName(...)");
            return classDescriptorM3991o;
        }
        throw new IllegalArgumentException("Given class " + mutable + " is not a mutable collection");
    }

    /* JADX INFO: renamed from: b */
    public final ClassDescriptor m6399b(ClassDescriptor readOnly) {
        Intrinsics3.m34267g(readOnly, "readOnly");
        FqName fqNameM6392p = JavaToKotlinClassMap.f5450a.m6392p(DescriptorUtils.m35191m(readOnly));
        if (fqNameM6392p != null) {
            ClassDescriptor classDescriptorM3991o = DescriptorUtils2.m37637j(readOnly).m3991o(fqNameM6392p);
            Intrinsics3.m34266f(classDescriptorM3991o, "getBuiltInClassByFqName(...)");
            return classDescriptorM3991o;
        }
        throw new IllegalArgumentException("Given class " + readOnly + " is not a read-only collection");
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6400c(ClassDescriptor mutable) {
        Intrinsics3.m34267g(mutable, "mutable");
        return JavaToKotlinClassMap.f5450a.m6387k(DescriptorUtils.m35191m(mutable));
    }

    /* JADX INFO: renamed from: d */
    public final boolean m6401d(ClassDescriptor readOnly) {
        Intrinsics3.m34267g(readOnly, "readOnly");
        return JavaToKotlinClassMap.f5450a.m6388l(DescriptorUtils.m35191m(readOnly));
    }

    /* JADX INFO: renamed from: e */
    public final ClassDescriptor m6402e(FqName fqName, KotlinBuiltIns builtIns, Integer num) {
        Intrinsics3.m34267g(fqName, "fqName");
        Intrinsics3.m34267g(builtIns, "builtIns");
        ClassId classIdM6389m = (num == null || !Intrinsics3.m34262b(fqName, JavaToKotlinClassMap.f5450a.m6384h())) ? JavaToKotlinClassMap.f5450a.m6389m(fqName) : StandardNames.m4017a(num.intValue());
        if (classIdM6389m != null) {
            return builtIns.m3991o(classIdM6389m.m29854b());
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final Collection<ClassDescriptor> m6403g(FqName fqName, KotlinBuiltIns builtIns) {
        Intrinsics3.m34267g(fqName, "fqName");
        Intrinsics3.m34267g(builtIns, "builtIns");
        ClassDescriptor classDescriptorM6397f = m6397f(this, fqName, builtIns, null, 4, null);
        if (classDescriptorM6397f == null) {
            return Sets2.m28321d();
        }
        FqName fqNameM6392p = JavaToKotlinClassMap.f5450a.m6392p(DescriptorUtils2.m37640m(classDescriptorM6397f));
        if (fqNameM6392p == null) {
            return SetsJVM.m28320c(classDescriptorM6397f);
        }
        ClassDescriptor classDescriptorM3991o = builtIns.m3991o(fqNameM6392p);
        Intrinsics3.m34266f(classDescriptorM3991o, "getBuiltInClassByFqName(...)");
        return Collections4.m28627p(classDescriptorM6397f, classDescriptorM3991o);
    }
}
