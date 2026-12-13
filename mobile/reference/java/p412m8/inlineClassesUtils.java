package p412m8;

import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.TypeSubstitutor;
import p009A8.Variance;
import p019B8.NewKotlinTypeChecker4;
import p098J7.CallableDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.InlineClassRepresentation;
import p098J7.MultiFieldValueClassRepresentation;
import p098J7.PropertyDescriptor2;
import p098J7.PropertyGetterDescriptor;
import p098J7.ValueClassRepresentation;
import p098J7.VariableDescriptor;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.Name2;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m8.h, reason: use source file name */
/* JADX INFO: compiled from: inlineClassesUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class inlineClassesUtils {

    /* JADX INFO: renamed from: a */
    public static final FqName f37446a;

    /* JADX INFO: renamed from: b */
    public static final ClassId f37447b;

    static {
        FqName fqName = new FqName("kotlin.jvm.JvmInline");
        f37446a = fqName;
        ClassId classIdM29853m = ClassId.m29853m(fqName);
        Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
        f37447b = classIdM29853m;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m35205a(CallableDescriptor callableDescriptor) {
        Intrinsics3.m34267g(callableDescriptor, "<this>");
        if (callableDescriptor instanceof PropertyGetterDescriptor) {
            PropertyDescriptor2 propertyDescriptor2Mo6897v0 = ((PropertyGetterDescriptor) callableDescriptor).mo6897v0();
            Intrinsics3.m34266f(propertyDescriptor2Mo6897v0, "getCorrespondingProperty(...)");
            if (m35210f(propertyDescriptor2Mo6897v0)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m35206b(DeclarationDescriptor declarationDescriptor) {
        Intrinsics3.m34267g(declarationDescriptor, "<this>");
        return (declarationDescriptor instanceof ClassDescriptor) && (((ClassDescriptor) declarationDescriptor).mo4441t0() instanceof InlineClassRepresentation);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m35207c(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
        if (classifierDescriptorMo290r != null) {
            return m35206b(classifierDescriptorMo290r);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m35208d(DeclarationDescriptor declarationDescriptor) {
        Intrinsics3.m34267g(declarationDescriptor, "<this>");
        return (declarationDescriptor instanceof ClassDescriptor) && (((ClassDescriptor) declarationDescriptor).mo4441t0() instanceof MultiFieldValueClassRepresentation);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m35209e(VariableDescriptor variableDescriptor) {
        InlineClassRepresentation<KotlinType4> inlineClassRepresentationM37641n;
        Intrinsics3.m34267g(variableDescriptor, "<this>");
        if (variableDescriptor.mo1442e0() == null) {
            DeclarationDescriptor declarationDescriptorMo1427b = variableDescriptor.mo1427b();
            Name2 name2M6996d = null;
            ClassDescriptor classDescriptor = declarationDescriptorMo1427b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo1427b : null;
            if (classDescriptor != null && (inlineClassRepresentationM37641n = DescriptorUtils2.m37641n(classDescriptor)) != null) {
                name2M6996d = inlineClassRepresentationM37641n.m6996d();
            }
            if (Intrinsics3.m34262b(name2M6996d, variableDescriptor.getName())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m35210f(VariableDescriptor variableDescriptor) {
        ValueClassRepresentation<KotlinType4> valueClassRepresentationMo4441t0;
        Intrinsics3.m34267g(variableDescriptor, "<this>");
        if (variableDescriptor.mo1442e0() == null) {
            DeclarationDescriptor declarationDescriptorMo1427b = variableDescriptor.mo1427b();
            ClassDescriptor classDescriptor = declarationDescriptorMo1427b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo1427b : null;
            if (classDescriptor != null && (valueClassRepresentationMo4441t0 = classDescriptor.mo4441t0()) != null) {
                Name2 name = variableDescriptor.getName();
                Intrinsics3.m34266f(name, "getName(...)");
                if (valueClassRepresentationMo4441t0.mo6866a(name)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m35211g(DeclarationDescriptor declarationDescriptor) {
        Intrinsics3.m34267g(declarationDescriptor, "<this>");
        return m35206b(declarationDescriptor) || m35208d(declarationDescriptor);
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m35212h(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
        if (classifierDescriptorMo290r != null) {
            return m35211g(classifierDescriptorMo290r);
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m35213i(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
        return (classifierDescriptorMo290r == null || !m35208d(classifierDescriptorMo290r) || NewKotlinTypeChecker4.f588a.mo905E0(kotlinType2)) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public static final KotlinType2 m35214j(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        KotlinType2 kotlinType2M35215k = m35215k(kotlinType2);
        if (kotlinType2M35215k != null) {
            return TypeSubstitutor.m539f(kotlinType2).m549p(kotlinType2M35215k, Variance.INVARIANT);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static final KotlinType2 m35215k(KotlinType2 kotlinType2) {
        InlineClassRepresentation<KotlinType4> inlineClassRepresentationM37641n;
        Intrinsics3.m34267g(kotlinType2, "<this>");
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
        ClassDescriptor classDescriptor = classifierDescriptorMo290r instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo290r : null;
        if (classDescriptor == null || (inlineClassRepresentationM37641n = DescriptorUtils2.m37641n(classDescriptor)) == null) {
            return null;
        }
        return (KotlinType4) inlineClassRepresentationM37641n.m6997e();
    }
}
