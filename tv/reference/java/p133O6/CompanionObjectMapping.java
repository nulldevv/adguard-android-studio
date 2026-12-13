package p133O6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p386n6.Iterables2;
import p386n6._Collections;
import p417q7.ClassId;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: O6.c, reason: use source file name */
/* JADX INFO: compiled from: CompanionObjectMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CompanionObjectMapping {

    /* JADX INFO: renamed from: a */
    public static final CompanionObjectMapping f4020a = new CompanionObjectMapping();

    /* JADX INFO: renamed from: b */
    public static final Set<ClassId> f4021b;

    static {
        Set<PrimitiveType> set = PrimitiveType.NUMBER_TYPES;
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(StandardNames.m4960c((PrimitiveType) it.next()));
        }
        FqName fqNameM23583l = StandardNames.a.f4140h.m23583l();
        Intrinsics.m19858e(fqNameM23583l, "toSafe(...)");
        List listM21883I0 = _Collections.m21883I0(arrayList, fqNameM23583l);
        FqName fqNameM23583l2 = StandardNames.a.f4144j.m23583l();
        Intrinsics.m19858e(fqNameM23583l2, "toSafe(...)");
        List listM21883I1 = _Collections.m21883I0(listM21883I0, fqNameM23583l2);
        FqName fqNameM23583l3 = StandardNames.a.f4162s.m23583l();
        Intrinsics.m19858e(fqNameM23583l3, "toSafe(...)");
        List listM21883I2 = _Collections.m21883I0(listM21883I1, fqNameM23583l3);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = listM21883I2.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(ClassId.m23550m((FqName) it2.next()));
        }
        f4021b = linkedHashSet;
    }

    /* JADX INFO: renamed from: a */
    public final Set<ClassId> m4834a() {
        return f4021b;
    }

    /* JADX INFO: renamed from: b */
    public final Set<ClassId> m4835b() {
        return f4021b;
    }
}
