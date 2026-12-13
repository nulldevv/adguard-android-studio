package p089J7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.KotlinType5;
import p080I7.KotlinTypeFactory;
import p080I7.TypeProjection;
import p080I7.TypeSubstitution2;
import p080I7.TypeSubstitutor;
import p080I7.Variance;
import p116M7.EnumC0993b;
import p125N7.TypeUtils2;
import p160R6.TypeParameterDescriptor;
import p376m6.Tuples;
import p386n6.Iterables2;
import p386n6._Collections;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J7.k, reason: use source file name */
/* JADX INFO: compiled from: NewCapturedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class NewCapturedType3 {
    /* JADX INFO: renamed from: a */
    public static final List<TypeProjection> m3072a(KotlinType5 kotlinType5, EnumC0993b enumC0993b) {
        if (kotlinType5.mo2483H0().size() != kotlinType5.mo2485J0().getParameters().size()) {
            return null;
        }
        List<TypeProjection> listMo2483H0 = kotlinType5.mo2483H0();
        if (!(listMo2483H0 instanceof Collection) || !listMo2483H0.isEmpty()) {
            Iterator<T> it = listMo2483H0.iterator();
            while (it.hasNext()) {
                if (((TypeProjection) it.next()).mo2574a() != Variance.INVARIANT) {
                    List<TypeParameterDescriptor> parameters = kotlinType5.mo2485J0().getParameters();
                    Intrinsics.m19858e(parameters, "getParameters(...)");
                    List<Tuples> listM21918h1 = _Collections.m21918h1(listMo2483H0, parameters);
                    ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM21918h1, 10));
                    for (Tuples tuples : listM21918h1) {
                        TypeProjection typeProjectionM4665a = (TypeProjection) tuples.m21608a();
                        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) tuples.m21609b();
                        if (typeProjectionM4665a.mo2574a() != Variance.INVARIANT) {
                            KotlinType5 kotlinType5Mo2526M0 = (typeProjectionM4665a.mo2575b() || typeProjectionM4665a.mo2574a() != Variance.IN_VARIANCE) ? null : typeProjectionM4665a.getType().mo2526M0();
                            Intrinsics.m19856c(typeParameterDescriptor);
                            typeProjectionM4665a = TypeUtils2.m4665a(new NewCapturedType(enumC0993b, kotlinType5Mo2526M0, typeProjectionM4665a, typeParameterDescriptor));
                        }
                        arrayList.add(typeProjectionM4665a);
                    }
                    TypeSubstitutor typeSubstitutorM2744c = TypeSubstitution2.f2300c.m2718b(kotlinType5.mo2485J0(), arrayList).m2744c();
                    int size = listMo2483H0.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        TypeProjection typeProjection = listMo2483H0.get(i9);
                        TypeProjection typeProjection2 = (TypeProjection) arrayList.get(i9);
                        if (typeProjection.mo2574a() != Variance.INVARIANT) {
                            List<KotlinType2> upperBounds = kotlinType5.mo2485J0().getParameters().get(i9).getUpperBounds();
                            Intrinsics.m19858e(upperBounds, "getUpperBounds(...)");
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<T> it2 = upperBounds.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(KotlinTypePreparator.a.f2459a.mo2712a(typeSubstitutorM2744c.m2775n((KotlinType2) it2.next(), Variance.INVARIANT).mo2526M0()));
                            }
                            if (!typeProjection.mo2575b() && typeProjection.mo2574a() == Variance.OUT_VARIANCE) {
                                arrayList2.add(KotlinTypePreparator.a.f2459a.mo2712a(typeProjection.getType().mo2526M0()));
                            }
                            KotlinType2 type = typeProjection2.getType();
                            Intrinsics.m19857d(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                            ((NewCapturedType) type).mo2485J0().m3070f(arrayList2);
                        }
                    }
                    return arrayList;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinType4 m3073b(KotlinType4 type, EnumC0993b status) {
        Intrinsics.m19859f(type, "type");
        Intrinsics.m19859f(status, "status");
        List<TypeProjection> listM3072a = m3072a(type, status);
        if (listM3072a != null) {
            return m3074c(type, listM3072a);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final KotlinType4 m3074c(KotlinType5 kotlinType5, List<? extends TypeProjection> list) {
        return KotlinTypeFactory.m2534j(kotlinType5.mo2484I0(), kotlinType5.mo2485J0(), list, kotlinType5.mo2486K0(), null, 16, null);
    }
}
