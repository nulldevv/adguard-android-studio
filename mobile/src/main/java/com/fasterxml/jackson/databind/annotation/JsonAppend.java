package com.fasterxml.jackson.databind.annotation;

import com.fasterxml.jackson.databind.annotation.JsonAppend$Attr;
import com.fasterxml.jackson.databind.annotation.JsonAppend$Prop;

@com.fasterxml.jackson.annotation.JacksonAnnotation
@java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
@java.lang.annotation.Target(value = {java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.TYPE})
public @interface JsonAppend {
    public JsonAppend$Attr[] attrs() default {};

    public boolean prepend() default false;

    public JsonAppend$Prop[] props() default {};
}
