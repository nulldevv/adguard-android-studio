package p170S7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6._Collections;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: S7.a, reason: use source file name */
/* JADX INFO: compiled from: collections.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class collections {
    /* JADX INFO: renamed from: a */
    public static final <T> void m6154a(Collection<T> collection, T t9) {
        Intrinsics.m19859f(collection, "<this>");
        if (t9 != null) {
            collection.add(t9);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final int m6155b(int i9) {
        if (i9 < 3) {
            return 3;
        }
        return i9 + (i9 / 3) + 1;
    }

    /* JADX INFO: renamed from: c */
    public static final <T> List<T> m6156c(ArrayList<T> arrayList) {
        Intrinsics.m19859f(arrayList, "<this>");
        int size = arrayList.size();
        if (size == 0) {
            return Collections5.m22325m();
        }
        if (size == 1) {
            return CollectionsJVM.m22317e(_Collections.m21923m0(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static final <K> Map<K, Integer> m6157d(Iterable<? extends K> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<? extends K> it = iterable.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i9));
            i9++;
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: e */
    public static final <K, V> HashMap<K, V> m6158e(int i9) {
        return new HashMap<>(m6155b(i9));
    }

    /* JADX INFO: renamed from: f */
    public static final <E> HashSet<E> m6159f(int i9) {
        return new HashSet<>(m6155b(i9));
    }

    /* JADX INFO: renamed from: g */
    public static final <E> LinkedHashSet<E> m6160g(int i9) {
        return new LinkedHashSet<>(m6155b(i9));
    }
}
