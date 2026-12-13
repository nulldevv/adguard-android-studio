package p337i7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p080I7.TypeSystemCommonBackendContext;
import p116M7.InterfaceC1000i;
import p242a7.JvmAnnotationNames;
import p386n6._Collections;
import p386n6._Sets;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i7.s, reason: use source file name */
/* JADX INFO: compiled from: typeEnhancementUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeEnhancementUtils {
    /* JADX INFO: renamed from: a */
    public static final typeQualifiers m15779a(typeQualifiers typequalifiers, Collection<typeQualifiers> superQualifiers, boolean z9, boolean z10, boolean z11) {
        typeQualifiers3 typequalifiers3M15782d;
        boolean z12;
        Intrinsics.m19859f(typequalifiers, "<this>");
        Intrinsics.m19859f(superQualifiers, "superQualifiers");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = superQualifiers.iterator();
        while (it.hasNext()) {
            typeQualifiers3 typequalifiers3M15780b = m15780b((typeQualifiers) it.next());
            if (typequalifiers3M15780b != null) {
                arrayList.add(typequalifiers3M15780b);
            }
        }
        typeQualifiers3 typequalifiers3M15782d2 = m15782d(_Collections.m21910d1(arrayList), m15780b(typequalifiers), z9);
        if (typequalifiers3M15782d2 == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = superQualifiers.iterator();
            while (it2.hasNext()) {
                typeQualifiers3 typequalifiers3M15696d = ((typeQualifiers) it2.next()).m15696d();
                if (typequalifiers3M15696d != null) {
                    arrayList2.add(typequalifiers3M15696d);
                }
            }
            typequalifiers3M15782d = m15782d(_Collections.m21910d1(arrayList2), typequalifiers.m15696d(), z9);
        } else {
            typequalifiers3M15782d = typequalifiers3M15782d2;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it3 = superQualifiers.iterator();
        while (it3.hasNext()) {
            typeQualifiers2 typequalifiers2M15695c = ((typeQualifiers) it3.next()).m15695c();
            if (typequalifiers2M15695c != null) {
                arrayList3.add(typequalifiers2M15695c);
            }
        }
        typeQualifiers2 typequalifiers2 = (typeQualifiers2) m15783e(_Collections.m21910d1(arrayList3), typeQualifiers2.MUTABLE, typeQualifiers2.READ_ONLY, typequalifiers.m15695c(), z9);
        typeQualifiers3 typequalifiers3 = null;
        if (typequalifiers3M15782d != null && !z11 && (!z10 || typequalifiers3M15782d != typeQualifiers3.NULLABLE)) {
            typequalifiers3 = typequalifiers3M15782d;
        }
        boolean z13 = false;
        if (typequalifiers3 != typeQualifiers3.NOT_NULL) {
            z12 = false;
        } else {
            if (!typequalifiers.m15694b()) {
                if (!superQualifiers.isEmpty()) {
                    Iterator<T> it4 = superQualifiers.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            if (((typeQualifiers) it4.next()).m15694b()) {
                            }
                        }
                    }
                }
                z12 = false;
            }
            z12 = true;
        }
        if (typequalifiers3 != null && typequalifiers3M15782d2 != typequalifiers3M15782d) {
            z13 = true;
        }
        return new typeQualifiers(typequalifiers3, typequalifiers2, z12, z13);
    }

    /* JADX INFO: renamed from: b */
    public static final typeQualifiers3 m15780b(typeQualifiers typequalifiers) {
        if (typequalifiers.m15697e()) {
            return null;
        }
        return typequalifiers.m15696d();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m15781c(TypeSystemCommonBackendContext typeSystemCommonBackendContext, InterfaceC1000i type) {
        Intrinsics.m19859f(typeSystemCommonBackendContext, "<this>");
        Intrinsics.m19859f(type, "type");
        FqName ENHANCED_NULLABILITY_ANNOTATION = JvmAnnotationNames.f6991v;
        Intrinsics.m19858e(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        return typeSystemCommonBackendContext.mo2787S(type, ENHANCED_NULLABILITY_ANNOTATION);
    }

    /* JADX INFO: renamed from: d */
    public static final typeQualifiers3 m15782d(Set<? extends typeQualifiers3> set, typeQualifiers3 typequalifiers3, boolean z9) {
        typeQualifiers3 typequalifiers4 = typeQualifiers3.FORCE_FLEXIBILITY;
        return typequalifiers3 == typequalifiers4 ? typequalifiers4 : (typeQualifiers3) m15783e(set, typeQualifiers3.NOT_NULL, typeQualifiers3.NULLABLE, typequalifiers3, z9);
    }

    /* JADX INFO: renamed from: e */
    public static final <T> T m15783e(Set<? extends T> set, T t9, T t10, T t11, boolean z9) {
        Set<? extends T> setM21910d1;
        T t12;
        if (!z9) {
            if (t11 != null && (setM21910d1 = _Collections.m21910d1(_Sets.m22038m(set, t11))) != null) {
                set = setM21910d1;
            }
            return (T) _Collections.m21888N0(set);
        }
        if (set.contains(t9)) {
            t12 = t9;
        } else {
            t12 = set.contains(t10) ? t10 : null;
        }
        if (Intrinsics.m19854a(t12, t9) && Intrinsics.m19854a(t11, t10)) {
            return null;
        }
        return t11 == null ? t12 : t11;
    }
}
