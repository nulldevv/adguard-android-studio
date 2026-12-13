package p068G7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p334f7.Iterables2;
import p334f7._Collections;
import p368i8.ClassId;
import p368i8.FqName;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G7.c, reason: use source file name */
/* JADX INFO: compiled from: CompanionObjectMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CompanionObjectMapping {

    /* JADX INFO: renamed from: a */
    public static final CompanionObjectMapping f2686a = new CompanionObjectMapping();

    /* JADX INFO: renamed from: b */
    public static final Set<ClassId> f2687b;

    static {
        Set<PrimitiveType> set = PrimitiveType.NUMBER_TYPES;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(StandardNames.m4019c((PrimitiveType) it.next()));
        }
        FqName fqNameM29886l = StandardNames.a.f2806h.m29886l();
        Intrinsics3.m34266f(fqNameM29886l, "toSafe(...)");
        List listM28175I0 = _Collections.m28175I0(arrayList, fqNameM29886l);
        FqName fqNameM29886l2 = StandardNames.a.f2810j.m29886l();
        Intrinsics3.m34266f(fqNameM29886l2, "toSafe(...)");
        List listM28175I1 = _Collections.m28175I0(listM28175I0, fqNameM29886l2);
        FqName fqNameM29886l3 = StandardNames.a.f2828s.m29886l();
        Intrinsics3.m34266f(fqNameM29886l3, "toSafe(...)");
        List listM28175I2 = _Collections.m28175I0(listM28175I1, fqNameM29886l3);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = listM28175I2.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(ClassId.m29853m((FqName) it2.next()));
        }
        f2687b = linkedHashSet;
    }

    /* JADX INFO: renamed from: a */
    public final Set<ClassId> m3893a() {
        return f2687b;
    }

    /* JADX INFO: renamed from: b */
    public final Set<ClassId> m3894b() {
        return f2687b;
    }
}
