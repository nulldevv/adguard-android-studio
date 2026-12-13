package p108K7;

import java.util.Iterator;
import java.util.List;
import p368i8.FqName;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K7.h, reason: use source file name */
/* JADX INFO: compiled from: AnnotationsImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AnnotationsImpl implements Annotations3 {

    /* JADX INFO: renamed from: e */
    public final List<AnnotationDescriptor> f6135e;

    /* JADX WARN: Multi-variable type inference failed */
    public AnnotationsImpl(List<? extends AnnotationDescriptor> annotations) {
        Intrinsics3.m34267g(annotations, "annotations");
        this.f6135e = annotations;
    }

    @Override // p108K7.Annotations3
    /* JADX INFO: renamed from: E0 */
    public boolean mo7215E0(FqName fqName) {
        return Annotations3.b.m7221b(this, fqName);
    }

    @Override // p108K7.Annotations3
    /* JADX INFO: renamed from: f */
    public AnnotationDescriptor mo7216f(FqName fqName) {
        return Annotations3.b.m7220a(this, fqName);
    }

    @Override // p108K7.Annotations3
    public boolean isEmpty() {
        return this.f6135e.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return this.f6135e.iterator();
    }

    public String toString() {
        return this.f6135e.toString();
    }
}
