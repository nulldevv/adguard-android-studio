package p080I7;

import p169S6.Annotations3;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.e0, reason: use source file name */
/* JADX INFO: compiled from: TypeAttributes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeAttributes3 {
    /* JADX INFO: renamed from: a */
    public static final TypeAttributes2 m2643a(TypeAttributes2 typeAttributes2, Annotations3 newAnnotations) {
        TypeAttributes2 typeAttributes2M2636l;
        Intrinsics.m19859f(typeAttributes2, "<this>");
        Intrinsics.m19859f(newAnnotations, "newAnnotations");
        if (AnnotationsTypeAttribute2.m2727a(typeAttributes2) == newAnnotations) {
            return typeAttributes2;
        }
        AnnotationsTypeAttribute annotationsTypeAttributeM2728b = AnnotationsTypeAttribute2.m2728b(typeAttributes2);
        if (annotationsTypeAttributeM2728b != null && (typeAttributes2M2636l = typeAttributes2.m2636l(annotationsTypeAttributeM2728b)) != null) {
            typeAttributes2 = typeAttributes2M2636l;
        }
        return (newAnnotations.iterator().hasNext() || !newAnnotations.isEmpty()) ? typeAttributes2.m2635k(new AnnotationsTypeAttribute(newAnnotations)) : typeAttributes2;
    }

    /* JADX INFO: renamed from: b */
    public static final TypeAttributes2 m2644b(Annotations3 annotations3) {
        Intrinsics.m19859f(annotations3, "<this>");
        return TypeAttributeTranslator.a.m2626a(TypeAttributeTranslator2.f2324a, annotations3, null, null, 6, null);
    }
}
