package com.fasterxml.jackson.databind.jsonschema;

@com.fasterxml.jackson.annotation.JacksonAnnotation
@java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.RUNTIME)
@java.lang.annotation.Target(value = {java.lang.annotation.ElementType.TYPE})
public @interface JsonSerializableSchema {
    public static final String NO_VALUE = "##irrelevant";

    public String id() default "";

    public String schemaItemDefinition() default "##irrelevant";

    public String schemaObjectPropertiesDefinition() default "##irrelevant";

    public String schemaType() default "any";
}
