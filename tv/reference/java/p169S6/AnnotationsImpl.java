package p169S6;

import java.util.Iterator;
import java.util.List;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: S6.h, reason: use source file name */
/* JADX INFO: compiled from: AnnotationsImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AnnotationsImpl implements Annotations3 {

    /* JADX INFO: renamed from: e */
    public final List<AnnotationDescriptor> f5344e;

    /* JADX WARN: Multi-variable type inference failed */
    public AnnotationsImpl(List<? extends AnnotationDescriptor> annotations) {
        Intrinsics.m19859f(annotations, "annotations");
        this.f5344e = annotations;
    }

    @Override // p169S6.Annotations3
    /* JADX INFO: renamed from: T */
    public boolean mo1765T(FqName fqName) {
        return Annotations3.b.m6147b(this, fqName);
    }

    @Override // p169S6.Annotations3
    /* JADX INFO: renamed from: f */
    public AnnotationDescriptor mo1766f(FqName fqName) {
        return Annotations3.b.m6146a(this, fqName);
    }

    @Override // p169S6.Annotations3
    public boolean isEmpty() {
        return this.f5344e.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return this.f5344e.iterator();
    }

    public String toString() {
        return this.f5344e.toString();
    }
}
