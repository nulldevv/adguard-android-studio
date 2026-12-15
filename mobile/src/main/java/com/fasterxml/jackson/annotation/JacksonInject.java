package com.fasterxml.jackson.annotation;

import com.fasterxml.jackson.annotation.OptBoolean;

@com.fasterxml.jackson.annotation.JacksonAnnotation
@java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
@java.lang.annotation.Target(value = {java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.PARAMETER})
public @interface JacksonInject {
    public OptBoolean useInput() default OptBoolean.DEFAULT;

    public String value() default "";
}
