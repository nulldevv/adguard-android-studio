package p158P7;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import p368i8.FqName;
import p477s7.JvmClassMapping;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.i, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaAnnotationOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaAnnotationOwner2 {
    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final ReflectJavaAnnotation m9747a(Annotation[] annotationArr, FqName fqName) {
        Intrinsics3.m34267g(annotationArr, "<this>");
        Intrinsics3.m34267g(fqName, "fqName");
        for (Annotation annotation : annotationArr) {
            if (Intrinsics3.m34262b(reflectClassUtil.m9730a(JvmClassMapping.m37983b(JvmClassMapping.m37982a(annotation))).m29854b(), fqName)) {
                if (annotation != null) {
                    return new ReflectJavaAnnotation(annotation);
                }
                return null;
            }
        }
        annotation = null;
        if (annotation != null) {
            return new ReflectJavaAnnotation(annotation);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final List<ReflectJavaAnnotation> m9748b(Annotation[] annotationArr) {
        Intrinsics3.m34267g(annotationArr, "<this>");
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new ReflectJavaAnnotation(annotation));
        }
        return arrayList;
    }
}
