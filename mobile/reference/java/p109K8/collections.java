package p109K8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7._Collections;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K8.a, reason: use source file name */
/* JADX INFO: compiled from: collections.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class collections {
    /* JADX INFO: renamed from: a */
    public static final <T> void m7228a(Collection<T> collection, T t10) {
        Intrinsics3.m34267g(collection, "<this>");
        if (t10 != null) {
            collection.add(t10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final int m7229b(int i10) {
        if (i10 < 3) {
            return 3;
        }
        return i10 + (i10 / 3) + 1;
    }

    /* JADX INFO: renamed from: c */
    public static final <T> List<T> m7230c(ArrayList<T> arrayList) {
        Intrinsics3.m34267g(arrayList, "<this>");
        int size = arrayList.size();
        if (size == 0) {
            return Collections4.m28624m();
        }
        if (size == 1) {
            return CollectionsJVM.m28616e(_Collections.m28214l0(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static final <K> Map<K, Integer> m7231d(Iterable<? extends K> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<? extends K> it = iterable.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i10));
            i10++;
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: e */
    public static final <K, V> HashMap<K, V> m7232e(int i10) {
        return new HashMap<>(m7229b(i10));
    }

    /* JADX INFO: renamed from: f */
    public static final <E> HashSet<E> m7233f(int i10) {
        return new HashSet<>(m7229b(i10));
    }

    /* JADX INFO: renamed from: g */
    public static final <E> LinkedHashSet<E> m7234g(int i10) {
        return new LinkedHashSet<>(m7229b(i10));
    }
}
