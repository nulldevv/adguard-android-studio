package com.fasterxml.jackson.databind.util;

/* JADX INFO: loaded from: classes2.dex */
public interface LookupCache<K, V> {
    void clear();

    V get(Object obj);

    V put(K k9, V v9);

    V putIfAbsent(K k9, V v9);

    int size();
}
