package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.L, reason: use source file name */
/* JADX INFO: compiled from: MapFieldLite.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MapFieldLite<K, V> extends LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: i */
    public static final MapFieldLite<?, ?> f11762i;

    /* JADX INFO: renamed from: e */
    public boolean f11763e;

    static {
        MapFieldLite<?, ?> mapFieldLite = new MapFieldLite<>();
        f11762i = mapFieldLite;
        mapFieldLite.m13060i();
    }

    public MapFieldLite() {
        this.f11763e = true;
    }

    /* JADX INFO: renamed from: a */
    public static <K, V> int m13052a(Map<K, V> map) {
        int iM13053b = 0;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            iM13053b += m13053b(entry.getValue()) ^ m13053b(entry.getKey());
        }
        return iM13053b;
    }

    /* JADX INFO: renamed from: b */
    public static int m13053b(Object obj) {
        if (obj instanceof byte[]) {
            return Internal2.m12978d((byte[]) obj);
        }
        if (obj instanceof Internal2.c) {
            throw new UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: c */
    public static void m13054c(Map<?, ?> map) {
        for (Object obj : map.keySet()) {
            Internal2.m12975a(obj);
            Internal2.m12975a(map.get(obj));
        }
    }

    /* JADX INFO: renamed from: d */
    public static <K, V> MapFieldLite<K, V> m13055d() {
        return (MapFieldLite<K, V>) f11762i;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m13056f(Object obj, Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) obj2) : obj.equals(obj2);
    }

    /* JADX INFO: renamed from: g */
    public static <K, V> boolean m13057g(Map<K, V> map, Map<K, V> map2) {
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !m13056f(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        m13058e();
        super.clear();
    }

    /* JADX INFO: renamed from: e */
    public final void m13058e() {
        if (!m13059h()) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && m13057g(this, (Map) obj);
    }

    /* JADX INFO: renamed from: h */
    public boolean m13059h() {
        return this.f11763e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return m13052a(this);
    }

    /* JADX INFO: renamed from: i */
    public void m13060i() {
        this.f11763e = false;
    }

    /* JADX INFO: renamed from: j */
    public void m13061j(MapFieldLite<K, V> mapFieldLite) {
        m13058e();
        if (mapFieldLite.isEmpty()) {
            return;
        }
        putAll(mapFieldLite);
    }

    /* JADX INFO: renamed from: k */
    public MapFieldLite<K, V> m13062k() {
        return isEmpty() ? new MapFieldLite<>() : new MapFieldLite<>(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k9, V v9) {
        m13058e();
        Internal2.m12975a(k9);
        Internal2.m12975a(v9);
        return (V) super.put(k9, v9);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m13058e();
        m13054c(map);
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m13058e();
        return (V) super.remove(obj);
    }

    public MapFieldLite(Map<K, V> map) {
        super(map);
        this.f11763e = true;
    }
}
