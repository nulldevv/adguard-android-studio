package p059F8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p009A8.KotlinType;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.KotlinType5;
import p009A8.KotlinTypeFactory;
import p009A8.SpecialTypes4;
import p009A8.StarProjectionImpl2;
import p009A8.StubTypes;
import p009A8.StubTypes2;
import p009A8.TypeAttributes3;
import p009A8.TypeConstructor;
import p009A8.TypeProjection;
import p009A8.TypeProjectionImpl;
import p009A8.TypeSubstitution4;
import p009A8.TypeUtils;
import p009A8.TypeWithEnhancement4;
import p009A8.Variance;
import p019B8.KotlinTypeChecker;
import p029C8.ErrorType;
import p068G7.KotlinBuiltIns;
import p098J7.ClassDescriptor;
import p098J7.ClassKind;
import p098J7.ClassifierDescriptor;
import p098J7.ClassifierDescriptorWithTypeParameters;
import p098J7.TypeAliasDescriptor;
import p098J7.TypeParameterDescriptor;
import p108K7.Annotations3;
import p323e7.NoWhenBranchMatchedException;
import p334f7.IndexedValue;
import p334f7.Iterables2;
import p334f7._Collections;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: F8.a, reason: use source file name */
/* JADX INFO: compiled from: TypeUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeUtils2 {

    /* JADX INFO: renamed from: F8.a$a */
    /* JADX INFO: compiled from: TypeUtils.kt */
    public static final class a extends Lambda implements Function1<KotlinType5, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f2146e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(KotlinType5 it) {
            Intrinsics3.m34267g(it, "it");
            ClassifierDescriptor classifierDescriptorMo290r = it.mo253J0().mo290r();
            return Boolean.valueOf(classifierDescriptorMo290r != null ? TypeUtils2.m3312s(classifierDescriptorMo290r) : false);
        }
    }

    /* JADX INFO: renamed from: F8.a$b */
    /* JADX INFO: compiled from: TypeUtils.kt */
    public static final class b extends Lambda implements Function1<KotlinType5, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f2147e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(KotlinType5 kotlinType5) {
            return Boolean.valueOf(TypeUtils.m581m(kotlinType5));
        }
    }

    /* JADX INFO: renamed from: F8.a$c */
    /* JADX INFO: compiled from: TypeUtils.kt */
    public static final class c extends Lambda implements Function1<KotlinType5, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f2148e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(KotlinType5 it) {
            Intrinsics3.m34267g(it, "it");
            ClassifierDescriptor classifierDescriptorMo290r = it.mo253J0().mo290r();
            boolean z9 = false;
            if (classifierDescriptorMo290r != null && ((classifierDescriptorMo290r instanceof TypeAliasDescriptor) || (classifierDescriptorMo290r instanceof TypeParameterDescriptor))) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final TypeProjection m3294a(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        return new TypeProjectionImpl(kotlinType2);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m3295b(KotlinType2 kotlinType2, Function1<? super KotlinType5, Boolean> predicate) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        Intrinsics3.m34267g(predicate, "predicate");
        return TypeUtils.m571c(kotlinType2, predicate);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m3296c(KotlinType2 kotlinType2, TypeConstructor typeConstructor, Set<? extends TypeParameterDescriptor> set) {
        if (Intrinsics3.m34262b(kotlinType2.mo253J0(), typeConstructor)) {
            return true;
        }
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters = classifierDescriptorMo290r instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) classifierDescriptorMo290r : null;
        List<TypeParameterDescriptor> listMo4440t = classifierDescriptorWithTypeParameters != null ? classifierDescriptorWithTypeParameters.mo4440t() : null;
        Iterable<IndexedValue> iterableM28208g1 = _Collections.m28208g1(kotlinType2.mo251H0());
        if (!(iterableM28208g1 instanceof Collection) || !((Collection) iterableM28208g1).isEmpty()) {
            for (IndexedValue indexedValue : iterableM28208g1) {
                int index = indexedValue.getIndex();
                TypeProjection typeProjection = (TypeProjection) indexedValue.m28248b();
                TypeParameterDescriptor typeParameterDescriptor = listMo4440t != null ? (TypeParameterDescriptor) _Collections.m28217o0(listMo4440t, index) : null;
                if (typeParameterDescriptor == null || set == null || !set.contains(typeParameterDescriptor)) {
                    if (typeProjection.mo345b()) {
                        continue;
                    } else {
                        KotlinType2 type = typeProjection.getType();
                        Intrinsics3.m34266f(type, "getType(...)");
                        if (m3296c(type, typeConstructor, set)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m3297d(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        return m3295b(kotlinType2, a.f2146e);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m3298e(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        return TypeUtils.m571c(kotlinType2, b.f2147e);
    }

    /* JADX INFO: renamed from: f */
    public static final TypeProjection m3299f(KotlinType2 type, Variance projectionKind, TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics3.m34267g(type, "type");
        Intrinsics3.m34267g(projectionKind, "projectionKind");
        if ((typeParameterDescriptor != null ? typeParameterDescriptor.mo6911n() : null) == projectionKind) {
            projectionKind = Variance.INVARIANT;
        }
        return new TypeProjectionImpl(projectionKind, type);
    }

    /* JADX INFO: renamed from: g */
    public static final Set<TypeParameterDescriptor> m3300g(KotlinType2 kotlinType2, Set<? extends TypeParameterDescriptor> set) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m3301h(kotlinType2, kotlinType2, linkedHashSet, set);
        return linkedHashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static final void m3301h(KotlinType2 kotlinType2, KotlinType2 kotlinType3, Set<TypeParameterDescriptor> set, Set<? extends TypeParameterDescriptor> set2) {
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
        if (classifierDescriptorMo290r instanceof TypeParameterDescriptor) {
            if (!Intrinsics3.m34262b(kotlinType2.mo253J0(), kotlinType3.mo253J0())) {
                set.add(classifierDescriptorMo290r);
                return;
            }
            for (KotlinType2 kotlinType4 : ((TypeParameterDescriptor) classifierDescriptorMo290r).getUpperBounds()) {
                Intrinsics3.m34264d(kotlinType4);
                m3301h(kotlinType4, kotlinType3, set, set2);
            }
            return;
        }
        ClassifierDescriptor classifierDescriptorMo290r2 = kotlinType2.mo253J0().mo290r();
        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters = classifierDescriptorMo290r2 instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) classifierDescriptorMo290r2 : null;
        List<TypeParameterDescriptor> listMo4440t = classifierDescriptorWithTypeParameters != null ? classifierDescriptorWithTypeParameters.mo4440t() : null;
        int i10 = 0;
        for (TypeProjection typeProjection : kotlinType2.mo251H0()) {
            int i11 = i10 + 1;
            TypeParameterDescriptor typeParameterDescriptor = listMo4440t != null ? (TypeParameterDescriptor) _Collections.m28217o0(listMo4440t, i10) : null;
            if ((typeParameterDescriptor == null || set2 == null || !set2.contains(typeParameterDescriptor)) && !typeProjection.mo345b() && !_Collections.m28197b0(set, typeProjection.getType().mo253J0().mo290r()) && !Intrinsics3.m34262b(typeProjection.getType().mo253J0(), kotlinType3.mo253J0())) {
                KotlinType2 type = typeProjection.getType();
                Intrinsics3.m34266f(type, "getType(...)");
                m3301h(type, kotlinType3, set, set2);
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final KotlinBuiltIns m3302i(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        KotlinBuiltIns kotlinBuiltInsMo287o = kotlinType2.mo253J0().mo287o();
        Intrinsics3.m34266f(kotlinBuiltInsMo287o, "getBuiltIns(...)");
        return kotlinBuiltInsMo287o;
    }

    /* JADX INFO: renamed from: j */
    public static final KotlinType2 m3303j(TypeParameterDescriptor typeParameterDescriptor) {
        Object obj;
        Intrinsics3.m34267g(typeParameterDescriptor, "<this>");
        List<KotlinType2> upperBounds = typeParameterDescriptor.getUpperBounds();
        Intrinsics3.m34266f(upperBounds, "getUpperBounds(...)");
        upperBounds.isEmpty();
        List<KotlinType2> upperBounds2 = typeParameterDescriptor.getUpperBounds();
        Intrinsics3.m34266f(upperBounds2, "getUpperBounds(...)");
        Iterator<T> it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ClassifierDescriptor classifierDescriptorMo290r = ((KotlinType2) next).mo253J0().mo290r();
            ClassDescriptor classDescriptor = classifierDescriptorMo290r instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo290r : null;
            if (classDescriptor != null && classDescriptor.mo4438j() != ClassKind.INTERFACE && classDescriptor.mo4438j() != ClassKind.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        KotlinType2 kotlinType2 = (KotlinType2) obj;
        if (kotlinType2 != null) {
            return kotlinType2;
        }
        List<KotlinType2> upperBounds3 = typeParameterDescriptor.getUpperBounds();
        Intrinsics3.m34266f(upperBounds3, "getUpperBounds(...)");
        Object objM28214l0 = _Collections.m28214l0(upperBounds3);
        Intrinsics3.m34266f(objM28214l0, "first(...)");
        return (KotlinType2) objM28214l0;
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m3304k(TypeParameterDescriptor typeParameter) {
        Intrinsics3.m34267g(typeParameter, "typeParameter");
        return m3306m(typeParameter, null, null, 6, null);
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m3305l(TypeParameterDescriptor typeParameter, TypeConstructor typeConstructor, Set<? extends TypeParameterDescriptor> set) {
        Intrinsics3.m34267g(typeParameter, "typeParameter");
        List<KotlinType2> upperBounds = typeParameter.getUpperBounds();
        Intrinsics3.m34266f(upperBounds, "getUpperBounds(...)");
        if ((upperBounds instanceof Collection) && upperBounds.isEmpty()) {
            return false;
        }
        for (KotlinType2 kotlinType2 : upperBounds) {
            Intrinsics3.m34264d(kotlinType2);
            if (m3296c(kotlinType2, typeParameter.mo6912r().mo253J0(), set) && (typeConstructor == null || Intrinsics3.m34262b(kotlinType2.mo253J0(), typeConstructor))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ boolean m3306m(TypeParameterDescriptor typeParameterDescriptor, TypeConstructor typeConstructor, Set set, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            typeConstructor = null;
        }
        if ((i10 & 4) != 0) {
            set = null;
        }
        return m3305l(typeParameterDescriptor, typeConstructor, set);
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m3307n(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        return KotlinBuiltIns.m3938f0(kotlinType2);
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m3308o(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        return KotlinBuiltIns.m3946n0(kotlinType2);
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m3309p(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        return (kotlinType2 instanceof StubTypes2) || ((kotlinType2 instanceof SpecialTypes4) && (((SpecialTypes4) kotlinType2).m522V0() instanceof StubTypes2));
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m3310q(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        return (kotlinType2 instanceof StubTypes) || ((kotlinType2 instanceof SpecialTypes4) && (((SpecialTypes4) kotlinType2).m522V0() instanceof StubTypes));
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m3311r(KotlinType2 kotlinType2, KotlinType2 superType) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        Intrinsics3.m34267g(superType, "superType");
        return KotlinTypeChecker.f560a.mo858b(kotlinType2, superType);
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m3312s(ClassifierDescriptor classifierDescriptor) {
        Intrinsics3.m34267g(classifierDescriptor, "<this>");
        return (classifierDescriptor instanceof TypeParameterDescriptor) && (((TypeParameterDescriptor) classifierDescriptor).mo1427b() instanceof TypeAliasDescriptor);
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m3313t(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        return TypeUtils.m581m(kotlinType2);
    }

    /* JADX INFO: renamed from: u */
    public static final boolean m3314u(KotlinType2 type) {
        Intrinsics3.m34267g(type, "type");
        return (type instanceof ErrorType) && ((ErrorType) type).m1463T0().isUnresolved();
    }

    /* JADX INFO: renamed from: v */
    public static final KotlinType2 m3315v(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        KotlinType2 kotlinType2M582n = TypeUtils.m582n(kotlinType2);
        Intrinsics3.m34266f(kotlinType2M582n, "makeNotNullable(...)");
        return kotlinType2M582n;
    }

    /* JADX INFO: renamed from: w */
    public static final KotlinType2 m3316w(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        KotlinType2 kotlinType2M583o = TypeUtils.m583o(kotlinType2);
        Intrinsics3.m34266f(kotlinType2M583o, "makeNullable(...)");
        return kotlinType2M583o;
    }

    /* JADX INFO: renamed from: x */
    public static final KotlinType2 m3317x(KotlinType2 kotlinType2, Annotations3 newAnnotations) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        Intrinsics3.m34267g(newAnnotations, "newAnnotations");
        return (kotlinType2.getAnnotations().isEmpty() && newAnnotations.isEmpty()) ? kotlinType2 : kotlinType2.mo296M0().mo264P0(TypeAttributes3.m414a(kotlinType2.mo252I0(), newAnnotations));
    }

    /* JADX INFO: renamed from: y */
    public static final KotlinType2 m3318y(KotlinType2 kotlinType2) {
        KotlinType5 kotlinType5M533f;
        Intrinsics3.m34267g(kotlinType2, "<this>");
        KotlinType5 kotlinType5Mo296M0 = kotlinType2.mo296M0();
        if (kotlinType5Mo296M0 instanceof KotlinType) {
            KotlinType kotlinType = (KotlinType) kotlinType5Mo296M0;
            KotlinType4 kotlinType4M256R0 = kotlinType.m256R0();
            if (!kotlinType4M256R0.mo253J0().getParameters().isEmpty() && kotlinType4M256R0.mo253J0().mo290r() != null) {
                List<TypeParameterDescriptor> parameters = kotlinType4M256R0.mo253J0().getParameters();
                Intrinsics3.m34266f(parameters, "getParameters(...)");
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(parameters, 10));
                Iterator<T> it = parameters.iterator();
                while (it.hasNext()) {
                    arrayList.add(new StarProjectionImpl2((TypeParameterDescriptor) it.next()));
                }
                kotlinType4M256R0 = TypeSubstitution4.m533f(kotlinType4M256R0, arrayList, null, 2, null);
            }
            KotlinType4 kotlinType4M257S0 = kotlinType.m257S0();
            if (!kotlinType4M257S0.mo253J0().getParameters().isEmpty() && kotlinType4M257S0.mo253J0().mo290r() != null) {
                List<TypeParameterDescriptor> parameters2 = kotlinType4M257S0.mo253J0().getParameters();
                Intrinsics3.m34266f(parameters2, "getParameters(...)");
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(parameters2, 10));
                Iterator<T> it2 = parameters2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new StarProjectionImpl2((TypeParameterDescriptor) it2.next()));
                }
                kotlinType4M257S0 = TypeSubstitution4.m533f(kotlinType4M257S0, arrayList2, null, 2, null);
            }
            kotlinType5M533f = KotlinTypeFactory.m299d(kotlinType4M256R0, kotlinType4M257S0);
        } else {
            if (!(kotlinType5Mo296M0 instanceof KotlinType4)) {
                throw new NoWhenBranchMatchedException();
            }
            KotlinType4 kotlinType4 = (KotlinType4) kotlinType5Mo296M0;
            boolean zIsEmpty = kotlinType4.mo253J0().getParameters().isEmpty();
            kotlinType5M533f = kotlinType4;
            if (!zIsEmpty) {
                ClassifierDescriptor classifierDescriptorMo290r = kotlinType4.mo253J0().mo290r();
                kotlinType5M533f = kotlinType4;
                if (classifierDescriptorMo290r != null) {
                    List<TypeParameterDescriptor> parameters3 = kotlinType4.mo253J0().getParameters();
                    Intrinsics3.m34266f(parameters3, "getParameters(...)");
                    ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(parameters3, 10));
                    Iterator<T> it3 = parameters3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new StarProjectionImpl2((TypeParameterDescriptor) it3.next()));
                    }
                    kotlinType5M533f = TypeSubstitution4.m533f(kotlinType4, arrayList3, null, 2, null);
                }
            }
        }
        return TypeWithEnhancement4.m600b(kotlinType5M533f, kotlinType5Mo296M0);
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m3319z(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        return m3295b(kotlinType2, c.f2148e);
    }
}
