package com.fasterxml.jackson.databind;

/** PropertyNamingStrategy.java */
public class PropertyNamingStrategy implements java.io.Serializable {
    public static final com.fasterxml.jackson.databind.PropertyNamingStrategy CAMEL_CASE_TO_LOWER_CASE_WITH_UNDERSCORES;
    public static final com.fasterxml.jackson.databind.PropertyNamingStrategy KEBAB_CASE;
    public static final com.fasterxml.jackson.databind.PropertyNamingStrategy LOWER_CAMEL_CASE;
    public static final com.fasterxml.jackson.databind.PropertyNamingStrategy LOWER_CASE;
    public static final com.fasterxml.jackson.databind.PropertyNamingStrategy LOWER_DOT_CASE;
    public static final com.fasterxml.jackson.databind.PropertyNamingStrategy PASCAL_CASE_TO_CAMEL_CASE;
    public static final com.fasterxml.jackson.databind.PropertyNamingStrategy SNAKE_CASE;
    public static final com.fasterxml.jackson.databind.PropertyNamingStrategy UPPER_CAMEL_CASE;
    private static final long serialVersionUID = 2L;

    static {
        com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy = new com.fasterxml.jackson.databind.PropertyNamingStrategy();
        LOWER_CAMEL_CASE = propertyNamingStrategy;
        com.fasterxml.jackson.databind.PropertyNamingStrategy$UpperCamelCaseStrategy upperCamelCaseStrategy = new com.fasterxml.jackson.databind.PropertyNamingStrategy$UpperCamelCaseStrategy();
        UPPER_CAMEL_CASE = upperCamelCaseStrategy;
        com.fasterxml.jackson.databind.PropertyNamingStrategy$SnakeCaseStrategy snakeCaseStrategy = new com.fasterxml.jackson.databind.PropertyNamingStrategy$SnakeCaseStrategy();
        SNAKE_CASE = snakeCaseStrategy;
        com.fasterxml.jackson.databind.PropertyNamingStrategy$LowerCaseStrategy lowerCaseStrategy = new com.fasterxml.jackson.databind.PropertyNamingStrategy$LowerCaseStrategy();
        LOWER_CASE = lowerCaseStrategy;
        com.fasterxml.jackson.databind.PropertyNamingStrategy$KebabCaseStrategy kebabCaseStrategy = new com.fasterxml.jackson.databind.PropertyNamingStrategy$KebabCaseStrategy();
        KEBAB_CASE = kebabCaseStrategy;
        com.fasterxml.jackson.databind.PropertyNamingStrategy$LowerDotCaseStrategy lowerDotCaseStrategy = new com.fasterxml.jackson.databind.PropertyNamingStrategy$LowerDotCaseStrategy();
        LOWER_DOT_CASE = lowerDotCaseStrategy;
        CAMEL_CASE_TO_LOWER_CASE_WITH_UNDERSCORES = snakeCaseStrategy;
        PASCAL_CASE_TO_CAMEL_CASE = upperCamelCaseStrategy;
    }

    public PropertyNamingStrategy() {}

    public String nameForConstructorParameter(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedParameter annotatedParameter, String text) {
        return text;
    }

    public String nameForField(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedField annotatedField, String text) {
        return text;
    }

    public String nameForGetterMethod(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod, String text) {
        return text;
    }

    public String nameForSetterMethod(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod, String text) {
        return text;
    }
}
