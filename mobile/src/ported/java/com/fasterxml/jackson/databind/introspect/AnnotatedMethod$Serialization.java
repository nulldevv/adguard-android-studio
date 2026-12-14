package com.fasterxml.jackson.databind.introspect;

/** AnnotatedMethod.java */
final class AnnotatedMethod$Serialization implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected Class[] args;
    protected Class clazz;
    protected String name;

    public AnnotatedMethod$Serialization(java.lang.reflect.Method method) {
        Class type = method.getDeclaringClass();
        this.clazz = type;
        String text = method.getName();
        this.name = text;
        Class[] array = method.getParameterTypes();
        this.args = array;
    }
}
