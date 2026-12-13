package p169S6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p417q7.FqName;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: S6.l, reason: use source file name */
/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class Annotations6 implements Annotations3 {

    /* JADX INFO: renamed from: e */
    public final Annotations3 f5354e;

    /* JADX INFO: renamed from: i */
    public final boolean f5355i;

    /* JADX INFO: renamed from: j */
    public final Function1<FqName, Boolean> f5356j;

    /* JADX WARN: Multi-variable type inference failed */
    public Annotations6(Annotations3 delegate, boolean z9, Function1<? super FqName, Boolean> fqNameFilter) {
        Intrinsics.m19859f(delegate, "delegate");
        Intrinsics.m19859f(fqNameFilter, "fqNameFilter");
        this.f5354e = delegate;
        this.f5355i = z9;
        this.f5356j = fqNameFilter;
    }

    @Override // p169S6.Annotations3
    /* JADX INFO: renamed from: T */
    public boolean mo1765T(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        if (this.f5356j.invoke(fqName).booleanValue()) {
            return this.f5354e.mo1765T(fqName);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6153a(AnnotationDescriptor annotationDescriptor) {
        FqName fqNameMo6137d = annotationDescriptor.mo6137d();
        return fqNameMo6137d != null && this.f5356j.invoke(fqNameMo6137d).booleanValue();
    }

    @Override // p169S6.Annotations3
    /* JADX INFO: renamed from: f */
    public AnnotationDescriptor mo1766f(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        if (this.f5356j.invoke(fqName).booleanValue()) {
            return this.f5354e.mo1766f(fqName);
        }
        return null;
    }

    @Override // p169S6.Annotations3
    public boolean isEmpty() {
        boolean z9;
        Annotations3 annotations3 = this.f5354e;
        if (!(annotations3 instanceof Collection) || !((Collection) annotations3).isEmpty()) {
            Iterator<AnnotationDescriptor> it = annotations3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z9 = false;
                    break;
                }
                if (m6153a(it.next())) {
                    z9 = true;
                    break;
                }
            }
        } else {
            z9 = false;
            break;
        }
        if (this.f5355i) {
            return !z9;
        }
        return z9;
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        Annotations3 annotations3 = this.f5354e;
        ArrayList arrayList = new ArrayList();
        for (AnnotationDescriptor annotationDescriptor : annotations3) {
            if (m6153a(annotationDescriptor)) {
                arrayList.add(annotationDescriptor);
            }
        }
        return arrayList.iterator();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Annotations6(Annotations3 delegate, Function1<? super FqName, Boolean> fqNameFilter) {
        this(delegate, false, fqNameFilter);
        Intrinsics.m19859f(delegate, "delegate");
        Intrinsics.m19859f(fqNameFilter, "fqNameFilter");
    }
}
