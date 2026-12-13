package p009A8;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import p019B8.IntersectionType;
import p029C8.ErrorType;
import p029C8.ErrorTypeKind;
import p029C8.ErrorUtils;
import p059F8.TypeUtils2;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.TypeParameterDescriptor;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7.SetsJVM;
import p334f7._Collections;
import p488t7.InterfaceC10177a;
import p552z7._Ranges;
import p553z8.LockBasedStorageManager;
import p553z8.storage3;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: A8.k0, reason: use source file name */
/* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeParameterUpperBoundEraser {

    /* JADX INFO: renamed from: f */
    public static final a f391f = new a(null);

    /* JADX INFO: renamed from: a */
    public final ErasureProjectionComputer f392a;

    /* JADX INFO: renamed from: b */
    public final TypeParameterErasureOptions f393b;

    /* JADX INFO: renamed from: c */
    public final LockBasedStorageManager f394c;

    /* JADX INFO: renamed from: d */
    public final Lazy5 f395d;

    /* JADX INFO: renamed from: e */
    public final storage3<b, KotlinType2> f396e;

    /* JADX INFO: renamed from: A8.k0$a */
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
        public final KotlinType2 m508a(KotlinType2 kotlinType2, TypeSubstitutor substitutor, Set<? extends TypeParameterDescriptor> set, boolean z9) {
            KotlinType5 kotlinType5M533f;
            boolean z10;
            KotlinType2 type;
            boolean z11;
            KotlinType2 type2;
            boolean z12;
            KotlinType2 type3;
            Intrinsics3.m34267g(kotlinType2, "<this>");
            Intrinsics3.m34267g(substitutor, "substitutor");
            KotlinType5 kotlinType5Mo296M0 = kotlinType2.mo296M0();
            if (kotlinType5Mo296M0 instanceof KotlinType) {
                KotlinType kotlinType = (KotlinType) kotlinType5Mo296M0;
                KotlinType4 kotlinType4M256R0 = kotlinType.m256R0();
                if (!kotlinType4M256R0.mo253J0().getParameters().isEmpty() && kotlinType4M256R0.mo253J0().mo290r() != null) {
                    List<TypeParameterDescriptor> parameters = kotlinType4M256R0.mo253J0().getParameters();
                    Intrinsics3.m34266f(parameters, "getParameters(...)");
                    ArrayList arrayList = new ArrayList(Iterables2.m28635x(parameters, 10));
                    for (TypeParameterDescriptor typeParameterDescriptor : parameters) {
                        TypeProjection starProjectionImpl2 = (TypeProjection) _Collections.m28217o0(kotlinType2.mo251H0(), typeParameterDescriptor.mo6909f());
                        if (!z9 || starProjectionImpl2 == null || (type3 = starProjectionImpl2.getType()) == null) {
                            if (set == null && set.contains(typeParameterDescriptor)) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (starProjectionImpl2 != null || z12) {
                                starProjectionImpl2 = new StarProjectionImpl2(typeParameterDescriptor);
                            } else {
                                TypeSubstitution3 typeSubstitution3M545j = substitutor.m545j();
                                KotlinType2 type4 = starProjectionImpl2.getType();
                                Intrinsics3.m34266f(type4, "getType(...)");
                                if (typeSubstitution3M545j.mo276e(type4) == null) {
                                    starProjectionImpl2 = new StarProjectionImpl2(typeParameterDescriptor);
                                }
                            }
                        } else {
                            Intrinsics3.m34264d(type3);
                            if (TypeUtils2.m3298e(type3)) {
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
                    kotlinType4M256R0 = TypeSubstitution4.m533f(kotlinType4M256R0, arrayList, null, 2, null);
                }
                KotlinType4 kotlinType4M257S0 = kotlinType.m257S0();
                if (!kotlinType4M257S0.mo253J0().getParameters().isEmpty() && kotlinType4M257S0.mo253J0().mo290r() != null) {
                    List<TypeParameterDescriptor> parameters2 = kotlinType4M257S0.mo253J0().getParameters();
                    Intrinsics3.m34266f(parameters2, "getParameters(...)");
                    ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(parameters2, 10));
                    for (TypeParameterDescriptor typeParameterDescriptor2 : parameters2) {
                        TypeProjection starProjectionImpl3 = (TypeProjection) _Collections.m28217o0(kotlinType2.mo251H0(), typeParameterDescriptor2.mo6909f());
                        if (!z9 || starProjectionImpl3 == null || (type2 = starProjectionImpl3.getType()) == null) {
                            if (set == null && set.contains(typeParameterDescriptor2)) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (starProjectionImpl3 != null || z11) {
                                starProjectionImpl3 = new StarProjectionImpl2(typeParameterDescriptor2);
                            } else {
                                TypeSubstitution3 typeSubstitution3M545j2 = substitutor.m545j();
                                KotlinType2 type5 = starProjectionImpl3.getType();
                                Intrinsics3.m34266f(type5, "getType(...)");
                                if (typeSubstitution3M545j2.mo276e(type5) == null) {
                                    starProjectionImpl3 = new StarProjectionImpl2(typeParameterDescriptor2);
                                }
                            }
                        } else {
                            Intrinsics3.m34264d(type2);
                            if (TypeUtils2.m3298e(type2)) {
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
                    kotlinType4M257S0 = TypeSubstitution4.m533f(kotlinType4M257S0, arrayList2, null, 2, null);
                }
                kotlinType5M533f = KotlinTypeFactory.m299d(kotlinType4M256R0, kotlinType4M257S0);
            } else {
                if (!(kotlinType5Mo296M0 instanceof KotlinType4)) {
                    throw new NoWhenBranchMatchedException();
                }
                KotlinType4 kotlinType4 = (KotlinType4) kotlinType5Mo296M0;
                if (kotlinType4.mo253J0().getParameters().isEmpty() || kotlinType4.mo253J0().mo290r() == null) {
                    kotlinType5M533f = kotlinType4;
                } else {
                    List<TypeParameterDescriptor> parameters3 = kotlinType4.mo253J0().getParameters();
                    Intrinsics3.m34266f(parameters3, "getParameters(...)");
                    ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(parameters3, 10));
                    for (TypeParameterDescriptor typeParameterDescriptor3 : parameters3) {
                        TypeProjection starProjectionImpl4 = (TypeProjection) _Collections.m28217o0(kotlinType2.mo251H0(), typeParameterDescriptor3.mo6909f());
                        if (!z9 || starProjectionImpl4 == null || (type = starProjectionImpl4.getType()) == null) {
                            if (set == null && set.contains(typeParameterDescriptor3)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (starProjectionImpl4 != null || z10) {
                                starProjectionImpl4 = new StarProjectionImpl2(typeParameterDescriptor3);
                            } else {
                                TypeSubstitution3 typeSubstitution3M545j3 = substitutor.m545j();
                                KotlinType2 type6 = starProjectionImpl4.getType();
                                Intrinsics3.m34266f(type6, "getType(...)");
                                if (typeSubstitution3M545j3.mo276e(type6) == null) {
                                    starProjectionImpl4 = new StarProjectionImpl2(typeParameterDescriptor3);
                                }
                            }
                        } else {
                            Intrinsics3.m34264d(type);
                            if (TypeUtils2.m3298e(type)) {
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
                    kotlinType5M533f = TypeSubstitution4.m533f(kotlinType4, arrayList3, null, 2, null);
                }
            }
            KotlinType2 kotlinType2M548n = substitutor.m548n(TypeWithEnhancement4.m600b(kotlinType5M533f, kotlinType5Mo296M0), Variance.OUT_VARIANCE);
            Intrinsics3.m34266f(kotlinType2M548n, "safeSubstitute(...)");
            return kotlinType2M548n;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: A8.k0$b */
    /* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final TypeParameterDescriptor f397a;

        /* JADX INFO: renamed from: b */
        public final ErasureTypeAttributes f398b;

        public b(TypeParameterDescriptor typeParameter, ErasureTypeAttributes typeAttr) {
            Intrinsics3.m34267g(typeParameter, "typeParameter");
            Intrinsics3.m34267g(typeAttr, "typeAttr");
            this.f397a = typeParameter;
            this.f398b = typeAttr;
        }

        /* JADX INFO: renamed from: a */
        public final ErasureTypeAttributes m509a() {
            return this.f398b;
        }

        /* JADX INFO: renamed from: b */
        public final TypeParameterDescriptor m510b() {
            return this.f397a;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics3.m34262b(bVar.f397a, this.f397a) && Intrinsics3.m34262b(bVar.f398b, this.f398b);
        }

        public int hashCode() {
            int iHashCode = this.f397a.hashCode();
            return iHashCode + (iHashCode * 31) + this.f398b.hashCode();
        }

        public String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.f397a + ", typeAttr=" + this.f398b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }

    /* JADX INFO: renamed from: A8.k0$c */
    /* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
    public static final class c extends Lambda implements InterfaceC10177a<ErrorType> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ErrorType invoke() {
            return ErrorUtils.m1470d(ErrorTypeKind.CANNOT_COMPUTE_ERASED_BOUND, TypeParameterUpperBoundEraser.this.toString());
        }
    }

    /* JADX INFO: renamed from: A8.k0$d */
    /* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
    public static final class d extends Lambda implements Function1<b, KotlinType2> {
        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(b bVar) {
            return TypeParameterUpperBoundEraser.this.m505d(bVar.m510b(), bVar.m509a());
        }
    }

    public TypeParameterUpperBoundEraser(ErasureProjectionComputer projectionComputer, TypeParameterErasureOptions options) {
        Intrinsics3.m34267g(projectionComputer, "projectionComputer");
        Intrinsics3.m34267g(options, "options");
        this.f392a = projectionComputer;
        this.f393b = options;
        LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("Type parameter upper bound erasure results");
        this.f394c = lockBasedStorageManager;
        this.f395d = LazyJVM.m27662b(new c());
        storage3<b, KotlinType2> storage3VarMo40851h = lockBasedStorageManager.mo40851h(new d());
        Intrinsics3.m34266f(storage3VarMo40851h, "createMemoizedFunction(...)");
        this.f396e = storage3VarMo40851h;
    }

    /* JADX INFO: renamed from: b */
    public final KotlinType2 m503b(ErasureTypeAttributes erasureTypeAttributes) {
        KotlinType2 kotlinType2M3318y;
        KotlinType4 kotlinType4Mo606a = erasureTypeAttributes.mo606a();
        return (kotlinType4Mo606a == null || (kotlinType2M3318y = TypeUtils2.m3318y(kotlinType4Mo606a)) == null) ? m506e() : kotlinType2M3318y;
    }

    /* JADX INFO: renamed from: c */
    public final KotlinType2 m504c(TypeParameterDescriptor typeParameter, ErasureTypeAttributes typeAttr) {
        Intrinsics3.m34267g(typeParameter, "typeParameter");
        Intrinsics3.m34267g(typeAttr, "typeAttr");
        KotlinType2 kotlinType2Invoke = this.f396e.invoke(new b(typeParameter, typeAttr));
        Intrinsics3.m34266f(kotlinType2Invoke, "invoke(...)");
        return kotlinType2Invoke;
    }

    /* JADX INFO: renamed from: d */
    public final KotlinType2 m505d(TypeParameterDescriptor typeParameterDescriptor, ErasureTypeAttributes erasureTypeAttributes) {
        TypeProjection typeProjectionMo605a;
        Set<TypeParameterDescriptor> setMo608c = erasureTypeAttributes.mo608c();
        if (setMo608c != null && setMo608c.contains(typeParameterDescriptor.mo1426a())) {
            return m503b(erasureTypeAttributes);
        }
        KotlinType4 kotlinType4Mo6912r = typeParameterDescriptor.mo6912r();
        Intrinsics3.m34266f(kotlinType4Mo6912r, "getDefaultType(...)");
        Set<TypeParameterDescriptor> setM3300g = TypeUtils2.m3300g(kotlinType4Mo6912r, setMo608c);
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(setM3300g, 10)), 16));
        for (TypeParameterDescriptor typeParameterDescriptor2 : setM3300g) {
            if (setMo608c == null || !setMo608c.contains(typeParameterDescriptor2)) {
                typeProjectionMo605a = this.f392a.mo605a(typeParameterDescriptor2, erasureTypeAttributes, this, m504c(typeParameterDescriptor2, erasureTypeAttributes.mo609d(typeParameterDescriptor)));
            } else {
                typeProjectionMo605a = TypeUtils.m588t(typeParameterDescriptor2, erasureTypeAttributes);
                Intrinsics3.m34266f(typeProjectionMo605a, "makeStarProjection(...)");
            }
            Tuples tuplesM27680a = Tuples3.m27680a(typeParameterDescriptor2.mo4437h(), typeProjectionMo605a);
            linkedHashMap.put(tuplesM27680a.m27666c(), tuplesM27680a.m27667d());
        }
        TypeSubstitutor typeSubstitutorM540g = TypeSubstitutor.m540g(TypeSubstitution2.a.m489e(TypeSubstitution2.f383c, linkedHashMap, false, 2, null));
        Intrinsics3.m34266f(typeSubstitutorM540g, "create(...)");
        List<KotlinType2> upperBounds = typeParameterDescriptor.getUpperBounds();
        Intrinsics3.m34266f(upperBounds, "getUpperBounds(...)");
        Set<KotlinType2> setM507f = m507f(typeSubstitutorM540g, upperBounds, erasureTypeAttributes);
        if (!(!setM507f.isEmpty())) {
            return m503b(erasureTypeAttributes);
        }
        if (!this.f393b.m498a()) {
            if (setM507f.size() == 1) {
                return (KotlinType2) _Collections.m28178L0(setM507f);
            }
            throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds".toString());
        }
        List listM28194Z0 = _Collections.m28194Z0(setM507f);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28194Z0, 10));
        Iterator it = listM28194Z0.iterator();
        while (it.hasNext()) {
            arrayList.add(((KotlinType2) it.next()).mo296M0());
        }
        return IntersectionType.m857a(arrayList);
    }

    /* JADX INFO: renamed from: e */
    public final ErrorType m506e() {
        return (ErrorType) this.f395d.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final Set<KotlinType2> m507f(TypeSubstitutor typeSubstitutor, List<? extends KotlinType2> list, ErasureTypeAttributes erasureTypeAttributes) {
        Set setM28319b = SetsJVM.m28319b();
        for (KotlinType2 kotlinType2 : list) {
            ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
            if (classifierDescriptorMo290r instanceof ClassDescriptor) {
                setM28319b.add(f391f.m508a(kotlinType2, typeSubstitutor, erasureTypeAttributes.mo608c(), this.f393b.m499b()));
            } else if (classifierDescriptorMo290r instanceof TypeParameterDescriptor) {
                Set<TypeParameterDescriptor> setMo608c = erasureTypeAttributes.mo608c();
                if (setMo608c == null || !setMo608c.contains(classifierDescriptorMo290r)) {
                    List<KotlinType2> upperBounds = ((TypeParameterDescriptor) classifierDescriptorMo290r).getUpperBounds();
                    Intrinsics3.m34266f(upperBounds, "getUpperBounds(...)");
                    setM28319b.addAll(m507f(typeSubstitutor, upperBounds, erasureTypeAttributes));
                } else {
                    setM28319b.add(m503b(erasureTypeAttributes));
                }
            }
            if (!this.f393b.m498a()) {
                break;
            }
        }
        return SetsJVM.m28318a(setM28319b);
    }

    public /* synthetic */ TypeParameterUpperBoundEraser(ErasureProjectionComputer erasureProjectionComputer, TypeParameterErasureOptions typeParameterErasureOptions, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(erasureProjectionComputer, (i10 & 2) != 0 ? new TypeParameterErasureOptions(false, false) : typeParameterErasureOptions);
    }
}
