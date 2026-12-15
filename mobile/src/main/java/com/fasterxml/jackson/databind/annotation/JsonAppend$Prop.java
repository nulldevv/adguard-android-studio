package com.fasterxml.jackson.databind.annotation;

import com.fasterxml.jackson.annotation.JsonInclude$Include;

/** JsonAppend.java */
public @interface JsonAppend$Prop {
    JsonInclude$Include include() default JsonInclude$Include.NON_NULL;

    String name() default "";

    String namespace() default "";

    boolean required() default false;

    Class type() default Object.class;

    Class value();
}
