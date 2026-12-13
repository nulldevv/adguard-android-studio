package p108K7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p368i8.FqName;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K7.l, reason: use source file name */
/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class Annotations6 implements Annotations3 {

    /* JADX INFO: renamed from: e */
    public final Annotations3 f6145e;

    /* JADX INFO: renamed from: i */
    public final boolean f6146i;

    /* JADX INFO: renamed from: j */
    public final Function1<FqName, Boolean> f6147j;

    /* JADX WARN: Multi-variable type inference failed */
    public Annotations6(Annotations3 delegate, boolean z9, Function1<? super FqName, Boolean> fqNameFilter) {
        Intrinsics3.m34267g(delegate, "delegate");
        Intrinsics3.m34267g(fqNameFilter, "fqNameFilter");
        this.f6145e = delegate;
        this.f6146i = z9;
        this.f6147j = fqNameFilter;
    }

    @Override // p108K7.Annotations3
    /* JADX INFO: renamed from: E0 */
    public boolean mo7215E0(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        if (this.f6147j.invoke(fqName).booleanValue()) {
            return this.f6145e.mo7215E0(fqName);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7227a(AnnotationDescriptor annotationDescriptor) {
        FqName fqNameMo7209d = annotationDescriptor.mo7209d();
        return fqNameMo7209d != null && this.f6147j.invoke(fqNameMo7209d).booleanValue();
    }

    @Override // p108K7.Annotations3
    /* JADX INFO: renamed from: f */
    public AnnotationDescriptor mo7216f(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        if (this.f6147j.invoke(fqName).booleanValue()) {
            return this.f6145e.mo7216f(fqName);
        }
        return null;
    }

    @Override // p108K7.Annotations3
    public boolean isEmpty() {
        boolean z9;
        Annotations3 annotations3 = this.f6145e;
        if (!(annotations3 instanceof Collection) || !((Collection) annotations3).isEmpty()) {
            Iterator<AnnotationDescriptor> it = annotations3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z9 = false;
                    break;
                }
                if (m7227a(it.next())) {
                    z9 = true;
                    break;
                }
            }
        } else {
            z9 = false;
            break;
        }
        if (this.f6146i) {
            return !z9;
        }
        return z9;
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        Annotations3 annotations3 = this.f6145e;
        ArrayList arrayList = new ArrayList();
        for (AnnotationDescriptor annotationDescriptor : annotations3) {
            if (m7227a(annotationDescriptor)) {
                arrayList.add(annotationDescriptor);
            }
        }
        return arrayList.iterator();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Annotations6(Annotations3 delegate, Function1<? super FqName, Boolean> fqNameFilter) {
        this(delegate, false, fqNameFilter);
        Intrinsics3.m34267g(delegate, "delegate");
        Intrinsics3.m34267g(fqNameFilter, "fqNameFilter");
    }
}
