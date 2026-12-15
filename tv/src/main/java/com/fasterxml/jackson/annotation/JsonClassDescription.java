package com.fasterxml.jackson.annotation;

@com.fasterxml.jackson.annotation.JacksonAnnotation
@java.lang.annotation.Documented
@java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
@java.lang.annotation.Target(value = {java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.TYPE})
public @interface JsonClassDescription {
    public String value() default "";
}
