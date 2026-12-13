package p160R6;

import p017B7.MemberScope3;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p125N7.TypeUtils2;
import p143P7.OperatorNameConventions;
import p232Z6.LookupLocation2;
import p417q7.FqName;
import p417q7.Name2;
import p457u7.inlineClassesUtils;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R6.s, reason: use source file name */
/* JADX INFO: compiled from: descriptorUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class descriptorUtil {
    /* JADX INFO: renamed from: a */
    public static final ClassifierDescriptor m5838a(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m19859f(declarationDescriptor, "<this>");
        DeclarationDescriptor declarationDescriptorMo1806b = declarationDescriptor.mo1806b();
        if (declarationDescriptorMo1806b == null || (declarationDescriptor instanceof PackageFragmentDescriptor)) {
            return null;
        }
        if (!m5839b(declarationDescriptorMo1806b)) {
            return m5838a(declarationDescriptorMo1806b);
        }
        if (declarationDescriptorMo1806b instanceof ClassifierDescriptor) {
            return (ClassifierDescriptor) declarationDescriptorMo1806b;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m5839b(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m19859f(declarationDescriptor, "<this>");
        return declarationDescriptor.mo1806b() instanceof PackageFragmentDescriptor;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m5840c(FunctionDescriptor functionDescriptor) {
        KotlinType4 kotlinType4Mo1936r;
        KotlinType2 kotlinType2M4689y;
        KotlinType2 returnType;
        Intrinsics.m19859f(functionDescriptor, "<this>");
        DeclarationDescriptor declarationDescriptorMo1806b = functionDescriptor.mo1806b();
        ClassDescriptor classDescriptor = declarationDescriptorMo1806b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo1806b : null;
        if (classDescriptor == null) {
            return false;
        }
        ClassDescriptor classDescriptor2 = inlineClassesUtils.m25338g(classDescriptor) ? classDescriptor : null;
        if (classDescriptor2 == null || (kotlinType4Mo1936r = classDescriptor2.mo1936r()) == null || (kotlinType2M4689y = TypeUtils2.m4689y(kotlinType4Mo1936r)) == null || (returnType = functionDescriptor.getReturnType()) == null || !Intrinsics.m19854a(functionDescriptor.getName(), OperatorNameConventions.f4543e)) {
            return false;
        }
        if ((!TypeUtils2.m4678n(returnType) && !TypeUtils2.m4679o(returnType)) || functionDescriptor.mo3437i().size() != 1) {
            return false;
        }
        KotlinType2 type = functionDescriptor.mo3437i().get(0).getType();
        Intrinsics.m19858e(type, "getType(...)");
        return Intrinsics.m19854a(TypeUtils2.m4689y(type), kotlinType2M4689y) && functionDescriptor.mo3441m0().isEmpty() && functionDescriptor.mo3436h0() == null;
    }

    /* JADX INFO: renamed from: d */
    public static final ClassDescriptor m5841d(ModuleDescriptor moduleDescriptor, FqName fqName, LookupLocation2 lookupLocation) {
        ClassifierDescriptor classifierDescriptorMo386e;
        MemberScope3 memberScope3Mo5799w0;
        Intrinsics.m19859f(moduleDescriptor, "<this>");
        Intrinsics.m19859f(fqName, "fqName");
        Intrinsics.m19859f(lookupLocation, "lookupLocation");
        if (fqName.m23564d()) {
            return null;
        }
        FqName fqNameM23565e = fqName.m23565e();
        Intrinsics.m19858e(fqNameM23565e, "parent(...)");
        MemberScope3 memberScope3Mo5775o = moduleDescriptor.mo3427r0(fqNameM23565e).mo5775o();
        Name2 name2M23567g = fqName.m23567g();
        Intrinsics.m19858e(name2M23567g, "shortName(...)");
        ClassifierDescriptor classifierDescriptorMo386e2 = memberScope3Mo5775o.mo386e(name2M23567g, lookupLocation);
        ClassDescriptor classDescriptor = classifierDescriptorMo386e2 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo386e2 : null;
        if (classDescriptor != null) {
            return classDescriptor;
        }
        FqName fqNameM23565e2 = fqName.m23565e();
        Intrinsics.m19858e(fqNameM23565e2, "parent(...)");
        ClassDescriptor classDescriptorM5841d = m5841d(moduleDescriptor, fqNameM23565e2, lookupLocation);
        if (classDescriptorM5841d == null || (memberScope3Mo5799w0 = classDescriptorM5841d.mo5799w0()) == null) {
            classifierDescriptorMo386e = null;
        } else {
            Name2 name2M23567g2 = fqName.m23567g();
            Intrinsics.m19858e(name2M23567g2, "shortName(...)");
            classifierDescriptorMo386e = memberScope3Mo5799w0.mo386e(name2M23567g2, lookupLocation);
        }
        if (classifierDescriptorMo386e instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo386e;
        }
        return null;
    }
}
