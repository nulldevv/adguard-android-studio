package p417q7;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p070H6._Ranges;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Iterables2;
import p386n6.MapsJVM;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q7.j, reason: use source file name */
/* JADX INFO: compiled from: StandardClassIds.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class StandardClassIds2 {

    /* JADX INFO: renamed from: a */
    public static final FqName f20015a;

    /* JADX INFO: renamed from: b */
    public static final FqName f20016b;

    static {
        FqName fqName = new FqName("java.lang");
        f20015a = fqName;
        FqName fqNameM23563c = fqName.m23563c(Name2.m23594j("annotation"));
        Intrinsics.m19858e(fqNameM23563c, "child(...)");
        f20016b = fqNameM23563c;
    }

    /* JADX INFO: renamed from: k */
    public static final ClassId m23629k(String str) {
        return new ClassId(StandardClassIds.f19963a.m23606b(), Name2.m23594j(str));
    }

    /* JADX INFO: renamed from: l */
    public static final ClassId m23630l(String str) {
        return new ClassId(StandardClassIds.f19963a.m23610f(), Name2.m23594j(str));
    }

    /* JADX INFO: renamed from: m */
    public static final ClassId m23631m(String str) {
        return new ClassId(StandardClassIds.f19963a.m23607c(), Name2.m23594j(str));
    }

    /* JADX INFO: renamed from: n */
    public static final ClassId m23632n(String str) {
        return new ClassId(StandardClassIds.f19963a.m23608d(), Name2.m23594j(str));
    }

    /* JADX INFO: renamed from: o */
    public static final ClassId m23633o(String str) {
        return new ClassId(StandardClassIds.f19963a.m23609e(), Name2.m23594j(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public static final <K, V> Map<V, K> m23634p(Map<K, ? extends V> map) {
        Set<Map.Entry<K, ? extends V>> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Tuples tuplesM21624a = Tuples3.m21624a(entry.getValue(), entry.getKey());
            linkedHashMap.put(tuplesM21624a.m21610c(), tuplesM21624a.m21611d());
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: q */
    public static final ClassId m23635q(Name2 name2) {
        StandardClassIds standardClassIds = StandardClassIds.f19963a;
        return new ClassId(standardClassIds.m23605a().m23555h(), Name2.m23594j(name2.m23599g() + standardClassIds.m23605a().m23557j().m23599g()));
    }

    /* JADX INFO: renamed from: r */
    public static final ClassId m23636r(String str) {
        return new ClassId(StandardClassIds.f19963a.m23611g(), Name2.m23594j(str));
    }

    /* JADX INFO: renamed from: s */
    public static final ClassId m23637s(String str) {
        return new ClassId(StandardClassIds.f19963a.m23612h(), Name2.m23594j(str));
    }

    /* JADX INFO: renamed from: t */
    public static final ClassId m23638t(ClassId classId) {
        return new ClassId(StandardClassIds.f19963a.m23610f(), Name2.m23594j('U' + classId.m23557j().m23599g()));
    }
}
