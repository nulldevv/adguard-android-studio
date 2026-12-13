package p368i8;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p552z7._Ranges;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: i8.j, reason: use source file name */
/* JADX INFO: compiled from: StandardClassIds.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class StandardClassIds2 {

    /* JADX INFO: renamed from: a */
    public static final FqName f33877a;

    /* JADX INFO: renamed from: b */
    public static final FqName f33878b;

    static {
        FqName fqName = new FqName("java.lang");
        f33877a = fqName;
        FqName fqNameM29866c = fqName.m29866c(Name2.m29897j("annotation"));
        Intrinsics3.m34266f(fqNameM29866c, "child(...)");
        f33878b = fqNameM29866c;
    }

    /* JADX INFO: renamed from: k */
    public static final ClassId m29932k(String str) {
        return new ClassId(StandardClassIds.f33825a.m29909b(), Name2.m29897j(str));
    }

    /* JADX INFO: renamed from: l */
    public static final ClassId m29933l(String str) {
        return new ClassId(StandardClassIds.f33825a.m29913f(), Name2.m29897j(str));
    }

    /* JADX INFO: renamed from: m */
    public static final ClassId m29934m(String str) {
        return new ClassId(StandardClassIds.f33825a.m29910c(), Name2.m29897j(str));
    }

    /* JADX INFO: renamed from: n */
    public static final ClassId m29935n(String str) {
        return new ClassId(StandardClassIds.f33825a.m29911d(), Name2.m29897j(str));
    }

    /* JADX INFO: renamed from: o */
    public static final ClassId m29936o(String str) {
        return new ClassId(StandardClassIds.f33825a.m29912e(), Name2.m29897j(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public static final <K, V> Map<V, K> m29937p(Map<K, ? extends V> map) {
        Set<Map.Entry<K, ? extends V>> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Tuples tuplesM27680a = Tuples3.m27680a(entry.getValue(), entry.getKey());
            linkedHashMap.put(tuplesM27680a.m27666c(), tuplesM27680a.m27667d());
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: q */
    public static final ClassId m29938q(Name2 name2) {
        StandardClassIds standardClassIds = StandardClassIds.f33825a;
        return new ClassId(standardClassIds.m29908a().m29858h(), Name2.m29897j(name2.m29902f() + standardClassIds.m29908a().m29860j().m29902f()));
    }

    /* JADX INFO: renamed from: r */
    public static final ClassId m29939r(String str) {
        return new ClassId(StandardClassIds.f33825a.m29914g(), Name2.m29897j(str));
    }

    /* JADX INFO: renamed from: s */
    public static final ClassId m29940s(String str) {
        return new ClassId(StandardClassIds.f33825a.m29915h(), Name2.m29897j(str));
    }

    /* JADX INFO: renamed from: t */
    public static final ClassId m29941t(ClassId classId) {
        return new ClassId(StandardClassIds.f33825a.m29913f(), Name2.m29897j('U' + classId.m29860j().m29902f()));
    }
}
