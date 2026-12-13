package p242a7;

import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p133O6.StandardNames;
import p151Q6.JavaToKotlinClassMap;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.MapsJVM;
import p386n6._Collections;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.FqNameUnsafe;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a7.g, reason: use source file name */
/* JADX INFO: compiled from: BuiltinSpecialProperties.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class BuiltinSpecialProperties {

    /* JADX INFO: renamed from: a */
    public static final BuiltinSpecialProperties f7058a = new BuiltinSpecialProperties();

    /* JADX INFO: renamed from: b */
    public static final Map<FqName, Name2> f7059b;

    /* JADX INFO: renamed from: c */
    public static final Map<Name2, List<Name2>> f7060c;

    /* JADX INFO: renamed from: d */
    public static final Set<FqName> f7061d;

    /* JADX INFO: renamed from: e */
    public static final Set<FqName> f7062e;

    /* JADX INFO: renamed from: f */
    public static final Set<Name2> f7063f;

    static {
        FqNameUnsafe fqNameUnsafe = StandardNames.a.f4162s;
        Tuples tuplesM21624a = Tuples3.m21624a(BuiltinSpecialProperties2.m8836d(fqNameUnsafe, Action.NAME_ATTRIBUTE), StandardNames.f4072k);
        Tuples tuplesM21624a2 = Tuples3.m21624a(BuiltinSpecialProperties2.m8836d(fqNameUnsafe, "ordinal"), Name2.m23594j("ordinal"));
        Tuples tuplesM21624a3 = Tuples3.m21624a(BuiltinSpecialProperties2.m8835c(StandardNames.a.f4121V, "size"), Name2.m23594j("size"));
        FqName fqName = StandardNames.a.f4125Z;
        Map<FqName, Name2> mapM21989k = Maps2.m21989k(tuplesM21624a, tuplesM21624a2, tuplesM21624a3, Tuples3.m21624a(BuiltinSpecialProperties2.m8835c(fqName, "size"), Name2.m23594j("size")), Tuples3.m21624a(BuiltinSpecialProperties2.m8836d(StandardNames.a.f4138g, "length"), Name2.m23594j("length")), Tuples3.m21624a(BuiltinSpecialProperties2.m8835c(fqName, "keys"), Name2.m23594j("keySet")), Tuples3.m21624a(BuiltinSpecialProperties2.m8835c(fqName, "values"), Name2.m23594j("values")), Tuples3.m21624a(BuiltinSpecialProperties2.m8835c(fqName, "entries"), Name2.m23594j("entrySet")));
        f7059b = mapM21989k;
        Set<Map.Entry<FqName, Name2>> setEntrySet = mapM21989k.entrySet();
        ArrayList<Tuples> arrayList = new ArrayList(Iterables2.m22336x(setEntrySet, 10));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            arrayList.add(new Tuples(((FqName) entry.getKey()).m23567g(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Tuples tuples : arrayList) {
            Name2 name2 = (Name2) tuples.m21611d();
            Object arrayList2 = linkedHashMap.get(name2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(name2, arrayList2);
            }
            ((List) arrayList2).add((Name2) tuples.m21610c());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsJVM.m21982d(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), _Collections.m21907c0((Iterable) entry2.getValue()));
        }
        f7060c = linkedHashMap2;
        Map<FqName, Name2> map = f7059b;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<FqName, Name2> entry3 : map.entrySet()) {
            JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f4881a;
            FqNameUnsafe fqNameUnsafeM23570j = entry3.getKey().m23565e().m23570j();
            Intrinsics.m19858e(fqNameUnsafeM23570j, "toUnsafe(...)");
            ClassId classIdM5541n = javaToKotlinClassMap.m5541n(fqNameUnsafeM23570j);
            Intrinsics.m19856c(classIdM5541n);
            linkedHashSet.add(classIdM5541n.m23551b().m23563c(entry3.getValue()));
        }
        f7061d = linkedHashSet;
        Set<FqName> setKeySet = f7059b.keySet();
        f7062e = setKeySet;
        ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(setKeySet, 10));
        Iterator<T> it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((FqName) it2.next()).m23567g());
        }
        f7063f = _Collections.m21910d1(arrayList3);
    }

    /* JADX INFO: renamed from: a */
    public final Map<FqName, Name2> m8829a() {
        return f7059b;
    }

    /* JADX INFO: renamed from: b */
    public final List<Name2> m8830b(Name2 name1) {
        Intrinsics.m19859f(name1, "name1");
        List<Name2> list = f7060c.get(name1);
        return list == null ? Collections5.m22325m() : list;
    }

    /* JADX INFO: renamed from: c */
    public final Set<FqName> m8831c() {
        return f7062e;
    }

    /* JADX INFO: renamed from: d */
    public final Set<Name2> m8832d() {
        return f7063f;
    }
}
