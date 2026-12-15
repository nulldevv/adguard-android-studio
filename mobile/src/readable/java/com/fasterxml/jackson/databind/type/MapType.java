package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import java.lang.reflect.TypeVariable;

public final class MapType extends MapLikeType {
    private static final long serialVersionUID = 1L;

    public MapType(TypeBase typeBase, JavaType javaType, JavaType javaType2) {
        super(typeBase, javaType, javaType2);
    }

    private MapType(Class type, TypeBindings typeBindings, JavaType javaType, JavaType[] values, JavaType javaType2, JavaType javaType3, Object value, Object value2, boolean flag) {
        super(type, typeBindings, javaType, values, javaType2, javaType3, value, value2, flag);
    }

    public static MapType construct(Class type, JavaType javaType, JavaType javaType2) {
        TypeVariable[] typeParameters = type.getTypeParameters();
        TypeBindings typeBindings;
        if (typeParameters != null && typeParameters.length == 2) {
            typeBindings = TypeBindings.create(type, javaType, javaType2);
        } else {
            typeBindings = TypeBindings.emptyBindings();
        }

        return new MapType(type, typeBindings, TypeBase._bogusSuperClass(type), null, javaType, javaType2, null, null, false);
    }

    public static MapType construct(Class type, TypeBindings typeBindings, JavaType javaType, JavaType[] values, JavaType javaType2, JavaType javaType3) {
        return new MapType(type, typeBindings, javaType, values, javaType2, javaType3, null, null, false);
    }

    public JavaType _narrow(Class type) {
        return new MapType(
            type,
            super._bindings,
            super._superClass,
            super._superInterfaces,
            super._keyType,
            super._valueType,
            super._valueHandler,
            super._typeHandler,
            super._asStatic
        );
    }

    public JavaType refine(Class type, TypeBindings typeBindings, JavaType javaType, JavaType[] values) {
        return new MapType(type, typeBindings, javaType, values, super._keyType, super._valueType, super._valueHandler, super._typeHandler, super._asStatic);
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("[map type; class ");
        builder.append(super._class.getName());
        builder.append(", ");
        builder.append(super._keyType);
        builder.append(" -> ");
        builder.append(super._valueType);
        builder.append("]");
        return builder.toString();
    }

    public JavaType withContentType(JavaType javaType) {
        return super._valueType == javaType
            ? this
            : new MapType(
                super._class,
                super._bindings,
                super._superClass,
                super._superInterfaces,
                super._keyType,
                javaType,
                super._valueHandler,
                super._typeHandler,
                super._asStatic
            );
    }

    public MapType withContentTypeHandler(Object value) {
        return new MapType(
            super._class,
            super._bindings,
            super._superClass,
            super._superInterfaces,
            super._keyType,
            super._valueType.withTypeHandler(value),
            super._valueHandler,
            super._typeHandler,
            super._asStatic
        );
    }

    public MapType withContentValueHandler(Object value) {
        return new MapType(
            super._class,
            super._bindings,
            super._superClass,
            super._superInterfaces,
            super._keyType,
            super._valueType.withValueHandler(value),
            super._valueHandler,
            super._typeHandler,
            super._asStatic
        );
    }

    public MapType withKeyType(JavaType javaType) {
        return javaType == super._keyType
            ? this
            : new MapType(
                super._class,
                super._bindings,
                super._superClass,
                super._superInterfaces,
                javaType,
                super._valueType,
                super._valueHandler,
                super._typeHandler,
                super._asStatic
            );
    }

    public MapType withKeyTypeHandler(Object value) {
        return new MapType(
            super._class,
            super._bindings,
            super._superClass,
            super._superInterfaces,
            super._keyType.withTypeHandler(value),
            super._valueType,
            super._valueHandler,
            super._typeHandler,
            super._asStatic
        );
    }

    public MapType withKeyValueHandler(Object value) {
        return new MapType(
            super._class,
            super._bindings,
            super._superClass,
            super._superInterfaces,
            super._keyType.withValueHandler(value),
            super._valueType,
            super._valueHandler,
            super._typeHandler,
            super._asStatic
        );
    }

    public MapType withStaticTyping() {
        return super._asStatic
            ? this
            : new MapType(
                super._class,
                super._bindings,
                super._superClass,
                super._superInterfaces,
                super._keyType.withStaticTyping(),
                super._valueType.withStaticTyping(),
                super._valueHandler,
                super._typeHandler,
                true
            );
    }

    public MapType withTypeHandler(Object value) {
        return new MapType(
            super._class,
            super._bindings,
            super._superClass,
            super._superInterfaces,
            super._keyType,
            super._valueType,
            super._valueHandler,
            value,
            super._asStatic
        );
    }

    public MapType withValueHandler(Object value) {
        return new MapType(
            super._class,
            super._bindings,
            super._superClass,
            super._superInterfaces,
            super._keyType,
            super._valueType,
            value,
            super._typeHandler,
            super._asStatic
        );
    }
}
