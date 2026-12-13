package p151Q6;

import java.util.Collection;
import p133O6.KotlinBuiltIns;
import p133O6.StandardNames;
import p160R6.ClassDescriptor;
import p386n6.Collections5;
import p386n6.Sets2;
import p386n6.SetsJVM;
import p417q7.ClassId;
import p417q7.FqName;
import p457u7.DescriptorUtils;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Q6.d, reason: use source file name */
/* JADX INFO: compiled from: JavaToKotlinClassMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaToKotlinClassMapper {

    /* JADX INFO: renamed from: a */
    public static final JavaToKotlinClassMapper f4901a = new JavaToKotlinClassMapper();

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ ClassDescriptor m5548f(JavaToKotlinClassMapper javaToKotlinClassMapper, FqName fqName, KotlinBuiltIns kotlinBuiltIns, Integer num, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            num = null;
        }
        return javaToKotlinClassMapper.m5553e(fqName, kotlinBuiltIns, num);
    }

    /* JADX INFO: renamed from: a */
    public final ClassDescriptor m5549a(ClassDescriptor mutable) {
        Intrinsics.m19859f(mutable, "mutable");
        FqName fqNameM5542o = JavaToKotlinClassMap.f4881a.m5542o(DescriptorUtils.m25318m(mutable));
        if (fqNameM5542o != null) {
            ClassDescriptor classDescriptorM4932o = DescriptorUtils2.m26262j(mutable).m4932o(fqNameM5542o);
            Intrinsics.m19858e(classDescriptorM4932o, "getBuiltInClassByFqName(...)");
            return classDescriptorM4932o;
        }
        throw new IllegalArgumentException("Given class " + mutable + " is not a mutable collection");
    }

    /* JADX INFO: renamed from: b */
    public final ClassDescriptor m5550b(ClassDescriptor readOnly) {
        Intrinsics.m19859f(readOnly, "readOnly");
        FqName fqNameM5543p = JavaToKotlinClassMap.f4881a.m5543p(DescriptorUtils.m25318m(readOnly));
        if (fqNameM5543p != null) {
            ClassDescriptor classDescriptorM4932o = DescriptorUtils2.m26262j(readOnly).m4932o(fqNameM5543p);
            Intrinsics.m19858e(classDescriptorM4932o, "getBuiltInClassByFqName(...)");
            return classDescriptorM4932o;
        }
        throw new IllegalArgumentException("Given class " + readOnly + " is not a read-only collection");
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5551c(ClassDescriptor mutable) {
        Intrinsics.m19859f(mutable, "mutable");
        return JavaToKotlinClassMap.f4881a.m5538k(DescriptorUtils.m25318m(mutable));
    }

    /* JADX INFO: renamed from: d */
    public final boolean m5552d(ClassDescriptor readOnly) {
        Intrinsics.m19859f(readOnly, "readOnly");
        return JavaToKotlinClassMap.f4881a.m5539l(DescriptorUtils.m25318m(readOnly));
    }

    /* JADX INFO: renamed from: e */
    public final ClassDescriptor m5553e(FqName fqName, KotlinBuiltIns builtIns, Integer num) {
        Intrinsics.m19859f(fqName, "fqName");
        Intrinsics.m19859f(builtIns, "builtIns");
        ClassId classIdM5540m = (num == null || !Intrinsics.m19854a(fqName, JavaToKotlinClassMap.f4881a.m5535h())) ? JavaToKotlinClassMap.f4881a.m5540m(fqName) : StandardNames.m4958a(num.intValue());
        if (classIdM5540m != null) {
            return builtIns.m4932o(classIdM5540m.m23551b());
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final Collection<ClassDescriptor> m5554g(FqName fqName, KotlinBuiltIns builtIns) {
        Intrinsics.m19859f(fqName, "fqName");
        Intrinsics.m19859f(builtIns, "builtIns");
        ClassDescriptor classDescriptorM5548f = m5548f(this, fqName, builtIns, null, 4, null);
        if (classDescriptorM5548f == null) {
            return Sets2.m22029d();
        }
        FqName fqNameM5543p = JavaToKotlinClassMap.f4881a.m5543p(DescriptorUtils2.m26265m(classDescriptorM5548f));
        if (fqNameM5543p == null) {
            return SetsJVM.m22028c(classDescriptorM5548f);
        }
        ClassDescriptor classDescriptorM4932o = builtIns.m4932o(fqNameM5543p);
        Intrinsics.m19858e(classDescriptorM4932o, "getBuiltInClassByFqName(...)");
        return Collections5.m22328p(classDescriptorM5548f, classDescriptorM4932o);
    }
}
