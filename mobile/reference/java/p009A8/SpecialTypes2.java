package p009A8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p019B8.NewCapturedType;
import p334f7.Iterables2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.T, reason: use source file name */
/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SpecialTypes2 {
    /* JADX INFO: renamed from: a */
    public static final SpecialTypes3 m333a(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        KotlinType5 kotlinType5Mo296M0 = kotlinType2.mo296M0();
        if (kotlinType5Mo296M0 instanceof SpecialTypes3) {
            return (SpecialTypes3) kotlinType5Mo296M0;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinType4 m334b(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        SpecialTypes3 specialTypes3M333a = m333a(kotlinType2);
        if (specialTypes3M333a != null) {
            return specialTypes3M333a.m375V0();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m335c(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        return kotlinType2.mo296M0() instanceof SpecialTypes4;
    }

    /* JADX INFO: renamed from: d */
    public static final IntersectionTypeConstructor m336d(IntersectionTypeConstructor intersectionTypeConstructor) {
        KotlinType2 kotlinType2;
        Collection<KotlinType2> collectionMo288p = intersectionTypeConstructor.mo288p();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(collectionMo288p, 10));
        Iterator<T> it = collectionMo288p.iterator();
        boolean z9 = false;
        while (true) {
            kotlinType2 = null;
            if (!it.hasNext()) {
                break;
            }
            KotlinType2 kotlinType2M338f = (KotlinType2) it.next();
            if (TypeUtils.m580l(kotlinType2M338f)) {
                kotlinType2M338f = m338f(kotlinType2M338f.mo296M0(), false, 1, null);
                z9 = true;
            }
            arrayList.add(kotlinType2M338f);
        }
        if (!z9) {
            return null;
        }
        KotlinType2 kotlinType2M283e = intersectionTypeConstructor.m283e();
        if (kotlinType2M283e != null) {
            if (TypeUtils.m580l(kotlinType2M283e)) {
                kotlinType2M283e = m338f(kotlinType2M283e.mo296M0(), false, 1, null);
            }
            kotlinType2 = kotlinType2M283e;
        }
        return new IntersectionTypeConstructor(arrayList).m286i(kotlinType2);
    }

    /* JADX INFO: renamed from: e */
    public static final KotlinType5 m337e(KotlinType5 kotlinType5, boolean z9) {
        Intrinsics3.m34267g(kotlinType5, "<this>");
        SpecialTypes4 specialTypes4M524c = SpecialTypes4.a.m524c(SpecialTypes4.f411k, kotlinType5, z9, false, 4, null);
        if (specialTypes4M524c != null) {
            return specialTypes4M524c;
        }
        KotlinType4 kotlinType4M339g = m339g(kotlinType5);
        return kotlinType4M339g != null ? kotlinType4M339g : kotlinType5.mo262N0(false);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ KotlinType5 m338f(KotlinType5 kotlinType5, boolean z9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z9 = false;
        }
        return m337e(kotlinType5, z9);
    }

    /* JADX INFO: renamed from: g */
    public static final KotlinType4 m339g(KotlinType2 kotlinType2) {
        IntersectionTypeConstructor intersectionTypeConstructorM336d;
        TypeConstructor typeConstructorMo253J0 = kotlinType2.mo253J0();
        IntersectionTypeConstructor intersectionTypeConstructor = typeConstructorMo253J0 instanceof IntersectionTypeConstructor ? (IntersectionTypeConstructor) typeConstructorMo253J0 : null;
        if (intersectionTypeConstructor == null || (intersectionTypeConstructorM336d = m336d(intersectionTypeConstructor)) == null) {
            return null;
        }
        return intersectionTypeConstructorM336d.m282d();
    }

    /* JADX INFO: renamed from: h */
    public static final KotlinType4 m340h(KotlinType4 kotlinType4, boolean z9) {
        Intrinsics3.m34267g(kotlinType4, "<this>");
        SpecialTypes4 specialTypes4M524c = SpecialTypes4.a.m524c(SpecialTypes4.f411k, kotlinType4, z9, false, 4, null);
        if (specialTypes4M524c != null) {
            return specialTypes4M524c;
        }
        KotlinType4 kotlinType4M339g = m339g(kotlinType4);
        return kotlinType4M339g == null ? kotlinType4.mo262N0(false) : kotlinType4M339g;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ KotlinType4 m341i(KotlinType4 kotlinType4, boolean z9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z9 = false;
        }
        return m340h(kotlinType4, z9);
    }

    /* JADX INFO: renamed from: j */
    public static final KotlinType4 m342j(KotlinType4 kotlinType4, KotlinType4 abbreviatedType) {
        Intrinsics3.m34267g(kotlinType4, "<this>");
        Intrinsics3.m34267g(abbreviatedType, "abbreviatedType");
        return KotlinType3.m314a(kotlinType4) ? kotlinType4 : new SpecialTypes3(kotlinType4, abbreviatedType);
    }

    /* JADX INFO: renamed from: k */
    public static final NewCapturedType m343k(NewCapturedType newCapturedType) {
        Intrinsics3.m34267g(newCapturedType, "<this>");
        return new NewCapturedType(newCapturedType.m874S0(), newCapturedType.mo253J0(), newCapturedType.m876U0(), newCapturedType.mo252I0(), newCapturedType.mo254K0(), true);
    }
}
