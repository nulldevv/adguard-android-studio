package com.fasterxml.jackson.databind.introspect;

/** AnnotatedMethodCollector.java */
final class AnnotatedMethodCollector$MethodBuilder {
    public com.fasterxml.jackson.databind.introspect.AnnotationCollector annotations;
    public java.lang.reflect.Method method;
    public com.fasterxml.jackson.databind.introspect.TypeResolutionContext typeContext;

    public AnnotatedMethodCollector$MethodBuilder(com.fasterxml.jackson.databind.introspect.TypeResolutionContext typeResolutionContext, java.lang.reflect.Method method, com.fasterxml.jackson.databind.introspect.AnnotationCollector annotationCollector) {
        this.typeContext = typeResolutionContext;
        this.method = method;
        this.annotations = annotationCollector;
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedMethod build() {
        java.lang.reflect.Method method2 = this.method;
        if (method2 != null) {
            com.fasterxml.jackson.databind.introspect.TypeResolutionContext typeResolutionContext = this.typeContext;
            com.fasterxml.jackson.databind.introspect.AnnotationCollector annotationCollector = this.annotations;
            com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap = annotationCollector.asAnnotationMap();
            return new com.fasterxml.jackson.databind.introspect.AnnotatedMethod(typeResolutionContext, method2, annotationMap, (com.fasterxml.jackson.databind.introspect.AnnotationMap[]) null);
        }
        return null;
    }
}
