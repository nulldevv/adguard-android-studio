package p287d7;

import java.util.Iterator;
import p071H7.storage4;
import p133O6.StandardNames;
import p169S6.AnnotationDescriptor;
import p169S6.Annotations3;
import p188U7._Sequences;
import p256b7.JavaAnnotationMapper2;
import p327h7.InterfaceC5524a;
import p327h7.InterfaceC5527d;
import p386n6._Collections;
import p417q7.FqName;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: d7.d, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaAnnotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyJavaAnnotations implements Annotations3 {

    /* JADX INFO: renamed from: e */
    public final context6 f12168e;

    /* JADX INFO: renamed from: i */
    public final InterfaceC5527d f12169i;

    /* JADX INFO: renamed from: j */
    public final boolean f12170j;

    /* JADX INFO: renamed from: k */
    public final storage4<InterfaceC5524a, AnnotationDescriptor> f12171k;

    /* JADX INFO: renamed from: d7.d$a */
    /* JADX INFO: compiled from: LazyJavaAnnotations.kt */
    public static final class a extends Lambda implements Function1<InterfaceC5524a, AnnotationDescriptor> {
        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnnotationDescriptor invoke(InterfaceC5524a annotation) {
            Intrinsics.m19859f(annotation, "annotation");
            return JavaAnnotationMapper2.f8319a.m10046e(annotation, LazyJavaAnnotations.this.f12168e, LazyJavaAnnotations.this.f12170j);
        }
    }

    public LazyJavaAnnotations(context6 c9, InterfaceC5527d annotationOwner, boolean z9) {
        Intrinsics.m19859f(c9, "c");
        Intrinsics.m19859f(annotationOwner, "annotationOwner");
        this.f12168e = c9;
        this.f12169i = annotationOwner;
        this.f12170j = z9;
        this.f12171k = c9.m14412a().m14396u().mo2310i(new a());
    }

    @Override // p169S6.Annotations3
    /* JADX INFO: renamed from: T */
    public boolean mo1765T(FqName fqName) {
        return Annotations3.b.m6147b(this, fqName);
    }

    @Override // p169S6.Annotations3
    /* JADX INFO: renamed from: f */
    public AnnotationDescriptor mo1766f(FqName fqName) {
        AnnotationDescriptor annotationDescriptorInvoke;
        Intrinsics.m19859f(fqName, "fqName");
        InterfaceC5524a interfaceC5524aMo7689f = this.f12169i.mo7689f(fqName);
        return (interfaceC5524aMo7689f == null || (annotationDescriptorInvoke = this.f12171k.invoke(interfaceC5524aMo7689f)) == null) ? JavaAnnotationMapper2.f8319a.m10042a(fqName, this.f12169i, this.f12168e) : annotationDescriptorInvoke;
    }

    @Override // p169S6.Annotations3
    public boolean isEmpty() {
        return this.f12169i.getAnnotations().isEmpty() && !this.f12169i.mo7690p();
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return _Sequences.m6919q(_Sequences.m6907B(_Sequences.m6927y(_Collections.m21901Z(this.f12169i.getAnnotations()), this.f12171k), JavaAnnotationMapper2.f8319a.m10042a(StandardNames.a.f4174y, this.f12169i, this.f12168e))).iterator();
    }

    public /* synthetic */ LazyJavaAnnotations(context6 context6Var, InterfaceC5527d interfaceC5527d, boolean z9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(context6Var, interfaceC5527d, (i9 & 4) != 0 ? false : z9);
    }
}
