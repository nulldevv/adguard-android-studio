package com.fasterxml.jackson.annotation;

import com.fasterxml.jackson.annotation.JsonInclude$Include;

@com.fasterxml.jackson.annotation.JacksonAnnotation
@java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
@java.lang.annotation.Target(value = {java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.TYPE, java.lang.annotation.ElementType.PARAMETER})
public @interface JsonInclude {
    public JsonInclude$Include content() default JsonInclude$Include.ALWAYS;

    public Class contentFilter() default Void.class;

    public JsonInclude$Include value() default JsonInclude$Include.ALWAYS;

    public Class valueFilter() default Void.class;
}
