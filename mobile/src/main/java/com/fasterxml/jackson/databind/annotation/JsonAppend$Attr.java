package com.fasterxml.jackson.databind.annotation;

import com.fasterxml.jackson.annotation.JsonInclude$Include;

/** JsonAppend.java */
public @interface JsonAppend$Attr {
    JsonInclude$Include include() default JsonInclude$Include.NON_NULL;

    String propName() default "";

    String propNamespace() default "";

    boolean required() default false;

    String value();
}
