package p019B8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType;
import p009A8.KotlinType3;
import p009A8.KotlinType4;
import p009A8.KotlinType5;
import p009A8.KotlinTypeFactory;
import p009A8.dynamicTypes2;
import p009A8.flexibleTypes2;
import p029C8.ErrorTypeKind;
import p029C8.ErrorUtils;
import p323e7.NoWhenBranchMatchedException;
import p334f7.Iterables2;
import p334f7._Collections;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: B8.d, reason: use source file name */
/* JADX INFO: compiled from: IntersectionType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class IntersectionType {
    /* JADX INFO: renamed from: a */
    public static final KotlinType5 m857a(List<? extends KotlinType5> types) {
        KotlinType4 kotlinType4M256R0;
        Intrinsics3.m34267g(types, "types");
        int size = types.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types".toString());
        }
        if (size == 1) {
            return (KotlinType5) _Collections.m28179M0(types);
        }
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(types, 10));
        boolean z9 = false;
        boolean z10 = false;
        for (KotlinType5 kotlinType5 : types) {
            z9 = z9 || KotlinType3.m314a(kotlinType5);
            if (kotlinType5 instanceof KotlinType4) {
                kotlinType4M256R0 = (KotlinType4) kotlinType5;
            } else {
                if (!(kotlinType5 instanceof KotlinType)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (dynamicTypes2.m603a(kotlinType5)) {
                    return kotlinType5;
                }
                kotlinType4M256R0 = ((KotlinType) kotlinType5).m256R0();
                z10 = true;
            }
            arrayList.add(kotlinType4M256R0);
        }
        if (z9) {
            return ErrorUtils.m1470d(ErrorTypeKind.INTERSECTION_OF_ERROR_TYPES, types.toString());
        }
        if (!z10) {
            return IntersectionType2.f592a.m976c(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(types, 10));
        Iterator<T> it = types.iterator();
        while (it.hasNext()) {
            arrayList2.add(flexibleTypes2.m274d((KotlinType5) it.next()));
        }
        IntersectionType2 intersectionType2 = IntersectionType2.f592a;
        return KotlinTypeFactory.m299d(intersectionType2.m976c(arrayList), intersectionType2.m976c(arrayList2));
    }
}
