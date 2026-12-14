package com.fasterxml.jackson.databind.type;

/** TypeBindings.java */
class TypeBindings$TypeParamStash {
    private static final java.lang.reflect.TypeVariable[] VARS_ABSTRACT_LIST;
    private static final java.lang.reflect.TypeVariable[] VARS_ARRAY_LIST;
    private static final java.lang.reflect.TypeVariable[] VARS_COLLECTION;
    private static final java.lang.reflect.TypeVariable[] VARS_HASH_MAP;
    private static final java.lang.reflect.TypeVariable[] VARS_ITERABLE;
    private static final java.lang.reflect.TypeVariable[] VARS_LINKED_HASH_MAP;
    private static final java.lang.reflect.TypeVariable[] VARS_LIST;
    private static final java.lang.reflect.TypeVariable[] VARS_MAP;

    static {
        Class type = java.util.AbstractList.class;
        java.lang.reflect.TypeVariable[] array = type.getTypeParameters();
        VARS_ABSTRACT_LIST = array;
        Class type2 = java.util.Collection.class;
        java.lang.reflect.TypeVariable[] array2 = type2.getTypeParameters();
        VARS_COLLECTION = array2;
        Class type3 = Iterable.class;
        java.lang.reflect.TypeVariable[] array3 = type3.getTypeParameters();
        VARS_ITERABLE = array3;
        Class type4 = java.util.List.class;
        java.lang.reflect.TypeVariable[] array4 = type4.getTypeParameters();
        VARS_LIST = array4;
        Class type5 = java.util.ArrayList.class;
        java.lang.reflect.TypeVariable[] array5 = type5.getTypeParameters();
        VARS_ARRAY_LIST = array5;
        Class type6 = java.util.Map.class;
        java.lang.reflect.TypeVariable[] array6 = type6.getTypeParameters();
        VARS_MAP = array6;
        Class type7 = java.util.HashMap.class;
        java.lang.reflect.TypeVariable[] array7 = type7.getTypeParameters();
        VARS_HASH_MAP = array7;
        Class type8 = java.util.LinkedHashMap.class;
        java.lang.reflect.TypeVariable[] array8 = type8.getTypeParameters();
        VARS_LINKED_HASH_MAP = array8;
    }

    public TypeBindings$TypeParamStash() {}

    public static java.lang.reflect.TypeVariable[] paramsFor1(Class type) {
        Class type2 = java.util.Collection.class;
        if (type != type2) {
            Class type3 = java.util.List.class;
            if (type != type3) {
                Class type4 = java.util.ArrayList.class;
                if (type != type4) {
                    Class type5 = java.util.AbstractList.class;
                    if (type != type5) {
                        Class type6 = Iterable.class;
                        if (type != type6) {
                            return type.getTypeParameters();
                        }
                        return com.fasterxml.jackson.databind.type.TypeBindings$TypeParamStash.VARS_ITERABLE;
                    }
                    return com.fasterxml.jackson.databind.type.TypeBindings$TypeParamStash.VARS_ABSTRACT_LIST;
                }
                return com.fasterxml.jackson.databind.type.TypeBindings$TypeParamStash.VARS_ARRAY_LIST;
            }
            return com.fasterxml.jackson.databind.type.TypeBindings$TypeParamStash.VARS_LIST;
        }
        return com.fasterxml.jackson.databind.type.TypeBindings$TypeParamStash.VARS_COLLECTION;
    }

    public static java.lang.reflect.TypeVariable[] paramsFor2(Class type) {
        Class type2 = java.util.Map.class;
        if (type != type2) {
            Class type3 = java.util.HashMap.class;
            if (type != type3) {
                Class type4 = java.util.LinkedHashMap.class;
                if (type != type4) {
                    return type.getTypeParameters();
                }
                return com.fasterxml.jackson.databind.type.TypeBindings$TypeParamStash.VARS_LINKED_HASH_MAP;
            }
            return com.fasterxml.jackson.databind.type.TypeBindings$TypeParamStash.VARS_HASH_MAP;
        }
        return com.fasterxml.jackson.databind.type.TypeBindings$TypeParamStash.VARS_MAP;
    }
}
