package com.fasterxml.jackson.annotation;

import com.fasterxml.jackson.annotation.JsonTypeInfo$As;
import com.fasterxml.jackson.annotation.JsonTypeInfo$Id;

@com.fasterxml.jackson.annotation.JacksonAnnotation
@java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
@java.lang.annotation.Target(value = {java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.TYPE, java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.PARAMETER})
public @interface JsonTypeInfo {
    public Class defaultImpl() default JsonTypeInfo.class;

    public JsonTypeInfo$As include() default JsonTypeInfo$As.PROPERTY;

    public String property() default "";

    public JsonTypeInfo$Id use();

    public boolean visible() default false;
}
