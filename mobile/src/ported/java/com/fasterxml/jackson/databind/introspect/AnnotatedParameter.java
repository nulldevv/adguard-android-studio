package com.fasterxml.jackson.databind.introspect;

/** AnnotatedParameter.java */
public final class AnnotatedParameter extends com.fasterxml.jackson.databind.introspect.AnnotatedMember {
    private static final long serialVersionUID = 1L;
    protected final int _index;
    protected final com.fasterxml.jackson.databind.introspect.AnnotatedWithParams _owner;
    protected final com.fasterxml.jackson.databind.JavaType _type;

    public AnnotatedParameter(com.fasterxml.jackson.databind.introspect.AnnotatedWithParams annotatedWithParams, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.introspect.TypeResolutionContext typeResolutionContext, com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap, int value) {
        super(typeResolutionContext, annotationMap);
        this._owner = annotatedWithParams;
        this._type = javaType;
        this._index = value;
    }

    public boolean equals(Object object) {
        if (object != this) {
            Class type = com.fasterxml.jackson.databind.introspect.AnnotatedParameter.class;
            boolean flag = com.fasterxml.jackson.databind.util.ClassUtil.hasClass(object, type);
            if (flag) {
                com.fasterxml.jackson.databind.introspect.AnnotatedParameter annotatedParameter = (com.fasterxml.jackson.databind.introspect.AnnotatedParameter) object;
                com.fasterxml.jackson.databind.introspect.AnnotatedWithParams annotatedWithParams = annotatedParameter._owner;
                com.fasterxml.jackson.databind.introspect.AnnotatedWithParams annotatedWithParams2 = this._owner;
                boolean flag2 = ((com.fasterxml.jackson.databind.introspect.Annotated) annotatedWithParams).equals((Object) annotatedWithParams2);
                if (!flag2) {
                    return false;
                }
                int value = annotatedParameter._index;
                int value2 = this._index;
                if (value != value2) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public java.lang.reflect.AnnotatedElement getAnnotated() {
        return null;
    }

    public Class getDeclaringClass() {
        com.fasterxml.jackson.databind.introspect.AnnotatedWithParams annotatedWithParams = this._owner;
        return ((com.fasterxml.jackson.databind.introspect.AnnotatedMember) annotatedWithParams).getDeclaringClass();
    }

    public int getIndex() {
        return this._index;
    }

    public java.lang.reflect.Member getMember() {
        com.fasterxml.jackson.databind.introspect.AnnotatedWithParams annotatedWithParams = this._owner;
        return ((com.fasterxml.jackson.databind.introspect.AnnotatedMember) annotatedWithParams).getMember();
    }

    public int getModifiers() {
        com.fasterxml.jackson.databind.introspect.AnnotatedWithParams annotatedWithParams = this._owner;
        return ((com.fasterxml.jackson.databind.introspect.Annotated) annotatedWithParams).getModifiers();
    }

    public String getName() {
        return "";
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedWithParams getOwner() {
        return this._owner;
    }

    public java.lang.reflect.Type getParameterType() {
        com.fasterxml.jackson.databind.JavaType javaType = this._type;
        return javaType;
    }

    public Class getRawType() {
        com.fasterxml.jackson.databind.JavaType javaType = this._type;
        return javaType.getRawClass();
    }

    public com.fasterxml.jackson.databind.JavaType getType() {
        return this._type;
    }

    public Object getValue(Object object) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cannot call getValue() on constructor parameter of ");
        Class type = this.getDeclaringClass();
        String text = type.getName();
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException(text2);
        throw unsupportedOperationException;
    }

    public int hashCode() {
        com.fasterxml.jackson.databind.introspect.AnnotatedWithParams annotatedWithParams = this._owner;
        int value = ((com.fasterxml.jackson.databind.introspect.Annotated) annotatedWithParams).hashCode();
        int value2 = this._index;
        return (value + value2);
    }

    public void setValue(Object object, Object object2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cannot call setValue() on constructor parameter of ");
        Class type = this.getDeclaringClass();
        String text = type.getName();
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException(text2);
        throw unsupportedOperationException;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[parameter #");
        int value = this.getIndex();
        stringBuilder.append(value);
        stringBuilder.append(", annotations: ");
        com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap = this._annotations;
        stringBuilder.append((Object) annotationMap);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public com.fasterxml.jackson.databind.introspect.Annotated withAnnotations(com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap) {
        com.fasterxml.jackson.databind.introspect.AnnotatedParameter annotatedParameter = this.withAnnotationsTyped(annotationMap);
        return annotatedParameter;
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedParameter withAnnotationsTyped(com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap) {
        com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap2 = this._annotations;
        if (annotationMap != annotationMap2) {
            com.fasterxml.jackson.databind.introspect.AnnotatedWithParams annotatedWithParams = this._owner;
            int value = this._index;
            return annotatedWithParams.replaceParameterAnnotations(value, annotationMap);
        }
        return this;
    }
}
