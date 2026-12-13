package p098J7;

import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p059F8.TypeUtils2;
import p079H8.OperatorNameConventions;
import p178R7.LookupLocation2;
import p368i8.FqName;
import p368i8.Name2;
import p412m8.inlineClassesUtils;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J7.s, reason: use source file name */
/* JADX INFO: compiled from: descriptorUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class descriptorUtil {
    /* JADX INFO: renamed from: a */
    public static final ClassifierDescriptor m6959a(DeclarationDescriptor declarationDescriptor) {
        Intrinsics3.m34267g(declarationDescriptor, "<this>");
        DeclarationDescriptor declarationDescriptorMo1427b = declarationDescriptor.mo1427b();
        if (declarationDescriptorMo1427b == null || (declarationDescriptor instanceof PackageFragmentDescriptor)) {
            return null;
        }
        if (!m6960b(declarationDescriptorMo1427b)) {
            return m6959a(declarationDescriptorMo1427b);
        }
        if (declarationDescriptorMo1427b instanceof ClassifierDescriptor) {
            return (ClassifierDescriptor) declarationDescriptorMo1427b;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m6960b(DeclarationDescriptor declarationDescriptor) {
        Intrinsics3.m34267g(declarationDescriptor, "<this>");
        return declarationDescriptor.mo1427b() instanceof PackageFragmentDescriptor;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m6961c(FunctionDescriptor functionDescriptor) {
        KotlinType4 kotlinType4Mo6912r;
        KotlinType2 kotlinType2M3318y;
        KotlinType2 returnType;
        Intrinsics3.m34267g(functionDescriptor, "<this>");
        DeclarationDescriptor declarationDescriptorMo1427b = functionDescriptor.mo1427b();
        ClassDescriptor classDescriptor = declarationDescriptorMo1427b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo1427b : null;
        if (classDescriptor == null) {
            return false;
        }
        ClassDescriptor classDescriptor2 = inlineClassesUtils.m35211g(classDescriptor) ? classDescriptor : null;
        if (classDescriptor2 == null || (kotlinType4Mo6912r = classDescriptor2.mo6912r()) == null || (kotlinType2M3318y = TypeUtils2.m3318y(kotlinType4Mo6912r)) == null || (returnType = functionDescriptor.getReturnType()) == null || !Intrinsics3.m34262b(functionDescriptor.getName(), OperatorNameConventions.f3345e)) {
            return false;
        }
        if ((!TypeUtils2.m3307n(returnType) && !TypeUtils2.m3308o(returnType)) || functionDescriptor.mo1444i().size() != 1) {
            return false;
        }
        KotlinType2 type = functionDescriptor.mo1444i().get(0).getType();
        Intrinsics3.m34266f(type, "getType(...)");
        return Intrinsics3.m34262b(TypeUtils2.m3318y(type), kotlinType2M3318y) && functionDescriptor.mo1447j0().isEmpty() && functionDescriptor.mo1442e0() == null;
    }

    /* JADX INFO: renamed from: d */
    public static final ClassDescriptor m6962d(ModuleDescriptor moduleDescriptor, FqName fqName, LookupLocation2 lookupLocation) {
        ClassifierDescriptor classifierDescriptorMo1456e;
        MemberScope3 memberScope3Mo6915s0;
        Intrinsics3.m34267g(moduleDescriptor, "<this>");
        Intrinsics3.m34267g(fqName, "fqName");
        Intrinsics3.m34267g(lookupLocation, "lookupLocation");
        if (fqName.m29867d()) {
            return null;
        }
        FqName fqNameM29868e = fqName.m29868e();
        Intrinsics3.m34266f(fqNameM29868e, "parent(...)");
        MemberScope3 memberScope3Mo6892p = moduleDescriptor.mo1430n0(fqNameM29868e).mo6892p();
        Name2 name2M29870g = fqName.m29870g();
        Intrinsics3.m34266f(name2M29870g, "shortName(...)");
        ClassifierDescriptor classifierDescriptorMo1456e2 = memberScope3Mo6892p.mo1456e(name2M29870g, lookupLocation);
        ClassDescriptor classDescriptor = classifierDescriptorMo1456e2 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo1456e2 : null;
        if (classDescriptor != null) {
            return classDescriptor;
        }
        FqName fqNameM29868e2 = fqName.m29868e();
        Intrinsics3.m34266f(fqNameM29868e2, "parent(...)");
        ClassDescriptor classDescriptorM6962d = m6962d(moduleDescriptor, fqNameM29868e2, lookupLocation);
        if (classDescriptorM6962d == null || (memberScope3Mo6915s0 = classDescriptorM6962d.mo6915s0()) == null) {
            classifierDescriptorMo1456e = null;
        } else {
            Name2 name2M29870g2 = fqName.m29870g();
            Intrinsics3.m34266f(name2M29870g2, "shortName(...)");
            classifierDescriptorMo1456e = memberScope3Mo6915s0.mo1456e(name2M29870g2, lookupLocation);
        }
        if (classifierDescriptorMo1456e instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo1456e;
        }
        return null;
    }
}
