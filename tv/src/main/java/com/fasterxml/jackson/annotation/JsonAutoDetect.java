package com.fasterxml.jackson.annotation;

import com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility;

@com.fasterxml.jackson.annotation.JacksonAnnotation
@java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
@java.lang.annotation.Target(value = {java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.TYPE})
public @interface JsonAutoDetect {
    public JsonAutoDetect$Visibility creatorVisibility() default JsonAutoDetect$Visibility.DEFAULT;

    public JsonAutoDetect$Visibility fieldVisibility() default JsonAutoDetect$Visibility.DEFAULT;

    public JsonAutoDetect$Visibility getterVisibility() default JsonAutoDetect$Visibility.DEFAULT;

    public JsonAutoDetect$Visibility isGetterVisibility() default JsonAutoDetect$Visibility.DEFAULT;

    public JsonAutoDetect$Visibility setterVisibility() default JsonAutoDetect$Visibility.DEFAULT;
}
