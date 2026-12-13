package p269a8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p009A8.TypeSystemCommonBackendContext;
import p049E8.InterfaceC0511i;
import p188S7.JvmAnnotationNames;
import p334f7._Collections;
import p334f7._Sets;
import p368i8.FqName;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: a8.s, reason: use source file name */
/* JADX INFO: compiled from: typeEnhancementUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeEnhancementUtils {
    /* JADX INFO: renamed from: a */
    public static final typeQualifiers m14544a(typeQualifiers typequalifiers, Collection<typeQualifiers> superQualifiers, boolean z9, boolean z10, boolean z11) {
        typeQualifiers3 typequalifiers3M14547d;
        boolean z12;
        Intrinsics3.m34267g(typequalifiers, "<this>");
        Intrinsics3.m34267g(superQualifiers, "superQualifiers");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = superQualifiers.iterator();
        while (it.hasNext()) {
            typeQualifiers3 typequalifiers3M14545b = m14545b((typeQualifiers) it.next());
            if (typequalifiers3M14545b != null) {
                arrayList.add(typequalifiers3M14545b);
            }
        }
        typeQualifiers3 typequalifiers3M14547d2 = m14547d(_Collections.m28202d1(arrayList), m14545b(typequalifiers), z9);
        if (typequalifiers3M14547d2 == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = superQualifiers.iterator();
            while (it2.hasNext()) {
                typeQualifiers3 typequalifiers3M14461d = ((typeQualifiers) it2.next()).m14461d();
                if (typequalifiers3M14461d != null) {
                    arrayList2.add(typequalifiers3M14461d);
                }
            }
            typequalifiers3M14547d = m14547d(_Collections.m28202d1(arrayList2), typequalifiers.m14461d(), z9);
        } else {
            typequalifiers3M14547d = typequalifiers3M14547d2;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it3 = superQualifiers.iterator();
        while (it3.hasNext()) {
            typeQualifiers2 typequalifiers2M14460c = ((typeQualifiers) it3.next()).m14460c();
            if (typequalifiers2M14460c != null) {
                arrayList3.add(typequalifiers2M14460c);
            }
        }
        typeQualifiers2 typequalifiers2 = (typeQualifiers2) m14548e(_Collections.m28202d1(arrayList3), typeQualifiers2.MUTABLE, typeQualifiers2.READ_ONLY, typequalifiers.m14460c(), z9);
        typeQualifiers3 typequalifiers3 = null;
        if (typequalifiers3M14547d != null && !z11 && (!z10 || typequalifiers3M14547d != typeQualifiers3.NULLABLE)) {
            typequalifiers3 = typequalifiers3M14547d;
        }
        boolean z13 = false;
        if (typequalifiers3 != typeQualifiers3.NOT_NULL) {
            z12 = false;
        } else {
            if (!typequalifiers.m14459b()) {
                if (!superQualifiers.isEmpty()) {
                    Iterator<T> it4 = superQualifiers.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            if (((typeQualifiers) it4.next()).m14459b()) {
                            }
                        }
                    }
                }
                z12 = false;
            }
            z12 = true;
        }
        if (typequalifiers3 != null && typequalifiers3M14547d2 != typequalifiers3M14547d) {
            z13 = true;
        }
        return new typeQualifiers(typequalifiers3, typequalifiers2, z12, z13);
    }

    /* JADX INFO: renamed from: b */
    public static final typeQualifiers3 m14545b(typeQualifiers typequalifiers) {
        if (typequalifiers.m14462e()) {
            return null;
        }
        return typequalifiers.m14461d();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m14546c(TypeSystemCommonBackendContext typeSystemCommonBackendContext, InterfaceC0511i type) {
        Intrinsics3.m34267g(typeSystemCommonBackendContext, "<this>");
        Intrinsics3.m34267g(type, "type");
        FqName ENHANCED_NULLABILITY_ANNOTATION = JvmAnnotationNames.f9427v;
        Intrinsics3.m34266f(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        return typeSystemCommonBackendContext.mo560V(type, ENHANCED_NULLABILITY_ANNOTATION);
    }

    /* JADX INFO: renamed from: d */
    public static final typeQualifiers3 m14547d(Set<? extends typeQualifiers3> set, typeQualifiers3 typequalifiers3, boolean z9) {
        typeQualifiers3 typequalifiers4 = typeQualifiers3.FORCE_FLEXIBILITY;
        return typequalifiers3 == typequalifiers4 ? typequalifiers4 : (typeQualifiers3) m14548e(set, typeQualifiers3.NOT_NULL, typeQualifiers3.NULLABLE, typequalifiers3, z9);
    }

    /* JADX INFO: renamed from: e */
    public static final <T> T m14548e(Set<? extends T> set, T t10, T t11, T t12, boolean z9) {
        Set<? extends T> setM28202d1;
        T t13;
        if (!z9) {
            if (t12 != null && (setM28202d1 = _Collections.m28202d1(_Sets.m28330m(set, t12))) != null) {
                set = setM28202d1;
            }
            return (T) _Collections.m28180N0(set);
        }
        if (set.contains(t10)) {
            t13 = t10;
        } else {
            t13 = set.contains(t11) ? t11 : null;
        }
        if (Intrinsics3.m34262b(t13, t10) && Intrinsics3.m34262b(t12, t11)) {
            return null;
        }
        return t12 == null ? t13 : t12;
    }
}
