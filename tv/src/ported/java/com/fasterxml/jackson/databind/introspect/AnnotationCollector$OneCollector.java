package com.fasterxml.jackson.databind.introspect;

/** AnnotationCollector.java */
class AnnotationCollector$OneCollector extends com.fasterxml.jackson.databind.introspect.AnnotationCollector {
    private Class _type;
    private java.lang.annotation.Annotation _value;

    public AnnotationCollector$OneCollector(Object object, Class type, java.lang.annotation.Annotation annotation) {
        super(object);
        this._type = type;
        this._value = annotation;
    }

    public com.fasterxml.jackson.databind.introspect.AnnotationCollector addOrOverride(java.lang.annotation.Annotation annotation) {
        Class type = annotation.annotationType();
        Class type2 = this._type;
        if (type2 != type) {
            Object object = this._data;
            java.lang.annotation.Annotation annotation2 = this._value;
            com.fasterxml.jackson.databind.introspect.AnnotationCollector$NCollector nCollector = new com.fasterxml.jackson.databind.introspect.AnnotationCollector$NCollector(object, type2, annotation2, type, annotation);
            return nCollector;
        }
        this._value = annotation;
        return this;
    }

    public com.fasterxml.jackson.databind.introspect.AnnotationMap asAnnotationMap() {
        Class type = this._type;
        java.lang.annotation.Annotation annotation = this._value;
        return com.fasterxml.jackson.databind.introspect.AnnotationMap.of(type, annotation);
    }

    public com.fasterxml.jackson.databind.util.Annotations asAnnotations() {
        Class type = this._type;
        java.lang.annotation.Annotation annotation = this._value;
        com.fasterxml.jackson.databind.introspect.AnnotationCollector$OneAnnotation oneAnnotation = new com.fasterxml.jackson.databind.introspect.AnnotationCollector$OneAnnotation(type, annotation);
        return oneAnnotation;
    }

    public boolean isPresent(java.lang.annotation.Annotation annotation) {
        Class type = annotation.annotationType();
        Class type2 = this._type;
        if (type != type2) {
            return false;
        }
        return true;
    }
}
