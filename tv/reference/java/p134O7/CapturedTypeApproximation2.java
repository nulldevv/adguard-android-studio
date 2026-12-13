package p134O7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.KotlinType5;
import p080I7.KotlinTypeFactory;
import p080I7.TypeConstructor;
import p080I7.TypeProjection;
import p080I7.TypeProjectionImpl;
import p080I7.TypeSubstitution2;
import p080I7.TypeSubstitution4;
import p080I7.TypeSubstitutor;
import p080I7.TypeUtils;
import p080I7.TypeWithEnhancement4;
import p080I7.Variance;
import p080I7.flexibleTypes2;
import p125N7.TypeUtils2;
import p133O6.KotlinBuiltIns;
import p160R6.TypeParameterDescriptor;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Tuples;
import p386n6.Iterables2;
import p386n6._Collections;
import p467v7.CapturedTypeConstructor2;
import p467v7.CapturedTypeConstructor4;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: O7.b, reason: use source file name */
/* JADX INFO: compiled from: CapturedTypeApproximation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CapturedTypeApproximation2 {

    /* JADX INFO: renamed from: O7.b$a */
    /* JADX INFO: compiled from: CapturedTypeApproximation.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4188a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variance.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4188a = iArr;
        }
    }

    /* JADX INFO: renamed from: O7.b$b */
    /* JADX INFO: compiled from: CapturedTypeApproximation.kt */
    public static final class b extends Lambda implements Function1<KotlinType5, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f4189e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(KotlinType5 kotlinType5) {
            Intrinsics.m19856c(kotlinType5);
            return Boolean.valueOf(CapturedTypeConstructor4.m25478d(kotlinType5));
        }
    }

    /* JADX INFO: renamed from: O7.b$c */
    /* JADX INFO: compiled from: CapturedTypeApproximation.kt */
    public static final class c extends TypeSubstitution2 {
        @Override // p080I7.TypeSubstitution2
        /* JADX INFO: renamed from: k */
        public TypeProjection mo2582k(TypeConstructor key) {
            Intrinsics.m19859f(key, "key");
            CapturedTypeConstructor2 capturedTypeConstructor2 = key instanceof CapturedTypeConstructor2 ? (CapturedTypeConstructor2) key : null;
            if (capturedTypeConstructor2 == null) {
                return null;
            }
            return capturedTypeConstructor2.mo3067b().mo2575b() ? new TypeProjectionImpl(Variance.OUT_VARIANCE, capturedTypeConstructor2.mo3067b().getType()) : capturedTypeConstructor2.mo3067b();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final CapturedTypeApproximation<KotlinType2> m4979a(KotlinType2 type) {
        Object objM4983e;
        Intrinsics.m19859f(type, "type");
        if (flexibleTypes2.m2504b(type)) {
            CapturedTypeApproximation<KotlinType2> capturedTypeApproximationM4979a = m4979a(flexibleTypes2.m2505c(type));
            CapturedTypeApproximation<KotlinType2> capturedTypeApproximationM4979a2 = m4979a(flexibleTypes2.m2506d(type));
            return new CapturedTypeApproximation<>(TypeWithEnhancement4.m2827b(KotlinTypeFactory.m2529d(flexibleTypes2.m2505c(capturedTypeApproximationM4979a.m4977c()), flexibleTypes2.m2506d(capturedTypeApproximationM4979a2.m4977c())), type), TypeWithEnhancement4.m2827b(KotlinTypeFactory.m2529d(flexibleTypes2.m2505c(capturedTypeApproximationM4979a.m4978d()), flexibleTypes2.m2506d(capturedTypeApproximationM4979a2.m4978d())), type));
        }
        TypeConstructor typeConstructorMo2485J0 = type.mo2485J0();
        if (CapturedTypeConstructor4.m25478d(type)) {
            Intrinsics.m19857d(typeConstructorMo2485J0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            TypeProjection typeProjectionMo3067b = ((CapturedTypeConstructor2) typeConstructorMo2485J0).mo3067b();
            KotlinType2 type2 = typeProjectionMo3067b.getType();
            Intrinsics.m19858e(type2, "getType(...)");
            KotlinType2 kotlinType2M4980b = m4980b(type2, type);
            int i9 = a.f4188a[typeProjectionMo3067b.mo2574a().ordinal()];
            if (i9 == 2) {
                KotlinType4 kotlinType4M4908I = TypeUtils2.m4673i(type).m4908I();
                Intrinsics.m19858e(kotlinType4M4908I, "getNullableAnyType(...)");
                return new CapturedTypeApproximation<>(kotlinType2M4980b, kotlinType4M4908I);
            }
            if (i9 == 3) {
                KotlinType4 kotlinType4M4907H = TypeUtils2.m4673i(type).m4907H();
                Intrinsics.m19858e(kotlinType4M4907H, "getNothingType(...)");
                return new CapturedTypeApproximation<>(m4980b(kotlinType4M4907H, type), kotlinType2M4980b);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + typeProjectionMo3067b);
        }
        if (type.mo2483H0().isEmpty() || type.mo2483H0().size() != typeConstructorMo2485J0.getParameters().size()) {
            return new CapturedTypeApproximation<>(type, type);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<TypeProjection> listMo2483H0 = type.mo2483H0();
        List<TypeParameterDescriptor> parameters = typeConstructorMo2485J0.getParameters();
        Intrinsics.m19858e(parameters, "getParameters(...)");
        for (Tuples tuples : _Collections.m21918h1(listMo2483H0, parameters)) {
            TypeProjection typeProjection = (TypeProjection) tuples.m21608a();
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) tuples.m21609b();
            Intrinsics.m19856c(typeParameterDescriptor);
            CapturedTypeApproximation3 capturedTypeApproximation3M4985g = m4985g(typeProjection, typeParameterDescriptor);
            if (typeProjection.mo2575b()) {
                arrayList.add(capturedTypeApproximation3M4985g);
                arrayList2.add(capturedTypeApproximation3M4985g);
            } else {
                CapturedTypeApproximation<CapturedTypeApproximation3> capturedTypeApproximationM4982d = m4982d(capturedTypeApproximation3M4985g);
                CapturedTypeApproximation3 capturedTypeApproximation3M4975a = capturedTypeApproximationM4982d.m4975a();
                CapturedTypeApproximation3 capturedTypeApproximation3M4976b = capturedTypeApproximationM4982d.m4976b();
                arrayList.add(capturedTypeApproximation3M4975a);
                arrayList2.add(capturedTypeApproximation3M4976b);
            }
        }
        boolean z9 = false;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!((CapturedTypeApproximation3) it.next()).m4992d()) {
                    z9 = true;
                    break;
                }
            }
        }
        if (z9) {
            objM4983e = TypeUtils2.m4673i(type).m4907H();
            Intrinsics.m19858e(objM4983e, "getNothingType(...)");
        } else {
            objM4983e = m4983e(type, arrayList);
        }
        return new CapturedTypeApproximation<>(objM4983e, m4983e(type, arrayList2));
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinType2 m4980b(KotlinType2 kotlinType2, KotlinType2 kotlinType3) {
        KotlinType2 kotlinType2M2812q = TypeUtils.m2812q(kotlinType2, kotlinType3.mo2486K0());
        Intrinsics.m19858e(kotlinType2M2812q, "makeNullableIfNeeded(...)");
        return kotlinType2M2812q;
    }

    /* JADX INFO: renamed from: c */
    public static final TypeProjection m4981c(TypeProjection typeProjection, boolean z9) {
        if (typeProjection == null) {
            return null;
        }
        if (typeProjection.mo2575b()) {
            return typeProjection;
        }
        KotlinType2 type = typeProjection.getType();
        Intrinsics.m19858e(type, "getType(...)");
        if (!TypeUtils.m2798c(type, b.f4189e)) {
            return typeProjection;
        }
        Variance varianceMo2574a = typeProjection.mo2574a();
        Intrinsics.m19858e(varianceMo2574a, "getProjectionKind(...)");
        if (varianceMo2574a == Variance.OUT_VARIANCE) {
            return new TypeProjectionImpl(varianceMo2574a, m4979a(type).m4978d());
        }
        return z9 ? new TypeProjectionImpl(varianceMo2574a, m4979a(type).m4977c()) : m4984f(typeProjection);
    }

    /* JADX INFO: renamed from: d */
    public static final CapturedTypeApproximation<CapturedTypeApproximation3> m4982d(CapturedTypeApproximation3 capturedTypeApproximation3) {
        CapturedTypeApproximation<KotlinType2> capturedTypeApproximationM4979a = m4979a(capturedTypeApproximation3.m4989a());
        KotlinType2 kotlinType2M4975a = capturedTypeApproximationM4979a.m4975a();
        KotlinType2 kotlinType2M4976b = capturedTypeApproximationM4979a.m4976b();
        CapturedTypeApproximation<KotlinType2> capturedTypeApproximationM4979a2 = m4979a(capturedTypeApproximation3.m4990b());
        return new CapturedTypeApproximation<>(new CapturedTypeApproximation3(capturedTypeApproximation3.m4991c(), kotlinType2M4976b, capturedTypeApproximationM4979a2.m4975a()), new CapturedTypeApproximation3(capturedTypeApproximation3.m4991c(), kotlinType2M4975a, capturedTypeApproximationM4979a2.m4976b()));
    }

    /* JADX INFO: renamed from: e */
    public static final KotlinType2 m4983e(KotlinType2 kotlinType2, List<CapturedTypeApproximation3> list) {
        kotlinType2.mo2483H0().size();
        list.size();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m4986h((CapturedTypeApproximation3) it.next()));
        }
        return TypeSubstitution4.m2759e(kotlinType2, arrayList, null, null, 6, null);
    }

    /* JADX INFO: renamed from: f */
    public static final TypeProjection m4984f(TypeProjection typeProjection) {
        TypeSubstitutor typeSubstitutorM2767g = TypeSubstitutor.m2767g(new c());
        Intrinsics.m19858e(typeSubstitutorM2767g, "create(...)");
        return typeSubstitutorM2767g.m2780t(typeProjection);
    }

    /* JADX INFO: renamed from: g */
    public static final CapturedTypeApproximation3 m4985g(TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor) {
        int i9 = a.f4188a[TypeSubstitutor.m2763c(typeParameterDescriptor.mo5795m(), typeProjection).ordinal()];
        if (i9 == 1) {
            KotlinType2 type = typeProjection.getType();
            Intrinsics.m19858e(type, "getType(...)");
            KotlinType2 type2 = typeProjection.getType();
            Intrinsics.m19858e(type2, "getType(...)");
            return new CapturedTypeApproximation3(typeParameterDescriptor, type, type2);
        }
        if (i9 == 2) {
            KotlinType2 type3 = typeProjection.getType();
            Intrinsics.m19858e(type3, "getType(...)");
            KotlinType4 kotlinType4M4908I = DescriptorUtils2.m26262j(typeParameterDescriptor).m4908I();
            Intrinsics.m19858e(kotlinType4M4908I, "getNullableAnyType(...)");
            return new CapturedTypeApproximation3(typeParameterDescriptor, type3, kotlinType4M4908I);
        }
        if (i9 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        KotlinType4 kotlinType4M4907H = DescriptorUtils2.m26262j(typeParameterDescriptor).m4907H();
        Intrinsics.m19858e(kotlinType4M4907H, "getNothingType(...)");
        KotlinType2 type4 = typeProjection.getType();
        Intrinsics.m19858e(type4, "getType(...)");
        return new CapturedTypeApproximation3(typeParameterDescriptor, kotlinType4M4907H, type4);
    }

    /* JADX INFO: renamed from: h */
    public static final TypeProjection m4986h(CapturedTypeApproximation3 capturedTypeApproximation3) {
        capturedTypeApproximation3.m4992d();
        if (!Intrinsics.m19854a(capturedTypeApproximation3.m4989a(), capturedTypeApproximation3.m4990b())) {
            Variance varianceMo5795m = capturedTypeApproximation3.m4991c().mo5795m();
            Variance variance = Variance.IN_VARIANCE;
            if (varianceMo5795m != variance) {
                if (!KotlinBuiltIns.m4887n0(capturedTypeApproximation3.m4989a()) || capturedTypeApproximation3.m4991c().mo5795m() == variance) {
                    return KotlinBuiltIns.m4889p0(capturedTypeApproximation3.m4990b()) ? new TypeProjectionImpl(m4987i(capturedTypeApproximation3, variance), capturedTypeApproximation3.m4989a()) : new TypeProjectionImpl(m4987i(capturedTypeApproximation3, Variance.OUT_VARIANCE), capturedTypeApproximation3.m4990b());
                }
                return new TypeProjectionImpl(m4987i(capturedTypeApproximation3, Variance.OUT_VARIANCE), capturedTypeApproximation3.m4990b());
            }
        }
        return new TypeProjectionImpl(capturedTypeApproximation3.m4989a());
    }

    /* JADX INFO: renamed from: i */
    public static final Variance m4987i(CapturedTypeApproximation3 capturedTypeApproximation3, Variance variance) {
        return variance == capturedTypeApproximation3.m4991c().mo5795m() ? Variance.INVARIANT : variance;
    }
}
