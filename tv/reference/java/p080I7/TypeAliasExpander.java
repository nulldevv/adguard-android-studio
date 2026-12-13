package p080I7;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p017B7.MemberScope3;
import p098K7.ErrorTypeKind;
import p098K7.ErrorUtils;
import p125N7.TypeUtils2;
import p160R6.ClassifierDescriptor;
import p160R6.TypeAliasDescriptor;
import p160R6.TypeParameterDescriptor;
import p169S6.AnnotationDescriptor;
import p169S6.Annotations3;
import p386n6.Collections5;
import p386n6.Iterables2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.Y, reason: use source file name */
/* JADX INFO: compiled from: TypeAliasExpander.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeAliasExpander {

    /* JADX INFO: renamed from: c */
    public static final a f2238c = new a(null);

    /* JADX INFO: renamed from: d */
    public static final TypeAliasExpander f2239d = new TypeAliasExpander(TypeAliasExpansionReportStrategy.a.f2249a, false);

    /* JADX INFO: renamed from: a */
    public final TypeAliasExpansionReportStrategy f2240a;

    /* JADX INFO: renamed from: b */
    public final boolean f2241b;

    /* JADX INFO: renamed from: I7.Y$a */
    /* JADX INFO: compiled from: TypeAliasExpander.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: b */
        public final void m2598b(int i9, TypeAliasDescriptor typeAliasDescriptor) {
            if (i9 <= 100) {
                return;
            }
            throw new AssertionError("Too deep recursion while expanding type alias " + typeAliasDescriptor.getName());
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public TypeAliasExpander(TypeAliasExpansionReportStrategy reportStrategy, boolean z9) {
        Intrinsics.m19859f(reportStrategy, "reportStrategy");
        this.f2240a = reportStrategy;
        this.f2241b = z9;
    }

    /* JADX INFO: renamed from: a */
    public final void m2584a(Annotations3 annotations3, Annotations3 annotations4) {
        HashSet hashSet = new HashSet();
        Iterator<AnnotationDescriptor> it = annotations3.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().mo6137d());
        }
        for (AnnotationDescriptor annotationDescriptor : annotations4) {
            if (hashSet.contains(annotationDescriptor.mo6137d())) {
                this.f2240a.mo2612d(annotationDescriptor);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2585b(KotlinType2 kotlinType2, KotlinType2 kotlinType3) {
        TypeSubstitutor typeSubstitutorM2766f = TypeSubstitutor.m2766f(kotlinType3);
        Intrinsics.m19858e(typeSubstitutorM2766f, "create(...)");
        int i9 = 0;
        for (Object obj : kotlinType3.mo2483H0()) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                Collections5.m22335w();
            }
            TypeProjection typeProjection = (TypeProjection) obj;
            if (!typeProjection.mo2575b()) {
                KotlinType2 type = typeProjection.getType();
                Intrinsics.m19858e(type, "getType(...)");
                if (!TypeUtils2.m4668d(type)) {
                    TypeProjection typeProjection2 = kotlinType2.mo2483H0().get(i9);
                    TypeParameterDescriptor typeParameterDescriptor = kotlinType2.mo2485J0().getParameters().get(i9);
                    if (this.f2241b) {
                        TypeAliasExpansionReportStrategy typeAliasExpansionReportStrategy = this.f2240a;
                        KotlinType2 type2 = typeProjection2.getType();
                        Intrinsics.m19858e(type2, "getType(...)");
                        KotlinType2 type3 = typeProjection.getType();
                        Intrinsics.m19858e(type3, "getType(...)");
                        Intrinsics.m19856c(typeParameterDescriptor);
                        typeAliasExpansionReportStrategy.mo2611c(typeSubstitutorM2766f, type2, type3, typeParameterDescriptor);
                    }
                }
            }
            i9 = i10;
        }
    }

    /* JADX INFO: renamed from: c */
    public final dynamicTypes m2586c(dynamicTypes dynamictypes, TypeAttributes2 typeAttributes2) {
        return dynamictypes.mo2495P0(m2591h(dynamictypes, typeAttributes2));
    }

    /* JADX INFO: renamed from: d */
    public final KotlinType4 m2587d(KotlinType4 kotlinType4, TypeAttributes2 typeAttributes2) {
        return KotlinType3.m2544a(kotlinType4) ? kotlinType4 : TypeSubstitution4.m2760f(kotlinType4, null, m2591h(kotlinType4, typeAttributes2), 1, null);
    }

    /* JADX INFO: renamed from: e */
    public final KotlinType4 m2588e(KotlinType4 kotlinType4, KotlinType2 kotlinType2) {
        KotlinType4 kotlinType4M2813r = TypeUtils.m2813r(kotlinType4, kotlinType2.mo2486K0());
        Intrinsics.m19858e(kotlinType4M2813r, "makeNullableIfNeeded(...)");
        return kotlinType4M2813r;
    }

    /* JADX INFO: renamed from: f */
    public final KotlinType4 m2589f(KotlinType4 kotlinType4, KotlinType2 kotlinType2) {
        return m2587d(m2588e(kotlinType4, kotlinType2), kotlinType2.mo2484I0());
    }

    /* JADX INFO: renamed from: g */
    public final KotlinType4 m2590g(TypeAliasExpansion typeAliasExpansion, TypeAttributes2 typeAttributes2, boolean z9) {
        TypeConstructor typeConstructorMo1811h = typeAliasExpansion.m2600b().mo1811h();
        Intrinsics.m19858e(typeConstructorMo1811h, "getTypeConstructor(...)");
        return KotlinTypeFactory.m2535k(typeAttributes2, typeConstructorMo1811h, typeAliasExpansion.m2599a(), z9, MemberScope3.b.f336b);
    }

    /* JADX INFO: renamed from: h */
    public final TypeAttributes2 m2591h(KotlinType2 kotlinType2, TypeAttributes2 typeAttributes2) {
        return KotlinType3.m2544a(kotlinType2) ? kotlinType2.mo2484I0() : typeAttributes2.m2632g(kotlinType2.mo2484I0());
    }

    /* JADX INFO: renamed from: i */
    public final KotlinType4 m2592i(TypeAliasExpansion typeAliasExpansion, TypeAttributes2 attributes) {
        Intrinsics.m19859f(typeAliasExpansion, "typeAliasExpansion");
        Intrinsics.m19859f(attributes, "attributes");
        return m2594k(typeAliasExpansion, attributes, false, 0, true);
    }

    /* JADX INFO: renamed from: j */
    public final TypeProjection m2593j(TypeProjection typeProjection, TypeAliasExpansion typeAliasExpansion, int i9) {
        KotlinType5 kotlinType5Mo2526M0 = typeProjection.getType().mo2526M0();
        if (dynamicTypes2.m2830a(kotlinType5Mo2526M0)) {
            return typeProjection;
        }
        KotlinType4 kotlinType4M2755a = TypeSubstitution4.m2755a(kotlinType5Mo2526M0);
        if (KotlinType3.m2544a(kotlinType4M2755a) || !TypeUtils2.m4690z(kotlinType4M2755a)) {
            return typeProjection;
        }
        TypeConstructor typeConstructorMo2485J0 = kotlinType4M2755a.mo2485J0();
        ClassifierDescriptor classifierDescriptorMo1839w = typeConstructorMo2485J0.mo1839w();
        typeConstructorMo2485J0.getParameters().size();
        kotlinType4M2755a.mo2483H0().size();
        if (classifierDescriptorMo1839w instanceof TypeParameterDescriptor) {
            return typeProjection;
        }
        if (!(classifierDescriptorMo1839w instanceof TypeAliasDescriptor)) {
            KotlinType4 kotlinType4M2596m = m2596m(kotlinType4M2755a, typeAliasExpansion, i9);
            m2585b(kotlinType4M2755a, kotlinType4M2596m);
            return new TypeProjectionImpl(typeProjection.mo2574a(), kotlinType4M2596m);
        }
        TypeAliasDescriptor typeAliasDescriptor = (TypeAliasDescriptor) classifierDescriptorMo1839w;
        if (typeAliasExpansion.m2602d(typeAliasDescriptor)) {
            this.f2240a.mo2610b(typeAliasDescriptor);
            Variance variance = Variance.INVARIANT;
            ErrorTypeKind errorTypeKind = ErrorTypeKind.RECURSIVE_TYPE_ALIAS;
            String string = typeAliasDescriptor.getName().toString();
            Intrinsics.m19858e(string, "toString(...)");
            return new TypeProjectionImpl(variance, ErrorUtils.m3455d(errorTypeKind, string));
        }
        List<TypeProjection> listMo2483H0 = kotlinType4M2755a.mo2483H0();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listMo2483H0, 10));
        int i10 = 0;
        for (Object obj : listMo2483H0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections5.m22335w();
            }
            arrayList.add(m2595l((TypeProjection) obj, typeAliasExpansion, typeConstructorMo2485J0.getParameters().get(i10), i9 + 1));
            i10 = i11;
        }
        KotlinType4 kotlinType4M2594k = m2594k(TypeAliasExpansion.f2242e.m2603a(typeAliasExpansion, typeAliasDescriptor, arrayList), kotlinType4M2755a.mo2484I0(), kotlinType4M2755a.mo2486K0(), i9 + 1, false);
        KotlinType4 kotlinType4M2596m2 = m2596m(kotlinType4M2755a, typeAliasExpansion, i9);
        if (!dynamicTypes2.m2830a(kotlinType4M2594k)) {
            kotlinType4M2594k = SpecialTypes2.m2572j(kotlinType4M2594k, kotlinType4M2596m2);
        }
        return new TypeProjectionImpl(typeProjection.mo2574a(), kotlinType4M2594k);
    }

    /* JADX INFO: renamed from: k */
    public final KotlinType4 m2594k(TypeAliasExpansion typeAliasExpansion, TypeAttributes2 typeAttributes2, boolean z9, int i9, boolean z10) {
        TypeProjection typeProjectionM2595l = m2595l(new TypeProjectionImpl(Variance.INVARIANT, typeAliasExpansion.m2600b().mo1934d0()), typeAliasExpansion, null, i9);
        KotlinType2 type = typeProjectionM2595l.getType();
        Intrinsics.m19858e(type, "getType(...)");
        KotlinType4 kotlinType4M2755a = TypeSubstitution4.m2755a(type);
        if (KotlinType3.m2544a(kotlinType4M2755a)) {
            return kotlinType4M2755a;
        }
        typeProjectionM2595l.mo2574a();
        m2584a(kotlinType4M2755a.getAnnotations(), AnnotationsTypeAttribute2.m2727a(typeAttributes2));
        KotlinType4 kotlinType4M2813r = TypeUtils.m2813r(m2587d(kotlinType4M2755a, typeAttributes2), z9);
        Intrinsics.m19858e(kotlinType4M2813r, "let(...)");
        return z10 ? SpecialTypes2.m2572j(kotlinType4M2813r, m2590g(typeAliasExpansion, typeAttributes2, z9)) : kotlinType4M2813r;
    }

    /* JADX INFO: renamed from: l */
    public final TypeProjection m2595l(TypeProjection typeProjection, TypeAliasExpansion typeAliasExpansion, TypeParameterDescriptor typeParameterDescriptor, int i9) {
        Variance varianceMo5795m;
        Variance variance;
        Variance variance2;
        f2238c.m2598b(i9, typeAliasExpansion.m2600b());
        if (typeProjection.mo2575b()) {
            Intrinsics.m19856c(typeParameterDescriptor);
            TypeProjection typeProjectionM2814s = TypeUtils.m2814s(typeParameterDescriptor);
            Intrinsics.m19858e(typeProjectionM2814s, "makeStarProjection(...)");
            return typeProjectionM2814s;
        }
        KotlinType2 type = typeProjection.getType();
        Intrinsics.m19858e(type, "getType(...)");
        TypeProjection typeProjectionM2601c = typeAliasExpansion.m2601c(type.mo2485J0());
        if (typeProjectionM2601c == null) {
            return m2593j(typeProjection, typeAliasExpansion, i9);
        }
        if (typeProjectionM2601c.mo2575b()) {
            Intrinsics.m19856c(typeParameterDescriptor);
            TypeProjection typeProjectionM2814s2 = TypeUtils.m2814s(typeParameterDescriptor);
            Intrinsics.m19858e(typeProjectionM2814s2, "makeStarProjection(...)");
            return typeProjectionM2814s2;
        }
        KotlinType5 kotlinType5Mo2526M0 = typeProjectionM2601c.getType().mo2526M0();
        Variance varianceMo2574a = typeProjectionM2601c.mo2574a();
        Intrinsics.m19858e(varianceMo2574a, "getProjectionKind(...)");
        Variance varianceMo2574a2 = typeProjection.mo2574a();
        Intrinsics.m19858e(varianceMo2574a2, "getProjectionKind(...)");
        if (varianceMo2574a2 != varianceMo2574a && varianceMo2574a2 != (variance2 = Variance.INVARIANT)) {
            if (varianceMo2574a == variance2) {
                varianceMo2574a = varianceMo2574a2;
            } else {
                this.f2240a.mo2609a(typeAliasExpansion.m2600b(), typeParameterDescriptor, kotlinType5Mo2526M0);
            }
        }
        if (typeParameterDescriptor == null || (varianceMo5795m = typeParameterDescriptor.mo5795m()) == null) {
            varianceMo5795m = Variance.INVARIANT;
        }
        Intrinsics.m19856c(varianceMo5795m);
        if (varianceMo5795m != varianceMo2574a && varianceMo5795m != (variance = Variance.INVARIANT)) {
            if (varianceMo2574a == variance) {
                varianceMo2574a = variance;
            } else {
                this.f2240a.mo2609a(typeAliasExpansion.m2600b(), typeParameterDescriptor, kotlinType5Mo2526M0);
            }
        }
        m2584a(type.getAnnotations(), kotlinType5Mo2526M0.getAnnotations());
        return new TypeProjectionImpl(varianceMo2574a, kotlinType5Mo2526M0 instanceof dynamicTypes ? m2586c((dynamicTypes) kotlinType5Mo2526M0, type.mo2484I0()) : m2589f(TypeSubstitution4.m2755a(kotlinType5Mo2526M0), type));
    }

    /* JADX INFO: renamed from: m */
    public final KotlinType4 m2596m(KotlinType4 kotlinType4, TypeAliasExpansion typeAliasExpansion, int i9) {
        TypeConstructor typeConstructorMo2485J0 = kotlinType4.mo2485J0();
        List<TypeProjection> listMo2483H0 = kotlinType4.mo2483H0();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listMo2483H0, 10));
        int i10 = 0;
        for (Object obj : listMo2483H0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections5.m22335w();
            }
            TypeProjection typeProjection = (TypeProjection) obj;
            TypeProjection typeProjectionM2595l = m2595l(typeProjection, typeAliasExpansion, typeConstructorMo2485J0.getParameters().get(i10), i9 + 1);
            if (!typeProjectionM2595l.mo2575b()) {
                typeProjectionM2595l = new TypeProjectionImpl(typeProjectionM2595l.mo2574a(), TypeUtils.m2812q(typeProjectionM2595l.getType(), typeProjection.getType().mo2486K0()));
            }
            arrayList.add(typeProjectionM2595l);
            i10 = i11;
        }
        return TypeSubstitution4.m2760f(kotlinType4, arrayList, null, 2, null);
    }
}
