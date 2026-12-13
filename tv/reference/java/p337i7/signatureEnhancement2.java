package p337i7;

import p080I7.KotlinType2;
import p080I7.TypeUtils;
import p080I7.TypeWithEnhancement4;
import p089J7.NewKotlinTypeChecker4;
import p116M7.InterfaceC1000i;
import p116M7.InterfaceC1005n;
import p116M7.InterfaceC1008q;
import p133O6.KotlinBuiltIns;
import p160R6.ClassDescriptor;
import p160R6.ValueParameterDescriptor;
import p169S6.AnnotationDescriptor;
import p169S6.Annotations2;
import p169S6.Annotations3;
import p242a7.AnnotationQualifierApplicabilityType;
import p242a7.AnnotationTypeQualifierResolver;
import p242a7.JavaTypeQualifiersByElementType;
import p266c7.PossiblyExternalAnnotationDescriptor;
import p287d7.context6;
import p297e7.LazyJavaAnnotationDescriptor;
import p297e7.LazyJavaTypeParameterDescriptor;
import p386n6.Collections5;
import p417q7.FqNameUnsafe;
import p457u7.DescriptorUtils;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i7.n, reason: use source file name */
/* JADX INFO: compiled from: signatureEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class signatureEnhancement2 extends AbstractSignatureParts<AnnotationDescriptor> {

    /* JADX INFO: renamed from: a */
    public final Annotations2 f14020a;

    /* JADX INFO: renamed from: b */
    public final boolean f14021b;

    /* JADX INFO: renamed from: c */
    public final context6 f14022c;

    /* JADX INFO: renamed from: d */
    public final AnnotationQualifierApplicabilityType f14023d;

    /* JADX INFO: renamed from: e */
    public final boolean f14024e;

    public /* synthetic */ signatureEnhancement2(Annotations2 annotations2, boolean z9, context6 context6Var, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, boolean z10, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotations2, z9, context6Var, annotationQualifierApplicabilityType, (i9 & 16) != 0 ? false : z10);
    }

    @Override // p337i7.AbstractSignatureParts
    /* JADX INFO: renamed from: A */
    public boolean mo15647A(InterfaceC1000i interfaceC1000i) {
        Intrinsics.m19859f(interfaceC1000i, "<this>");
        return ((KotlinType2) interfaceC1000i).mo2526M0() instanceof typeEnhancement4;
    }

    @Override // p337i7.AbstractSignatureParts
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public boolean mo15656h(AnnotationDescriptor annotationDescriptor, InterfaceC1000i interfaceC1000i) {
        Intrinsics.m19859f(annotationDescriptor, "<this>");
        return ((annotationDescriptor instanceof PossiblyExternalAnnotationDescriptor) && ((PossiblyExternalAnnotationDescriptor) annotationDescriptor).mo10039k()) || ((annotationDescriptor instanceof LazyJavaAnnotationDescriptor) && !mo15664p() && (((LazyJavaAnnotationDescriptor) annotationDescriptor).m14560j() || mo15661m() == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS)) || (interfaceC1000i != null && KotlinBuiltIns.m4890q0((KotlinType2) interfaceC1000i) && mo15657i().m8797m(annotationDescriptor) && !this.f14022c.m14412a().m14392q().mo14402c());
    }

    @Override // p337i7.AbstractSignatureParts
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public AnnotationTypeQualifierResolver mo15657i() {
        return this.f14022c.m14412a().m14376a();
    }

    @Override // p337i7.AbstractSignatureParts
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public KotlinType2 mo15665q(InterfaceC1000i interfaceC1000i) {
        Intrinsics.m19859f(interfaceC1000i, "<this>");
        return TypeWithEnhancement4.m2826a((KotlinType2) interfaceC1000i);
    }

    @Override // p337i7.AbstractSignatureParts
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public InterfaceC1008q mo15670v() {
        return NewKotlinTypeChecker4.f2486a;
    }

    @Override // p337i7.AbstractSignatureParts
    /* JADX INFO: renamed from: j */
    public Iterable<AnnotationDescriptor> mo15658j(InterfaceC1000i interfaceC1000i) {
        Intrinsics.m19859f(interfaceC1000i, "<this>");
        return ((KotlinType2) interfaceC1000i).getAnnotations();
    }

    @Override // p337i7.AbstractSignatureParts
    /* JADX INFO: renamed from: l */
    public Iterable<AnnotationDescriptor> mo15660l() {
        Annotations3 annotations;
        Annotations2 annotations2 = this.f14020a;
        return (annotations2 == null || (annotations = annotations2.getAnnotations()) == null) ? Collections5.m22325m() : annotations;
    }

    @Override // p337i7.AbstractSignatureParts
    /* JADX INFO: renamed from: m */
    public AnnotationQualifierApplicabilityType mo15661m() {
        return this.f14023d;
    }

    @Override // p337i7.AbstractSignatureParts
    /* JADX INFO: renamed from: n */
    public JavaTypeQualifiersByElementType mo15662n() {
        return this.f14022c.m14413b();
    }

    @Override // p337i7.AbstractSignatureParts
    /* JADX INFO: renamed from: o */
    public boolean mo15663o() {
        Annotations2 annotations2 = this.f14020a;
        return (annotations2 instanceof ValueParameterDescriptor) && ((ValueParameterDescriptor) annotations2).mo5815g0() != null;
    }

    @Override // p337i7.AbstractSignatureParts
    /* JADX INFO: renamed from: p */
    public boolean mo15664p() {
        return this.f14022c.m14412a().m14392q().mo14403d();
    }

    @Override // p337i7.AbstractSignatureParts
    /* JADX INFO: renamed from: s */
    public FqNameUnsafe mo15667s(InterfaceC1000i interfaceC1000i) {
        Intrinsics.m19859f(interfaceC1000i, "<this>");
        ClassDescriptor classDescriptorM2801f = TypeUtils.m2801f((KotlinType2) interfaceC1000i);
        if (classDescriptorM2801f != null) {
            return DescriptorUtils.m25318m(classDescriptorM2801f);
        }
        return null;
    }

    @Override // p337i7.AbstractSignatureParts
    /* JADX INFO: renamed from: u */
    public boolean mo15669u() {
        return this.f14024e;
    }

    @Override // p337i7.AbstractSignatureParts
    /* JADX INFO: renamed from: w */
    public boolean mo15671w(InterfaceC1000i interfaceC1000i) {
        Intrinsics.m19859f(interfaceC1000i, "<this>");
        return KotlinBuiltIns.m4876d0((KotlinType2) interfaceC1000i);
    }

    @Override // p337i7.AbstractSignatureParts
    /* JADX INFO: renamed from: x */
    public boolean mo15672x() {
        return this.f14021b;
    }

    @Override // p337i7.AbstractSignatureParts
    /* JADX INFO: renamed from: y */
    public boolean mo15673y(InterfaceC1000i interfaceC1000i, InterfaceC1000i other) {
        Intrinsics.m19859f(interfaceC1000i, "<this>");
        Intrinsics.m19859f(other, "other");
        return this.f14022c.m14412a().m14386k().mo3044b((KotlinType2) interfaceC1000i, (KotlinType2) other);
    }

    @Override // p337i7.AbstractSignatureParts
    /* JADX INFO: renamed from: z */
    public boolean mo15674z(InterfaceC1005n interfaceC1005n) {
        Intrinsics.m19859f(interfaceC1005n, "<this>");
        return interfaceC1005n instanceof LazyJavaTypeParameterDescriptor;
    }

    public signatureEnhancement2(Annotations2 annotations2, boolean z9, context6 containerContext, AnnotationQualifierApplicabilityType containerApplicabilityType, boolean z10) {
        Intrinsics.m19859f(containerContext, "containerContext");
        Intrinsics.m19859f(containerApplicabilityType, "containerApplicabilityType");
        this.f14020a = annotations2;
        this.f14021b = z9;
        this.f14022c = containerContext;
        this.f14023d = containerApplicabilityType;
        this.f14024e = z10;
    }
}
