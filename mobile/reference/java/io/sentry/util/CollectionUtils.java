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
/* JADX INFO: loaded from: classes3.dex */
public final class CollectionUtils {

    /* JADX INFO: renamed from: io.sentry.util.b$a */
    /* JADX INFO: compiled from: CollectionUtils.java */
    public interface a<T> {
        boolean test(T t10);
    }

    /* JADX INFO: renamed from: a */
    public static <T> boolean m32703a(T[] tArr, T t10) {
        for (T t11 : tArr) {
            if (t10.equals(t11)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static <T> List<T> m32704b(List<T> list, a<T> aVar) {
        ArrayList arrayList = new ArrayList(list.size());
        for (T t10 : list) {
            if (aVar.test(t10)) {
                arrayList.add(t10);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static <T> List<T> m32705c(List<T> list) {
        if (list != null) {
            return new ArrayList(list);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static <K, V> Map<K, V> m32706d(Map<K, V> map) {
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
    public static <K, V> Map<K, V> m32707e(Map<K, V> map) {
        if (map != null) {
            return new HashMap(map);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static int m32708f(Iterable<?> iterable) {
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        Iterator<?> it = iterable.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            it.next();
            i10++;
        }
        return i10;
    }
}
