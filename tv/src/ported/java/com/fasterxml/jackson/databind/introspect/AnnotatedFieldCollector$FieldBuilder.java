package com.fasterxml.jackson.databind.introspect;

/** AnnotatedFieldCollector.java */
final class AnnotatedFieldCollector$FieldBuilder {
    public com.fasterxml.jackson.databind.introspect.AnnotationCollector annotations;
    public final java.lang.reflect.Field field;
    public final com.fasterxml.jackson.databind.introspect.TypeResolutionContext typeContext;

    public AnnotatedFieldCollector$FieldBuilder(com.fasterxml.jackson.databind.introspect.TypeResolutionContext typeResolutionContext, java.lang.reflect.Field field) {
        this.typeContext = typeResolutionContext;
        this.field = field;
        com.fasterxml.jackson.databind.introspect.AnnotationCollector annotationCollector = com.fasterxml.jackson.databind.introspect.AnnotationCollector.emptyCollector();
        this.annotations = annotationCollector;
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedField build() {
        com.fasterxml.jackson.databind.introspect.TypeResolutionContext typeResolutionContext = this.typeContext;
        java.lang.reflect.Field field2 = this.field;
        com.fasterxml.jackson.databind.introspect.AnnotationCollector annotationCollector = this.annotations;
        com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap = annotationCollector.asAnnotationMap();
        return new com.fasterxml.jackson.databind.introspect.AnnotatedField(typeResolutionContext, field2, annotationMap);
    }
}
