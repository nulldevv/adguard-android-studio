package com.fasterxml.jackson.databind.introspect;

/** AccessorNamingStrategy.java */
public class AccessorNamingStrategy$Base extends com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    public AccessorNamingStrategy$Base() {
        super();
    }

    public String findNameForIsGetter(com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod, String text) {
        return null;
    }

    public String findNameForMutator(com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod, String text) {
        return null;
    }

    public String findNameForRegularGetter(com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod, String text) {
        return null;
    }

    public String modifyFieldName(com.fasterxml.jackson.databind.introspect.AnnotatedField annotatedField, String text) {
        return text;
    }
}
