package p169S6;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p188U7.Sequence2;
import p188U7._Sequences;
import p386n6._Arrays;
import p386n6._Collections;
import p417q7.FqName;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S6.k, reason: use source file name */
/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class Annotations5 implements Annotations3 {

    /* JADX INFO: renamed from: e */
    public final List<Annotations3> f5351e;

    /* JADX INFO: renamed from: S6.k$a */
    /* JADX INFO: compiled from: Annotations.kt */
    public static final class a extends Lambda implements Function1<Annotations3, AnnotationDescriptor> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FqName f5352e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FqName fqName) {
            super(1);
            this.f5352e = fqName;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnnotationDescriptor invoke(Annotations3 it) {
            Intrinsics.m19859f(it, "it");
            return it.mo1766f(this.f5352e);
        }
    }

    /* JADX INFO: renamed from: S6.k$b */
    /* JADX INFO: compiled from: Annotations.kt */
    public static final class b extends Lambda implements Function1<Annotations3, Sequence2<? extends AnnotationDescriptor>> {

        /* JADX INFO: renamed from: e */
        public static final b f5353e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Sequence2<AnnotationDescriptor> invoke(Annotations3 it) {
            Intrinsics.m19859f(it, "it");
            return _Collections.m21901Z(it);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Annotations5(List<? extends Annotations3> delegates) {
        Intrinsics.m19859f(delegates, "delegates");
        this.f5351e = delegates;
    }

    @Override // p169S6.Annotations3
    /* JADX INFO: renamed from: T */
    public boolean mo1765T(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        Iterator it = _Collections.m21901Z(this.f5351e).iterator();
        while (it.hasNext()) {
            if (((Annotations3) it.next()).mo1765T(fqName)) {
                return true;
            }
        }
        return false;
    }

    @Override // p169S6.Annotations3
    /* JADX INFO: renamed from: f */
    public AnnotationDescriptor mo1766f(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        return (AnnotationDescriptor) _Sequences.m6920r(_Sequences.m6928z(_Collections.m21901Z(this.f5351e), new a(fqName)));
    }

    @Override // p169S6.Annotations3
    public boolean isEmpty() {
        List<Annotations3> list = this.f5351e;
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
        return _Sequences.m6921s(_Collections.m21901Z(this.f5351e), b.f5353e).iterator();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Annotations5(Annotations3... delegates) {
        this((List<? extends Annotations3>) _Arrays.m22214u0(delegates));
        Intrinsics.m19859f(delegates, "delegates");
    }
}
