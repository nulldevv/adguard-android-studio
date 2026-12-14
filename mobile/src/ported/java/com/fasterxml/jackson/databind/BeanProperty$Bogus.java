package com.fasterxml.jackson.databind;

/** BeanProperty.java */
public class BeanProperty$Bogus implements com.fasterxml.jackson.databind.BeanProperty {
    public BeanProperty$Bogus() {}

    public void depositSchemaProperty(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor jsonObjectFormatVisitor, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {

    }

    public java.util.List findAliases(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig) {
        return java.util.Collections.emptyList();
    }

    public com.fasterxml.jackson.annotation.JsonFormat$Value findFormatOverrides(com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector) {
        return com.fasterxml.jackson.annotation.JsonFormat$Value.empty();
    }

    public com.fasterxml.jackson.annotation.JsonFormat$Value findPropertyFormat(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, Class type) {
        return com.fasterxml.jackson.annotation.JsonFormat$Value.empty();
    }

    public com.fasterxml.jackson.annotation.JsonInclude$Value findPropertyInclusion(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, Class type) {
        return null;
    }

    public java.lang.annotation.Annotation getAnnotation(Class type) {
        return null;
    }

    public java.lang.annotation.Annotation getContextAnnotation(Class type) {
        return null;
    }

    public com.fasterxml.jackson.databind.PropertyName getFullName() {
        return com.fasterxml.jackson.databind.PropertyName.NO_NAME;
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedMember getMember() {
        return null;
    }

    public com.fasterxml.jackson.databind.PropertyMetadata getMetadata() {
        return com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED_OR_OPTIONAL;
    }

    public String getName() {
        return "";
    }

    public com.fasterxml.jackson.databind.JavaType getType() {
        return com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
    }

    public com.fasterxml.jackson.databind.PropertyName getWrapperName() {
        return null;
    }

    public boolean isRequired() {
        return false;
    }

    public boolean isVirtual() {
        return false;
    }
}
