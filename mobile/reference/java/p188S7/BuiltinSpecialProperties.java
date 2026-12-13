package p188S7;

import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p068G7.StandardNames;
import p088I7.JavaToKotlinClassMap;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.FqNameUnsafe;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S7.g, reason: use source file name */
/* JADX INFO: compiled from: BuiltinSpecialProperties.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class BuiltinSpecialProperties {

    /* JADX INFO: renamed from: a */
    public static final BuiltinSpecialProperties f9494a = new BuiltinSpecialProperties();

    /* JADX INFO: renamed from: b */
    public static final Map<FqName, Name2> f9495b;

    /* JADX INFO: renamed from: c */
    public static final Map<Name2, List<Name2>> f9496c;

    /* JADX INFO: renamed from: d */
    public static final Set<FqName> f9497d;

    /* JADX INFO: renamed from: e */
    public static final Set<FqName> f9498e;

    /* JADX INFO: renamed from: f */
    public static final Set<Name2> f9499f;

    static {
        FqNameUnsafe fqNameUnsafe = StandardNames.a.f2828s;
        Tuples tuplesM27680a = Tuples3.m27680a(BuiltinSpecialProperties2.m10965d(fqNameUnsafe, Action.NAME_ATTRIBUTE), StandardNames.f2738k);
        Tuples tuplesM27680a2 = Tuples3.m27680a(BuiltinSpecialProperties2.m10965d(fqNameUnsafe, "ordinal"), Name2.m29897j("ordinal"));
        Tuples tuplesM27680a3 = Tuples3.m27680a(BuiltinSpecialProperties2.m10964c(StandardNames.a.f2787V, "size"), Name2.m29897j("size"));
        FqName fqName = StandardNames.a.f2791Z;
        Map<FqName, Name2> mapM28281k = Maps2.m28281k(tuplesM27680a, tuplesM27680a2, tuplesM27680a3, Tuples3.m27680a(BuiltinSpecialProperties2.m10964c(fqName, "size"), Name2.m29897j("size")), Tuples3.m27680a(BuiltinSpecialProperties2.m10965d(StandardNames.a.f2804g, "length"), Name2.m29897j("length")), Tuples3.m27680a(BuiltinSpecialProperties2.m10964c(fqName, "keys"), Name2.m29897j("keySet")), Tuples3.m27680a(BuiltinSpecialProperties2.m10964c(fqName, "values"), Name2.m29897j("values")), Tuples3.m27680a(BuiltinSpecialProperties2.m10964c(fqName, "entries"), Name2.m29897j("entrySet")));
        f9495b = mapM28281k;
        Set<Map.Entry<FqName, Name2>> setEntrySet = mapM28281k.entrySet();
        ArrayList<Tuples> arrayList = new ArrayList(Iterables2.m28635x(setEntrySet, 10));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            arrayList.add(new Tuples(((FqName) entry.getKey()).m29870g(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Tuples tuples : arrayList) {
            Name2 name2 = (Name2) tuples.m27667d();
            Object arrayList2 = linkedHashMap.get(name2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(name2, arrayList2);
            }
            ((List) arrayList2).add((Name2) tuples.m27666c());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsJVM.m28274d(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), _Collections.m28199c0((Iterable) entry2.getValue()));
        }
        f9496c = linkedHashMap2;
        Map<FqName, Name2> map = f9495b;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<FqName, Name2> entry3 : map.entrySet()) {
            JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f5450a;
            FqNameUnsafe fqNameUnsafeM29873j = entry3.getKey().m29868e().m29873j();
            Intrinsics3.m34266f(fqNameUnsafeM29873j, "toUnsafe(...)");
            ClassId classIdM6390n = javaToKotlinClassMap.m6390n(fqNameUnsafeM29873j);
            Intrinsics3.m34264d(classIdM6390n);
            linkedHashSet.add(classIdM6390n.m29854b().m29866c(entry3.getValue()));
        }
        f9497d = linkedHashSet;
        Set<FqName> setKeySet = f9495b.keySet();
        f9498e = setKeySet;
        ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(setKeySet, 10));
        Iterator<T> it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((FqName) it2.next()).m29870g());
        }
        f9499f = _Collections.m28202d1(arrayList3);
    }

    /* JADX INFO: renamed from: a */
    public final Map<FqName, Name2> m10958a() {
        return f9495b;
    }

    /* JADX INFO: renamed from: b */
    public final List<Name2> m10959b(Name2 name1) {
        Intrinsics3.m34267g(name1, "name1");
        List<Name2> list = f9496c.get(name1);
        return list == null ? Collections4.m28624m() : list;
    }

    /* JADX INFO: renamed from: c */
    public final Set<FqName> m10960c() {
        return f9498e;
    }

    /* JADX INFO: renamed from: d */
    public final Set<Name2> m10961d() {
        return f9499f;
    }
}
