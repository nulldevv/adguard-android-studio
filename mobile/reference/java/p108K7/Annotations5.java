package p108K7;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p129M8.Sequence2;
import p129M8._Sequences;
import p334f7._Arrays;
import p334f7._Collections;
import p368i8.FqName;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: K7.k, reason: use source file name */
/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class Annotations5 implements Annotations3 {

    /* JADX INFO: renamed from: e */
    public final List<Annotations3> f6142e;

    /* JADX INFO: renamed from: K7.k$a */
    /* JADX INFO: compiled from: Annotations.kt */
    public static final class a extends Lambda implements Function1<Annotations3, AnnotationDescriptor> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FqName f6143e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FqName fqName) {
            super(1);
            this.f6143e = fqName;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnnotationDescriptor invoke(Annotations3 it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo7216f(this.f6143e);
        }
    }

    /* JADX INFO: renamed from: K7.k$b */
    /* JADX INFO: compiled from: Annotations.kt */
    public static final class b extends Lambda implements Function1<Annotations3, Sequence2<? extends AnnotationDescriptor>> {

        /* JADX INFO: renamed from: e */
        public static final b f6144e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Sequence2<AnnotationDescriptor> invoke(Annotations3 it) {
            Intrinsics3.m34267g(it, "it");
            return _Collections.m28193Z(it);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Annotations5(List<? extends Annotations3> delegates) {
        Intrinsics3.m34267g(delegates, "delegates");
        this.f6142e = delegates;
    }

    @Override // p108K7.Annotations3
    /* JADX INFO: renamed from: E0 */
    public boolean mo7215E0(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        Iterator it = _Collections.m28193Z(this.f6142e).iterator();
        while (it.hasNext()) {
            if (((Annotations3) it.next()).mo7215E0(fqName)) {
                return true;
            }
        }
        return false;
    }

    @Override // p108K7.Annotations3
    /* JADX INFO: renamed from: f */
    public AnnotationDescriptor mo7216f(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        return (AnnotationDescriptor) _Sequences.m8232r(_Sequences.m8240z(_Collections.m28193Z(this.f6142e), new a(fqName)));
    }

    @Override // p108K7.Annotations3
    public boolean isEmpty() {
        List<Annotations3> list = this.f6142e;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((Annotations3) it.next()).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return _Sequences.m8233s(_Collections.m28193Z(this.f6142e), b.f6144e).iterator();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Annotations5(Annotations3... delegates) {
        this((List<? extends Annotations3>) _Arrays.m28519y0(delegates));
        Intrinsics3.m34267g(delegates, "delegates");
    }
}
