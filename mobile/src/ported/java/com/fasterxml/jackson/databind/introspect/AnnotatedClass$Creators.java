package com.fasterxml.jackson.databind.introspect;

/** AnnotatedClass.java */
public final class AnnotatedClass$Creators {
    public final java.util.List constructors;
    public final java.util.List creatorMethods;
    public final com.fasterxml.jackson.databind.introspect.AnnotatedConstructor defaultConstructor;

    public AnnotatedClass$Creators(com.fasterxml.jackson.databind.introspect.AnnotatedConstructor annotatedConstructor, java.util.List list, java.util.List list2) {
        this.defaultConstructor = annotatedConstructor;
        this.constructors = list;
        this.creatorMethods = list2;
    }
}
