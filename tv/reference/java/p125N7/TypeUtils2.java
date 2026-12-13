package p125N7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p080I7.KotlinType;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.KotlinType5;
import p080I7.KotlinTypeFactory;
import p080I7.SpecialTypes4;
import p080I7.StarProjectionImpl2;
import p080I7.StubTypes;
import p080I7.StubTypes2;
import p080I7.TypeAttributes3;
import p080I7.TypeConstructor;
import p080I7.TypeProjection;
import p080I7.TypeProjectionImpl;
import p080I7.TypeSubstitution4;
import p080I7.TypeUtils;
import p080I7.TypeWithEnhancement4;
import p080I7.Variance;
import p089J7.KotlinTypeChecker;
import p098K7.ErrorType;
import p133O6.KotlinBuiltIns;
import p160R6.ClassDescriptor;
import p160R6.ClassKind;
import p160R6.ClassifierDescriptor;
import p160R6.ClassifierDescriptorWithTypeParameters;
import p160R6.TypeAliasDescriptor;
import p160R6.TypeParameterDescriptor;
import p169S6.Annotations3;
import p376m6.NoWhenBranchMatchedException;
import p386n6.IndexedValue;
import p386n6.Iterables2;
import p386n6._Collections;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: N7.a, reason: use source file name */
/* JADX INFO: compiled from: TypeUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeUtils2 {

    /* JADX INFO: renamed from: N7.a$a */
    /* JADX INFO: compiled from: TypeUtils.kt */
    public static final class a extends Lambda implements Function1<KotlinType5, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f3886e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(KotlinType5 it) {
            Intrinsics.m19859f(it, "it");
            ClassifierDescriptor classifierDescriptorMo1837q = it.mo2485J0().mo1839w();
            return Boolean.valueOf(classifierDescriptorMo1837q != null ? TypeUtils2.m4683s(classifierDescriptorMo1837q) : false);
        }
    }

    /* JADX INFO: renamed from: N7.a$b */
    /* JADX INFO: compiled from: TypeUtils.kt */
    public static final class b extends Lambda implements Function1<KotlinType5, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f3887e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(KotlinType5 kotlinType5) {
            return Boolean.valueOf(TypeUtils.m2808m(kotlinType5));
        }
    }

    /* JADX INFO: renamed from: N7.a$c */
    /* JADX INFO: compiled from: TypeUtils.kt */
    public static final class c extends Lambda implements Function1<KotlinType5, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f3888e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(KotlinType5 it) {
            Intrinsics.m19859f(it, "it");
            ClassifierDescriptor classifierDescriptorMo1837q = it.mo2485J0().mo1839w();
            boolean z9 = false;
            if (classifierDescriptorMo1837q != null && ((classifierDescriptorMo1837q instanceof TypeAliasDescriptor) || (classifierDescriptorMo1837q instanceof TypeParameterDescriptor))) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final TypeProjection m4665a(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        return new TypeProjectionImpl(kotlinType2);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m4666b(KotlinType2 kotlinType2, Function1<? super KotlinType5, Boolean> predicate) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        Intrinsics.m19859f(predicate, "predicate");
        return TypeUtils.m2798c(kotlinType2, predicate);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m4667c(KotlinType2 kotlinType2, TypeConstructor typeConstructor, Set<? extends TypeParameterDescriptor> set) {
        if (Intrinsics.m19854a(kotlinType2.mo2485J0(), typeConstructor)) {
            return true;
        }
        ClassifierDescriptor classifierDescriptorMo1837q = kotlinType2.mo2485J0().mo1839w();
        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters = classifierDescriptorMo1837q instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) classifierDescriptorMo1837q : null;
        List<TypeParameterDescriptor> listMo1816t = classifierDescriptorWithTypeParameters != null ? classifierDescriptorWithTypeParameters.mo1816t() : null;
        Iterable<IndexedValue> iterableM21916g1 = _Collections.m21916g1(kotlinType2.mo2483H0());
        if (!(iterableM21916g1 instanceof Collection) || !((Collection) iterableM21916g1).isEmpty()) {
            for (IndexedValue indexedValue : iterableM21916g1) {
                int index = indexedValue.getIndex();
                TypeProjection typeProjection = (TypeProjection) indexedValue.m21956b();
                TypeParameterDescriptor typeParameterDescriptor = listMo1816t != null ? (TypeParameterDescriptor) _Collections.m21926p0(listMo1816t, index) : null;
                if (typeParameterDescriptor == null || set == null || !set.contains(typeParameterDescriptor)) {
                    if (typeProjection.mo2575b()) {
                        continue;
                    } else {
                        KotlinType2 type = typeProjection.getType();
                        Intrinsics.m19858e(type, "getType(...)");
                        if (m4667c(type, typeConstructor, set)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m4668d(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        return m4666b(kotlinType2, a.f3886e);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m4669e(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        return TypeUtils.m2798c(kotlinType2, b.f3887e);
    }

    /* JADX INFO: renamed from: f */
    public static final TypeProjection m4670f(KotlinType2 type, Variance projectionKind, TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics.m19859f(type, "type");
        Intrinsics.m19859f(projectionKind, "projectionKind");
        if ((typeParameterDescriptor != null ? typeParameterDescriptor.mo5795m() : null) == projectionKind) {
            projectionKind = Variance.INVARIANT;
        }
        return new TypeProjectionImpl(projectionKind, type);
    }

    /* JADX INFO: renamed from: g */
    public static final Set<TypeParameterDescriptor> m4671g(KotlinType2 kotlinType2, Set<? extends TypeParameterDescriptor> set) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m4672h(kotlinType2, kotlinType2, linkedHashSet, set);
        return linkedHashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static final void m4672h(KotlinType2 kotlinType2, KotlinType2 kotlinType3, Set<TypeParameterDescriptor> set, Set<? extends TypeParameterDescriptor> set2) {
        ClassifierDescriptor classifierDescriptorMo1837q = kotlinType2.mo2485J0().mo1839w();
        if (classifierDescriptorMo1837q instanceof TypeParameterDescriptor) {
            if (!Intrinsics.m19854a(kotlinType2.mo2485J0(), kotlinType3.mo2485J0())) {
                set.add(classifierDescriptorMo1837q);
                return;
            }
            for (KotlinType2 kotlinType4 : ((TypeParameterDescriptor) classifierDescriptorMo1837q).getUpperBounds()) {
                Intrinsics.m19856c(kotlinType4);
                m4672h(kotlinType4, kotlinType3, set, set2);
            }
            return;
        }
        ClassifierDescriptor classifierDescriptorMo1837q2 = kotlinType2.mo2485J0().mo1839w();
        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters = classifierDescriptorMo1837q2 instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) classifierDescriptorMo1837q2 : null;
        List<TypeParameterDescriptor> listMo1816t = classifierDescriptorWithTypeParameters != null ? classifierDescriptorWithTypeParameters.mo1816t() : null;
        int i9 = 0;
        for (TypeProjection typeProjection : kotlinType2.mo2483H0()) {
            int i10 = i9 + 1;
            TypeParameterDescriptor typeParameterDescriptor = listMo1816t != null ? (TypeParameterDescriptor) _Collections.m21926p0(listMo1816t, i9) : null;
            if ((typeParameterDescriptor == null || set2 == null || !set2.contains(typeParameterDescriptor)) && !typeProjection.mo2575b() && !_Collections.m21905b0(set, typeProjection.getType().mo2485J0().mo1839w()) && !Intrinsics.m19854a(typeProjection.getType().mo2485J0(), kotlinType3.mo2485J0())) {
                KotlinType2 type = typeProjection.getType();
                Intrinsics.m19858e(type, "getType(...)");
                m4672h(type, kotlinType3, set, set2);
            }
            i9 = i10;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final KotlinBuiltIns m4673i(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        KotlinBuiltIns kotlinBuiltInsMo2519n = kotlinType2.mo2485J0().mo2519n();
        Intrinsics.m19858e(kotlinBuiltInsMo2519n, "getBuiltIns(...)");
        return kotlinBuiltInsMo2519n;
    }

    /* JADX INFO: renamed from: j */
    public static final KotlinType2 m4674j(TypeParameterDescriptor typeParameterDescriptor) {
        Object obj;
        Intrinsics.m19859f(typeParameterDescriptor, "<this>");
        List<KotlinType2> upperBounds = typeParameterDescriptor.getUpperBounds();
        Intrinsics.m19858e(upperBounds, "getUpperBounds(...)");
        upperBounds.isEmpty();
        List<KotlinType2> upperBounds2 = typeParameterDescriptor.getUpperBounds();
        Intrinsics.m19858e(upperBounds2, "getUpperBounds(...)");
        Iterator<T> it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ClassifierDescriptor classifierDescriptorMo1837q = ((KotlinType2) next).mo2485J0().mo1839w();
            ClassDescriptor classDescriptor = classifierDescriptorMo1837q instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo1837q : null;
            if (classDescriptor != null && classDescriptor.mo1812j() != ClassKind.INTERFACE && classDescriptor.mo1812j() != ClassKind.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        KotlinType2 kotlinType2 = (KotlinType2) obj;
        if (kotlinType2 != null) {
            return kotlinType2;
        }
        List<KotlinType2> upperBounds3 = typeParameterDescriptor.getUpperBounds();
        Intrinsics.m19858e(upperBounds3, "getUpperBounds(...)");
        Object objM21923m0 = _Collections.m21923m0(upperBounds3);
        Intrinsics.m19858e(objM21923m0, "first(...)");
        return (KotlinType2) objM21923m0;
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m4675k(TypeParameterDescriptor typeParameter) {
        Intrinsics.m19859f(typeParameter, "typeParameter");
        return m4677m(typeParameter, null, null, 6, null);
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m4676l(TypeParameterDescriptor typeParameter, TypeConstructor typeConstructor, Set<? extends TypeParameterDescriptor> set) {
        Intrinsics.m19859f(typeParameter, "typeParameter");
        List<KotlinType2> upperBounds = typeParameter.getUpperBounds();
        Intrinsics.m19858e(upperBounds, "getUpperBounds(...)");
        if ((upperBounds instanceof Collection) && upperBounds.isEmpty()) {
            return false;
        }
        for (KotlinType2 kotlinType2 : upperBounds) {
            Intrinsics.m19856c(kotlinType2);
            if (m4667c(kotlinType2, typeParameter.mo1936r().mo2485J0(), set) && (typeConstructor == null || Intrinsics.m19854a(kotlinType2.mo2485J0(), typeConstructor))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ boolean m4677m(TypeParameterDescriptor typeParameterDescriptor, TypeConstructor typeConstructor, Set set, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            typeConstructor = null;
        }
        if ((i9 & 4) != 0) {
            set = null;
        }
        return m4676l(typeParameterDescriptor, typeConstructor, set);
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m4678n(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        return KotlinBuiltIns.m4879f0(kotlinType2);
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m4679o(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        return KotlinBuiltIns.m4887n0(kotlinType2);
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m4680p(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        return (kotlinType2 instanceof StubTypes2) || ((kotlinType2 instanceof SpecialTypes4) && (((SpecialTypes4) kotlinType2).m2749V0() instanceof StubTypes2));
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m4681q(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        return (kotlinType2 instanceof StubTypes) || ((kotlinType2 instanceof SpecialTypes4) && (((SpecialTypes4) kotlinType2).m2749V0() instanceof StubTypes));
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m4682r(KotlinType2 kotlinType2, KotlinType2 superType) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        Intrinsics.m19859f(superType, "superType");
        return KotlinTypeChecker.f2458a.mo3045c(kotlinType2, superType);
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m4683s(ClassifierDescriptor classifierDescriptor) {
        Intrinsics.m19859f(classifierDescriptor, "<this>");
        return (classifierDescriptor instanceof TypeParameterDescriptor) && (((TypeParameterDescriptor) classifierDescriptor).mo1806b() instanceof TypeAliasDescriptor);
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m4684t(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        return TypeUtils.m2808m(kotlinType2);
    }

    /* JADX INFO: renamed from: u */
    public static final boolean m4685u(KotlinType2 type) {
        Intrinsics.m19859f(type, "type");
        return (type instanceof ErrorType) && ((ErrorType) type).m3448T0().isUnresolved();
    }

    /* JADX INFO: renamed from: v */
    public static final KotlinType2 m4686v(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        KotlinType2 kotlinType2M2809n = TypeUtils.m2809n(kotlinType2);
        Intrinsics.m19858e(kotlinType2M2809n, "makeNotNullable(...)");
        return kotlinType2M2809n;
    }

    /* JADX INFO: renamed from: w */
    public static final KotlinType2 m4687w(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        KotlinType2 kotlinType2M2810o = TypeUtils.m2810o(kotlinType2);
        Intrinsics.m19858e(kotlinType2M2810o, "makeNullable(...)");
        return kotlinType2M2810o;
    }

    /* JADX INFO: renamed from: x */
    public static final KotlinType2 m4688x(KotlinType2 kotlinType2, Annotations3 newAnnotations) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        Intrinsics.m19859f(newAnnotations, "newAnnotations");
        return (kotlinType2.getAnnotations().isEmpty() && newAnnotations.isEmpty()) ? kotlinType2 : kotlinType2.mo2526M0().mo2495P0(TypeAttributes3.m2643a(kotlinType2.mo2484I0(), newAnnotations));
    }

    /* JADX INFO: renamed from: y */
    public static final KotlinType2 m4689y(KotlinType2 kotlinType2) {
        KotlinType5 kotlinType5M2760f;
        Intrinsics.m19859f(kotlinType2, "<this>");
        KotlinType5 kotlinType5Mo2526M0 = kotlinType2.mo2526M0();
        if (kotlinType5Mo2526M0 instanceof KotlinType) {
            KotlinType kotlinType = (KotlinType) kotlinType5Mo2526M0;
            KotlinType4 kotlinType4M2488R0 = kotlinType.m2488R0();
            if (!kotlinType4M2488R0.mo2485J0().getParameters().isEmpty() && kotlinType4M2488R0.mo2485J0().mo1839w() != null) {
                List<TypeParameterDescriptor> parameters = kotlinType4M2488R0.mo2485J0().getParameters();
                Intrinsics.m19858e(parameters, "getParameters(...)");
                ArrayList arrayList = new ArrayList(Iterables2.m22336x(parameters, 10));
                Iterator<T> it = parameters.iterator();
                while (it.hasNext()) {
                    arrayList.add(new StarProjectionImpl2((TypeParameterDescriptor) it.next()));
                }
                kotlinType4M2488R0 = TypeSubstitution4.m2760f(kotlinType4M2488R0, arrayList, null, 2, null);
            }
            KotlinType4 kotlinType4M2489S0 = kotlinType.m2489S0();
            if (!kotlinType4M2489S0.mo2485J0().getParameters().isEmpty() && kotlinType4M2489S0.mo2485J0().mo1839w() != null) {
                List<TypeParameterDescriptor> parameters2 = kotlinType4M2489S0.mo2485J0().getParameters();
                Intrinsics.m19858e(parameters2, "getParameters(...)");
                ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(parameters2, 10));
                Iterator<T> it2 = parameters2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new StarProjectionImpl2((TypeParameterDescriptor) it2.next()));
                }
                kotlinType4M2489S0 = TypeSubstitution4.m2760f(kotlinType4M2489S0, arrayList2, null, 2, null);
            }
            kotlinType5M2760f = KotlinTypeFactory.m2529d(kotlinType4M2488R0, kotlinType4M2489S0);
        } else {
            if (!(kotlinType5Mo2526M0 instanceof KotlinType4)) {
                throw new NoWhenBranchMatchedException();
            }
            KotlinType4 kotlinType4 = (KotlinType4) kotlinType5Mo2526M0;
            boolean zIsEmpty = kotlinType4.mo2485J0().getParameters().isEmpty();
            kotlinType5M2760f = kotlinType4;
            if (!zIsEmpty) {
                ClassifierDescriptor classifierDescriptorMo1837q = kotlinType4.mo2485J0().mo1839w();
                kotlinType5M2760f = kotlinType4;
                if (classifierDescriptorMo1837q != null) {
                    List<TypeParameterDescriptor> parameters3 = kotlinType4.mo2485J0().getParameters();
                    Intrinsics.m19858e(parameters3, "getParameters(...)");
                    ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(parameters3, 10));
                    Iterator<T> it3 = parameters3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new StarProjectionImpl2((TypeParameterDescriptor) it3.next()));
                    }
                    kotlinType5M2760f = TypeSubstitution4.m2760f(kotlinType4, arrayList3, null, 2, null);
                }
            }
        }
        return TypeWithEnhancement4.m2827b(kotlinType5M2760f, kotlinType5Mo2526M0);
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m4690z(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        return m4666b(kotlinType2, c.f3888e);
    }
}
