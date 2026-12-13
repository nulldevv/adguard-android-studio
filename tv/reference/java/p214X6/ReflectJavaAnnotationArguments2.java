package p214X6;

import java.lang.annotation.Annotation;
import p327h7.InterfaceC5524a;
import p327h7.annotationArguments2;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.g, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaAnnotationArguments2 extends ReflectJavaAnnotationArguments implements annotationArguments2 {

    /* JADX INFO: renamed from: c */
    public final Annotation f6378c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReflectJavaAnnotationArguments2(Name2 name2, Annotation annotation) {
        super(name2, null);
        Intrinsics.m19859f(annotation, "annotation");
        this.f6378c = annotation;
    }

    @Override // p327h7.annotationArguments2
    /* JADX INFO: renamed from: a */
    public InterfaceC5524a mo7735a() {
        return new ReflectJavaAnnotation(this.f6378c);
    }
}
