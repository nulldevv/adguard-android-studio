package p337i7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p080I7.KotlinType;
import p080I7.KotlinType2;
import p080I7.KotlinType3;
import p080I7.KotlinType4;
import p080I7.KotlinType5;
import p080I7.KotlinTypeFactory;
import p080I7.RawType;
import p080I7.SpecialTypes2;
import p080I7.TypeAttributes2;
import p080I7.TypeAttributes3;
import p080I7.TypeConstructor;
import p080I7.TypeProjection;
import p080I7.TypeUtils;
import p080I7.TypeWithEnhancement4;
import p080I7.Variance;
import p080I7.flexibleTypes2;
import p125N7.TypeUtils2;
import p160R6.ClassifierDescriptor;
import p160R6.TypeParameterDescriptor;
import p169S6.Annotations3;
import p287d7.context5;
import p307f7.RawType2;
import p376m6.NoWhenBranchMatchedException;
import p386n6.Collections5;
import p386n6.Iterables2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i7.d, reason: use source file name */
/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeEnhancement3 {

    /* JADX INFO: renamed from: a */
    public final context5 f13952a;

    /* JADX INFO: renamed from: i7.d$a */
    /* JADX INFO: compiled from: typeEnhancement.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final KotlinType2 f13953a;

        /* JADX INFO: renamed from: b */
        public final int f13954b;

        public a(KotlinType2 kotlinType2, int i9) {
            this.f13953a = kotlinType2;
            this.f13954b = i9;
        }

        /* JADX INFO: renamed from: a */
        public final int m15688a() {
            return this.f13954b;
        }

        /* JADX INFO: renamed from: b */
        public final KotlinType2 m15689b() {
            return this.f13953a;
        }
    }

    /* JADX INFO: renamed from: i7.d$b */
    /* JADX INFO: compiled from: typeEnhancement.kt */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final KotlinType4 f13955a;

        /* JADX INFO: renamed from: b */
        public final int f13956b;

        /* JADX INFO: renamed from: c */
        public final boolean f13957c;

        public b(KotlinType4 kotlinType4, int i9, boolean z9) {
            this.f13955a = kotlinType4;
            this.f13956b = i9;
            this.f13957c = z9;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m15690a() {
            return this.f13957c;
        }

        /* JADX INFO: renamed from: b */
        public final int m15691b() {
            return this.f13956b;
        }

        /* JADX INFO: renamed from: c */
        public final KotlinType4 m15692c() {
            return this.f13955a;
        }
    }

    public typeEnhancement3(context5 javaResolverSettings) {
        Intrinsics.m19859f(javaResolverSettings, "javaResolverSettings");
        this.f13952a = javaResolverSettings;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ b m15683c(typeEnhancement3 typeenhancement3, KotlinType4 kotlinType4, Function1 function1, int i9, TypeComponentPosition typeComponentPosition, boolean z9, boolean z10, int i10, Object obj) {
        return typeenhancement3.m15685b(kotlinType4, function1, i9, typeComponentPosition, (i10 & 8) != 0 ? false : z9, (i10 & 16) != 0 ? false : z10);
    }

    /* JADX INFO: renamed from: a */
    public final KotlinType2 m15684a(KotlinType2 kotlinType2, Function1<? super Integer, typeQualifiers> qualifiers, boolean z9) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        Intrinsics.m19859f(qualifiers, "qualifiers");
        return m15686d(kotlinType2.mo2526M0(), qualifiers, 0, z9).m15689b();
    }

    /* JADX INFO: renamed from: b */
    public final b m15685b(KotlinType4 kotlinType4, Function1<? super Integer, typeQualifiers> function1, int i9, TypeComponentPosition typeComponentPosition, boolean z9, boolean z10) {
        TypeConstructor typeConstructorMo2485J0;
        boolean z11;
        a aVar;
        TypeProjection typeProjectionM2814s;
        Function1<? super Integer, typeQualifiers> function2 = function1;
        boolean zM15768a = TypeComponentPosition2.m15768a(typeComponentPosition);
        boolean z12 = (z10 && z9) ? false : true;
        KotlinType2 kotlinType2 = null;
        if (!zM15768a && kotlinType4.mo2483H0().isEmpty()) {
            return new b(null, 1, false);
        }
        ClassifierDescriptor classifierDescriptorMo1839w = kotlinType4.mo2485J0().mo1839w();
        if (classifierDescriptorMo1839w == null) {
            return new b(null, 1, false);
        }
        typeQualifiers typequalifiersInvoke = function2.invoke(Integer.valueOf(i9));
        ClassifierDescriptor classifierDescriptorM15775f = typeEnhancement5.m15775f(classifierDescriptorMo1839w, typequalifiersInvoke, typeComponentPosition);
        Boolean boolM15777h = typeEnhancement5.m15777h(typequalifiersInvoke, typeComponentPosition);
        if (classifierDescriptorM15775f == null || (typeConstructorMo2485J0 = classifierDescriptorM15775f.mo1811h()) == null) {
            typeConstructorMo2485J0 = kotlinType4.mo2485J0();
        }
        TypeConstructor typeConstructor = typeConstructorMo2485J0;
        Intrinsics.m19856c(typeConstructor);
        int iM15688a = i9 + 1;
        List<TypeProjection> listMo2483H0 = kotlinType4.mo2483H0();
        List<TypeParameterDescriptor> parameters = typeConstructor.getParameters();
        Intrinsics.m19858e(parameters, "getParameters(...)");
        Iterator<T> it = listMo2483H0.iterator();
        Iterator<T> it2 = parameters.iterator();
        ArrayList arrayList = new ArrayList(Math.min(Iterables2.m22336x(listMo2483H0, 10), Iterables2.m22336x(parameters, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) it2.next();
            TypeProjection typeProjection = (TypeProjection) next;
            if (z12) {
                z11 = z12;
                if (!typeProjection.mo2575b()) {
                    aVar = m15686d(typeProjection.getType().mo2526M0(), function2, iM15688a, z10);
                } else if (function2.invoke(Integer.valueOf(iM15688a)).m15696d() == typeQualifiers3.FORCE_FLEXIBILITY) {
                    KotlinType5 kotlinType5Mo2526M0 = typeProjection.getType().mo2526M0();
                    aVar = new a(KotlinTypeFactory.m2529d(flexibleTypes2.m2505c(kotlinType5Mo2526M0).mo2493N0(false), flexibleTypes2.m2506d(kotlinType5Mo2526M0).mo2493N0(true)), 1);
                } else {
                    aVar = new a(null, 1);
                }
            } else {
                z11 = z12;
                aVar = new a(kotlinType2, 0);
            }
            iM15688a += aVar.m15688a();
            if (aVar.m15689b() != null) {
                KotlinType2 kotlinType2M15689b = aVar.m15689b();
                Variance varianceMo2574a = typeProjection.mo2574a();
                Intrinsics.m19858e(varianceMo2574a, "getProjectionKind(...)");
                typeProjectionM2814s = TypeUtils2.m4670f(kotlinType2M15689b, varianceMo2574a, typeParameterDescriptor);
            } else if (classifierDescriptorM15775f == null || typeProjection.mo2575b()) {
                typeProjectionM2814s = classifierDescriptorM15775f != null ? TypeUtils.m2814s(typeParameterDescriptor) : null;
            } else {
                KotlinType2 type = typeProjection.getType();
                Intrinsics.m19858e(type, "getType(...)");
                Variance varianceMo2574a2 = typeProjection.mo2574a();
                Intrinsics.m19858e(varianceMo2574a2, "getProjectionKind(...)");
                typeProjectionM2814s = TypeUtils2.m4670f(type, varianceMo2574a2, typeParameterDescriptor);
            }
            arrayList.add(typeProjectionM2814s);
            function2 = function1;
            z12 = z11;
            kotlinType2 = null;
        }
        int i10 = iM15688a - i9;
        if (classifierDescriptorM15775f == null && boolM15777h == null) {
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (((TypeProjection) it3.next()) == null);
            }
            return new b(null, i10, false);
        }
        Annotations3 annotations = kotlinType4.getAnnotations();
        typeEnhancement2 typeenhancement2 = typeEnhancement5.f14027b;
        if (classifierDescriptorM15775f == null) {
            typeenhancement2 = null;
        }
        boolean z13 = false;
        TypeAttributes2 typeAttributes2M2644b = TypeAttributes3.m2644b(typeEnhancement5.m15774e(Collections5.m22330r(annotations, typeenhancement2, boolM15777h != null ? typeEnhancement5.m15776g() : null)));
        List<TypeProjection> listMo2483H1 = kotlinType4.mo2483H0();
        Iterator it4 = arrayList.iterator();
        Iterator<T> it5 = listMo2483H1.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(Iterables2.m22336x(arrayList, 10), Iterables2.m22336x(listMo2483H1, 10)));
        while (it4.hasNext() && it5.hasNext()) {
            Object next2 = it4.next();
            TypeProjection typeProjection2 = (TypeProjection) it5.next();
            TypeProjection typeProjection3 = (TypeProjection) next2;
            if (typeProjection3 != null) {
                typeProjection2 = typeProjection3;
            }
            arrayList2.add(typeProjection2);
        }
        KotlinType4 kotlinType4M2534j = KotlinTypeFactory.m2534j(typeAttributes2M2644b, typeConstructor, arrayList2, boolM15777h != null ? boolM15777h.booleanValue() : kotlinType4.mo2486K0(), null, 16, null);
        if (typequalifiersInvoke.m15694b()) {
            kotlinType4M2534j = m15687e(kotlinType4M2534j);
        }
        if (boolM15777h != null && typequalifiersInvoke.m15697e()) {
            z13 = true;
        }
        return new b(kotlinType4M2534j, i10, z13);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0098  */
    /* JADX INFO: renamed from: d */
    public final a m15686d(KotlinType5 kotlinType5, Function1<? super Integer, typeQualifiers> function1, int i9, boolean z9) {
        KotlinType2 kotlinType2M15692c;
        KotlinType2 kotlinType2M2829d = null;
        if (KotlinType3.m2544a(kotlinType5)) {
            return new a(null, 1);
        }
        if (!(kotlinType5 instanceof KotlinType)) {
            if (!(kotlinType5 instanceof KotlinType4)) {
                throw new NoWhenBranchMatchedException();
            }
            b bVarM15683c = m15683c(this, (KotlinType4) kotlinType5, function1, i9, TypeComponentPosition.INFLEXIBLE, false, z9, 8, null);
            return new a(bVarM15683c.m15690a() ? TypeWithEnhancement4.m2829d(kotlinType5, bVarM15683c.m15692c()) : bVarM15683c.m15692c(), bVarM15683c.m15691b());
        }
        boolean z10 = kotlinType5 instanceof RawType;
        KotlinType kotlinType = (KotlinType) kotlinType5;
        b bVarM15685b = m15685b(kotlinType.m2488R0(), function1, i9, TypeComponentPosition.FLEXIBLE_LOWER, z10, z9);
        b bVarM15685b2 = m15685b(kotlinType.m2489S0(), function1, i9, TypeComponentPosition.FLEXIBLE_UPPER, z10, z9);
        bVarM15685b.m15691b();
        bVarM15685b2.m15691b();
        if (bVarM15685b.m15692c() != null || bVarM15685b2.m15692c() != null) {
            if (bVarM15685b.m15690a() || bVarM15685b2.m15690a()) {
                KotlinType4 kotlinType4M15692c = bVarM15685b2.m15692c();
                if (kotlinType4M15692c == null) {
                    kotlinType2M15692c = bVarM15685b.m15692c();
                    Intrinsics.m19856c(kotlinType2M15692c);
                } else {
                    KotlinType4 kotlinType4M15692c2 = bVarM15685b.m15692c();
                    if (kotlinType4M15692c2 == null) {
                        kotlinType4M15692c2 = kotlinType4M15692c;
                    }
                    kotlinType2M15692c = KotlinTypeFactory.m2529d(kotlinType4M15692c2, kotlinType4M15692c);
                    if (kotlinType2M15692c == null) {
                        kotlinType2M15692c = bVarM15685b.m15692c();
                        Intrinsics.m19856c(kotlinType2M15692c);
                    }
                }
                kotlinType2M2829d = TypeWithEnhancement4.m2829d(kotlinType5, kotlinType2M15692c);
            } else if (z10) {
                KotlinType4 kotlinType4M15692c3 = bVarM15685b.m15692c();
                if (kotlinType4M15692c3 == null) {
                    kotlinType4M15692c3 = kotlinType.m2488R0();
                }
                KotlinType4 kotlinType4M15692c4 = bVarM15685b2.m15692c();
                if (kotlinType4M15692c4 == null) {
                    kotlinType4M15692c4 = kotlinType.m2489S0();
                }
                kotlinType2M2829d = new RawType2(kotlinType4M15692c3, kotlinType4M15692c4);
            } else {
                KotlinType4 kotlinType4M15692c5 = bVarM15685b.m15692c();
                if (kotlinType4M15692c5 == null) {
                    kotlinType4M15692c5 = kotlinType.m2488R0();
                }
                KotlinType4 kotlinType4M15692c6 = bVarM15685b2.m15692c();
                if (kotlinType4M15692c6 == null) {
                    kotlinType4M15692c6 = kotlinType.m2489S0();
                }
                kotlinType2M2829d = KotlinTypeFactory.m2529d(kotlinType4M15692c5, kotlinType4M15692c6);
            }
        }
        return new a(kotlinType2M2829d, bVarM15685b.m15691b());
    }

    /* JADX INFO: renamed from: e */
    public final KotlinType4 m15687e(KotlinType4 kotlinType4) {
        return this.f13952a.mo14400a() ? SpecialTypes2.m2570h(kotlinType4, true) : new typeEnhancement4(kotlinType4);
    }
}
