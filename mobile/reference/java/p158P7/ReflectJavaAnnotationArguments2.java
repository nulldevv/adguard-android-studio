package p158P7;

import java.lang.annotation.Annotation;
import p258Z7.InterfaceC2675a;
import p258Z7.annotationArguments2;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.g, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaAnnotationArguments2 extends ReflectJavaAnnotationArguments implements annotationArguments2 {

    /* JADX INFO: renamed from: c */
    public final Annotation f8431c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReflectJavaAnnotationArguments2(Name2 name2, Annotation annotation) {
        super(name2, null);
        Intrinsics3.m34267g(annotation, "annotation");
        this.f8431c = annotation;
    }

    @Override // p258Z7.annotationArguments2
    /* JADX INFO: renamed from: a */
    public InterfaceC2675a mo9746a() {
        return new ReflectJavaAnnotation(this.f8431c);
    }
}
