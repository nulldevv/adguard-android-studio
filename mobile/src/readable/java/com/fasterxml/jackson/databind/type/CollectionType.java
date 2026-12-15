package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import java.lang.reflect.TypeVariable;

public final class CollectionType extends CollectionLikeType {
    private static final long serialVersionUID = 1L;

    public CollectionType(TypeBase typeBase, JavaType javaType) {
        super(typeBase, javaType);
    }

    private CollectionType(Class type, TypeBindings typeBindings, JavaType javaType, JavaType[] values, JavaType javaType2, Object value, Object value2, boolean flag) {
        super(type, typeBindings, javaType, values, javaType2, value, value2, flag);
    }

    public static CollectionType construct(Class type, JavaType javaType) {
        TypeVariable[] typeParameters = type.getTypeParameters();
        TypeBindings typeBindings;
        if (typeParameters != null && typeParameters.length == 1) {
            typeBindings = TypeBindings.create(type, javaType);
        } else {
            typeBindings = TypeBindings.emptyBindings();
        }

        return new CollectionType(type, typeBindings, TypeBase._bogusSuperClass(type), null, javaType, null, null, false);
    }

    public static CollectionType construct(Class type, TypeBindings typeBindings, JavaType javaType, JavaType[] values, JavaType javaType2) {
        return new CollectionType(type, typeBindings, javaType, values, javaType2, null, null, false);
    }

    public JavaType _narrow(Class type) {
        return new CollectionType(type, super._bindings, super._superClass, super._superInterfaces, super._elementType, null, null, super._asStatic);
    }

    public JavaType refine(Class type, TypeBindings typeBindings, JavaType javaType, JavaType[] values) {
        return new CollectionType(type, typeBindings, javaType, values, super._elementType, super._valueHandler, super._typeHandler, super._asStatic);
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("[collection type; class ");
        builder.append(super._class.getName());
        builder.append(", contains ");
        builder.append(super._elementType);
        builder.append("]");
        return builder.toString();
    }

    public JavaType withContentType(JavaType javaType) {
        return super._elementType == javaType
            ? this
            : new CollectionType(
                super._class, super._bindings, super._superClass, super._superInterfaces, javaType, super._valueHandler, super._typeHandler, super._asStatic
            );
    }

    public CollectionType withContentTypeHandler(Object value) {
        return new CollectionType(
            super._class,
            super._bindings,
            super._superClass,
            super._superInterfaces,
            super._elementType.withTypeHandler(value),
            super._valueHandler,
            super._typeHandler,
            super._asStatic
        );
    }

    public CollectionType withContentValueHandler(Object value) {
        return new CollectionType(
            super._class,
            super._bindings,
            super._superClass,
            super._superInterfaces,
            super._elementType.withValueHandler(value),
            super._valueHandler,
            super._typeHandler,
            super._asStatic
        );
    }

    public CollectionType withStaticTyping() {
        return super._asStatic
            ? this
            : new CollectionType(
                super._class,
                super._bindings,
                super._superClass,
                super._superInterfaces,
                super._elementType.withStaticTyping(),
                super._valueHandler,
                super._typeHandler,
                true
            );
    }

    public CollectionType withTypeHandler(Object value) {
        return new CollectionType(
            super._class, super._bindings, super._superClass, super._superInterfaces, super._elementType, super._valueHandler, value, super._asStatic
        );
    }

    public CollectionType withValueHandler(Object value) {
        return new CollectionType(
            super._class, super._bindings, super._superClass, super._superInterfaces, super._elementType, value, super._typeHandler, super._asStatic
        );
    }
}
