package p009A8;

import p108K7.Annotations3;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.e0, reason: use source file name */
/* JADX INFO: compiled from: TypeAttributes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeAttributes3 {
    /* JADX INFO: renamed from: a */
    public static final TypeAttributes2 m414a(TypeAttributes2 typeAttributes2, Annotations3 newAnnotations) {
        TypeAttributes2 typeAttributes2M407l;
        Intrinsics3.m34267g(typeAttributes2, "<this>");
        Intrinsics3.m34267g(newAnnotations, "newAnnotations");
        if (AnnotationsTypeAttribute2.m500a(typeAttributes2) == newAnnotations) {
            return typeAttributes2;
        }
        AnnotationsTypeAttribute annotationsTypeAttributeM501b = AnnotationsTypeAttribute2.m501b(typeAttributes2);
        if (annotationsTypeAttributeM501b != null && (typeAttributes2M407l = typeAttributes2.m407l(annotationsTypeAttributeM501b)) != null) {
            typeAttributes2 = typeAttributes2M407l;
        }
        return (newAnnotations.iterator().hasNext() || !newAnnotations.isEmpty()) ? typeAttributes2.m406k(new AnnotationsTypeAttribute(newAnnotations)) : typeAttributes2;
    }

    /* JADX INFO: renamed from: b */
    public static final TypeAttributes2 m415b(Annotations3 annotations3) {
        Intrinsics3.m34267g(annotations3, "<this>");
        return TypeAttributeTranslator.a.m397a(TypeAttributeTranslator2.f407a, annotations3, null, null, 6, null);
    }
}
