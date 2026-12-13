package p069G8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.KotlinType5;
import p009A8.KotlinTypeFactory;
import p009A8.TypeConstructor;
import p009A8.TypeProjection;
import p009A8.TypeProjectionImpl;
import p009A8.TypeSubstitution2;
import p009A8.TypeSubstitution4;
import p009A8.TypeSubstitutor;
import p009A8.TypeUtils;
import p009A8.TypeWithEnhancement4;
import p009A8.Variance;
import p009A8.flexibleTypes2;
import p059F8.TypeUtils2;
import p068G7.KotlinBuiltIns;
import p098J7.TypeParameterDescriptor;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p334f7.Iterables2;
import p334f7._Collections;
import p423n8.CapturedTypeConstructor2;
import p423n8.CapturedTypeConstructor4;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: G8.b, reason: use source file name */
/* JADX INFO: compiled from: CapturedTypeApproximation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CapturedTypeApproximation2 {

    /* JADX INFO: renamed from: G8.b$a */
    /* JADX INFO: compiled from: CapturedTypeApproximation.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2854a;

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
            f2854a = iArr;
        }
    }

    /* JADX INFO: renamed from: G8.b$b */
    /* JADX INFO: compiled from: CapturedTypeApproximation.kt */
    public static final class b extends Lambda implements Function1<KotlinType5, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f2855e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(KotlinType5 kotlinType5) {
            Intrinsics3.m34264d(kotlinType5);
            return Boolean.valueOf(CapturedTypeConstructor4.m35453d(kotlinType5));
        }
    }

    /* JADX INFO: renamed from: G8.b$c */
    /* JADX INFO: compiled from: CapturedTypeApproximation.kt */
    public static final class c extends TypeSubstitution2 {
        @Override // p009A8.TypeSubstitution2
        /* JADX INFO: renamed from: k */
        public TypeProjection mo352k(TypeConstructor key) {
            Intrinsics3.m34267g(key, "key");
            CapturedTypeConstructor2 capturedTypeConstructor2 = key instanceof CapturedTypeConstructor2 ? (CapturedTypeConstructor2) key : null;
            if (capturedTypeConstructor2 == null) {
                return null;
            }
            return capturedTypeConstructor2.mo881b().mo345b() ? new TypeProjectionImpl(Variance.OUT_VARIANCE, capturedTypeConstructor2.mo881b().getType()) : capturedTypeConstructor2.mo881b();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final CapturedTypeApproximation<KotlinType2> m4038a(KotlinType2 type) {
        Object objM4042e;
        Intrinsics3.m34267g(type, "type");
        if (flexibleTypes2.m272b(type)) {
            CapturedTypeApproximation<KotlinType2> capturedTypeApproximationM4038a = m4038a(flexibleTypes2.m273c(type));
            CapturedTypeApproximation<KotlinType2> capturedTypeApproximationM4038a2 = m4038a(flexibleTypes2.m274d(type));
            return new CapturedTypeApproximation<>(TypeWithEnhancement4.m600b(KotlinTypeFactory.m299d(flexibleTypes2.m273c(capturedTypeApproximationM4038a.m4036c()), flexibleTypes2.m274d(capturedTypeApproximationM4038a2.m4036c())), type), TypeWithEnhancement4.m600b(KotlinTypeFactory.m299d(flexibleTypes2.m273c(capturedTypeApproximationM4038a.m4037d()), flexibleTypes2.m274d(capturedTypeApproximationM4038a2.m4037d())), type));
        }
        TypeConstructor typeConstructorMo253J0 = type.mo253J0();
        if (CapturedTypeConstructor4.m35453d(type)) {
            Intrinsics3.m34265e(typeConstructorMo253J0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            TypeProjection typeProjectionMo881b = ((CapturedTypeConstructor2) typeConstructorMo253J0).mo881b();
            KotlinType2 type2 = typeProjectionMo881b.getType();
            Intrinsics3.m34266f(type2, "getType(...)");
            KotlinType2 kotlinType2M4039b = m4039b(type2, type);
            int i10 = a.f2854a[typeProjectionMo881b.mo344a().ordinal()];
            if (i10 == 2) {
                KotlinType4 kotlinType4M3967I = TypeUtils2.m3302i(type).m3967I();
                Intrinsics3.m34266f(kotlinType4M3967I, "getNullableAnyType(...)");
                return new CapturedTypeApproximation<>(kotlinType2M4039b, kotlinType4M3967I);
            }
            if (i10 == 3) {
                KotlinType4 kotlinType4M3966H = TypeUtils2.m3302i(type).m3966H();
                Intrinsics3.m34266f(kotlinType4M3966H, "getNothingType(...)");
                return new CapturedTypeApproximation<>(m4039b(kotlinType4M3966H, type), kotlinType2M4039b);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + typeProjectionMo881b);
        }
        if (type.mo251H0().isEmpty() || type.mo251H0().size() != typeConstructorMo253J0.getParameters().size()) {
            return new CapturedTypeApproximation<>(type, type);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<TypeProjection> listMo251H0 = type.mo251H0();
        List<TypeParameterDescriptor> parameters = typeConstructorMo253J0.getParameters();
        Intrinsics3.m34266f(parameters, "getParameters(...)");
        for (Tuples tuples : _Collections.m28210h1(listMo251H0, parameters)) {
            TypeProjection typeProjection = (TypeProjection) tuples.m27664a();
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) tuples.m27665b();
            Intrinsics3.m34264d(typeParameterDescriptor);
            CapturedTypeApproximation3 capturedTypeApproximation3M4044g = m4044g(typeProjection, typeParameterDescriptor);
            if (typeProjection.mo345b()) {
                arrayList.add(capturedTypeApproximation3M4044g);
                arrayList2.add(capturedTypeApproximation3M4044g);
            } else {
                CapturedTypeApproximation<CapturedTypeApproximation3> capturedTypeApproximationM4041d = m4041d(capturedTypeApproximation3M4044g);
                CapturedTypeApproximation3 capturedTypeApproximation3M4034a = capturedTypeApproximationM4041d.m4034a();
                CapturedTypeApproximation3 capturedTypeApproximation3M4035b = capturedTypeApproximationM4041d.m4035b();
                arrayList.add(capturedTypeApproximation3M4034a);
                arrayList2.add(capturedTypeApproximation3M4035b);
            }
        }
        boolean z9 = false;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!((CapturedTypeApproximation3) it.next()).m4051d()) {
                    z9 = true;
                    break;
                }
            }
        }
        if (z9) {
            objM4042e = TypeUtils2.m3302i(type).m3966H();
            Intrinsics3.m34266f(objM4042e, "getNothingType(...)");
        } else {
            objM4042e = m4042e(type, arrayList);
        }
        return new CapturedTypeApproximation<>(objM4042e, m4042e(type, arrayList2));
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinType2 m4039b(KotlinType2 kotlinType2, KotlinType2 kotlinType3) {
        KotlinType2 kotlinType2M585q = TypeUtils.m585q(kotlinType2, kotlinType3.mo254K0());
        Intrinsics3.m34266f(kotlinType2M585q, "makeNullableIfNeeded(...)");
        return kotlinType2M585q;
    }

    /* JADX INFO: renamed from: c */
    public static final TypeProjection m4040c(TypeProjection typeProjection, boolean z9) {
        if (typeProjection == null) {
            return null;
        }
        if (typeProjection.mo345b()) {
            return typeProjection;
        }
        KotlinType2 type = typeProjection.getType();
        Intrinsics3.m34266f(type, "getType(...)");
        if (!TypeUtils.m571c(type, b.f2855e)) {
            return typeProjection;
        }
        Variance varianceMo344a = typeProjection.mo344a();
        Intrinsics3.m34266f(varianceMo344a, "getProjectionKind(...)");
        if (varianceMo344a == Variance.OUT_VARIANCE) {
            return new TypeProjectionImpl(varianceMo344a, m4038a(type).m4037d());
        }
        return z9 ? new TypeProjectionImpl(varianceMo344a, m4038a(type).m4036c()) : m4043f(typeProjection);
    }

    /* JADX INFO: renamed from: d */
    public static final CapturedTypeApproximation<CapturedTypeApproximation3> m4041d(CapturedTypeApproximation3 capturedTypeApproximation3) {
        CapturedTypeApproximation<KotlinType2> capturedTypeApproximationM4038a = m4038a(capturedTypeApproximation3.m4048a());
        KotlinType2 kotlinType2M4034a = capturedTypeApproximationM4038a.m4034a();
        KotlinType2 kotlinType2M4035b = capturedTypeApproximationM4038a.m4035b();
        CapturedTypeApproximation<KotlinType2> capturedTypeApproximationM4038a2 = m4038a(capturedTypeApproximation3.m4049b());
        return new CapturedTypeApproximation<>(new CapturedTypeApproximation3(capturedTypeApproximation3.m4050c(), kotlinType2M4035b, capturedTypeApproximationM4038a2.m4034a()), new CapturedTypeApproximation3(capturedTypeApproximation3.m4050c(), kotlinType2M4034a, capturedTypeApproximationM4038a2.m4035b()));
    }

    /* JADX INFO: renamed from: e */
    public static final KotlinType2 m4042e(KotlinType2 kotlinType2, List<CapturedTypeApproximation3> list) {
        kotlinType2.mo251H0().size();
        list.size();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m4045h((CapturedTypeApproximation3) it.next()));
        }
        return TypeSubstitution4.m532e(kotlinType2, arrayList, null, null, 6, null);
    }

    /* JADX INFO: renamed from: f */
    public static final TypeProjection m4043f(TypeProjection typeProjection) {
        TypeSubstitutor typeSubstitutorM540g = TypeSubstitutor.m540g(new c());
        Intrinsics3.m34266f(typeSubstitutorM540g, "create(...)");
        return typeSubstitutorM540g.m553t(typeProjection);
    }

    /* JADX INFO: renamed from: g */
    public static final CapturedTypeApproximation3 m4044g(TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor) {
        int i10 = a.f2854a[TypeSubstitutor.m536c(typeParameterDescriptor.mo6911n(), typeProjection).ordinal()];
        if (i10 == 1) {
            KotlinType2 type = typeProjection.getType();
            Intrinsics3.m34266f(type, "getType(...)");
            KotlinType2 type2 = typeProjection.getType();
            Intrinsics3.m34266f(type2, "getType(...)");
            return new CapturedTypeApproximation3(typeParameterDescriptor, type, type2);
        }
        if (i10 == 2) {
            KotlinType2 type3 = typeProjection.getType();
            Intrinsics3.m34266f(type3, "getType(...)");
            KotlinType4 kotlinType4M3967I = DescriptorUtils2.m37637j(typeParameterDescriptor).m3967I();
            Intrinsics3.m34266f(kotlinType4M3967I, "getNullableAnyType(...)");
            return new CapturedTypeApproximation3(typeParameterDescriptor, type3, kotlinType4M3967I);
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        KotlinType4 kotlinType4M3966H = DescriptorUtils2.m37637j(typeParameterDescriptor).m3966H();
        Intrinsics3.m34266f(kotlinType4M3966H, "getNothingType(...)");
        KotlinType2 type4 = typeProjection.getType();
        Intrinsics3.m34266f(type4, "getType(...)");
        return new CapturedTypeApproximation3(typeParameterDescriptor, kotlinType4M3966H, type4);
    }

    /* JADX INFO: renamed from: h */
    public static final TypeProjection m4045h(CapturedTypeApproximation3 capturedTypeApproximation3) {
        capturedTypeApproximation3.m4051d();
        if (!Intrinsics3.m34262b(capturedTypeApproximation3.m4048a(), capturedTypeApproximation3.m4049b())) {
            Variance varianceMo6911n = capturedTypeApproximation3.m4050c().mo6911n();
            Variance variance = Variance.IN_VARIANCE;
            if (varianceMo6911n != variance) {
                if (!KotlinBuiltIns.m3946n0(capturedTypeApproximation3.m4048a()) || capturedTypeApproximation3.m4050c().mo6911n() == variance) {
                    return KotlinBuiltIns.m3948p0(capturedTypeApproximation3.m4049b()) ? new TypeProjectionImpl(m4046i(capturedTypeApproximation3, variance), capturedTypeApproximation3.m4048a()) : new TypeProjectionImpl(m4046i(capturedTypeApproximation3, Variance.OUT_VARIANCE), capturedTypeApproximation3.m4049b());
                }
                return new TypeProjectionImpl(m4046i(capturedTypeApproximation3, Variance.OUT_VARIANCE), capturedTypeApproximation3.m4049b());
            }
        }
        return new TypeProjectionImpl(capturedTypeApproximation3.m4048a());
    }

    /* JADX INFO: renamed from: i */
    public static final Variance m4046i(CapturedTypeApproximation3 capturedTypeApproximation3, Variance variance) {
        return variance == capturedTypeApproximation3.m4050c().mo6911n() ? Variance.INVARIANT : variance;
    }
}
