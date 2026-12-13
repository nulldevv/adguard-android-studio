package p080I7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p089J7.NewCapturedType;
import p386n6.Iterables2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.T, reason: use source file name */
/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SpecialTypes2 {
    /* JADX INFO: renamed from: a */
    public static final SpecialTypes3 m2563a(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        KotlinType5 kotlinType5Mo2526M0 = kotlinType2.mo2526M0();
        if (kotlinType5Mo2526M0 instanceof SpecialTypes3) {
            return (SpecialTypes3) kotlinType5Mo2526M0;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinType4 m2564b(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        SpecialTypes3 specialTypes3M2563a = m2563a(kotlinType2);
        if (specialTypes3M2563a != null) {
            return specialTypes3M2563a.m2605V0();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m2565c(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        return kotlinType2.mo2526M0() instanceof SpecialTypes4;
    }

    /* JADX INFO: renamed from: d */
    public static final IntersectionTypeConstructor m2566d(IntersectionTypeConstructor intersectionTypeConstructor) {
        KotlinType2 kotlinType2;
        Collection<KotlinType2> collectionMo2520o = intersectionTypeConstructor.mo2520o();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(collectionMo2520o, 10));
        Iterator<T> it = collectionMo2520o.iterator();
        boolean z9 = false;
        while (true) {
            kotlinType2 = null;
            if (!it.hasNext()) {
                break;
            }
            KotlinType2 kotlinType2M2568f = (KotlinType2) it.next();
            if (TypeUtils.m2807l(kotlinType2M2568f)) {
                kotlinType2M2568f = m2568f(kotlinType2M2568f.mo2526M0(), false, 1, null);
                z9 = true;
            }
            arrayList.add(kotlinType2M2568f);
        }
        if (!z9) {
            return null;
        }
        KotlinType2 kotlinType2M2515e = intersectionTypeConstructor.m2515e();
        if (kotlinType2M2515e != null) {
            if (TypeUtils.m2807l(kotlinType2M2515e)) {
                kotlinType2M2515e = m2568f(kotlinType2M2515e.mo2526M0(), false, 1, null);
            }
            kotlinType2 = kotlinType2M2515e;
        }
        return new IntersectionTypeConstructor(arrayList).m2518i(kotlinType2);
    }

    /* JADX INFO: renamed from: e */
    public static final KotlinType5 m2567e(KotlinType5 kotlinType5, boolean z9) {
        Intrinsics.m19859f(kotlinType5, "<this>");
        SpecialTypes4 specialTypes4M2751c = SpecialTypes4.a.m2751c(SpecialTypes4.f2328k, kotlinType5, z9, false, 4, null);
        if (specialTypes4M2751c != null) {
            return specialTypes4M2751c;
        }
        KotlinType4 kotlinType4M2569g = m2569g(kotlinType5);
        return kotlinType4M2569g != null ? kotlinType4M2569g : kotlinType5.mo2493N0(false);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ KotlinType5 m2568f(KotlinType5 kotlinType5, boolean z9, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            z9 = false;
        }
        return m2567e(kotlinType5, z9);
    }

    /* JADX INFO: renamed from: g */
    public static final KotlinType4 m2569g(KotlinType2 kotlinType2) {
        IntersectionTypeConstructor intersectionTypeConstructorM2566d;
        TypeConstructor typeConstructorMo2485J0 = kotlinType2.mo2485J0();
        IntersectionTypeConstructor intersectionTypeConstructor = typeConstructorMo2485J0 instanceof IntersectionTypeConstructor ? (IntersectionTypeConstructor) typeConstructorMo2485J0 : null;
        if (intersectionTypeConstructor == null || (intersectionTypeConstructorM2566d = m2566d(intersectionTypeConstructor)) == null) {
            return null;
        }
        return intersectionTypeConstructorM2566d.m2514d();
    }

    /* JADX INFO: renamed from: h */
    public static final KotlinType4 m2570h(KotlinType4 kotlinType4, boolean z9) {
        Intrinsics.m19859f(kotlinType4, "<this>");
        SpecialTypes4 specialTypes4M2751c = SpecialTypes4.a.m2751c(SpecialTypes4.f2328k, kotlinType4, z9, false, 4, null);
        if (specialTypes4M2751c != null) {
            return specialTypes4M2751c;
        }
        KotlinType4 kotlinType4M2569g = m2569g(kotlinType4);
        return kotlinType4M2569g == null ? kotlinType4.mo2493N0(false) : kotlinType4M2569g;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ KotlinType4 m2571i(KotlinType4 kotlinType4, boolean z9, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            z9 = false;
        }
        return m2570h(kotlinType4, z9);
    }

    /* JADX INFO: renamed from: j */
    public static final KotlinType4 m2572j(KotlinType4 kotlinType4, KotlinType4 abbreviatedType) {
        Intrinsics.m19859f(kotlinType4, "<this>");
        Intrinsics.m19859f(abbreviatedType, "abbreviatedType");
        return KotlinType3.m2544a(kotlinType4) ? kotlinType4 : new SpecialTypes3(kotlinType4, abbreviatedType);
    }

    /* JADX INFO: renamed from: k */
    public static final NewCapturedType m2573k(NewCapturedType newCapturedType) {
        Intrinsics.m19859f(newCapturedType, "<this>");
        return new NewCapturedType(newCapturedType.m3060S0(), newCapturedType.mo2485J0(), newCapturedType.m3062U0(), newCapturedType.mo2484I0(), newCapturedType.mo2486K0(), true);
    }
}
