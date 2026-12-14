package com.fasterxml.jackson.databind.util;

/** Annotations.java */
public interface Annotations {
    java.lang.annotation.Annotation get(Class type);

    boolean has(Class type);

    boolean hasOneOf(Class[] array);

    int size();
}
