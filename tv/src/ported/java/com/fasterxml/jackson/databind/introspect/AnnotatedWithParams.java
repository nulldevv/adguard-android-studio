package com.fasterxml.jackson.databind.introspect;

/** AnnotatedWithParams.java */
public abstract class AnnotatedWithParams extends com.fasterxml.jackson.databind.introspect.AnnotatedMember {
    private static final long serialVersionUID = 1L;
    protected final com.fasterxml.jackson.databind.introspect.AnnotationMap[] _paramAnnotations;

    public AnnotatedWithParams(com.fasterxml.jackson.databind.introspect.AnnotatedWithParams annotatedWithParams, com.fasterxml.jackson.databind.introspect.AnnotationMap[] array) {
        super((com.fasterxml.jackson.databind.introspect.AnnotatedMember) annotatedWithParams);
        this._paramAnnotations = array;
    }

    public AnnotatedWithParams(com.fasterxml.jackson.databind.introspect.TypeResolutionContext typeResolutionContext, com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap, com.fasterxml.jackson.databind.introspect.AnnotationMap[] array) {
        super(typeResolutionContext, annotationMap);
        this._paramAnnotations = array;
    }

    public final void addOrOverrideParam(int value, java.lang.annotation.Annotation annotation) {
        com.fasterxml.jackson.databind.introspect.AnnotationMap[] array = this._paramAnnotations;
        com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap = array[value];
        if (annotationMap != null) {
            annotationMap.add(annotation);
            return;
        }
        com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap2 = new com.fasterxml.jackson.databind.introspect.AnnotationMap();
        com.fasterxml.jackson.databind.introspect.AnnotationMap[] array2 = this._paramAnnotations;
        array2[value] = annotationMap2;
        annotationMap2.add(annotation);
    }

    public abstract Object call();

    public abstract Object call(Object[] array);

    public abstract Object call1(Object object);

    public final int getAnnotationCount() {
        com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap = this._annotations;
        return annotationMap.size();
    }

    public abstract java.lang.reflect.Type getGenericParameterType(int value);

    public final com.fasterxml.jackson.databind.introspect.AnnotatedParameter getParameter(int value) {
        com.fasterxml.jackson.databind.JavaType javaType = this.getParameterType(value);
        com.fasterxml.jackson.databind.introspect.TypeResolutionContext typeResolutionContext = this._typeContext;
        com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap = this.getParameterAnnotations(value);
        com.fasterxml.jackson.databind.introspect.AnnotatedParameter annotatedParameter = new com.fasterxml.jackson.databind.introspect.AnnotatedParameter(this, javaType, typeResolutionContext, annotationMap, value);
        return annotatedParameter;
    }

    public final com.fasterxml.jackson.databind.introspect.AnnotationMap getParameterAnnotations(int value) {
        com.fasterxml.jackson.databind.introspect.AnnotationMap[] array = this._paramAnnotations;
        if (array == null) {
            return null;
        }
        if (value < 0) {
            return null;
        }
        int length = array.length;
        if (value >= length) {
            return null;
        }
        return array[value];
    }

    public abstract int getParameterCount();

    public abstract com.fasterxml.jackson.databind.JavaType getParameterType(int value);

    public abstract Class getRawParameterType(int value);

    public com.fasterxml.jackson.databind.introspect.AnnotatedParameter replaceParameterAnnotations(int value, com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap) {
        com.fasterxml.jackson.databind.introspect.AnnotationMap[] array = this._paramAnnotations;
        array[value] = annotationMap;
        return this.getParameter(value);
    }
}
