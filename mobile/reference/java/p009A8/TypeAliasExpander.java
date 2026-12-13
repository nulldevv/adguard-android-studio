package p009A8;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p029C8.ErrorTypeKind;
import p029C8.ErrorUtils;
import p059F8.TypeUtils2;
import p098J7.ClassifierDescriptor;
import p098J7.TypeAliasDescriptor;
import p098J7.TypeParameterDescriptor;
import p108K7.AnnotationDescriptor;
import p108K7.Annotations3;
import p334f7.Collections4;
import p334f7.Iterables2;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.Y, reason: use source file name */
/* JADX INFO: compiled from: TypeAliasExpander.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeAliasExpander {

    /* JADX INFO: renamed from: c */
    public static final a f321c = new a(null);

    /* JADX INFO: renamed from: d */
    public static final TypeAliasExpander f322d = new TypeAliasExpander(TypeAliasExpansionReportStrategy.a.f332a, false);

    /* JADX INFO: renamed from: a */
    public final TypeAliasExpansionReportStrategy f323a;

    /* JADX INFO: renamed from: b */
    public final boolean f324b;

    /* JADX INFO: renamed from: A8.Y$a */
    /* JADX INFO: compiled from: TypeAliasExpander.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: b */
        public final void m368b(int i10, TypeAliasDescriptor typeAliasDescriptor) {
            if (i10 <= 100) {
                return;
            }
            throw new AssertionError("Too deep recursion while expanding type alias " + typeAliasDescriptor.getName());
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public TypeAliasExpander(TypeAliasExpansionReportStrategy reportStrategy, boolean z9) {
        Intrinsics3.m34267g(reportStrategy, "reportStrategy");
        this.f323a = reportStrategy;
        this.f324b = z9;
    }

    /* JADX INFO: renamed from: a */
    public final void m354a(Annotations3 annotations3, Annotations3 annotations4) {
        HashSet hashSet = new HashSet();
        Iterator<AnnotationDescriptor> it = annotations3.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().mo7209d());
        }
        for (AnnotationDescriptor annotationDescriptor : annotations4) {
            if (hashSet.contains(annotationDescriptor.mo7209d())) {
                this.f323a.mo381c(annotationDescriptor);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m355b(KotlinType2 kotlinType2, KotlinType2 kotlinType3) {
        TypeSubstitutor typeSubstitutorM539f = TypeSubstitutor.m539f(kotlinType3);
        Intrinsics3.m34266f(typeSubstitutorM539f, "create(...)");
        int i10 = 0;
        for (Object obj : kotlinType3.mo251H0()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            TypeProjection typeProjection = (TypeProjection) obj;
            if (!typeProjection.mo345b()) {
                KotlinType2 type = typeProjection.getType();
                Intrinsics3.m34266f(type, "getType(...)");
                if (!TypeUtils2.m3297d(type)) {
                    TypeProjection typeProjection2 = kotlinType2.mo251H0().get(i10);
                    TypeParameterDescriptor typeParameterDescriptor = kotlinType2.mo253J0().getParameters().get(i10);
                    if (this.f324b) {
                        TypeAliasExpansionReportStrategy typeAliasExpansionReportStrategy = this.f323a;
                        KotlinType2 type2 = typeProjection2.getType();
                        Intrinsics3.m34266f(type2, "getType(...)");
                        KotlinType2 type3 = typeProjection.getType();
                        Intrinsics3.m34266f(type3, "getType(...)");
                        Intrinsics3.m34264d(typeParameterDescriptor);
                        typeAliasExpansionReportStrategy.mo380b(typeSubstitutorM539f, type2, type3, typeParameterDescriptor);
                    }
                }
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: c */
    public final dynamicTypes m356c(dynamicTypes dynamictypes, TypeAttributes2 typeAttributes2) {
        return dynamictypes.mo264P0(m361h(dynamictypes, typeAttributes2));
    }

    /* JADX INFO: renamed from: d */
    public final KotlinType4 m357d(KotlinType4 kotlinType4, TypeAttributes2 typeAttributes2) {
        return KotlinType3.m314a(kotlinType4) ? kotlinType4 : TypeSubstitution4.m533f(kotlinType4, null, m361h(kotlinType4, typeAttributes2), 1, null);
    }

    /* JADX INFO: renamed from: e */
    public final KotlinType4 m358e(KotlinType4 kotlinType4, KotlinType2 kotlinType2) {
        KotlinType4 kotlinType4M586r = TypeUtils.m586r(kotlinType4, kotlinType2.mo254K0());
        Intrinsics3.m34266f(kotlinType4M586r, "makeNullableIfNeeded(...)");
        return kotlinType4M586r;
    }

    /* JADX INFO: renamed from: f */
    public final KotlinType4 m359f(KotlinType4 kotlinType4, KotlinType2 kotlinType2) {
        return m357d(m358e(kotlinType4, kotlinType2), kotlinType2.mo252I0());
    }

    /* JADX INFO: renamed from: g */
    public final KotlinType4 m360g(TypeAliasExpansion typeAliasExpansion, TypeAttributes2 typeAttributes2, boolean z9) {
        TypeConstructor typeConstructorMo4437h = typeAliasExpansion.m370b().mo4437h();
        Intrinsics3.m34266f(typeConstructorMo4437h, "getTypeConstructor(...)");
        return KotlinTypeFactory.m305k(typeAttributes2, typeConstructorMo4437h, typeAliasExpansion.m369a(), z9, MemberScope3.b.f40053b);
    }

    /* JADX INFO: renamed from: h */
    public final TypeAttributes2 m361h(KotlinType2 kotlinType2, TypeAttributes2 typeAttributes2) {
        return KotlinType3.m314a(kotlinType2) ? kotlinType2.mo252I0() : typeAttributes2.m403g(kotlinType2.mo252I0());
    }

    /* JADX INFO: renamed from: i */
    public final KotlinType4 m362i(TypeAliasExpansion typeAliasExpansion, TypeAttributes2 attributes) {
        Intrinsics3.m34267g(typeAliasExpansion, "typeAliasExpansion");
        Intrinsics3.m34267g(attributes, "attributes");
        return m364k(typeAliasExpansion, attributes, false, 0, true);
    }

    /* JADX INFO: renamed from: j */
    public final TypeProjection m363j(TypeProjection typeProjection, TypeAliasExpansion typeAliasExpansion, int i10) {
        KotlinType5 kotlinType5Mo296M0 = typeProjection.getType().mo296M0();
        if (dynamicTypes2.m603a(kotlinType5Mo296M0)) {
            return typeProjection;
        }
        KotlinType4 kotlinType4M528a = TypeSubstitution4.m528a(kotlinType5Mo296M0);
        if (KotlinType3.m314a(kotlinType4M528a) || !TypeUtils2.m3319z(kotlinType4M528a)) {
            return typeProjection;
        }
        TypeConstructor typeConstructorMo253J0 = kotlinType4M528a.mo253J0();
        ClassifierDescriptor classifierDescriptorMo290r = typeConstructorMo253J0.mo290r();
        typeConstructorMo253J0.getParameters().size();
        kotlinType4M528a.mo251H0().size();
        if (classifierDescriptorMo290r instanceof TypeParameterDescriptor) {
            return typeProjection;
        }
        if (!(classifierDescriptorMo290r instanceof TypeAliasDescriptor)) {
            KotlinType4 kotlinType4M366m = m366m(kotlinType4M528a, typeAliasExpansion, i10);
            m355b(kotlinType4M528a, kotlinType4M366m);
            return new TypeProjectionImpl(typeProjection.mo344a(), kotlinType4M366m);
        }
        TypeAliasDescriptor typeAliasDescriptor = (TypeAliasDescriptor) classifierDescriptorMo290r;
        if (typeAliasExpansion.m372d(typeAliasDescriptor)) {
            this.f323a.mo379a(typeAliasDescriptor);
            Variance variance = Variance.INVARIANT;
            ErrorTypeKind errorTypeKind = ErrorTypeKind.RECURSIVE_TYPE_ALIAS;
            String string = typeAliasDescriptor.getName().toString();
            Intrinsics3.m34266f(string, "toString(...)");
            return new TypeProjectionImpl(variance, ErrorUtils.m1470d(errorTypeKind, string));
        }
        List<TypeProjection> listMo251H0 = kotlinType4M528a.mo251H0();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo251H0, 10));
        int i11 = 0;
        for (Object obj : listMo251H0) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                Collections4.m28634w();
            }
            arrayList.add(m365l((TypeProjection) obj, typeAliasExpansion, typeConstructorMo253J0.getParameters().get(i11), i10 + 1));
            i11 = i12;
        }
        KotlinType4 kotlinType4M364k = m364k(TypeAliasExpansion.f325e.m373a(typeAliasExpansion, typeAliasDescriptor, arrayList), kotlinType4M528a.mo252I0(), kotlinType4M528a.mo254K0(), i10 + 1, false);
        KotlinType4 kotlinType4M366m2 = m366m(kotlinType4M528a, typeAliasExpansion, i10);
        if (!dynamicTypes2.m603a(kotlinType4M364k)) {
            kotlinType4M364k = SpecialTypes2.m342j(kotlinType4M364k, kotlinType4M366m2);
        }
        return new TypeProjectionImpl(typeProjection.mo344a(), kotlinType4M364k);
    }

    /* JADX INFO: renamed from: k */
    public final KotlinType4 m364k(TypeAliasExpansion typeAliasExpansion, TypeAttributes2 typeAttributes2, boolean z9, int i10, boolean z10) {
        TypeProjection typeProjectionM365l = m365l(new TypeProjectionImpl(Variance.INVARIANT, typeAliasExpansion.m370b().mo6920a0()), typeAliasExpansion, null, i10);
        KotlinType2 type = typeProjectionM365l.getType();
        Intrinsics3.m34266f(type, "getType(...)");
        KotlinType4 kotlinType4M528a = TypeSubstitution4.m528a(type);
        if (KotlinType3.m314a(kotlinType4M528a)) {
            return kotlinType4M528a;
        }
        typeProjectionM365l.mo344a();
        m354a(kotlinType4M528a.getAnnotations(), AnnotationsTypeAttribute2.m500a(typeAttributes2));
        KotlinType4 kotlinType4M586r = TypeUtils.m586r(m357d(kotlinType4M528a, typeAttributes2), z9);
        Intrinsics3.m34266f(kotlinType4M586r, "let(...)");
        return z10 ? SpecialTypes2.m342j(kotlinType4M586r, m360g(typeAliasExpansion, typeAttributes2, z9)) : kotlinType4M586r;
    }

    /* JADX INFO: renamed from: l */
    public final TypeProjection m365l(TypeProjection typeProjection, TypeAliasExpansion typeAliasExpansion, TypeParameterDescriptor typeParameterDescriptor, int i10) {
        Variance varianceMo6911n;
        Variance variance;
        Variance variance2;
        f321c.m368b(i10, typeAliasExpansion.m370b());
        if (typeProjection.mo345b()) {
            Intrinsics3.m34264d(typeParameterDescriptor);
            TypeProjection typeProjectionM587s = TypeUtils.m587s(typeParameterDescriptor);
            Intrinsics3.m34266f(typeProjectionM587s, "makeStarProjection(...)");
            return typeProjectionM587s;
        }
        KotlinType2 type = typeProjection.getType();
        Intrinsics3.m34266f(type, "getType(...)");
        TypeProjection typeProjectionM371c = typeAliasExpansion.m371c(type.mo253J0());
        if (typeProjectionM371c == null) {
            return m363j(typeProjection, typeAliasExpansion, i10);
        }
        if (typeProjectionM371c.mo345b()) {
            Intrinsics3.m34264d(typeParameterDescriptor);
            TypeProjection typeProjectionM587s2 = TypeUtils.m587s(typeParameterDescriptor);
            Intrinsics3.m34266f(typeProjectionM587s2, "makeStarProjection(...)");
            return typeProjectionM587s2;
        }
        KotlinType5 kotlinType5Mo296M0 = typeProjectionM371c.getType().mo296M0();
        Variance varianceMo344a = typeProjectionM371c.mo344a();
        Intrinsics3.m34266f(varianceMo344a, "getProjectionKind(...)");
        Variance varianceMo344a2 = typeProjection.mo344a();
        Intrinsics3.m34266f(varianceMo344a2, "getProjectionKind(...)");
        if (varianceMo344a2 != varianceMo344a && varianceMo344a2 != (variance2 = Variance.INVARIANT)) {
            if (varianceMo344a == variance2) {
                varianceMo344a = varianceMo344a2;
            } else {
                this.f323a.mo382d(typeAliasExpansion.m370b(), typeParameterDescriptor, kotlinType5Mo296M0);
            }
        }
        if (typeParameterDescriptor == null || (varianceMo6911n = typeParameterDescriptor.mo6911n()) == null) {
            varianceMo6911n = Variance.INVARIANT;
        }
        Intrinsics3.m34264d(varianceMo6911n);
        if (varianceMo6911n != varianceMo344a && varianceMo6911n != (variance = Variance.INVARIANT)) {
            if (varianceMo344a == variance) {
                varianceMo344a = variance;
            } else {
                this.f323a.mo382d(typeAliasExpansion.m370b(), typeParameterDescriptor, kotlinType5Mo296M0);
            }
        }
        m354a(type.getAnnotations(), kotlinType5Mo296M0.getAnnotations());
        return new TypeProjectionImpl(varianceMo344a, kotlinType5Mo296M0 instanceof dynamicTypes ? m356c((dynamicTypes) kotlinType5Mo296M0, type.mo252I0()) : m359f(TypeSubstitution4.m528a(kotlinType5Mo296M0), type));
    }

    /* JADX INFO: renamed from: m */
    public final KotlinType4 m366m(KotlinType4 kotlinType4, TypeAliasExpansion typeAliasExpansion, int i10) {
        TypeConstructor typeConstructorMo253J0 = kotlinType4.mo253J0();
        List<TypeProjection> listMo251H0 = kotlinType4.mo251H0();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo251H0, 10));
        int i11 = 0;
        for (Object obj : listMo251H0) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                Collections4.m28634w();
            }
            TypeProjection typeProjection = (TypeProjection) obj;
            TypeProjection typeProjectionM365l = m365l(typeProjection, typeAliasExpansion, typeConstructorMo253J0.getParameters().get(i11), i10 + 1);
            if (!typeProjectionM365l.mo345b()) {
                typeProjectionM365l = new TypeProjectionImpl(typeProjectionM365l.mo344a(), TypeUtils.m585q(typeProjectionM365l.getType(), typeProjection.getType().mo254K0()));
            }
            arrayList.add(typeProjectionM365l);
            i11 = i12;
        }
        return TypeSubstitution4.m533f(kotlinType4, arrayList, null, 2, null);
    }
}
