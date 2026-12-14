package com.fasterxml.jackson.databind.deser;

/** BasicDeserializerFactory.java */
public class BasicDeserializerFactory$ContainerDefaultMappings {
    static final java.util.HashMap _collectionFallbacks;
    static final java.util.HashMap _mapFallbacks;

    static {
        java.util.HashMap hashMap = new java.util.HashMap();
        Class type = java.util.Collection.class;
        String text = type.getName();
        Class type2 = java.util.ArrayList.class;
        hashMap.put((Object) text, (Object) type2);
        Class type3 = java.util.List.class;
        String text2 = type3.getName();
        hashMap.put((Object) text2, (Object) type2);
        Class type4 = java.util.Set.class;
        String text3 = type4.getName();
        Class type5 = java.util.HashSet.class;
        hashMap.put((Object) text3, (Object) type5);
        Class type6 = java.util.SortedSet.class;
        String text4 = type6.getName();
        Class type7 = java.util.TreeSet.class;
        hashMap.put((Object) text4, (Object) type7);
        Class type8 = java.util.Queue.class;
        String text5 = type8.getName();
        Class type9 = java.util.LinkedList.class;
        hashMap.put((Object) text5, (Object) type9);
        Class type10 = java.util.AbstractList.class;
        String text6 = type10.getName();
        hashMap.put((Object) text6, (Object) type2);
        Class type11 = java.util.AbstractSet.class;
        String text7 = type11.getName();
        hashMap.put((Object) text7, (Object) type5);
        Class type12 = java.util.Deque.class;
        String text8 = type12.getName();
        hashMap.put((Object) text8, (Object) type9);
        Class type13 = java.util.NavigableSet.class;
        String text9 = type13.getName();
        hashMap.put((Object) text9, (Object) type7);
        _collectionFallbacks = hashMap;
        java.util.HashMap hashMap2 = new java.util.HashMap();
        Class type14 = java.util.Map.class;
        String text10 = type14.getName();
        Class type15 = java.util.LinkedHashMap.class;
        hashMap2.put((Object) text10, (Object) type15);
        Class type16 = java.util.AbstractMap.class;
        String text11 = type16.getName();
        hashMap2.put((Object) text11, (Object) type15);
        Class type17 = java.util.concurrent.ConcurrentMap.class;
        String text12 = type17.getName();
        Class type18 = java.util.concurrent.ConcurrentHashMap.class;
        hashMap2.put((Object) text12, (Object) type18);
        Class type19 = java.util.SortedMap.class;
        String text13 = type19.getName();
        Class type20 = java.util.TreeMap.class;
        hashMap2.put((Object) text13, (Object) type20);
        Class type21 = java.util.NavigableMap.class;
        String text14 = type21.getName();
        hashMap2.put((Object) text14, (Object) type20);
        Class type22 = java.util.concurrent.ConcurrentNavigableMap.class;
        String text15 = type22.getName();
        Class type23 = java.util.concurrent.ConcurrentSkipListMap.class;
        hashMap2.put((Object) text15, (Object) type23);
        _mapFallbacks = hashMap2;
    }

    public BasicDeserializerFactory$ContainerDefaultMappings() {}

    public static Class findCollectionFallback(com.fasterxml.jackson.databind.JavaType javaType) {
        java.util.HashMap hashMap = com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$ContainerDefaultMappings._collectionFallbacks;
        Class type = javaType.getRawClass();
        String text = type.getName();
        Object object = hashMap.get((Object) text);
        return (Class) object;
    }

    public static Class findMapFallback(com.fasterxml.jackson.databind.JavaType javaType) {
        java.util.HashMap hashMap = com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$ContainerDefaultMappings._mapFallbacks;
        Class type = javaType.getRawClass();
        String text = type.getName();
        Object object = hashMap.get((Object) text);
        return (Class) object;
    }
}
