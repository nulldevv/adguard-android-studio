package p108K7;

import java.util.Map;
import p009A8.KotlinType2;
import p029C8.ErrorUtils;
import p098J7.ClassDescriptor;
import p098J7.SourceElement;
import p368i8.FqName;
import p368i8.Name2;
import p434o8.AbstractC9874g;
import p456q8.DescriptorUtils2;

/* JADX INFO: renamed from: K7.c, reason: use source file name */
/* JADX INFO: compiled from: AnnotationDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface AnnotationDescriptor {

    /* JADX INFO: renamed from: K7.c$a */
    /* JADX INFO: compiled from: AnnotationDescriptor.kt */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static FqName m7210a(AnnotationDescriptor annotationDescriptor) {
            ClassDescriptor classDescriptorM37636i = DescriptorUtils2.m37636i(annotationDescriptor);
            if (classDescriptorM37636i == null) {
                return null;
            }
            if (ErrorUtils.m1471m(classDescriptorM37636i)) {
                classDescriptorM37636i = null;
            }
            if (classDescriptorM37636i != null) {
                return DescriptorUtils2.m37635h(classDescriptorM37636i);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    Map<Name2, AbstractC9874g<?>> mo7208a();

    /* JADX INFO: renamed from: d */
    FqName mo7209d();

    SourceElement getSource();

    KotlinType2 getType();
}
