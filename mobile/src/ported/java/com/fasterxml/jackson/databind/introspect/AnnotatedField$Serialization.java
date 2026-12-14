package com.fasterxml.jackson.databind.introspect;

/** AnnotatedField.java */
final class AnnotatedField$Serialization implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected Class clazz;
    protected String name;

    public AnnotatedField$Serialization(java.lang.reflect.Field field) {
        Class type = field.getDeclaringClass();
        this.clazz = type;
        String text = field.getName();
        this.name = text;
    }
}
