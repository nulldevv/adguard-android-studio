package com.fasterxml.jackson.databind.introspect;

/** AnnotationCollector.java */
class AnnotationCollector$EmptyCollector extends com.fasterxml.jackson.databind.introspect.AnnotationCollector {
    public static final com.fasterxml.jackson.databind.introspect.AnnotationCollector$EmptyCollector instance;

    static {
        com.fasterxml.jackson.databind.introspect.AnnotationCollector$EmptyCollector emptyCollector = new com.fasterxml.jackson.databind.introspect.AnnotationCollector$EmptyCollector((Object) null);
        instance = emptyCollector;
    }

    public AnnotationCollector$EmptyCollector(Object object) {
        super(object);
    }

    public com.fasterxml.jackson.databind.introspect.AnnotationCollector addOrOverride(java.lang.annotation.Annotation annotation) {
        Object object = this._data;
        Class type = annotation.annotationType();
        com.fasterxml.jackson.databind.introspect.AnnotationCollector$OneCollector oneCollector = new com.fasterxml.jackson.databind.introspect.AnnotationCollector$OneCollector(object, type, annotation);
        return oneCollector;
    }

    public com.fasterxml.jackson.databind.introspect.AnnotationMap asAnnotationMap() {
        return new com.fasterxml.jackson.databind.introspect.AnnotationMap();
    }

    public com.fasterxml.jackson.databind.util.Annotations asAnnotations() {
        return com.fasterxml.jackson.databind.introspect.AnnotationCollector.NO_ANNOTATIONS;
    }

    public boolean isPresent(java.lang.annotation.Annotation annotation) {
        return false;
    }
}
