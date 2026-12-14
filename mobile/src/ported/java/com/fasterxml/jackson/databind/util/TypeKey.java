package com.fasterxml.jackson.databind.util;

/** TypeKey.java */
public class TypeKey {
    protected Class _class;
    protected int _hashCode;
    protected boolean _isTyped;
    protected com.fasterxml.jackson.databind.JavaType _type;

    public TypeKey() {}

    public TypeKey(com.fasterxml.jackson.databind.JavaType javaType, boolean flag) {
        this._type = javaType;
        this._class = null;
        this._isTyped = flag;
        if (!flag) {
            int value = com.fasterxml.jackson.databind.util.TypeKey.untypedHash(javaType);
            this._hashCode = value;
            return;
        }
        int value2 = com.fasterxml.jackson.databind.util.TypeKey.typedHash(javaType);
        this._hashCode = value2;
    }

    public TypeKey(com.fasterxml.jackson.databind.util.TypeKey typeKey) {
        int value = typeKey._hashCode;
        this._hashCode = value;
        Class type = typeKey._class;
        this._class = type;
        com.fasterxml.jackson.databind.JavaType javaType = typeKey._type;
        this._type = javaType;
        boolean flag = typeKey._isTyped;
        this._isTyped = flag;
    }

    public TypeKey(Class type, boolean flag) {
        this._class = type;
        this._type = null;
        this._isTyped = flag;
        if (!flag) {
            int value = com.fasterxml.jackson.databind.util.TypeKey.untypedHash(type);
            this._hashCode = value;
            return;
        }
        int value2 = com.fasterxml.jackson.databind.util.TypeKey.typedHash(type);
        this._hashCode = value2;
    }

    public static final int typedHash(com.fasterxml.jackson.databind.JavaType javaType) {
        int value = javaType.hashCode();
        return (value + -2);
    }

    public static final int typedHash(Class type) {
        String text = type.getName();
        int value = text.hashCode();
        return (value + 1);
    }

    public static final int untypedHash(com.fasterxml.jackson.databind.JavaType javaType) {
        int value = javaType.hashCode();
        return (value + -1);
    }

    public static final int untypedHash(Class type) {
        String text = type.getName();
        return text.hashCode();
    }

    public final boolean equals(Object object) {
        if (object != null) {
            if (object != this) {
                Class type = object.getClass();
                Class type2 = this.getClass();
                if (type == type2) {
                    com.fasterxml.jackson.databind.util.TypeKey typeKey = (com.fasterxml.jackson.databind.util.TypeKey) object;
                    boolean flag = typeKey._isTyped;
                    boolean flag2 = this._isTyped;
                    if (flag != flag2) {
                        return false;
                    }
                    Class type3 = this._class;
                    if (type3 == null) {
                        com.fasterxml.jackson.databind.JavaType javaType = this._type;
                        com.fasterxml.jackson.databind.JavaType javaType2 = typeKey._type;
                        return javaType.equals((Object) javaType2);
                    }
                    Class type4 = typeKey._class;
                    if (type4 != type3) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public Class getRawType() {
        return this._class;
    }

    public com.fasterxml.jackson.databind.JavaType getType() {
        return this._type;
    }

    public final int hashCode() {
        return this._hashCode;
    }

    public boolean isTyped() {
        return this._isTyped;
    }

    public final void resetTyped(com.fasterxml.jackson.databind.JavaType javaType) {
        this._type = javaType;
        this._class = null;
        this._isTyped = true;
        int value = com.fasterxml.jackson.databind.util.TypeKey.typedHash(javaType);
        this._hashCode = value;
    }

    public final void resetTyped(Class type) {
        this._type = null;
        this._class = type;
        this._isTyped = true;
        int value = com.fasterxml.jackson.databind.util.TypeKey.typedHash(type);
        this._hashCode = value;
    }

    public final void resetUntyped(com.fasterxml.jackson.databind.JavaType javaType) {
        this._type = javaType;
        this._class = null;
        this._isTyped = false;
        int value = com.fasterxml.jackson.databind.util.TypeKey.untypedHash(javaType);
        this._hashCode = value;
    }

    public final void resetUntyped(Class type) {
        this._type = null;
        this._class = type;
        this._isTyped = false;
        int value = com.fasterxml.jackson.databind.util.TypeKey.untypedHash(type);
        this._hashCode = value;
    }

    public final String toString() {
        Class type = this._class;
        if (type == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("{type: ");
            com.fasterxml.jackson.databind.JavaType javaType = this._type;
            stringBuilder.append((Object) javaType);
            stringBuilder.append(", typed? ");
            boolean flag = this._isTyped;
            stringBuilder.append(flag);
            stringBuilder.append("}");
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("{class: ");
        Class type2 = this._class;
        String text = type2.getName();
        stringBuilder2.append(text);
        stringBuilder2.append(", typed? ");
        boolean flag2 = this._isTyped;
        stringBuilder2.append(flag2);
        stringBuilder2.append("}");
        return stringBuilder2.toString();
    }
}
