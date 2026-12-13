package p242a7;

import java.util.Iterator;
import p160R6.CallableMemberDescriptor;
import p160R6.DescriptorVisibility2;
import p160R6.FunctionDescriptor;
import p160R6.Visibility2;
import p169S6.AnnotationDescriptor;
import p266c7.JavaMethodDescriptor;
import p287d7.LazyJavaAnnotations;
import p287d7.context6;
import p327h7.javaTypes2;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a7.J, reason: use source file name */
/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class utils5 {
    /* JADX INFO: renamed from: a */
    public static final AnnotationDescriptor m8781a(context6 c9, javaTypes2 wildcardType) {
        AnnotationDescriptor next;
        Intrinsics.m19859f(c9, "c");
        Intrinsics.m19859f(wildcardType, "wildcardType");
        if (wildcardType.mo7694D() == null) {
            throw new IllegalArgumentException("Nullability annotations on unbounded wildcards aren't supported".toString());
        }
        Iterator<AnnotationDescriptor> it = new LazyJavaAnnotations(c9, wildcardType, false, 4, null).iterator();
        while (it.hasNext()) {
            next = it.next();
            AnnotationDescriptor annotationDescriptor = next;
            for (FqName fqName : JavaNullabilityAnnotationSettings3.m8881f()) {
                if (Intrinsics.m19854a(annotationDescriptor.mo6137d(), fqName)) {
                    return next;
                }
            }
        }
        next = null;
        return next;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m8782b(CallableMemberDescriptor memberDescriptor) {
        Intrinsics.m19859f(memberDescriptor, "memberDescriptor");
        return (memberDescriptor instanceof FunctionDescriptor) && Intrinsics.m19854a(memberDescriptor.mo3394W(JavaMethodDescriptor.f8551O), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m8783c(JavaTypeEnhancementState javaTypeEnhancementState) {
        Intrinsics.m19859f(javaTypeEnhancementState, "javaTypeEnhancementState");
        return javaTypeEnhancementState.m8891c().invoke(JavaNullabilityAnnotationSettings3.m8880e()) == ReportLevel.STRICT;
    }

    /* JADX INFO: renamed from: d */
    public static final DescriptorVisibility2 m8784d(Visibility2 visibility2) {
        Intrinsics.m19859f(visibility2, "<this>");
        DescriptorVisibility2 descriptorVisibility2M8867g = JavaDescriptorVisibilities.m8867g(visibility2);
        Intrinsics.m19858e(descriptorVisibility2M8867g, "toDescriptorVisibility(...)");
        return descriptorVisibility2M8867g;
    }
}
