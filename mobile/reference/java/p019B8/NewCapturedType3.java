package p019B8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.KotlinType5;
import p009A8.KotlinTypeFactory;
import p009A8.TypeProjection;
import p009A8.TypeSubstitution2;
import p009A8.TypeSubstitutor;
import p009A8.Variance;
import p049E8.EnumC0504b;
import p059F8.TypeUtils2;
import p098J7.TypeParameterDescriptor;
import p323e7.Tuples;
import p334f7.Iterables2;
import p334f7._Collections;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: B8.k, reason: use source file name */
/* JADX INFO: compiled from: NewCapturedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class NewCapturedType3 {
    /* JADX INFO: renamed from: a */
    public static final List<TypeProjection> m886a(KotlinType5 kotlinType5, EnumC0504b enumC0504b) {
        if (kotlinType5.mo251H0().size() != kotlinType5.mo253J0().getParameters().size()) {
            return null;
        }
        List<TypeProjection> listMo251H0 = kotlinType5.mo251H0();
        if (!(listMo251H0 instanceof Collection) || !listMo251H0.isEmpty()) {
            Iterator<T> it = listMo251H0.iterator();
            while (it.hasNext()) {
                if (((TypeProjection) it.next()).mo344a() != Variance.INVARIANT) {
                    List<TypeParameterDescriptor> parameters = kotlinType5.mo253J0().getParameters();
                    Intrinsics3.m34266f(parameters, "getParameters(...)");
                    List<Tuples> listM28210h1 = _Collections.m28210h1(listMo251H0, parameters);
                    ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28210h1, 10));
                    for (Tuples tuples : listM28210h1) {
                        TypeProjection typeProjectionM3294a = (TypeProjection) tuples.m27664a();
                        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) tuples.m27665b();
                        if (typeProjectionM3294a.mo344a() != Variance.INVARIANT) {
                            KotlinType5 kotlinType5Mo296M0 = (typeProjectionM3294a.mo345b() || typeProjectionM3294a.mo344a() != Variance.IN_VARIANCE) ? null : typeProjectionM3294a.getType().mo296M0();
                            Intrinsics3.m34264d(typeParameterDescriptor);
                            typeProjectionM3294a = TypeUtils2.m3294a(new NewCapturedType(enumC0504b, kotlinType5Mo296M0, typeProjectionM3294a, typeParameterDescriptor));
                        }
                        arrayList.add(typeProjectionM3294a);
                    }
                    TypeSubstitutor typeSubstitutorM517c = TypeSubstitution2.f383c.m491b(kotlinType5.mo253J0(), arrayList).m517c();
                    int size = listMo251H0.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        TypeProjection typeProjection = listMo251H0.get(i10);
                        TypeProjection typeProjection2 = (TypeProjection) arrayList.get(i10);
                        if (typeProjection.mo344a() != Variance.INVARIANT) {
                            List<KotlinType2> upperBounds = kotlinType5.mo253J0().getParameters().get(i10).getUpperBounds();
                            Intrinsics3.m34266f(upperBounds, "getUpperBounds(...)");
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<T> it2 = upperBounds.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(KotlinTypePreparator.a.f561a.mo485a(typeSubstitutorM517c.m548n((KotlinType2) it2.next(), Variance.INVARIANT).mo296M0()));
                            }
                            if (!typeProjection.mo345b() && typeProjection.mo344a() == Variance.OUT_VARIANCE) {
                                arrayList2.add(KotlinTypePreparator.a.f561a.mo485a(typeProjection.getType().mo296M0()));
                            }
                            KotlinType2 type = typeProjection2.getType();
                            Intrinsics3.m34265e(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                            ((NewCapturedType) type).mo253J0().m884f(arrayList2);
                        }
                    }
                    return arrayList;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinType4 m887b(KotlinType4 type, EnumC0504b status) {
        Intrinsics3.m34267g(type, "type");
        Intrinsics3.m34267g(status, "status");
        List<TypeProjection> listM886a = m886a(type, status);
        if (listM886a != null) {
            return m888c(type, listM886a);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final KotlinType4 m888c(KotlinType5 kotlinType5, List<? extends TypeProjection> list) {
        return KotlinTypeFactory.m304j(kotlinType5.mo252I0(), kotlinType5.mo253J0(), list, kotlinType5.mo254K0(), null, 16, null);
    }
}
