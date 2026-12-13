package p467r8;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p059F8.TypeUtils2;
import p068G7.StandardNames;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DescriptorVisibilities;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p412m8.DescriptorUtils;
import p412m8.inlineClassesUtils;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: r8.b, reason: use source file name */
/* JADX INFO: compiled from: inlineClassManglingRules.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class inlineClassManglingRules {
    /* JADX INFO: renamed from: a */
    public static final boolean m37787a(ClassDescriptor classDescriptor) {
        return Intrinsics3.m34262b(DescriptorUtils2.m37639l(classDescriptor), StandardNames.f2748u);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m37788b(KotlinType2 kotlinType2, boolean z9) {
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
        TypeParameterDescriptor typeParameterDescriptor = classifierDescriptorMo290r instanceof TypeParameterDescriptor ? (TypeParameterDescriptor) classifierDescriptorMo290r : null;
        if (typeParameterDescriptor == null) {
            return false;
        }
        return (z9 || !inlineClassesUtils.m35208d(typeParameterDescriptor)) && m37791e(TypeUtils2.m3303j(typeParameterDescriptor));
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m37789c(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
        if (classifierDescriptorMo290r != null) {
            return (inlineClassesUtils.m35206b(classifierDescriptorMo290r) && m37790d(classifierDescriptorMo290r)) || inlineClassesUtils.m35213i(kotlinType2);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m37790d(DeclarationDescriptor declarationDescriptor) {
        Intrinsics3.m34267g(declarationDescriptor, "<this>");
        return inlineClassesUtils.m35211g(declarationDescriptor) && !m37787a((ClassDescriptor) declarationDescriptor);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m37791e(KotlinType2 kotlinType2) {
        return m37789c(kotlinType2) || m37788b(kotlinType2, true);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m37792f(CallableMemberDescriptor descriptor) {
        Intrinsics3.m34267g(descriptor, "descriptor");
        ClassConstructorDescriptor classConstructorDescriptor = descriptor instanceof ClassConstructorDescriptor ? (ClassConstructorDescriptor) descriptor : null;
        if (classConstructorDescriptor == null || DescriptorVisibilities.m6969g(classConstructorDescriptor.getVisibility())) {
            return false;
        }
        ClassDescriptor classDescriptorMo6939z = classConstructorDescriptor.mo6939z();
        Intrinsics3.m34266f(classDescriptorMo6939z, "getConstructedClass(...)");
        if (inlineClassesUtils.m35211g(classDescriptorMo6939z) || DescriptorUtils.m35172G(classConstructorDescriptor.mo6939z())) {
            return false;
        }
        List<ValueParameterDescriptor> listMo1444i = classConstructorDescriptor.mo1444i();
        Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
        if ((listMo1444i instanceof Collection) && listMo1444i.isEmpty()) {
            return false;
        }
        Iterator<T> it = listMo1444i.iterator();
        while (it.hasNext()) {
            KotlinType2 type = ((ValueParameterDescriptor) it.next()).getType();
            Intrinsics3.m34266f(type, "getType(...)");
            if (m37791e(type)) {
                return true;
            }
        }
        return false;
    }
}
