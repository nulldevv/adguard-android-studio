package com.fasterxml.jackson.databind;

/** PropertyNamingStrategies.java */
public abstract class PropertyNamingStrategies implements java.io.Serializable {
    public static final com.fasterxml.jackson.databind.PropertyNamingStrategy KEBAB_CASE;
    public static final com.fasterxml.jackson.databind.PropertyNamingStrategy LOWER_CAMEL_CASE;
    public static final com.fasterxml.jackson.databind.PropertyNamingStrategy LOWER_CASE;
    public static final com.fasterxml.jackson.databind.PropertyNamingStrategy LOWER_DOT_CASE;
    public static final com.fasterxml.jackson.databind.PropertyNamingStrategy SNAKE_CASE;
    public static final com.fasterxml.jackson.databind.PropertyNamingStrategy UPPER_CAMEL_CASE;
    private static final long serialVersionUID = 2L;

    static {
        com.fasterxml.jackson.databind.PropertyNamingStrategies$LowerCamelCaseStrategy lowerCamelCaseStrategy = new com.fasterxml.jackson.databind.PropertyNamingStrategies$LowerCamelCaseStrategy();
        LOWER_CAMEL_CASE = lowerCamelCaseStrategy;
        com.fasterxml.jackson.databind.PropertyNamingStrategies$UpperCamelCaseStrategy upperCamelCaseStrategy = new com.fasterxml.jackson.databind.PropertyNamingStrategies$UpperCamelCaseStrategy();
        UPPER_CAMEL_CASE = upperCamelCaseStrategy;
        com.fasterxml.jackson.databind.PropertyNamingStrategies$SnakeCaseStrategy snakeCaseStrategy = new com.fasterxml.jackson.databind.PropertyNamingStrategies$SnakeCaseStrategy();
        SNAKE_CASE = snakeCaseStrategy;
        com.fasterxml.jackson.databind.PropertyNamingStrategies$LowerCaseStrategy lowerCaseStrategy = new com.fasterxml.jackson.databind.PropertyNamingStrategies$LowerCaseStrategy();
        LOWER_CASE = lowerCaseStrategy;
        com.fasterxml.jackson.databind.PropertyNamingStrategies$KebabCaseStrategy kebabCaseStrategy = new com.fasterxml.jackson.databind.PropertyNamingStrategies$KebabCaseStrategy();
        KEBAB_CASE = kebabCaseStrategy;
        com.fasterxml.jackson.databind.PropertyNamingStrategies$LowerDotCaseStrategy lowerDotCaseStrategy = new com.fasterxml.jackson.databind.PropertyNamingStrategies$LowerDotCaseStrategy();
        LOWER_DOT_CASE = lowerDotCaseStrategy;
    }

    public PropertyNamingStrategies() {}
}
