package io.sentry.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.util.b, reason: use source file name */
/* JADX INFO: compiled from: CollectionUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class CollectionUtils {

    /* JADX INFO: renamed from: io.sentry.util.b$a */
    /* JADX INFO: compiled from: CollectionUtils.java */
    public interface a<T> {
        boolean test(T t9);
    }

    /* JADX INFO: renamed from: a */
    public static <T> boolean m18523a(T[] tArr, T t9) {
        for (T t10 : tArr) {
            if (t9.equals(t10)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static <T> List<T> m18524b(List<T> list, a<T> aVar) {
        ArrayList arrayList = new ArrayList(list.size());
        for (T t9 : list) {
            if (aVar.test(t9)) {
                arrayList.add(t9);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static <T> List<T> m18525c(List<T> list) {
        if (list != null) {
            return new ArrayList(list);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static <K, V> Map<K, V> m18526d(Map<K, V> map) {
        if (map == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                concurrentHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return concurrentHashMap;
    }

    /* JADX INFO: renamed from: e */
    public static <K, V> Map<K, V> m18527e(Map<K, V> map) {
        if (map != null) {
            return new HashMap(map);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static int m18528f(Iterable<?> iterable) {
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        Iterator<?> it = iterable.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            it.next();
            i9++;
        }
        return i9;
    }
}
