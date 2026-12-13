package p080I7;

import java.util.List;
import p098K7.ErrorType;
import p169S6.Annotations3;
import p169S6.Annotations6;
import p376m6.NoWhenBranchMatchedException;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.p0, reason: use source file name */
/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeSubstitution4 {
    /* JADX INFO: renamed from: a */
    public static final KotlinType4 m2755a(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        KotlinType5 kotlinType5Mo2526M0 = kotlinType2.mo2526M0();
        KotlinType4 kotlinType4 = kotlinType5Mo2526M0 instanceof KotlinType4 ? (KotlinType4) kotlinType5Mo2526M0 : null;
        if (kotlinType4 != null) {
            return kotlinType4;
        }
        throw new IllegalStateException(("This is should be simple type: " + kotlinType2).toString());
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinType2 m2756b(KotlinType2 kotlinType2, List<? extends TypeProjection> newArguments, Annotations3 newAnnotations) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        Intrinsics.m19859f(newArguments, "newArguments");
        Intrinsics.m19859f(newAnnotations, "newAnnotations");
        return m2759e(kotlinType2, newArguments, newAnnotations, null, 4, null);
    }

    /* JADX INFO: renamed from: c */
    public static final KotlinType2 m2757c(KotlinType2 kotlinType2, List<? extends TypeProjection> newArguments, Annotations3 newAnnotations, List<? extends TypeProjection> newArgumentsForUpperBound) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        Intrinsics.m19859f(newArguments, "newArguments");
        Intrinsics.m19859f(newAnnotations, "newAnnotations");
        Intrinsics.m19859f(newArgumentsForUpperBound, "newArgumentsForUpperBound");
        if ((newArguments.isEmpty() || newArguments == kotlinType2.mo2483H0()) && newAnnotations == kotlinType2.getAnnotations()) {
            return kotlinType2;
        }
        TypeAttributes2 typeAttributes2Mo2484I0 = kotlinType2.mo2484I0();
        if ((newAnnotations instanceof Annotations6) && newAnnotations.isEmpty()) {
            newAnnotations = Annotations3.f5341b.m6144b();
        }
        TypeAttributes2 typeAttributes2M2643a = TypeAttributes3.m2643a(typeAttributes2Mo2484I0, newAnnotations);
        KotlinType5 kotlinType5Mo2526M0 = kotlinType2.mo2526M0();
        if (kotlinType5Mo2526M0 instanceof KotlinType) {
            KotlinType kotlinType = (KotlinType) kotlinType5Mo2526M0;
            return KotlinTypeFactory.m2529d(m2758d(kotlinType.m2488R0(), newArguments, typeAttributes2M2643a), m2758d(kotlinType.m2489S0(), newArgumentsForUpperBound, typeAttributes2M2643a));
        }
        if (kotlinType5Mo2526M0 instanceof KotlinType4) {
            return m2758d((KotlinType4) kotlinType5Mo2526M0, newArguments, typeAttributes2M2643a);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: d */
    public static final KotlinType4 m2758d(KotlinType4 kotlinType4, List<? extends TypeProjection> newArguments, TypeAttributes2 newAttributes) {
        Intrinsics.m19859f(kotlinType4, "<this>");
        Intrinsics.m19859f(newArguments, "newArguments");
        Intrinsics.m19859f(newAttributes, "newAttributes");
        if (newArguments.isEmpty() && newAttributes == kotlinType4.mo2484I0()) {
            return kotlinType4;
        }
        if (newArguments.isEmpty()) {
            return kotlinType4.mo2495P0(newAttributes);
        }
        return kotlinType4 instanceof ErrorType ? ((ErrorType) kotlinType4).m3450V0(newArguments) : KotlinTypeFactory.m2534j(newAttributes, kotlinType4.mo2485J0(), newArguments, kotlinType4.mo2486K0(), null, 16, null);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ KotlinType2 m2759e(KotlinType2 kotlinType2, List list, Annotations3 annotations3, List list2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            list = kotlinType2.mo2483H0();
        }
        if ((i9 & 2) != 0) {
            annotations3 = kotlinType2.getAnnotations();
        }
        if ((i9 & 4) != 0) {
            list2 = list;
        }
        return m2757c(kotlinType2, list, annotations3, list2);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ KotlinType4 m2760f(KotlinType4 kotlinType4, List list, TypeAttributes2 typeAttributes2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            list = kotlinType4.mo2483H0();
        }
        if ((i9 & 2) != 0) {
            typeAttributes2 = kotlinType4.mo2484I0();
        }
        return m2758d(kotlinType4, list, typeAttributes2);
    }
}
