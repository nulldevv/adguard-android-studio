package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.L, reason: use source file name */
/* JADX INFO: compiled from: MapFieldLite.java */
/* JADX INFO: loaded from: classes3.dex */
public final class MapFieldLite<K, V> extends LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: i */
    public static final MapFieldLite<?, ?> f26149i;

    /* JADX INFO: renamed from: e */
    public boolean f26150e;

    static {
        MapFieldLite<?, ?> mapFieldLite = new MapFieldLite<>();
        f26149i = mapFieldLite;
        mapFieldLite.m25039i();
    }

    public MapFieldLite() {
        this.f26150e = true;
    }

    /* JADX INFO: renamed from: a */
    public static <K, V> int m25031a(Map<K, V> map) {
        int iM25032b = 0;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            iM25032b += m25032b(entry.getValue()) ^ m25032b(entry.getKey());
        }
        return iM25032b;
    }

    /* JADX INFO: renamed from: b */
    public static int m25032b(Object obj) {
        if (obj instanceof byte[]) {
            return Internal2.m24957d((byte[]) obj);
        }
        if (obj instanceof Internal2.c) {
            throw new UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: c */
    public static void m25033c(Map<?, ?> map) {
        for (Object obj : map.keySet()) {
            Internal2.m24954a(obj);
            Internal2.m24954a(map.get(obj));
        }
    }

    /* JADX INFO: renamed from: d */
    public static <K, V> MapFieldLite<K, V> m25034d() {
        return (MapFieldLite<K, V>) f26149i;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m25035f(Object obj, Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) obj2) : obj.equals(obj2);
    }

    /* JADX INFO: renamed from: g */
    public static <K, V> boolean m25036g(Map<K, V> map, Map<K, V> map2) {
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !m25035f(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        m25037e();
        super.clear();
    }

    /* JADX INFO: renamed from: e */
    public final void m25037e() {
        if (!m25038h()) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && m25036g(this, (Map) obj);
    }

    /* JADX INFO: renamed from: h */
    public boolean m25038h() {
        return this.f26150e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return m25031a(this);
    }

    /* JADX INFO: renamed from: i */
    public void m25039i() {
        this.f26150e = false;
    }

    /* JADX INFO: renamed from: j */
    public void m25040j(MapFieldLite<K, V> mapFieldLite) {
        m25037e();
        if (mapFieldLite.isEmpty()) {
            return;
        }
        putAll(mapFieldLite);
    }

    /* JADX INFO: renamed from: k */
    public MapFieldLite<K, V> m25041k() {
        return isEmpty() ? new MapFieldLite<>() : new MapFieldLite<>(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        m25037e();
        Internal2.m24954a(k10);
        Internal2.m24954a(v10);
        return (V) super.put(k10, v10);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m25037e();
        m25033c(map);
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m25037e();
        return (V) super.remove(obj);
    }

    public MapFieldLite(Map<K, V> map) {
        super(map);
        this.f26150e = true;
    }
}
