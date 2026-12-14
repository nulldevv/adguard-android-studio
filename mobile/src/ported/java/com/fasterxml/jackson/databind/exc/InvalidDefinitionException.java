package com.fasterxml.jackson.databind.exc;

/** InvalidDefinitionException.java */
public class InvalidDefinitionException extends com.fasterxml.jackson.databind.JsonMappingException {
    protected transient com.fasterxml.jackson.databind.BeanDescription _beanDesc;
    protected transient com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition _property;
    protected final com.fasterxml.jackson.databind.JavaType _type;

    public InvalidDefinitionException(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition beanPropertyDefinition) {
        super((java.io.Closeable) jsonGenerator, text);
        if (beanDescription != null) {
            com.fasterxml.jackson.databind.JavaType javaType = beanDescription.getType();
            this._type = javaType;
            this._beanDesc = beanDescription;
            this._property = beanPropertyDefinition;
            return;
        }
        this._type = null;
        this._beanDesc = beanDescription;
        this._property = beanPropertyDefinition;
    }

    public InvalidDefinitionException(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text, com.fasterxml.jackson.databind.JavaType javaType) {
        super((java.io.Closeable) jsonGenerator, text);
        this._type = javaType;
        this._beanDesc = null;
        this._property = null;
    }

    public InvalidDefinitionException(com.fasterxml.jackson.core.JsonParser jsonParser, String text, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition beanPropertyDefinition) {
        super((java.io.Closeable) jsonParser, text);
        if (beanDescription != null) {
            com.fasterxml.jackson.databind.JavaType javaType = beanDescription.getType();
            this._type = javaType;
            this._beanDesc = beanDescription;
            this._property = beanPropertyDefinition;
            return;
        }
        this._type = null;
        this._beanDesc = beanDescription;
        this._property = beanPropertyDefinition;
    }

    public InvalidDefinitionException(com.fasterxml.jackson.core.JsonParser jsonParser, String text, com.fasterxml.jackson.databind.JavaType javaType) {
        super((java.io.Closeable) jsonParser, text);
        this._type = javaType;
        this._beanDesc = null;
        this._property = null;
    }

    public static com.fasterxml.jackson.databind.exc.InvalidDefinitionException from(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition beanPropertyDefinition) {
        return new com.fasterxml.jackson.databind.exc.InvalidDefinitionException(jsonGenerator, text, beanDescription, beanPropertyDefinition);
    }

    public static com.fasterxml.jackson.databind.exc.InvalidDefinitionException from(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text, com.fasterxml.jackson.databind.JavaType javaType) {
        return new com.fasterxml.jackson.databind.exc.InvalidDefinitionException(jsonGenerator, text, javaType);
    }

    public static com.fasterxml.jackson.databind.exc.InvalidDefinitionException from(com.fasterxml.jackson.core.JsonParser jsonParser, String text, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition beanPropertyDefinition) {
        return new com.fasterxml.jackson.databind.exc.InvalidDefinitionException(jsonParser, text, beanDescription, beanPropertyDefinition);
    }

    public static com.fasterxml.jackson.databind.exc.InvalidDefinitionException from(com.fasterxml.jackson.core.JsonParser jsonParser, String text, com.fasterxml.jackson.databind.JavaType javaType) {
        return new com.fasterxml.jackson.databind.exc.InvalidDefinitionException(jsonParser, text, javaType);
    }

    public com.fasterxml.jackson.databind.BeanDescription getBeanDescription() {
        return this._beanDesc;
    }

    public com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition getProperty() {
        return this._property;
    }

    public com.fasterxml.jackson.databind.JavaType getType() {
        return this._type;
    }
}
