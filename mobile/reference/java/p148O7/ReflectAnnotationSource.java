package p148O7;

import java.lang.annotation.Annotation;
import p098J7.InterfaceC1011c0;
import p098J7.SourceElement;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O7.b, reason: use source file name */
/* JADX INFO: compiled from: ReflectAnnotationSource.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectAnnotationSource implements SourceElement {

    /* JADX INFO: renamed from: b */
    public final Annotation f7962b;

    public ReflectAnnotationSource(Annotation annotation) {
        Intrinsics3.m34267g(annotation, "annotation");
        this.f7962b = annotation;
    }

    @Override // p098J7.SourceElement
    /* JADX INFO: renamed from: a */
    public InterfaceC1011c0 mo6905a() {
        InterfaceC1011c0 NO_SOURCE_FILE = InterfaceC1011c0.f5864a;
        Intrinsics3.m34266f(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    /* JADX INFO: renamed from: d */
    public final Annotation m9291d() {
        return this.f7962b;
    }
}
