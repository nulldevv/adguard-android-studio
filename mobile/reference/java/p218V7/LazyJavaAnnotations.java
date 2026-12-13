package p218V7;

import java.util.Iterator;
import p068G7.StandardNames;
import p108K7.AnnotationDescriptor;
import p108K7.Annotations3;
import p129M8._Sequences;
import p198T7.JavaAnnotationMapper2;
import p258Z7.InterfaceC2675a;
import p258Z7.InterfaceC2678d;
import p334f7._Collections;
import p368i8.FqName;
import p553z8.storage4;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: V7.d, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaAnnotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyJavaAnnotations implements Annotations3 {

    /* JADX INFO: renamed from: e */
    public final context4 f11278e;

    /* JADX INFO: renamed from: i */
    public final InterfaceC2678d f11279i;

    /* JADX INFO: renamed from: j */
    public final boolean f11280j;

    /* JADX INFO: renamed from: k */
    public final storage4<InterfaceC2675a, AnnotationDescriptor> f11281k;

    /* JADX INFO: renamed from: V7.d$a */
    /* JADX INFO: compiled from: LazyJavaAnnotations.kt */
    public static final class a extends Lambda implements Function1<InterfaceC2675a, AnnotationDescriptor> {
        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnnotationDescriptor invoke(InterfaceC2675a annotation) {
            Intrinsics3.m34267g(annotation, "annotation");
            return JavaAnnotationMapper2.f10130a.m11647e(annotation, LazyJavaAnnotations.this.f11278e, LazyJavaAnnotations.this.f11280j);
        }
    }

    public LazyJavaAnnotations(context4 c10, InterfaceC2678d annotationOwner, boolean z9) {
        Intrinsics3.m34267g(c10, "c");
        Intrinsics3.m34267g(annotationOwner, "annotationOwner");
        this.f11278e = c10;
        this.f11279i = annotationOwner;
        this.f11280j = z9;
        this.f11281k = c10.m12752a().m12736u().mo40852i(new a());
    }

    @Override // p108K7.Annotations3
    /* JADX INFO: renamed from: E0 */
    public boolean mo7215E0(FqName fqName) {
        return Annotations3.b.m7221b(this, fqName);
    }

    @Override // p108K7.Annotations3
    /* JADX INFO: renamed from: f */
    public AnnotationDescriptor mo7216f(FqName fqName) {
        AnnotationDescriptor annotationDescriptorInvoke;
        Intrinsics3.m34267g(fqName, "fqName");
        InterfaceC2675a interfaceC2675aMo9700f = this.f11279i.mo9700f(fqName);
        return (interfaceC2675aMo9700f == null || (annotationDescriptorInvoke = this.f11281k.invoke(interfaceC2675aMo9700f)) == null) ? JavaAnnotationMapper2.f10130a.m11643a(fqName, this.f11279i, this.f11278e) : annotationDescriptorInvoke;
    }

    @Override // p108K7.Annotations3
    public boolean isEmpty() {
        return this.f11279i.getAnnotations().isEmpty() && !this.f11279i.mo9701o();
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return _Sequences.m8231q(_Sequences.m8218B(_Sequences.m8239y(_Collections.m28193Z(this.f11279i.getAnnotations()), this.f11281k), JavaAnnotationMapper2.f10130a.m11643a(StandardNames.a.f2840y, this.f11279i, this.f11278e))).iterator();
    }

    public /* synthetic */ LazyJavaAnnotations(context4 context4Var, InterfaceC2678d interfaceC2678d, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context4Var, interfaceC2678d, (i10 & 4) != 0 ? false : z9);
    }
}
