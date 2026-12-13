package p080I7;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p070H6._Ranges;
import p071H7.LockBasedStorageManager;
import p071H7.storage3;
import p089J7.IntersectionType;
import p098K7.ErrorType;
import p098K7.ErrorTypeKind;
import p098K7.ErrorUtils;
import p125N7.TypeUtils2;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.TypeParameterDescriptor;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Iterables2;
import p386n6.MapsJVM;
import p386n6.SetsJVM;
import p386n6._Collections;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I7.k0, reason: use source file name */
/* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeParameterUpperBoundEraser {

    /* JADX INFO: renamed from: f */
    public static final a f2308f = new a(null);

    /* JADX INFO: renamed from: a */
    public final ErasureProjectionComputer f2309a;

    /* JADX INFO: renamed from: b */
    public final TypeParameterErasureOptions f2310b;

    /* JADX INFO: renamed from: c */
    public final LockBasedStorageManager f2311c;

    /* JADX INFO: renamed from: d */
    public final Lazy5 f2312d;

    /* JADX INFO: renamed from: e */
    public final storage3<b, KotlinType2> f2313e;

    /* JADX INFO: renamed from: I7.k0$a */
    /* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
    public static final class a {
        public a() {
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0087  */
        /* JADX WARN: Code duplicated, block: B:24:0x0091  */
        /* JADX WARN: Code duplicated, block: B:29:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:48:0x011c  */
        /* JADX WARN: Code duplicated, block: B:52:0x0126  */
        /* JADX WARN: Code duplicated, block: B:57:0x013c  */
        /* JADX WARN: Code duplicated, block: B:79:0x01b8  */
        /* JADX WARN: Code duplicated, block: B:83:0x01c2  */
        /* JADX WARN: Code duplicated, block: B:88:0x01d8  */
        /* JADX INFO: renamed from: a */
        public final KotlinType2 m2735a(KotlinType2 kotlinType2, TypeSubstitutor substitutor, Set<? extends TypeParameterDescriptor> set, boolean z9) {
            KotlinType5 kotlinType5M2760f;
            boolean z10;
            KotlinType2 type;
            boolean z11;
            KotlinType2 type2;
            boolean z12;
            KotlinType2 type3;
            Intrinsics.m19859f(kotlinType2, "<this>");
            Intrinsics.m19859f(substitutor, "substitutor");
            KotlinType5 kotlinType5Mo2526M0 = kotlinType2.mo2526M0();
            if (kotlinType5Mo2526M0 instanceof KotlinType) {
                KotlinType kotlinType = (KotlinType) kotlinType5Mo2526M0;
                KotlinType4 kotlinType4M2488R0 = kotlinType.m2488R0();
                if (!kotlinType4M2488R0.mo2485J0().getParameters().isEmpty() && kotlinType4M2488R0.mo2485J0().mo1837q() != null) {
                    List<TypeParameterDescriptor> parameters = kotlinType4M2488R0.mo2485J0().getParameters();
                    Intrinsics.m19858e(parameters, "getParameters(...)");
                    ArrayList arrayList = new ArrayList(Iterables2.m22336x(parameters, 10));
                    for (TypeParameterDescriptor typeParameterDescriptor : parameters) {
                        TypeProjection starProjectionImpl2 = (TypeProjection) _Collections.m21926p0(kotlinType2.mo2483H0(), typeParameterDescriptor.mo5793f());
                        if (!z9 || starProjectionImpl2 == null || (type3 = starProjectionImpl2.getType()) == null) {
                            if (set == null && set.contains(typeParameterDescriptor)) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (starProjectionImpl2 != null || z12) {
                                starProjectionImpl2 = new StarProjectionImpl2(typeParameterDescriptor);
                            } else {
                                TypeSubstitution3 typeSubstitution3M2772j = substitutor.m2772j();
                                KotlinType2 type4 = starProjectionImpl2.getType();
                                Intrinsics.m19858e(type4, "getType(...)");
                                if (typeSubstitution3M2772j.mo2508e(type4) == null) {
                                    starProjectionImpl2 = new StarProjectionImpl2(typeParameterDescriptor);
                                }
                            }
                        } else {
                            Intrinsics.m19856c(type3);
                            if (TypeUtils2.m4669e(type3)) {
                                if (set == null) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                if (starProjectionImpl2 != null) {
                                    starProjectionImpl2 = new StarProjectionImpl2(typeParameterDescriptor);
                                } else {
                                    starProjectionImpl2 = new StarProjectionImpl2(typeParameterDescriptor);
                                }
                            }
                        }
                        arrayList.add(starProjectionImpl2);
                    }
                    kotlinType4M2488R0 = TypeSubstitution4.m2760f(kotlinType4M2488R0, arrayList, null, 2, null);
                }
                KotlinType4 kotlinType4M2489S0 = kotlinType.m2489S0();
                if (!kotlinType4M2489S0.mo2485J0().getParameters().isEmpty() && kotlinType4M2489S0.mo2485J0().mo1837q() != null) {
                    List<TypeParameterDescriptor> parameters2 = kotlinType4M2489S0.mo2485J0().getParameters();
                    Intrinsics.m19858e(parameters2, "getParameters(...)");
                    ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(parameters2, 10));
                    for (TypeParameterDescriptor typeParameterDescriptor2 : parameters2) {
                        TypeProjection starProjectionImpl3 = (TypeProjection) _Collections.m21926p0(kotlinType2.mo2483H0(), typeParameterDescriptor2.mo5793f());
                        if (!z9 || starProjectionImpl3 == null || (type2 = starProjectionImpl3.getType()) == null) {
                            if (set == null && set.contains(typeParameterDescriptor2)) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (starProjectionImpl3 != null || z11) {
                                starProjectionImpl3 = new StarProjectionImpl2(typeParameterDescriptor2);
                            } else {
                                TypeSubstitution3 typeSubstitution3M2772j2 = substitutor.m2772j();
                                KotlinType2 type5 = starProjectionImpl3.getType();
                                Intrinsics.m19858e(type5, "getType(...)");
                                if (typeSubstitution3M2772j2.mo2508e(type5) == null) {
                                    starProjectionImpl3 = new StarProjectionImpl2(typeParameterDescriptor2);
                                }
                            }
                        } else {
                            Intrinsics.m19856c(type2);
                            if (TypeUtils2.m4669e(type2)) {
                                if (set == null) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                if (starProjectionImpl3 != null) {
                                    starProjectionImpl3 = new StarProjectionImpl2(typeParameterDescriptor2);
                                } else {
                                    starProjectionImpl3 = new StarProjectionImpl2(typeParameterDescriptor2);
                                }
                            }
                        }
                        arrayList2.add(starProjectionImpl3);
                    }
                    kotlinType4M2489S0 = TypeSubstitution4.m2760f(kotlinType4M2489S0, arrayList2, null, 2, null);
                }
                kotlinType5M2760f = KotlinTypeFactory.m2529d(kotlinType4M2488R0, kotlinType4M2489S0);
            } else {
                if (!(kotlinType5Mo2526M0 instanceof KotlinType4)) {
                    throw new NoWhenBranchMatchedException();
                }
                KotlinType4 kotlinType4 = (KotlinType4) kotlinType5Mo2526M0;
                if (kotlinType4.mo2485J0().getParameters().isEmpty() || kotlinType4.mo2485J0().mo1837q() == null) {
                    kotlinType5M2760f = kotlinType4;
                } else {
                    List<TypeParameterDescriptor> parameters3 = kotlinType4.mo2485J0().getParameters();
                    Intrinsics.m19858e(parameters3, "getParameters(...)");
                    ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(parameters3, 10));
                    for (TypeParameterDescriptor typeParameterDescriptor3 : parameters3) {
                        TypeProjection starProjectionImpl4 = (TypeProjection) _Collections.m21926p0(kotlinType2.mo2483H0(), typeParameterDescriptor3.mo5793f());
                        if (!z9 || starProjectionImpl4 == null || (type = starProjectionImpl4.getType()) == null) {
                            if (set == null && set.contains(typeParameterDescriptor3)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (starProjectionImpl4 != null || z10) {
                                starProjectionImpl4 = new StarProjectionImpl2(typeParameterDescriptor3);
                            } else {
                                TypeSubstitution3 typeSubstitution3M2772j3 = substitutor.m2772j();
                                KotlinType2 type6 = starProjectionImpl4.getType();
                                Intrinsics.m19858e(type6, "getType(...)");
                                if (typeSubstitution3M2772j3.mo2508e(type6) == null) {
                                    starProjectionImpl4 = new StarProjectionImpl2(typeParameterDescriptor3);
                                }
                            }
                        } else {
                            Intrinsics.m19856c(type);
                            if (TypeUtils2.m4669e(type)) {
                                if (set == null) {
                                    z10 = false;
                                } else {
                                    z10 = false;
                                }
                                if (starProjectionImpl4 != null) {
                                    starProjectionImpl4 = new StarProjectionImpl2(typeParameterDescriptor3);
                                } else {
                                    starProjectionImpl4 = new StarProjectionImpl2(typeParameterDescriptor3);
                                }
                            }
                        }
                        arrayList3.add(starProjectionImpl4);
                    }
                    kotlinType5M2760f = TypeSubstitution4.m2760f(kotlinType4, arrayList3, null, 2, null);
                }
            }
            KotlinType2 kotlinType2M2775n = substitutor.m2775n(TypeWithEnhancement4.m2827b(kotlinType5M2760f, kotlinType5Mo2526M0), Variance.OUT_VARIANCE);
            Intrinsics.m19858e(kotlinType2M2775n, "safeSubstitute(...)");
            return kotlinType2M2775n;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: I7.k0$b */
    /* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final TypeParameterDescriptor f2314a;

        /* JADX INFO: renamed from: b */
        public final ErasureTypeAttributes f2315b;

        public b(TypeParameterDescriptor typeParameter, ErasureTypeAttributes typeAttr) {
            Intrinsics.m19859f(typeParameter, "typeParameter");
            Intrinsics.m19859f(typeAttr, "typeAttr");
            this.f2314a = typeParameter;
            this.f2315b = typeAttr;
        }

        /* JADX INFO: renamed from: a */
        public final ErasureTypeAttributes m2736a() {
            return this.f2315b;
        }

        /* JADX INFO: renamed from: b */
        public final TypeParameterDescriptor m2737b() {
            return this.f2314a;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.m19854a(bVar.f2314a, this.f2314a) && Intrinsics.m19854a(bVar.f2315b, this.f2315b);
        }

        public int hashCode() {
            int iHashCode = this.f2314a.hashCode();
            return iHashCode + (iHashCode * 31) + this.f2315b.hashCode();
        }

        public String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.f2314a + ", typeAttr=" + this.f2315b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }

    /* JADX INFO: renamed from: I7.k0$c */
    /* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
    public static final class c extends Lambda implements InterfaceC0107a<ErrorType> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ErrorType invoke() {
            return ErrorUtils.m3455d(ErrorTypeKind.CANNOT_COMPUTE_ERASED_BOUND, TypeParameterUpperBoundEraser.this.toString());
        }
    }

    /* JADX INFO: renamed from: I7.k0$d */
    /* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
    public static final class d extends Lambda implements Function1<b, KotlinType2> {
        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(b bVar) {
            return TypeParameterUpperBoundEraser.this.m2732d(bVar.m2737b(), bVar.m2736a());
        }
    }

    public TypeParameterUpperBoundEraser(ErasureProjectionComputer projectionComputer, TypeParameterErasureOptions options) {
        Intrinsics.m19859f(projectionComputer, "projectionComputer");
        Intrinsics.m19859f(options, "options");
        this.f2309a = projectionComputer;
        this.f2310b = options;
        LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("Type parameter upper bound erasure results");
        this.f2311c = lockBasedStorageManager;
        this.f2312d = LazyJVM.m21605a(new c());
        storage3<b, KotlinType2> storage3VarMo2308g = lockBasedStorageManager.mo2308g(new d());
        Intrinsics.m19858e(storage3VarMo2308g, "createMemoizedFunction(...)");
        this.f2313e = storage3VarMo2308g;
    }

    /* JADX INFO: renamed from: b */
    public final KotlinType2 m2730b(ErasureTypeAttributes erasureTypeAttributes) {
        KotlinType2 kotlinType2M4689y;
        KotlinType4 kotlinType4Mo2833a = erasureTypeAttributes.mo2833a();
        return (kotlinType4Mo2833a == null || (kotlinType2M4689y = TypeUtils2.m4689y(kotlinType4Mo2833a)) == null) ? m2733e() : kotlinType2M4689y;
    }

    /* JADX INFO: renamed from: c */
    public final KotlinType2 m2731c(TypeParameterDescriptor typeParameter, ErasureTypeAttributes typeAttr) {
        Intrinsics.m19859f(typeParameter, "typeParameter");
        Intrinsics.m19859f(typeAttr, "typeAttr");
        KotlinType2 kotlinType2Invoke = this.f2313e.invoke(new b(typeParameter, typeAttr));
        Intrinsics.m19858e(kotlinType2Invoke, "invoke(...)");
        return kotlinType2Invoke;
    }

    /* JADX INFO: renamed from: d */
    public final KotlinType2 m2732d(TypeParameterDescriptor typeParameterDescriptor, ErasureTypeAttributes erasureTypeAttributes) {
        TypeProjection typeProjectionMo2832a;
        Set<TypeParameterDescriptor> setMo2835c = erasureTypeAttributes.mo2835c();
        if (setMo2835c != null && setMo2835c.contains(typeParameterDescriptor.mo3423a())) {
            return m2730b(erasureTypeAttributes);
        }
        KotlinType4 kotlinType4Mo1936r = typeParameterDescriptor.mo1936r();
        Intrinsics.m19858e(kotlinType4Mo1936r, "getDefaultType(...)");
        Set<TypeParameterDescriptor> setM4671g = TypeUtils2.m4671g(kotlinType4Mo1936r, setMo2835c);
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(setM4671g, 10)), 16));
        for (TypeParameterDescriptor typeParameterDescriptor2 : setM4671g) {
            if (setMo2835c == null || !setMo2835c.contains(typeParameterDescriptor2)) {
                typeProjectionMo2832a = this.f2309a.mo2832a(typeParameterDescriptor2, erasureTypeAttributes, this, m2731c(typeParameterDescriptor2, erasureTypeAttributes.mo2836d(typeParameterDescriptor)));
            } else {
                typeProjectionMo2832a = TypeUtils.m2815t(typeParameterDescriptor2, erasureTypeAttributes);
                Intrinsics.m19858e(typeProjectionMo2832a, "makeStarProjection(...)");
            }
            Tuples tuplesM21624a = Tuples3.m21624a(typeParameterDescriptor2.mo1811h(), typeProjectionMo2832a);
            linkedHashMap.put(tuplesM21624a.m21610c(), tuplesM21624a.m21611d());
        }
        TypeSubstitutor typeSubstitutorM2767g = TypeSubstitutor.m2767g(TypeSubstitution2.a.m2716e(TypeSubstitution2.f2300c, linkedHashMap, false, 2, null));
        Intrinsics.m19858e(typeSubstitutorM2767g, "create(...)");
        List<KotlinType2> upperBounds = typeParameterDescriptor.getUpperBounds();
        Intrinsics.m19858e(upperBounds, "getUpperBounds(...)");
        Set<KotlinType2> setM2734f = m2734f(typeSubstitutorM2767g, upperBounds, erasureTypeAttributes);
        if (!(!setM2734f.isEmpty())) {
            return m2730b(erasureTypeAttributes);
        }
        if (!this.f2310b.m2725a()) {
            if (setM2734f.size() == 1) {
                return (KotlinType2) _Collections.m21886L0(setM2734f);
            }
            throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds".toString());
        }
        List listM21902Z0 = _Collections.m21902Z0(setM2734f);
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM21902Z0, 10));
        Iterator it = listM21902Z0.iterator();
        while (it.hasNext()) {
            arrayList.add(((KotlinType2) it.next()).mo2526M0());
        }
        return IntersectionType.m3043a(arrayList);
    }

    /* JADX INFO: renamed from: e */
    public final ErrorType m2733e() {
        return (ErrorType) this.f2312d.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final Set<KotlinType2> m2734f(TypeSubstitutor typeSubstitutor, List<? extends KotlinType2> list, ErasureTypeAttributes erasureTypeAttributes) {
        Set setM22027b = SetsJVM.m22027b();
        for (KotlinType2 kotlinType2 : list) {
            ClassifierDescriptor classifierDescriptorMo1837q = kotlinType2.mo2485J0().mo1837q();
            if (classifierDescriptorMo1837q instanceof ClassDescriptor) {
                setM22027b.add(f2308f.m2735a(kotlinType2, typeSubstitutor, erasureTypeAttributes.mo2835c(), this.f2310b.m2726b()));
            } else if (classifierDescriptorMo1837q instanceof TypeParameterDescriptor) {
                Set<TypeParameterDescriptor> setMo2835c = erasureTypeAttributes.mo2835c();
                if (setMo2835c == null || !setMo2835c.contains(classifierDescriptorMo1837q)) {
                    List<KotlinType2> upperBounds = ((TypeParameterDescriptor) classifierDescriptorMo1837q).getUpperBounds();
                    Intrinsics.m19858e(upperBounds, "getUpperBounds(...)");
                    setM22027b.addAll(m2734f(typeSubstitutor, upperBounds, erasureTypeAttributes));
                } else {
                    setM22027b.add(m2730b(erasureTypeAttributes));
                }
            }
            if (!this.f2310b.m2725a()) {
                break;
            }
        }
        return SetsJVM.m22026a(setM22027b);
    }

    public /* synthetic */ TypeParameterUpperBoundEraser(ErasureProjectionComputer erasureProjectionComputer, TypeParameterErasureOptions typeParameterErasureOptions, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(erasureProjectionComputer, (i9 & 2) != 0 ? new TypeParameterErasureOptions(false, false) : typeParameterErasureOptions);
    }
}
