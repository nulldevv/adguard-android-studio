package com.fasterxml.jackson.databind.deser.impl;

/** CreatorCandidate.java */
public final class CreatorCandidate$Param {
    public final com.fasterxml.jackson.databind.introspect.AnnotatedParameter annotated;
    public final com.fasterxml.jackson.annotation.JacksonInject$Value injection;
    public final com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition propDef;

    public CreatorCandidate$Param(com.fasterxml.jackson.databind.introspect.AnnotatedParameter annotatedParameter, com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition beanPropertyDefinition, com.fasterxml.jackson.annotation.JacksonInject$Value value) {
        this.annotated = annotatedParameter;
        this.propDef = beanPropertyDefinition;
        this.injection = value;
    }

    public com.fasterxml.jackson.databind.PropertyName fullName() {
        com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition beanPropertyDefinition = this.propDef;
        if (beanPropertyDefinition != null) {
            return beanPropertyDefinition.getFullName();
        }
        return null;
    }

    public boolean hasFullName() {
        com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition beanPropertyDefinition = this.propDef;
        if (beanPropertyDefinition != null) {
            com.fasterxml.jackson.databind.PropertyName propertyName = beanPropertyDefinition.getFullName();
            return propertyName.hasSimpleName();
        }
        return false;
    }
}
