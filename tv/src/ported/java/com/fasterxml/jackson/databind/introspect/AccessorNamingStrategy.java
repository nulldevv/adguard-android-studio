package com.fasterxml.jackson.databind.introspect;

/** AccessorNamingStrategy.java */
public abstract class AccessorNamingStrategy {
    public AccessorNamingStrategy() {}

    public abstract String findNameForIsGetter(com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod, String text);

    public abstract String findNameForMutator(com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod, String text);

    public abstract String findNameForRegularGetter(com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod, String text);

    public abstract String modifyFieldName(com.fasterxml.jackson.databind.introspect.AnnotatedField annotatedField, String text);
}
