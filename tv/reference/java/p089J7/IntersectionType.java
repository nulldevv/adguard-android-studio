package p089J7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p080I7.KotlinType;
import p080I7.KotlinType3;
import p080I7.KotlinType4;
import p080I7.KotlinType5;
import p080I7.KotlinTypeFactory;
import p080I7.dynamicTypes2;
import p080I7.flexibleTypes2;
import p098K7.ErrorTypeKind;
import p098K7.ErrorUtils;
import p376m6.NoWhenBranchMatchedException;
import p386n6.Iterables2;
import p386n6._Collections;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J7.d, reason: use source file name */
/* JADX INFO: compiled from: IntersectionType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class IntersectionType {
    /* JADX INFO: renamed from: a */
    public static final KotlinType5 m3043a(List<? extends KotlinType5> types) {
        KotlinType4 kotlinType4M2488R0;
        Intrinsics.m19859f(types, "types");
        int size = types.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types".toString());
        }
        if (size == 1) {
            return (KotlinType5) _Collections.m21887M0(types);
        }
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(types, 10));
        boolean z9 = false;
        boolean z10 = false;
        for (KotlinType5 kotlinType5 : types) {
            z9 = z9 || KotlinType3.m2544a(kotlinType5);
            if (kotlinType5 instanceof KotlinType4) {
                kotlinType4M2488R0 = (KotlinType4) kotlinType5;
            } else {
                if (!(kotlinType5 instanceof KotlinType)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (dynamicTypes2.m2830a(kotlinType5)) {
                    return kotlinType5;
                }
                kotlinType4M2488R0 = ((KotlinType) kotlinType5).m2488R0();
                z10 = true;
            }
            arrayList.add(kotlinType4M2488R0);
        }
        if (z9) {
            return ErrorUtils.m3455d(ErrorTypeKind.INTERSECTION_OF_ERROR_TYPES, types.toString());
        }
        if (!z10) {
            return IntersectionType2.f2490a.m3162c(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(types, 10));
        Iterator<T> it = types.iterator();
        while (it.hasNext()) {
            arrayList2.add(flexibleTypes2.m2506d((KotlinType5) it.next()));
        }
        IntersectionType2 intersectionType2 = IntersectionType2.f2490a;
        return KotlinTypeFactory.m2529d(intersectionType2.m3162c(arrayList), intersectionType2.m3162c(arrayList2));
    }
}
