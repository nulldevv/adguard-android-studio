package com.fasterxml.jackson.databind.jsontype;

/** PolymorphicTypeValidator.java */
public abstract class PolymorphicTypeValidator implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    public PolymorphicTypeValidator() {}

    public abstract com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity validateBaseType(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.JavaType javaType);

    public abstract com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity validateSubClassName(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.JavaType javaType, String text);

    public abstract com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity validateSubType(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.JavaType javaType2);
}
