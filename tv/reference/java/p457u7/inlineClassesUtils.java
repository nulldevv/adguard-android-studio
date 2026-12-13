package p457u7;

import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.TypeSubstitutor;
import p080I7.Variance;
import p089J7.NewKotlinTypeChecker4;
import p160R6.CallableDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.InlineClassRepresentation;
import p160R6.MultiFieldValueClassRepresentation;
import p160R6.PropertyDescriptor2;
import p160R6.PropertyGetterDescriptor;
import p160R6.ValueClassRepresentation;
import p160R6.VariableDescriptor;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.Name2;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u7.h, reason: use source file name */
/* JADX INFO: compiled from: inlineClassesUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class inlineClassesUtils {

    /* JADX INFO: renamed from: a */
    public static final FqName f21020a;

    /* JADX INFO: renamed from: b */
    public static final ClassId f21021b;

    static {
        FqName fqName = new FqName("kotlin.jvm.JvmInline");
        f21020a = fqName;
        ClassId classIdM23550m = ClassId.m23550m(fqName);
        Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
        f21021b = classIdM23550m;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m25332a(CallableDescriptor callableDescriptor) {
        Intrinsics.m19859f(callableDescriptor, "<this>");
        if (callableDescriptor instanceof PropertyGetterDescriptor) {
            PropertyDescriptor2 propertyDescriptor2Mo5781z0 = ((PropertyGetterDescriptor) callableDescriptor).mo5781z0();
            Intrinsics.m19858e(propertyDescriptor2Mo5781z0, "getCorrespondingProperty(...)");
            if (m25337f(propertyDescriptor2Mo5781z0)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m25333b(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m19859f(declarationDescriptor, "<this>");
        return (declarationDescriptor instanceof ClassDescriptor) && (((ClassDescriptor) declarationDescriptor).mo1818x0() instanceof InlineClassRepresentation);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m25334c(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        ClassifierDescriptor classifierDescriptorMo1837q = kotlinType2.mo2485J0().mo1839w();
        if (classifierDescriptorMo1837q != null) {
            return m25333b(classifierDescriptorMo1837q);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m25335d(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m19859f(declarationDescriptor, "<this>");
        return (declarationDescriptor instanceof ClassDescriptor) && (((ClassDescriptor) declarationDescriptor).mo1818x0() instanceof MultiFieldValueClassRepresentation);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m25336e(VariableDescriptor variableDescriptor) {
        InlineClassRepresentation<KotlinType4> inlineClassRepresentationM26266n;
        Intrinsics.m19859f(variableDescriptor, "<this>");
        if (variableDescriptor.mo3436h0() == null) {
            DeclarationDescriptor declarationDescriptorMo1806b = variableDescriptor.mo1806b();
            Name2 name2M5875d = null;
            ClassDescriptor classDescriptor = declarationDescriptorMo1806b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo1806b : null;
            if (classDescriptor != null && (inlineClassRepresentationM26266n = DescriptorUtils2.m26266n(classDescriptor)) != null) {
                name2M5875d = inlineClassRepresentationM26266n.m5875d();
            }
            if (Intrinsics.m19854a(name2M5875d, variableDescriptor.getName())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m25337f(VariableDescriptor variableDescriptor) {
        ValueClassRepresentation<KotlinType4> valueClassRepresentationMo1818x0;
        Intrinsics.m19859f(variableDescriptor, "<this>");
        if (variableDescriptor.mo3436h0() == null) {
            DeclarationDescriptor declarationDescriptorMo1806b = variableDescriptor.mo1806b();
            ClassDescriptor classDescriptor = declarationDescriptorMo1806b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo1806b : null;
            if (classDescriptor != null && (valueClassRepresentationMo1818x0 = classDescriptor.mo1818x0()) != null) {
                Name2 name = variableDescriptor.getName();
                Intrinsics.m19858e(name, "getName(...)");
                if (valueClassRepresentationMo1818x0.mo5754a(name)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m25338g(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m19859f(declarationDescriptor, "<this>");
        return m25333b(declarationDescriptor) || m25335d(declarationDescriptor);
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m25339h(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        ClassifierDescriptor classifierDescriptorMo1837q = kotlinType2.mo2485J0().mo1839w();
        if (classifierDescriptorMo1837q != null) {
            return m25338g(classifierDescriptorMo1837q);
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m25340i(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        ClassifierDescriptor classifierDescriptorMo1837q = kotlinType2.mo2485J0().mo1839w();
        return (classifierDescriptorMo1837q == null || !m25335d(classifierDescriptorMo1837q) || NewKotlinTypeChecker4.f2486a.mo3114c0(kotlinType2)) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public static final KotlinType2 m25341j(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        KotlinType2 kotlinType2M25342k = m25342k(kotlinType2);
        if (kotlinType2M25342k != null) {
            return TypeSubstitutor.m2766f(kotlinType2).m2776p(kotlinType2M25342k, Variance.INVARIANT);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static final KotlinType2 m25342k(KotlinType2 kotlinType2) {
        InlineClassRepresentation<KotlinType4> inlineClassRepresentationM26266n;
        Intrinsics.m19859f(kotlinType2, "<this>");
        ClassifierDescriptor classifierDescriptorMo1837q = kotlinType2.mo2485J0().mo1839w();
        ClassDescriptor classDescriptor = classifierDescriptorMo1837q instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo1837q : null;
        if (classDescriptor == null || (inlineClassRepresentationM26266n = DescriptorUtils2.m26266n(classDescriptor)) == null) {
            return null;
        }
        return (KotlinType4) inlineClassRepresentationM26266n.m5876e();
    }
}
