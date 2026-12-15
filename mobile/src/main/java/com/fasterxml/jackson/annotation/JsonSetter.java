package com.fasterxml.jackson.annotation;

import com.fasterxml.jackson.annotation.Nulls;

@com.fasterxml.jackson.annotation.JacksonAnnotation
@java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
@java.lang.annotation.Target(value = {java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.PARAMETER})
public @interface JsonSetter {
    public Nulls contentNulls() default Nulls.DEFAULT;

    public Nulls nulls() default Nulls.DEFAULT;

    public String value() default "";
}
