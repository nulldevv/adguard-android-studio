package com.fasterxml.jackson.core.type;

/** TypeReference.java */
public abstract class TypeReference implements Comparable {
    protected final java.lang.reflect.Type _type;

    public TypeReference() {
        Class type = this.getClass();
        java.lang.reflect.Type type2 = type.getGenericSuperclass();
        boolean flag = type2 instanceof Class;
        if (flag) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Internal error: TypeReference constructed without actual type information");
            throw illegalArgumentException;
        }
        java.lang.reflect.ParameterizedType parameterizedType = (java.lang.reflect.ParameterizedType) type2;
        java.lang.reflect.Type[] array = parameterizedType.getActualTypeArguments();
        java.lang.reflect.Type type3 = array[0];
        this._type = type3;
    }

    public int compareTo(com.fasterxml.jackson.core.type.TypeReference typeReference) {
        return 0;
    }

    public int compareTo(Object object) {
        com.fasterxml.jackson.core.type.TypeReference typeReference = (com.fasterxml.jackson.core.type.TypeReference) object;
        return this.compareTo(typeReference);
    }

    public java.lang.reflect.Type getType() {
        return this._type;
    }
}
