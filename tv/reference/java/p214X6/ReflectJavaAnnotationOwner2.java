package p214X6;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import p007A6.JvmClassMapping;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.i, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaAnnotationOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaAnnotationOwner2 {
    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final ReflectJavaAnnotation m7736a(Annotation[] annotationArr, FqName fqName) {
        Intrinsics.m19859f(annotationArr, "<this>");
        Intrinsics.m19859f(fqName, "fqName");
        for (Annotation annotation : annotationArr) {
            if (Intrinsics.m19854a(reflectClassUtil.m7719a(JvmClassMapping.m219b(JvmClassMapping.m218a(annotation))).m23551b(), fqName)) {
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
    public static final List<ReflectJavaAnnotation> m7737b(Annotation[] annotationArr) {
        Intrinsics.m19859f(annotationArr, "<this>");
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new ReflectJavaAnnotation(annotation));
        }
        return arrayList;
    }
}
