package com.fasterxml.jackson.annotation;

import com.fasterxml.jackson.annotation.JsonProperty$Access;

@com.fasterxml.jackson.annotation.JacksonAnnotation
@java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
@java.lang.annotation.Target(value = {java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.PARAMETER})
public @interface JsonProperty {
    public static final int INDEX_UNKNOWN = -1;
    public static final String USE_DEFAULT_NAME = "";

    public JsonProperty$Access access() default JsonProperty$Access.AUTO;

    public String defaultValue() default "";

    public int index() default -1;

    public String namespace() default "";

    public boolean required() default false;

    public String value() default "";
}
