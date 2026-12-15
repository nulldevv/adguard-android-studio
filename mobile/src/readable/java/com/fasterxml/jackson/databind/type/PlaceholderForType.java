package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;

public class PlaceholderForType extends TypeBase {
    private static final long serialVersionUID = 1L;
    protected JavaType _actualType;
    protected final int _ordinal;

    public PlaceholderForType(int number) {
        super(Object.class, TypeBindings.emptyBindings(), TypeFactory.unknownType(), null, 1, null, null, false);
        this._ordinal = number;
    }

    private Object _unsupported() {
        StringBuilder builder = new StringBuilder();
        builder.append("Operation should not be attempted on ");
        builder.append(this.getClass().getName());
        throw new UnsupportedOperationException(builder.toString());
    }

    public JavaType _narrow(Class type) {
        return (JavaType)this._unsupported();
    }

    public JavaType actualType() {
        return this._actualType;
    }

    public void actualType(JavaType javaType) {
        this._actualType = javaType;
    }

    public String buildCanonicalName() {
        return this.toString();
    }

    public boolean equals(Object value) {
        boolean flag = value == this;

        return flag;
    }

    public StringBuilder getErasedSignature(StringBuilder builder) {
        builder.append('$');
        builder.append(this._ordinal + 1);
        return builder;
    }

    public StringBuilder getGenericSignature(StringBuilder builder) {
        return this.getErasedSignature(builder);
    }

    public boolean isContainerType() {
        return false;
    }

    public JavaType refine(Class type, TypeBindings typeBindings, JavaType javaType, JavaType[] values) {
        return (JavaType)this._unsupported();
    }

    public String toString() {
        return this.getErasedSignature(new StringBuilder()).toString();
    }

    public JavaType withContentType(JavaType javaType) {
        return (JavaType)this._unsupported();
    }

    public JavaType withContentTypeHandler(Object value) {
        return (JavaType)this._unsupported();
    }

    public JavaType withContentValueHandler(Object value) {
        return (JavaType)this._unsupported();
    }

    public JavaType withStaticTyping() {
        return (JavaType)this._unsupported();
    }

    public JavaType withTypeHandler(Object value) {
        return (JavaType)this._unsupported();
    }

    public JavaType withValueHandler(Object value) {
        return (JavaType)this._unsupported();
    }
}
