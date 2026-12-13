package p507z7;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p080I7.KotlinType2;
import p125N7.TypeUtils2;
import p133O6.StandardNames;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassConstructorDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DescriptorVisibilities;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p457u7.DescriptorUtils;
import p457u7.inlineClassesUtils;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z7.b, reason: use source file name */
/* JADX INFO: compiled from: inlineClassManglingRules.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class inlineClassManglingRules {
    /* JADX INFO: renamed from: a */
    public static final boolean m26392a(ClassDescriptor classDescriptor) {
        return Intrinsics.m19854a(DescriptorUtils2.m26264l(classDescriptor), StandardNames.f4082u);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m26393b(KotlinType2 kotlinType2, boolean z9) {
        ClassifierDescriptor classifierDescriptorMo1839w = kotlinType2.mo2485J0().mo1839w();
        TypeParameterDescriptor typeParameterDescriptor = classifierDescriptorMo1839w instanceof TypeParameterDescriptor ? (TypeParameterDescriptor) classifierDescriptorMo1839w : null;
        if (typeParameterDescriptor == null) {
            return false;
        }
        return (z9 || !inlineClassesUtils.m25335d(typeParameterDescriptor)) && m26396e(TypeUtils2.m4674j(typeParameterDescriptor));
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m26394c(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        ClassifierDescriptor classifierDescriptorMo1839w = kotlinType2.mo2485J0().mo1839w();
        if (classifierDescriptorMo1839w != null) {
            return (inlineClassesUtils.m25333b(classifierDescriptorMo1839w) && m26395d(classifierDescriptorMo1839w)) || inlineClassesUtils.m25340i(kotlinType2);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m26395d(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m19859f(declarationDescriptor, "<this>");
        return inlineClassesUtils.m25338g(declarationDescriptor) && !m26392a((ClassDescriptor) declarationDescriptor);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m26396e(KotlinType2 kotlinType2) {
        return m26394c(kotlinType2) || m26393b(kotlinType2, true);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m26397f(CallableMemberDescriptor descriptor) {
        Intrinsics.m19859f(descriptor, "descriptor");
        ClassConstructorDescriptor classConstructorDescriptor = descriptor instanceof ClassConstructorDescriptor ? (ClassConstructorDescriptor) descriptor : null;
        if (classConstructorDescriptor == null || DescriptorVisibilities.m5848g(classConstructorDescriptor.getVisibility())) {
            return false;
        }
        ClassDescriptor classDescriptorMo5818y = classConstructorDescriptor.mo5818y();
        Intrinsics.m19858e(classDescriptorMo5818y, "getConstructedClass(...)");
        if (inlineClassesUtils.m25338g(classDescriptorMo5818y) || DescriptorUtils.m25299G(classConstructorDescriptor.mo5818y())) {
            return false;
        }
        List<ValueParameterDescriptor> listMo3437i = classConstructorDescriptor.mo3437i();
        Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
        if ((listMo3437i instanceof Collection) && listMo3437i.isEmpty()) {
            return false;
        }
        Iterator<T> it = listMo3437i.iterator();
        while (it.hasNext()) {
            KotlinType2 type = ((ValueParameterDescriptor) it.next()).getType();
            Intrinsics.m19858e(type, "getType(...)");
            if (m26396e(type)) {
                return true;
            }
        }
        return false;
    }
}
