package com.fasterxml.jackson.databind.util;

/** LookupCache.java */
public interface LookupCache {
    void clear();

    Object get(Object object);

    Object put(Object object, Object object2);

    Object putIfAbsent(Object object, Object object2);

    int size();
}
