package p009A8;

import java.util.List;
import p029C8.ErrorType;
import p108K7.Annotations3;
import p108K7.Annotations6;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.p0, reason: use source file name */
/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeSubstitution4 {
    /* JADX INFO: renamed from: a */
    public static final KotlinType4 m528a(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        KotlinType5 kotlinType5Mo296M0 = kotlinType2.mo296M0();
        KotlinType4 kotlinType4 = kotlinType5Mo296M0 instanceof KotlinType4 ? (KotlinType4) kotlinType5Mo296M0 : null;
        if (kotlinType4 != null) {
            return kotlinType4;
        }
        throw new IllegalStateException(("This is should be simple type: " + kotlinType2).toString());
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinType2 m529b(KotlinType2 kotlinType2, List<? extends TypeProjection> newArguments, Annotations3 newAnnotations) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        Intrinsics3.m34267g(newArguments, "newArguments");
        Intrinsics3.m34267g(newAnnotations, "newAnnotations");
        return m532e(kotlinType2, newArguments, newAnnotations, null, 4, null);
    }

    /* JADX INFO: renamed from: c */
    public static final KotlinType2 m530c(KotlinType2 kotlinType2, List<? extends TypeProjection> newArguments, Annotations3 newAnnotations, List<? extends TypeProjection> newArgumentsForUpperBound) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        Intrinsics3.m34267g(newArguments, "newArguments");
        Intrinsics3.m34267g(newAnnotations, "newAnnotations");
        Intrinsics3.m34267g(newArgumentsForUpperBound, "newArgumentsForUpperBound");
        if ((newArguments.isEmpty() || newArguments == kotlinType2.mo251H0()) && newAnnotations == kotlinType2.getAnnotations()) {
            return kotlinType2;
        }
        TypeAttributes2 typeAttributes2Mo252I0 = kotlinType2.mo252I0();
        if ((newAnnotations instanceof Annotations6) && newAnnotations.isEmpty()) {
            newAnnotations = Annotations3.f6132a.m7218b();
        }
        TypeAttributes2 typeAttributes2M414a = TypeAttributes3.m414a(typeAttributes2Mo252I0, newAnnotations);
        KotlinType5 kotlinType5Mo296M0 = kotlinType2.mo296M0();
        if (kotlinType5Mo296M0 instanceof KotlinType) {
            KotlinType kotlinType = (KotlinType) kotlinType5Mo296M0;
            return KotlinTypeFactory.m299d(m531d(kotlinType.m256R0(), newArguments, typeAttributes2M414a), m531d(kotlinType.m257S0(), newArgumentsForUpperBound, typeAttributes2M414a));
        }
        if (kotlinType5Mo296M0 instanceof KotlinType4) {
            return m531d((KotlinType4) kotlinType5Mo296M0, newArguments, typeAttributes2M414a);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: d */
    public static final KotlinType4 m531d(KotlinType4 kotlinType4, List<? extends TypeProjection> newArguments, TypeAttributes2 newAttributes) {
        Intrinsics3.m34267g(kotlinType4, "<this>");
        Intrinsics3.m34267g(newArguments, "newArguments");
        Intrinsics3.m34267g(newAttributes, "newAttributes");
        if (newArguments.isEmpty() && newAttributes == kotlinType4.mo252I0()) {
            return kotlinType4;
        }
        if (newArguments.isEmpty()) {
            return kotlinType4.mo264P0(newAttributes);
        }
        return kotlinType4 instanceof ErrorType ? ((ErrorType) kotlinType4).m1465V0(newArguments) : KotlinTypeFactory.m304j(newAttributes, kotlinType4.mo253J0(), newArguments, kotlinType4.mo254K0(), null, 16, null);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ KotlinType2 m532e(KotlinType2 kotlinType2, List list, Annotations3 annotations3, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = kotlinType2.mo251H0();
        }
        if ((i10 & 2) != 0) {
            annotations3 = kotlinType2.getAnnotations();
        }
        if ((i10 & 4) != 0) {
            list2 = list;
        }
        return m530c(kotlinType2, list, annotations3, list2);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ KotlinType4 m533f(KotlinType4 kotlinType4, List list, TypeAttributes2 typeAttributes2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = kotlinType4.mo251H0();
        }
        if ((i10 & 2) != 0) {
            typeAttributes2 = kotlinType4.mo252I0();
        }
        return m531d(kotlinType4, list, typeAttributes2);
    }
}
