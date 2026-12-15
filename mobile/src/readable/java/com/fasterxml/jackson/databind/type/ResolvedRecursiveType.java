package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;

public class ResolvedRecursiveType extends TypeBase {
    private static final long serialVersionUID = 1L;
    protected JavaType _referencedType;

    public ResolvedRecursiveType(Class type, TypeBindings typeBindings) {
        super(type, typeBindings, null, null, 0, null, null, false);
    }

    public JavaType _narrow(Class type) {
        return this;
    }

    public boolean equals(Object value) {
        return value == this;
    }

    public TypeBindings getBindings() {
        JavaType javaType = this._referencedType;
        return javaType != null ? javaType.getBindings() : super.getBindings();
    }

    public StringBuilder getErasedSignature(StringBuilder builder) {
        JavaType javaType = this._referencedType;
        StringBuilder erasedSignature = builder;
        if (javaType != null) {
            erasedSignature = javaType.getErasedSignature(builder);
        }

        return erasedSignature;
    }

    public StringBuilder getGenericSignature(StringBuilder builder) {
        JavaType javaType = this._referencedType;
        if (javaType != null) {
            return javaType.getErasedSignature(builder);
        } else {
            builder.append("?");
            return builder;
        }
    }

    public JavaType getSelfReferencedType() {
        return this._referencedType;
    }

    public JavaType getSuperClass() {
        JavaType javaType = this._referencedType;
        return javaType != null ? javaType.getSuperClass() : super.getSuperClass();
    }

    public boolean isContainerType() {
        return false;
    }

    public JavaType refine(Class type, TypeBindings typeBindings, JavaType javaType, JavaType[] values) {
        return null;
    }

    public void setReference(JavaType javaType) {
        if (this._referencedType == null) {
            this._referencedType = javaType;
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("Trying to re-set self reference; old value = ");
            builder.append(this._referencedType);
            builder.append(", new = ");
            builder.append(javaType);
            throw new IllegalStateException(builder.toString());
        }
    }

    public String toString() {
        StringBuilder builder = new StringBuilder(40);
        builder.append("[recursive type; ");
        JavaType javaType = this._referencedType;
        if (javaType == null) {
            builder.append("UNRESOLVED");
        } else {
            builder.append(javaType.getRawClass().getName());
        }

        return builder.toString();
    }

    public JavaType withContentType(JavaType javaType) {
        return this;
    }

    public JavaType withContentTypeHandler(Object value) {
        return this;
    }

    public JavaType withContentValueHandler(Object value) {
        return this;
    }

    public JavaType withStaticTyping() {
        return this;
    }

    public JavaType withTypeHandler(Object value) {
        return this;
    }

    public JavaType withValueHandler(Object value) {
        return this;
    }
}
