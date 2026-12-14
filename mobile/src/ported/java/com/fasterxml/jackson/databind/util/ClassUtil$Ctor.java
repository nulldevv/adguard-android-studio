package com.fasterxml.jackson.databind.util;

/** ClassUtil.java */
public final class ClassUtil$Ctor {
    private transient java.lang.annotation.Annotation[] _annotations;
    public final java.lang.reflect.Constructor _ctor;
    private transient java.lang.annotation.Annotation[][] _paramAnnotations;
    private int _paramCount;

    public ClassUtil$Ctor(java.lang.reflect.Constructor constructor) {
        this._paramCount = -1;
        this._ctor = constructor;
    }

    public java.lang.reflect.Constructor getConstructor() {
        return this._ctor;
    }

    public java.lang.annotation.Annotation[] getDeclaredAnnotations() {
        java.lang.annotation.Annotation[] array = this._annotations;
        if (array != null) {
            return array;
        }
        java.lang.reflect.Constructor constructor = this._ctor;
        java.lang.annotation.Annotation[] array2 = constructor.getDeclaredAnnotations();
        this._annotations = array2;
        return array2;
    }

    public Class getDeclaringClass() {
        java.lang.reflect.Constructor constructor = this._ctor;
        return constructor.getDeclaringClass();
    }

    public int getParamCount() {
        int value = this._paramCount;
        if (value >= 0) {
            return value;
        }
        java.lang.reflect.Constructor constructor = this._ctor;
        Class[] array = constructor.getParameterTypes();
        int length = array.length;
        this._paramCount = length;
        return length;
    }

    public java.lang.annotation.Annotation[][] getParameterAnnotations() {
        java.lang.annotation.Annotation[][] array = this._paramAnnotations;
        if (array != null) {
            return array;
        }
        java.lang.reflect.Constructor constructor = this._ctor;
        java.lang.annotation.Annotation[][] array2 = constructor.getParameterAnnotations();
        this._paramAnnotations = array2;
        return array2;
    }
}
