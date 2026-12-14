package com.fasterxml.jackson.databind.jsontype;

/** SubtypeResolver.java */
public abstract class SubtypeResolver {
    public SubtypeResolver() {}

    public java.util.Collection collectAndResolveSubtypes(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass, com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector) {
        return this.collectAndResolveSubtypesByClass(mapperConfig, annotatedClass);
    }

    public java.util.Collection collectAndResolveSubtypes(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember, com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector, com.fasterxml.jackson.databind.JavaType javaType) {
        return this.collectAndResolveSubtypesByClass(mapperConfig, annotatedMember, javaType);
    }

    public java.util.Collection collectAndResolveSubtypesByClass(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = mapperConfig.getAnnotationIntrospector();
        return this.collectAndResolveSubtypes(annotatedClass, mapperConfig, annotationIntrospector);
    }

    public java.util.Collection collectAndResolveSubtypesByClass(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = mapperConfig.getAnnotationIntrospector();
        return this.collectAndResolveSubtypes(annotatedMember, mapperConfig, annotationIntrospector, javaType);
    }

    public java.util.Collection collectAndResolveSubtypesByTypeId(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = mapperConfig.getAnnotationIntrospector();
        return this.collectAndResolveSubtypes(annotatedClass, mapperConfig, annotationIntrospector);
    }

    public java.util.Collection collectAndResolveSubtypesByTypeId(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = mapperConfig.getAnnotationIntrospector();
        return this.collectAndResolveSubtypes(annotatedMember, mapperConfig, annotationIntrospector, javaType);
    }

    public com.fasterxml.jackson.databind.jsontype.SubtypeResolver copy() {
        return this;
    }

    public abstract void registerSubtypes(java.util.Collection collection);

    public abstract void registerSubtypes(com.fasterxml.jackson.databind.jsontype.NamedType[] array);

    public abstract void registerSubtypes(Class[] array);
}
