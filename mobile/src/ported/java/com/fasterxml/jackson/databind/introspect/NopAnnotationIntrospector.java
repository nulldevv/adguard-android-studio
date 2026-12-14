package com.fasterxml.jackson.databind.introspect;

/** NopAnnotationIntrospector.java */
public abstract class NopAnnotationIntrospector extends com.fasterxml.jackson.databind.AnnotationIntrospector implements java.io.Serializable {
    public static final com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector instance;
    private static final long serialVersionUID = 1L;

    static {
        com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector$1 item = new com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector$1();
        instance = item;
    }

    public NopAnnotationIntrospector() {
        super();
    }

    public com.fasterxml.jackson.core.Version version() {
        return com.fasterxml.jackson.core.Version.unknownVersion();
    }
}
