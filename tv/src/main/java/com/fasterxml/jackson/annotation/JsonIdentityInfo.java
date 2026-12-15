package com.fasterxml.jackson.annotation;

import com.fasterxml.jackson.annotation.SimpleObjectIdResolver;

@com.fasterxml.jackson.annotation.JacksonAnnotation
@java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
@java.lang.annotation.Target(value = {java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.TYPE, java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.PARAMETER})
public @interface JsonIdentityInfo {
    public Class generator();

    public String property() default "@id";

    public Class resolver() default SimpleObjectIdResolver.class;

    public Class scope() default Object.class;
}
