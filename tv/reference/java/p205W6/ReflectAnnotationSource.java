package p205W6;

import java.lang.annotation.Annotation;
import p160R6.InterfaceC1318c0;
import p160R6.SourceElement;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W6.b, reason: use source file name */
/* JADX INFO: compiled from: ReflectAnnotationSource.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectAnnotationSource implements SourceElement {

    /* JADX INFO: renamed from: b */
    public final Annotation f6132b;

    public ReflectAnnotationSource(Annotation annotation) {
        Intrinsics.m19859f(annotation, "annotation");
        this.f6132b = annotation;
    }

    @Override // p160R6.SourceElement
    /* JADX INFO: renamed from: a */
    public InterfaceC1318c0 mo5789a() {
        InterfaceC1318c0 NO_SOURCE_FILE = InterfaceC1318c0.f5101a;
        Intrinsics.m19858e(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    /* JADX INFO: renamed from: d */
    public final Annotation m7360d() {
        return this.f6132b;
    }
}
