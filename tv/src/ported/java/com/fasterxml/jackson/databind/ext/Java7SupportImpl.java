package com.fasterxml.jackson.databind.ext;

/** Java7SupportImpl.java */
public class Java7SupportImpl extends com.fasterxml.jackson.databind.ext.Java7Support {
    private final Class _bogus;

    public Java7SupportImpl() {
        super();
        Class type = java.beans.Transient.class;
        Class type2 = java.beans.ConstructorProperties.class;
        this._bogus = type2;
    }

    public com.fasterxml.jackson.databind.PropertyName findConstructorName(com.fasterxml.jackson.databind.introspect.AnnotatedParameter annotatedParameter) {
        com.fasterxml.jackson.databind.introspect.AnnotatedWithParams annotatedWithParams = annotatedParameter.getOwner();
        if (annotatedWithParams == null) {
            return null;
        }
        Class type = java.beans.ConstructorProperties.class;
        java.lang.annotation.Annotation annotation = ((com.fasterxml.jackson.databind.introspect.AnnotatedMember) annotatedWithParams).getAnnotation(type);
        java.beans.ConstructorProperties constructorProperties = (java.beans.ConstructorProperties) annotation;
        if (constructorProperties == null) {
            return null;
        }
        String[] array = constructorProperties.value();
        int value = annotatedParameter.getIndex();
        int length = array.length;
        if (value >= length) {
            return null;
        }
        String text = array[value];
        return com.fasterxml.jackson.databind.PropertyName.construct(text);
    }

    public Boolean findTransient(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        Class type = java.beans.Transient.class;
        java.lang.annotation.Annotation annotation = annotated.getAnnotation(type);
        java.beans.Transient item = (java.beans.Transient) annotation;
        if (item == null) {
            return null;
        }
        boolean flag = item.value();
        return Boolean.valueOf(flag);
    }

    public Boolean hasCreatorAnnotation(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        Class type = java.beans.ConstructorProperties.class;
        java.lang.annotation.Annotation annotation = annotated.getAnnotation(type);
        java.beans.ConstructorProperties constructorProperties = (java.beans.ConstructorProperties) annotation;
        if (constructorProperties == null) {
            return null;
        }
        return Boolean.TRUE;
    }
}
