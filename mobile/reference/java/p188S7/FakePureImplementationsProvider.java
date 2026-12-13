package p188S7;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p323e7.Tuples3;
import p334f7.Maps2;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.StandardClassIds;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S7.m, reason: use source file name */
/* JADX INFO: compiled from: FakePureImplementationsProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class FakePureImplementationsProvider {

    /* JADX INFO: renamed from: a */
    public static final FakePureImplementationsProvider f9505a;

    /* JADX INFO: renamed from: b */
    public static final Map<ClassId, ClassId> f9506b;

    /* JADX INFO: renamed from: c */
    public static final Map<FqName, FqName> f9507c;

    static {
        FakePureImplementationsProvider fakePureImplementationsProvider = new FakePureImplementationsProvider();
        f9505a = fakePureImplementationsProvider;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f9506b = linkedHashMap;
        StandardClassIds standardClassIds = StandardClassIds.f33825a;
        fakePureImplementationsProvider.m10981c(standardClassIds.m29919l(), fakePureImplementationsProvider.m10979a("java.util.ArrayList", "java.util.LinkedList"));
        fakePureImplementationsProvider.m10981c(standardClassIds.m29921n(), fakePureImplementationsProvider.m10979a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        fakePureImplementationsProvider.m10981c(standardClassIds.m29920m(), fakePureImplementationsProvider.m10979a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        ClassId classIdM29853m = ClassId.m29853m(new FqName("java.util.function.Function"));
        Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
        fakePureImplementationsProvider.m10981c(classIdM29853m, fakePureImplementationsProvider.m10979a("java.util.function.UnaryOperator"));
        ClassId classIdM29853m2 = ClassId.m29853m(new FqName("java.util.function.BiFunction"));
        Intrinsics3.m34266f(classIdM29853m2, "topLevel(...)");
        fakePureImplementationsProvider.m10981c(classIdM29853m2, fakePureImplementationsProvider.m10979a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(Tuples3.m27680a(((ClassId) entry.getKey()).m29854b(), ((ClassId) entry.getValue()).m29854b()));
        }
        f9507c = Maps2.m28289s(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public final List<ClassId> m10979a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(ClassId.m29853m(new FqName(str)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final FqName m10980b(FqName classFqName) {
        Intrinsics3.m34267g(classFqName, "classFqName");
        return f9507c.get(classFqName);
    }

    /* JADX INFO: renamed from: c */
    public final void m10981c(ClassId classId, List<ClassId> list) {
        Map<ClassId, ClassId> map = f9506b;
        for (Object obj : list) {
            map.put((ClassId) obj, classId);
        }
    }
}
