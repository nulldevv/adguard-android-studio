package p242a7;

import java.util.EnumMap;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a7.y, reason: use source file name */
/* JADX INFO: compiled from: JavaTypeQualifiersByElementType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaTypeQualifiersByElementType {

    /* JADX INFO: renamed from: a */
    public final EnumMap<AnnotationQualifierApplicabilityType, AnnotationQualifiersFqNames2> f7103a;

    public JavaTypeQualifiersByElementType(EnumMap<AnnotationQualifierApplicabilityType, AnnotationQualifiersFqNames2> defaultQualifiers) {
        Intrinsics.m19859f(defaultQualifiers, "defaultQualifiers");
        this.f7103a = defaultQualifiers;
    }

    /* JADX INFO: renamed from: a */
    public final AnnotationQualifiersFqNames2 m8895a(AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType) {
        return this.f7103a.get(annotationQualifierApplicabilityType);
    }

    /* JADX INFO: renamed from: b */
    public final EnumMap<AnnotationQualifierApplicabilityType, AnnotationQualifiersFqNames2> m8896b() {
        return this.f7103a;
    }
}
