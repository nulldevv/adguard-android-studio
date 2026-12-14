package com.fasterxml.jackson.databind.ser.impl;

/** ReadOnlyClassToSerializerMap.java */
final class ReadOnlyClassToSerializerMap$Bucket {
    protected final Class _class;
    protected final boolean _isTyped;
    protected final com.fasterxml.jackson.databind.JavaType _type;
    public final com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket next;
    public final com.fasterxml.jackson.databind.JsonSerializer value;

    public ReadOnlyClassToSerializerMap$Bucket(com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket bucket, com.fasterxml.jackson.databind.util.TypeKey typeKey, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        this.next = bucket;
        this.value = jsonSerializer;
        boolean flag = typeKey.isTyped();
        this._isTyped = flag;
        Class type = typeKey.getRawType();
        this._class = type;
        com.fasterxml.jackson.databind.JavaType javaType = typeKey.getType();
        this._type = javaType;
    }

    public boolean matchesTyped(com.fasterxml.jackson.databind.JavaType javaType) {
        boolean flag = this._isTyped;
        if (!flag) {
            return false;
        }
        com.fasterxml.jackson.databind.JavaType javaType2 = this._type;
        boolean flag2 = javaType.equals((Object) javaType2);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public boolean matchesTyped(Class type) {
        Class type2 = this._class;
        if (type2 != type) {
            return false;
        }
        boolean flag = this._isTyped;
        if (!flag) {
            return false;
        }
        return true;
    }

    public boolean matchesUntyped(com.fasterxml.jackson.databind.JavaType javaType) {
        boolean flag = this._isTyped;
        if (flag) {
            return false;
        }
        com.fasterxml.jackson.databind.JavaType javaType2 = this._type;
        boolean flag2 = javaType.equals((Object) javaType2);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public boolean matchesUntyped(Class type) {
        Class type2 = this._class;
        if (type2 != type) {
            return false;
        }
        boolean flag = this._isTyped;
        if (flag) {
            return false;
        }
        return true;
    }
}
