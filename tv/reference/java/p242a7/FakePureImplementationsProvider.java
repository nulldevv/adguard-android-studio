package p242a7;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p376m6.Tuples3;
import p386n6.Maps2;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.StandardClassIds;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a7.m, reason: use source file name */
/* JADX INFO: compiled from: FakePureImplementationsProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class FakePureImplementationsProvider {

    /* JADX INFO: renamed from: a */
    public static final FakePureImplementationsProvider f7069a;

    /* JADX INFO: renamed from: b */
    public static final Map<ClassId, ClassId> f7070b;

    /* JADX INFO: renamed from: c */
    public static final Map<FqName, FqName> f7071c;

    static {
        FakePureImplementationsProvider fakePureImplementationsProvider = new FakePureImplementationsProvider();
        f7069a = fakePureImplementationsProvider;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f7070b = linkedHashMap;
        StandardClassIds standardClassIds = StandardClassIds.f19963a;
        fakePureImplementationsProvider.m8852c(standardClassIds.m23616l(), fakePureImplementationsProvider.m8850a("java.util.ArrayList", "java.util.LinkedList"));
        fakePureImplementationsProvider.m8852c(standardClassIds.m23618n(), fakePureImplementationsProvider.m8850a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        fakePureImplementationsProvider.m8852c(standardClassIds.m23617m(), fakePureImplementationsProvider.m8850a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        ClassId classIdM23550m = ClassId.m23550m(new FqName("java.util.function.Function"));
        Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
        fakePureImplementationsProvider.m8852c(classIdM23550m, fakePureImplementationsProvider.m8850a("java.util.function.UnaryOperator"));
        ClassId classIdM23550m2 = ClassId.m23550m(new FqName("java.util.function.BiFunction"));
        Intrinsics.m19858e(classIdM23550m2, "topLevel(...)");
        fakePureImplementationsProvider.m8852c(classIdM23550m2, fakePureImplementationsProvider.m8850a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(Tuples3.m21624a(((ClassId) entry.getKey()).m23551b(), ((ClassId) entry.getValue()).m23551b()));
        }
        f7071c = Maps2.m21997s(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public final List<ClassId> m8850a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(ClassId.m23550m(new FqName(str)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final FqName m8851b(FqName classFqName) {
        Intrinsics.m19859f(classFqName, "classFqName");
        return f7071c.get(classFqName);
    }

    /* JADX INFO: renamed from: c */
    public final void m8852c(ClassId classId, List<ClassId> list) {
        Map<ClassId, ClassId> map = f7070b;
        for (Object obj : list) {
            map.put((ClassId) obj, classId);
        }
    }
}
