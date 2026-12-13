package p269a8;

import p009A8.KotlinType2;
import p009A8.TypeUtils;
import p009A8.TypeWithEnhancement4;
import p019B8.NewKotlinTypeChecker4;
import p049E8.InterfaceC0511i;
import p049E8.InterfaceC0516n;
import p049E8.InterfaceC0519q;
import p068G7.KotlinBuiltIns;
import p098J7.ClassDescriptor;
import p098J7.ValueParameterDescriptor;
import p108K7.AnnotationDescriptor;
import p108K7.Annotations2;
import p108K7.Annotations3;
import p188S7.AnnotationQualifierApplicabilityType;
import p188S7.AnnotationTypeQualifierResolver;
import p188S7.JavaTypeQualifiersByElementType;
import p208U7.PossiblyExternalAnnotationDescriptor;
import p218V7.context4;
import p228W7.LazyJavaAnnotationDescriptor;
import p228W7.LazyJavaTypeParameterDescriptor;
import p334f7.Collections4;
import p368i8.FqNameUnsafe;
import p412m8.DescriptorUtils;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: a8.n, reason: use source file name */
/* JADX INFO: compiled from: signatureEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class signatureEnhancement2 extends AbstractSignatureParts<AnnotationDescriptor> {

    /* JADX INFO: renamed from: a */
    public final Annotations2 f13013a;

    /* JADX INFO: renamed from: b */
    public final boolean f13014b;

    /* JADX INFO: renamed from: c */
    public final context4 f13015c;

    /* JADX INFO: renamed from: d */
    public final AnnotationQualifierApplicabilityType f13016d;

    /* JADX INFO: renamed from: e */
    public final boolean f13017e;

    public /* synthetic */ signatureEnhancement2(Annotations2 annotations2, boolean z9, context4 context4Var, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotations2, z9, context4Var, annotationQualifierApplicabilityType, (i10 & 16) != 0 ? false : z10);
    }

    @Override // p269a8.AbstractSignatureParts
    /* JADX INFO: renamed from: A */
    public boolean mo14412A(InterfaceC0511i interfaceC0511i) {
        Intrinsics3.m34267g(interfaceC0511i, "<this>");
        return ((KotlinType2) interfaceC0511i).mo296M0() instanceof typeEnhancement4;
    }

    @Override // p269a8.AbstractSignatureParts
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public boolean mo14421h(AnnotationDescriptor annotationDescriptor, InterfaceC0511i interfaceC0511i) {
        Intrinsics3.m34267g(annotationDescriptor, "<this>");
        return ((annotationDescriptor instanceof PossiblyExternalAnnotationDescriptor) && ((PossiblyExternalAnnotationDescriptor) annotationDescriptor).mo11640k()) || ((annotationDescriptor instanceof LazyJavaAnnotationDescriptor) && !mo14429p() && (((LazyJavaAnnotationDescriptor) annotationDescriptor).m13152j() || mo14426m() == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS)) || (interfaceC0511i != null && KotlinBuiltIns.m3949q0((KotlinType2) interfaceC0511i) && mo14422i().m10926m(annotationDescriptor) && !this.f13015c.m12752a().m12732q().mo12742c());
    }

    @Override // p269a8.AbstractSignatureParts
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public AnnotationTypeQualifierResolver mo14422i() {
        return this.f13015c.m12752a().m12716a();
    }

    @Override // p269a8.AbstractSignatureParts
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public KotlinType2 mo14430q(InterfaceC0511i interfaceC0511i) {
        Intrinsics3.m34267g(interfaceC0511i, "<this>");
        return TypeWithEnhancement4.m599a((KotlinType2) interfaceC0511i);
    }

    @Override // p269a8.AbstractSignatureParts
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public InterfaceC0519q mo14435v() {
        return NewKotlinTypeChecker4.f588a;
    }

    @Override // p269a8.AbstractSignatureParts
    /* JADX INFO: renamed from: j */
    public Iterable<AnnotationDescriptor> mo14423j(InterfaceC0511i interfaceC0511i) {
        Intrinsics3.m34267g(interfaceC0511i, "<this>");
        return ((KotlinType2) interfaceC0511i).getAnnotations();
    }

    @Override // p269a8.AbstractSignatureParts
    /* JADX INFO: renamed from: l */
    public Iterable<AnnotationDescriptor> mo14425l() {
        Annotations3 annotations;
        Annotations2 annotations2 = this.f13013a;
        return (annotations2 == null || (annotations = annotations2.getAnnotations()) == null) ? Collections4.m28624m() : annotations;
    }

    @Override // p269a8.AbstractSignatureParts
    /* JADX INFO: renamed from: m */
    public AnnotationQualifierApplicabilityType mo14426m() {
        return this.f13016d;
    }

    @Override // p269a8.AbstractSignatureParts
    /* JADX INFO: renamed from: n */
    public JavaTypeQualifiersByElementType mo14427n() {
        return this.f13015c.m12753b();
    }

    @Override // p269a8.AbstractSignatureParts
    /* JADX INFO: renamed from: o */
    public boolean mo14428o() {
        Annotations2 annotations2 = this.f13013a;
        return (annotations2 instanceof ValueParameterDescriptor) && ((ValueParameterDescriptor) annotations2).mo6935d0() != null;
    }

    @Override // p269a8.AbstractSignatureParts
    /* JADX INFO: renamed from: p */
    public boolean mo14429p() {
        return this.f13015c.m12752a().m12732q().mo12743d();
    }

    @Override // p269a8.AbstractSignatureParts
    /* JADX INFO: renamed from: s */
    public FqNameUnsafe mo14432s(InterfaceC0511i interfaceC0511i) {
        Intrinsics3.m34267g(interfaceC0511i, "<this>");
        ClassDescriptor classDescriptorM574f = TypeUtils.m574f((KotlinType2) interfaceC0511i);
        if (classDescriptorM574f != null) {
            return DescriptorUtils.m35191m(classDescriptorM574f);
        }
        return null;
    }

    @Override // p269a8.AbstractSignatureParts
    /* JADX INFO: renamed from: u */
    public boolean mo14434u() {
        return this.f13017e;
    }

    @Override // p269a8.AbstractSignatureParts
    /* JADX INFO: renamed from: w */
    public boolean mo14436w(InterfaceC0511i interfaceC0511i) {
        Intrinsics3.m34267g(interfaceC0511i, "<this>");
        return KotlinBuiltIns.m3935d0((KotlinType2) interfaceC0511i);
    }

    @Override // p269a8.AbstractSignatureParts
    /* JADX INFO: renamed from: x */
    public boolean mo14437x() {
        return this.f13014b;
    }

    @Override // p269a8.AbstractSignatureParts
    /* JADX INFO: renamed from: y */
    public boolean mo14438y(InterfaceC0511i interfaceC0511i, InterfaceC0511i other) {
        Intrinsics3.m34267g(interfaceC0511i, "<this>");
        Intrinsics3.m34267g(other, "other");
        return this.f13015c.m12752a().m12726k().mo859c((KotlinType2) interfaceC0511i, (KotlinType2) other);
    }

    @Override // p269a8.AbstractSignatureParts
    /* JADX INFO: renamed from: z */
    public boolean mo14439z(InterfaceC0516n interfaceC0516n) {
        Intrinsics3.m34267g(interfaceC0516n, "<this>");
        return interfaceC0516n instanceof LazyJavaTypeParameterDescriptor;
    }

    public signatureEnhancement2(Annotations2 annotations2, boolean z9, context4 containerContext, AnnotationQualifierApplicabilityType containerApplicabilityType, boolean z10) {
        Intrinsics3.m34267g(containerContext, "containerContext");
        Intrinsics3.m34267g(containerApplicabilityType, "containerApplicabilityType");
        this.f13013a = annotations2;
        this.f13014b = z9;
        this.f13015c = containerContext;
        this.f13016d = containerApplicabilityType;
        this.f13017e = z10;
    }
}
