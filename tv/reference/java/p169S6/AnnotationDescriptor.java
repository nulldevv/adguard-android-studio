package p169S6;

import java.util.Map;
import p080I7.KotlinType2;
import p098K7.ErrorUtils;
import p160R6.ClassDescriptor;
import p160R6.SourceElement;
import p417q7.FqName;
import p417q7.Name2;
import p477w7.AbstractC7384g;
import p497y7.DescriptorUtils2;

/* JADX INFO: renamed from: S6.c, reason: use source file name */
/* JADX INFO: compiled from: AnnotationDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface AnnotationDescriptor {

    /* JADX INFO: renamed from: S6.c$a */
    /* JADX INFO: compiled from: AnnotationDescriptor.kt */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static FqName m6138a(AnnotationDescriptor annotationDescriptor) {
            ClassDescriptor classDescriptorM26261i = DescriptorUtils2.m26261i(annotationDescriptor);
            if (classDescriptorM26261i == null) {
                return null;
            }
            if (ErrorUtils.m3456m(classDescriptorM26261i)) {
                classDescriptorM26261i = null;
            }
            if (classDescriptorM26261i != null) {
                return DescriptorUtils2.m26260h(classDescriptorM26261i);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    Map<Name2, AbstractC7384g<?>> mo6136a();

    /* JADX INFO: renamed from: d */
    FqName mo6137d();

    SourceElement getSource();

    KotlinType2 getType();
}
