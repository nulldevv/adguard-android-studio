package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.core.type.ResolvedType;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeBase;
import com.fasterxml.jackson.databind.type.TypeBindings;
import java.lang.reflect.Array;

public final class ArrayType extends TypeBase {
    private static final long serialVersionUID = 1L;
    protected final JavaType _componentType;
    protected final Object _emptyArray;

    public ArrayType(JavaType javaType, TypeBindings typeBindings, Object object, Object object2, Object object3, boolean bl) {
        super(object.getClass(), typeBindings, null, null, javaType.hashCode(), object2, object3, bl);
        this._componentType = javaType;
        this._emptyArray = object;
    }

    private JavaType _reportUnsupported() {
        throw new UnsupportedOperationException("Cannot narrow or widen array types");
    }

    public static ArrayType construct(JavaType javaType, TypeBindings typeBindings) {
        return ArrayType.construct(javaType, typeBindings, null, null);
    }

    public static ArrayType construct(JavaType javaType, TypeBindings typeBindings, Object object, Object object2) {
        return new ArrayType(javaType, typeBindings, Array.newInstance(javaType.getRawClass(), 0), object, object2, false);
    }

    public JavaType _narrow(Class clazz) {
        return this._reportUnsupported();
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (object.getClass() != ArrayType.class) {
            return false;
        }
        object = (ArrayType)((Object)object);
        return this._componentType.equals((Object)((ArrayType)((Object)object))._componentType);
    }

    public JavaType getContentType() {
        return this._componentType;
    }

    public Object getContentTypeHandler() {
        return this._componentType.getTypeHandler();
    }

    public Object getContentValueHandler() {
        return this._componentType.getValueHandler();
    }

    public Object[] getEmptyArray() {
        return (Object[])this._emptyArray;
    }

    public StringBuilder getErasedSignature(StringBuilder stringBuilder) {
        stringBuilder.append('[');
        return this._componentType.getErasedSignature(stringBuilder);
    }

    public StringBuilder getGenericSignature(StringBuilder stringBuilder) {
        stringBuilder.append('[');
        return this._componentType.getGenericSignature(stringBuilder);
    }

    public boolean hasGenericTypes() {
        return this._componentType.hasGenericTypes();
    }

    public boolean hasHandlers() {
        boolean bl = super.hasHandlers() || this._componentType.hasHandlers();
        return bl;
    }

    public boolean isAbstract() {
        return false;
    }

    public boolean isArrayType() {
        return true;
    }

    public boolean isConcrete() {
        return true;
    }

    public boolean isContainerType() {
        return true;
    }

    public JavaType refine(Class clazz, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArray) {
        return null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[array type, component type: ");
        stringBuilder.append(this._componentType);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public JavaType withContentType(JavaType javaType) {
        Object object = Array.newInstance(javaType.getRawClass(), 0);
        return new ArrayType(javaType, this._bindings, object, this._valueHandler, this._typeHandler, this._asStatic);
    }

    public ArrayType withContentTypeHandler(Object object) {
        if (object == this._componentType.getTypeHandler()) {
            return this;
        }
        return new ArrayType(this._componentType.withTypeHandler(object), this._bindings, this._emptyArray, this._valueHandler, this._typeHandler, this._asStatic);
    }

    public ArrayType withContentValueHandler(Object object) {
        if (object == this._componentType.getValueHandler()) {
            return this;
        }
        return new ArrayType(this._componentType.withValueHandler(object), this._bindings, this._emptyArray, this._valueHandler, this._typeHandler, this._asStatic);
    }

    public ArrayType withStaticTyping() {
        if (this._asStatic) {
            return this;
        }
        return new ArrayType(this._componentType.withStaticTyping(), this._bindings, this._emptyArray, this._valueHandler, this._typeHandler, true);
    }

    public ArrayType withTypeHandler(Object object) {
        if (object == this._typeHandler) {
            return this;
        }
        return new ArrayType(this._componentType, this._bindings, this._emptyArray, this._valueHandler, object, this._asStatic);
    }

    public ArrayType withValueHandler(Object object) {
        if (object == this._valueHandler) {
            return this;
        }
        return new ArrayType(this._componentType, this._bindings, this._emptyArray, object, this._typeHandler, this._asStatic);
    }
}
