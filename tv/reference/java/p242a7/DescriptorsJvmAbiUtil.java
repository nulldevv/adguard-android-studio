package p242a7;

import p133O6.CompanionObjectMapping;
import p133O6.CompanionObjectMappingUtils;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.FieldDescriptor;
import p160R6.PropertyDescriptor2;
import p457u7.DescriptorUtils;

/* JADX INFO: renamed from: a7.k, reason: use source file name */
/* JADX INFO: compiled from: DescriptorsJvmAbiUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class DescriptorsJvmAbiUtil {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8842a(int i9) {
        Object[] objArr = new Object[3];
        if (i9 == 1 || i9 == 2) {
            objArr[0] = "companionObject";
        } else if (i9 != 3) {
            objArr[0] = "propertyDescriptor";
        } else {
            objArr[0] = "memberDescriptor";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        if (i9 == 1) {
            objArr[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
        } else if (i9 == 2) {
            objArr[2] = "isMappedIntrinsicCompanionObject";
        } else if (i9 != 3) {
            objArr[2] = "isPropertyWithBackingFieldInOuterClass";
        } else {
            objArr[2] = "hasJvmFieldAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m8843b(CallableMemberDescriptor callableMemberDescriptor) {
        FieldDescriptor fieldDescriptorMo3440l0;
        if (callableMemberDescriptor == null) {
            m8842a(3);
        }
        if ((callableMemberDescriptor instanceof PropertyDescriptor2) && (fieldDescriptorMo3440l0 = ((PropertyDescriptor2) callableMemberDescriptor).mo3440l0()) != null && fieldDescriptorMo3440l0.getAnnotations().mo1765T(JvmAbi.f6966b)) {
            return true;
        }
        return callableMemberDescriptor.getAnnotations().mo1765T(JvmAbi.f6966b);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m8844c(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m8842a(1);
        }
        return DescriptorUtils.m25329x(declarationDescriptor) && DescriptorUtils.m25328w(declarationDescriptor.mo1806b()) && !m8845d((ClassDescriptor) declarationDescriptor);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m8845d(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m8842a(2);
        }
        return CompanionObjectMappingUtils.m4836a(CompanionObjectMapping.f4020a, classDescriptor);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m8846e(PropertyDescriptor2 propertyDescriptor2) {
        if (propertyDescriptor2 == null) {
            m8842a(0);
        }
        if (propertyDescriptor2.mo3439j() == CallableMemberDescriptor.a.FAKE_OVERRIDE) {
            return false;
        }
        if (m8844c(propertyDescriptor2.mo1806b())) {
            return true;
        }
        return DescriptorUtils.m25329x(propertyDescriptor2.mo1806b()) && m8843b(propertyDescriptor2);
    }
}
