package com.fasterxml.jackson.annotation;

import com.fasterxml.jackson.annotation.JsonFormat$Feature;
import com.fasterxml.jackson.annotation.JsonFormat$Shape;
import com.fasterxml.jackson.annotation.OptBoolean;

@com.fasterxml.jackson.annotation.JacksonAnnotation
@java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
@java.lang.annotation.Target(value = {java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.PARAMETER, java.lang.annotation.ElementType.TYPE})
public @interface JsonFormat {
    public static final String DEFAULT_LOCALE = "##default";
    public static final String DEFAULT_TIMEZONE = "##default";

    public OptBoolean lenient() default OptBoolean.DEFAULT;

    public String locale() default "##default";

    public String pattern() default "";

    public JsonFormat$Shape shape() default JsonFormat$Shape.ANY;

    public String timezone() default "##default";

    public JsonFormat$Feature[] with() default {};

    public JsonFormat$Feature[] without() default {};
}
