package p188S7;

import java.util.Iterator;
import p098J7.CallableMemberDescriptor;
import p098J7.DescriptorVisibility2;
import p098J7.FunctionDescriptor;
import p098J7.Visibility2;
import p108K7.AnnotationDescriptor;
import p208U7.JavaMethodDescriptor;
import p218V7.LazyJavaAnnotations;
import p218V7.context4;
import p258Z7.javaTypes2;
import p368i8.FqName;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S7.J, reason: use source file name */
/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class utils5 {
    /* JADX INFO: renamed from: a */
    public static final AnnotationDescriptor m10910a(context4 c10, javaTypes2 wildcardType) {
        AnnotationDescriptor next;
        Intrinsics3.m34267g(c10, "c");
        Intrinsics3.m34267g(wildcardType, "wildcardType");
        if (wildcardType.mo9705D() == null) {
            throw new IllegalArgumentException("Nullability annotations on unbounded wildcards aren't supported".toString());
        }
        Iterator<AnnotationDescriptor> it = new LazyJavaAnnotations(c10, wildcardType, false, 4, null).iterator();
        while (it.hasNext()) {
            next = it.next();
            AnnotationDescriptor annotationDescriptor = next;
            for (FqName fqName : JavaNullabilityAnnotationSettings3.m11010f()) {
                if (Intrinsics3.m34262b(annotationDescriptor.mo7209d(), fqName)) {
                    return next;
                }
            }
        }
        next = null;
        return next;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m10911b(CallableMemberDescriptor memberDescriptor) {
        Intrinsics3.m34267g(memberDescriptor, "memberDescriptor");
        return (memberDescriptor instanceof FunctionDescriptor) && Intrinsics3.m34262b(memberDescriptor.mo1402v(JavaMethodDescriptor.f10474O), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m10912c(JavaTypeEnhancementState javaTypeEnhancementState) {
        Intrinsics3.m34267g(javaTypeEnhancementState, "javaTypeEnhancementState");
        return javaTypeEnhancementState.m11020c().invoke(JavaNullabilityAnnotationSettings3.m11009e()) == ReportLevel.STRICT;
    }

    /* JADX INFO: renamed from: d */
    public static final DescriptorVisibility2 m10913d(Visibility2 visibility2) {
        Intrinsics3.m34267g(visibility2, "<this>");
        DescriptorVisibility2 descriptorVisibility2M10996g = JavaDescriptorVisibilities.m10996g(visibility2);
        Intrinsics3.m34266f(descriptorVisibility2M10996g, "toDescriptorVisibility(...)");
        return descriptorVisibility2M10996g;
    }
}
