package com.fasterxml.jackson.annotation;

/** JsonSubTypes.java */
public @interface JsonSubTypes$Type {
    String name() default "";

    String[] names() default {};

    Class value();
}
