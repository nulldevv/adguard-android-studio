package com.fasterxml.jackson.databind.introspect;

/** AnnotatedConstructor.java */
final class AnnotatedConstructor$Serialization implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected Class[] args;
    protected Class clazz;

    public AnnotatedConstructor$Serialization(java.lang.reflect.Constructor constructor) {
        Class type = constructor.getDeclaringClass();
        this.clazz = type;
        Class[] array = constructor.getParameterTypes();
        this.args = array;
    }
}
