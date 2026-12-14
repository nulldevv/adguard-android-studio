package com.fasterxml.jackson.databind.introspect;

/** AnnotationCollector.java */
public abstract class AnnotationCollector {
    protected static final com.fasterxml.jackson.databind.util.Annotations NO_ANNOTATIONS;
    protected final Object _data;

    static {
        com.fasterxml.jackson.databind.introspect.AnnotationCollector$NoAnnotations noAnnotations = new com.fasterxml.jackson.databind.introspect.AnnotationCollector$NoAnnotations();
        NO_ANNOTATIONS = noAnnotations;
    }

    public AnnotationCollector(Object object) {
        this._data = object;
    }

    public static com.fasterxml.jackson.databind.util.Annotations emptyAnnotations() {
        return com.fasterxml.jackson.databind.introspect.AnnotationCollector.NO_ANNOTATIONS;
    }

    public static com.fasterxml.jackson.databind.introspect.AnnotationCollector emptyCollector() {
        com.fasterxml.jackson.databind.introspect.AnnotationCollector$EmptyCollector emptyCollector = com.fasterxml.jackson.databind.introspect.AnnotationCollector$EmptyCollector.instance;
        return emptyCollector;
    }

    public static com.fasterxml.jackson.databind.introspect.AnnotationCollector emptyCollector(Object object) {
        com.fasterxml.jackson.databind.introspect.AnnotationCollector$EmptyCollector emptyCollector = new com.fasterxml.jackson.databind.introspect.AnnotationCollector$EmptyCollector(object);
        return emptyCollector;
    }

    public abstract com.fasterxml.jackson.databind.introspect.AnnotationCollector addOrOverride(java.lang.annotation.Annotation annotation);

    public abstract com.fasterxml.jackson.databind.introspect.AnnotationMap asAnnotationMap();

    public abstract com.fasterxml.jackson.databind.util.Annotations asAnnotations();

    public Object getData() {
        return this._data;
    }

    public abstract boolean isPresent(java.lang.annotation.Annotation annotation);
}
