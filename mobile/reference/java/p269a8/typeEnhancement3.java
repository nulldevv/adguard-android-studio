package p269a8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType;
import p009A8.KotlinType2;
import p009A8.KotlinType3;
import p009A8.KotlinType4;
import p009A8.KotlinType5;
import p009A8.KotlinTypeFactory;
import p009A8.RawType;
import p009A8.SpecialTypes2;
import p009A8.TypeAttributes2;
import p009A8.TypeAttributes3;
import p009A8.TypeConstructor;
import p009A8.TypeProjection;
import p009A8.TypeUtils;
import p009A8.TypeWithEnhancement4;
import p009A8.Variance;
import p009A8.flexibleTypes2;
import p059F8.TypeUtils2;
import p098J7.ClassifierDescriptor;
import p098J7.TypeParameterDescriptor;
import p108K7.Annotations3;
import p218V7.context3;
import p238X7.RawType2;
import p323e7.NoWhenBranchMatchedException;
import p334f7.Collections4;
import p334f7.Iterables2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: a8.d, reason: use source file name */
/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeEnhancement3 {

    /* JADX INFO: renamed from: a */
    public final context3 f12945a;

    /* JADX INFO: renamed from: a8.d$a */
    /* JADX INFO: compiled from: typeEnhancement.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final KotlinType2 f12946a;

        /* JADX INFO: renamed from: b */
        public final int f12947b;

        public a(KotlinType2 kotlinType2, int i10) {
            this.f12946a = kotlinType2;
            this.f12947b = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m14453a() {
            return this.f12947b;
        }

        /* JADX INFO: renamed from: b */
        public final KotlinType2 m14454b() {
            return this.f12946a;
        }
    }

    /* JADX INFO: renamed from: a8.d$b */
    /* JADX INFO: compiled from: typeEnhancement.kt */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final KotlinType4 f12948a;

        /* JADX INFO: renamed from: b */
        public final int f12949b;

        /* JADX INFO: renamed from: c */
        public final boolean f12950c;

        public b(KotlinType4 kotlinType4, int i10, boolean z9) {
            this.f12948a = kotlinType4;
            this.f12949b = i10;
            this.f12950c = z9;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m14455a() {
            return this.f12950c;
        }

        /* JADX INFO: renamed from: b */
        public final int m14456b() {
            return this.f12949b;
        }

        /* JADX INFO: renamed from: c */
        public final KotlinType4 m14457c() {
            return this.f12948a;
        }
    }

    public typeEnhancement3(context3 javaResolverSettings) {
        Intrinsics3.m34267g(javaResolverSettings, "javaResolverSettings");
        this.f12945a = javaResolverSettings;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ b m14448c(typeEnhancement3 typeenhancement3, KotlinType4 kotlinType4, Function1 function1, int i10, TypeComponentPosition typeComponentPosition, boolean z9, boolean z10, int i11, Object obj) {
        return typeenhancement3.m14450b(kotlinType4, function1, i10, typeComponentPosition, (i11 & 8) != 0 ? false : z9, (i11 & 16) != 0 ? false : z10);
    }

    /* JADX INFO: renamed from: a */
    public final KotlinType2 m14449a(KotlinType2 kotlinType2, Function1<? super Integer, typeQualifiers> qualifiers, boolean z9) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        Intrinsics3.m34267g(qualifiers, "qualifiers");
        return m14451d(kotlinType2.mo296M0(), qualifiers, 0, z9).m14454b();
    }

    /* JADX INFO: renamed from: b */
    public final b m14450b(KotlinType4 kotlinType4, Function1<? super Integer, typeQualifiers> function1, int i10, TypeComponentPosition typeComponentPosition, boolean z9, boolean z10) {
        TypeConstructor typeConstructorMo253J0;
        boolean z11;
        a aVar;
        TypeProjection typeProjectionM587s;
        Function1<? super Integer, typeQualifiers> function2 = function1;
        boolean zM14533a = TypeComponentPosition2.m14533a(typeComponentPosition);
        boolean z12 = (z10 && z9) ? false : true;
        KotlinType2 kotlinType2 = null;
        if (!zM14533a && kotlinType4.mo251H0().isEmpty()) {
            return new b(null, 1, false);
        }
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType4.mo253J0().mo290r();
        if (classifierDescriptorMo290r == null) {
            return new b(null, 1, false);
        }
        typeQualifiers typequalifiersInvoke = function2.invoke(Integer.valueOf(i10));
        ClassifierDescriptor classifierDescriptorM14540f = typeEnhancement5.m14540f(classifierDescriptorMo290r, typequalifiersInvoke, typeComponentPosition);
        Boolean boolM14542h = typeEnhancement5.m14542h(typequalifiersInvoke, typeComponentPosition);
        if (classifierDescriptorM14540f == null || (typeConstructorMo253J0 = classifierDescriptorM14540f.mo4437h()) == null) {
            typeConstructorMo253J0 = kotlinType4.mo253J0();
        }
        TypeConstructor typeConstructor = typeConstructorMo253J0;
        Intrinsics3.m34264d(typeConstructor);
        int iM14453a = i10 + 1;
        List<TypeProjection> listMo251H0 = kotlinType4.mo251H0();
        List<TypeParameterDescriptor> parameters = typeConstructor.getParameters();
        Intrinsics3.m34266f(parameters, "getParameters(...)");
        Iterator<T> it = listMo251H0.iterator();
        Iterator<T> it2 = parameters.iterator();
        ArrayList arrayList = new ArrayList(Math.min(Iterables2.m28635x(listMo251H0, 10), Iterables2.m28635x(parameters, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) it2.next();
            TypeProjection typeProjection = (TypeProjection) next;
            if (z12) {
                z11 = z12;
                if (!typeProjection.mo345b()) {
                    aVar = m14451d(typeProjection.getType().mo296M0(), function2, iM14453a, z10);
                } else if (function2.invoke(Integer.valueOf(iM14453a)).m14461d() == typeQualifiers3.FORCE_FLEXIBILITY) {
                    KotlinType5 kotlinType5Mo296M0 = typeProjection.getType().mo296M0();
                    aVar = new a(KotlinTypeFactory.m299d(flexibleTypes2.m273c(kotlinType5Mo296M0).mo262N0(false), flexibleTypes2.m274d(kotlinType5Mo296M0).mo262N0(true)), 1);
                } else {
                    aVar = new a(null, 1);
                }
            } else {
                z11 = z12;
                aVar = new a(kotlinType2, 0);
            }
            iM14453a += aVar.m14453a();
            if (aVar.m14454b() != null) {
                KotlinType2 kotlinType2M14454b = aVar.m14454b();
                Variance varianceMo344a = typeProjection.mo344a();
                Intrinsics3.m34266f(varianceMo344a, "getProjectionKind(...)");
                typeProjectionM587s = TypeUtils2.m3299f(kotlinType2M14454b, varianceMo344a, typeParameterDescriptor);
            } else if (classifierDescriptorM14540f == null || typeProjection.mo345b()) {
                typeProjectionM587s = classifierDescriptorM14540f != null ? TypeUtils.m587s(typeParameterDescriptor) : null;
            } else {
                KotlinType2 type = typeProjection.getType();
                Intrinsics3.m34266f(type, "getType(...)");
                Variance varianceMo344a2 = typeProjection.mo344a();
                Intrinsics3.m34266f(varianceMo344a2, "getProjectionKind(...)");
                typeProjectionM587s = TypeUtils2.m3299f(type, varianceMo344a2, typeParameterDescriptor);
            }
            arrayList.add(typeProjectionM587s);
            function2 = function1;
            z12 = z11;
            kotlinType2 = null;
        }
        int i11 = iM14453a - i10;
        if (classifierDescriptorM14540f == null && boolM14542h == null) {
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (((TypeProjection) it3.next()) == null);
            }
            return new b(null, i11, false);
        }
        Annotations3 annotations = kotlinType4.getAnnotations();
        typeEnhancement2 typeenhancement2 = typeEnhancement5.f13020b;
        if (classifierDescriptorM14540f == null) {
            typeenhancement2 = null;
        }
        boolean z13 = false;
        TypeAttributes2 typeAttributes2M415b = TypeAttributes3.m415b(typeEnhancement5.m14539e(Collections4.m28629r(annotations, typeenhancement2, boolM14542h != null ? typeEnhancement5.m14541g() : null)));
        List<TypeProjection> listMo251H1 = kotlinType4.mo251H0();
        Iterator it4 = arrayList.iterator();
        Iterator<T> it5 = listMo251H1.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(Iterables2.m28635x(arrayList, 10), Iterables2.m28635x(listMo251H1, 10)));
        while (it4.hasNext() && it5.hasNext()) {
            Object next2 = it4.next();
            TypeProjection typeProjection2 = (TypeProjection) it5.next();
            TypeProjection typeProjection3 = (TypeProjection) next2;
            if (typeProjection3 != null) {
                typeProjection2 = typeProjection3;
            }
            arrayList2.add(typeProjection2);
        }
        KotlinType4 kotlinType4M304j = KotlinTypeFactory.m304j(typeAttributes2M415b, typeConstructor, arrayList2, boolM14542h != null ? boolM14542h.booleanValue() : kotlinType4.mo254K0(), null, 16, null);
        if (typequalifiersInvoke.m14459b()) {
            kotlinType4M304j = m14452e(kotlinType4M304j);
        }
        if (boolM14542h != null && typequalifiersInvoke.m14462e()) {
            z13 = true;
        }
        return new b(kotlinType4M304j, i11, z13);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0098  */
    /* JADX INFO: renamed from: d */
    public final a m14451d(KotlinType5 kotlinType5, Function1<? super Integer, typeQualifiers> function1, int i10, boolean z9) {
        KotlinType2 kotlinType2M14457c;
        KotlinType2 kotlinType2M602d = null;
        if (KotlinType3.m314a(kotlinType5)) {
            return new a(null, 1);
        }
        if (!(kotlinType5 instanceof KotlinType)) {
            if (!(kotlinType5 instanceof KotlinType4)) {
                throw new NoWhenBranchMatchedException();
            }
            b bVarM14448c = m14448c(this, (KotlinType4) kotlinType5, function1, i10, TypeComponentPosition.INFLEXIBLE, false, z9, 8, null);
            return new a(bVarM14448c.m14455a() ? TypeWithEnhancement4.m602d(kotlinType5, bVarM14448c.m14457c()) : bVarM14448c.m14457c(), bVarM14448c.m14456b());
        }
        boolean z10 = kotlinType5 instanceof RawType;
        KotlinType kotlinType = (KotlinType) kotlinType5;
        b bVarM14450b = m14450b(kotlinType.m256R0(), function1, i10, TypeComponentPosition.FLEXIBLE_LOWER, z10, z9);
        b bVarM14450b2 = m14450b(kotlinType.m257S0(), function1, i10, TypeComponentPosition.FLEXIBLE_UPPER, z10, z9);
        bVarM14450b.m14456b();
        bVarM14450b2.m14456b();
        if (bVarM14450b.m14457c() != null || bVarM14450b2.m14457c() != null) {
            if (bVarM14450b.m14455a() || bVarM14450b2.m14455a()) {
                KotlinType4 kotlinType4M14457c = bVarM14450b2.m14457c();
                if (kotlinType4M14457c == null) {
                    kotlinType2M14457c = bVarM14450b.m14457c();
                    Intrinsics3.m34264d(kotlinType2M14457c);
                } else {
                    KotlinType4 kotlinType4M14457c2 = bVarM14450b.m14457c();
                    if (kotlinType4M14457c2 == null) {
                        kotlinType4M14457c2 = kotlinType4M14457c;
                    }
                    kotlinType2M14457c = KotlinTypeFactory.m299d(kotlinType4M14457c2, kotlinType4M14457c);
                    if (kotlinType2M14457c == null) {
                        kotlinType2M14457c = bVarM14450b.m14457c();
                        Intrinsics3.m34264d(kotlinType2M14457c);
                    }
                }
                kotlinType2M602d = TypeWithEnhancement4.m602d(kotlinType5, kotlinType2M14457c);
            } else if (z10) {
                KotlinType4 kotlinType4M14457c3 = bVarM14450b.m14457c();
                if (kotlinType4M14457c3 == null) {
                    kotlinType4M14457c3 = kotlinType.m256R0();
                }
                KotlinType4 kotlinType4M14457c4 = bVarM14450b2.m14457c();
                if (kotlinType4M14457c4 == null) {
                    kotlinType4M14457c4 = kotlinType.m257S0();
                }
                kotlinType2M602d = new RawType2(kotlinType4M14457c3, kotlinType4M14457c4);
            } else {
                KotlinType4 kotlinType4M14457c5 = bVarM14450b.m14457c();
                if (kotlinType4M14457c5 == null) {
                    kotlinType4M14457c5 = kotlinType.m256R0();
                }
                KotlinType4 kotlinType4M14457c6 = bVarM14450b2.m14457c();
                if (kotlinType4M14457c6 == null) {
                    kotlinType4M14457c6 = kotlinType.m257S0();
                }
                kotlinType2M602d = KotlinTypeFactory.m299d(kotlinType4M14457c5, kotlinType4M14457c6);
            }
        }
        return new a(kotlinType2M602d, bVarM14450b.m14456b());
    }

    /* JADX INFO: renamed from: e */
    public final KotlinType4 m14452e(KotlinType4 kotlinType4) {
        return this.f12945a.mo12740a() ? SpecialTypes2.m340h(kotlinType4, true) : new typeEnhancement4(kotlinType4);
    }
}
