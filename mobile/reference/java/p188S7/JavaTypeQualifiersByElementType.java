package p188S7;

import java.util.EnumMap;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S7.y, reason: use source file name */
/* JADX INFO: compiled from: JavaTypeQualifiersByElementType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaTypeQualifiersByElementType {

    /* JADX INFO: renamed from: a */
    public final EnumMap<AnnotationQualifierApplicabilityType, AnnotationQualifiersFqNames2> f9539a;

    public JavaTypeQualifiersByElementType(EnumMap<AnnotationQualifierApplicabilityType, AnnotationQualifiersFqNames2> defaultQualifiers) {
        Intrinsics3.m34267g(defaultQualifiers, "defaultQualifiers");
        this.f9539a = defaultQualifiers;
    }

    /* JADX INFO: renamed from: a */
    public final AnnotationQualifiersFqNames2 m11024a(AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType) {
        return this.f9539a.get(annotationQualifierApplicabilityType);
    }

    /* JADX INFO: renamed from: b */
    public final EnumMap<AnnotationQualifierApplicabilityType, AnnotationQualifiersFqNames2> m11025b() {
        return this.f9539a;
    }
}
