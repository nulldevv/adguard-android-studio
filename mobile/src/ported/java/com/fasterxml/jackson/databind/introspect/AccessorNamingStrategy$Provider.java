package com.fasterxml.jackson.databind.introspect;

/** AccessorNamingStrategy.java */
public abstract class AccessorNamingStrategy$Provider implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    public AccessorNamingStrategy$Provider() {}

    public abstract com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy forBuilder(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass, com.fasterxml.jackson.databind.BeanDescription beanDescription);

    public abstract com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy forPOJO(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass);

    public abstract com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy forRecord(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass);
}
