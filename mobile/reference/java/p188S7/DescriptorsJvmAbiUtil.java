package p188S7;

import p068G7.CompanionObjectMapping;
import p068G7.CompanionObjectMappingUtils;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.FieldDescriptor;
import p098J7.PropertyDescriptor2;
import p412m8.DescriptorUtils;

/* JADX INFO: renamed from: S7.k, reason: use source file name */
/* JADX INFO: compiled from: DescriptorsJvmAbiUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class DescriptorsJvmAbiUtil {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m10971a(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "companionObject";
        } else if (i10 != 3) {
            objArr[0] = "propertyDescriptor";
        } else {
            objArr[0] = "memberDescriptor";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        if (i10 == 1) {
            objArr[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
        } else if (i10 == 2) {
            objArr[2] = "isMappedIntrinsicCompanionObject";
        } else if (i10 != 3) {
            objArr[2] = "isPropertyWithBackingFieldInOuterClass";
        } else {
            objArr[2] = "hasJvmFieldAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m10972b(CallableMemberDescriptor callableMemberDescriptor) {
        FieldDescriptor fieldDescriptorMo1445i0;
        if (callableMemberDescriptor == null) {
            m10971a(3);
        }
        if ((callableMemberDescriptor instanceof PropertyDescriptor2) && (fieldDescriptorMo1445i0 = ((PropertyDescriptor2) callableMemberDescriptor).mo1445i0()) != null && fieldDescriptorMo1445i0.getAnnotations().mo7215E0(JvmAbi.f9402b)) {
            return true;
        }
        return callableMemberDescriptor.getAnnotations().mo7215E0(JvmAbi.f9402b);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m10973c(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m10971a(1);
        }
        return DescriptorUtils.m35202x(declarationDescriptor) && DescriptorUtils.m35201w(declarationDescriptor.mo1427b()) && !m10974d((ClassDescriptor) declarationDescriptor);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m10974d(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m10971a(2);
        }
        return CompanionObjectMappingUtils.m3895a(CompanionObjectMapping.f2686a, classDescriptor);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m10975e(PropertyDescriptor2 propertyDescriptor2) {
        if (propertyDescriptor2 == null) {
            m10971a(0);
        }
        if (propertyDescriptor2.mo1446j() == CallableMemberDescriptor.a.FAKE_OVERRIDE) {
            return false;
        }
        if (m10973c(propertyDescriptor2.mo1427b())) {
            return true;
        }
        return DescriptorUtils.m35202x(propertyDescriptor2.mo1427b()) && m10972b(propertyDescriptor2);
    }
}
