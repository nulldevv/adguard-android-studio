package com.fasterxml.jackson.databind.jsontype;

/** PolymorphicTypeValidator.java */
public abstract class PolymorphicTypeValidator$Base extends com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    public PolymorphicTypeValidator$Base() {
        super();
    }

    public com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity validateBaseType(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.JavaType javaType) {
        return com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.INDETERMINATE;
    }

    public com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity validateSubClassName(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.JavaType javaType, String text) {
        return com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.INDETERMINATE;
    }

    public com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity validateSubType(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.JavaType javaType2) {
        return com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.INDETERMINATE;
    }
}
