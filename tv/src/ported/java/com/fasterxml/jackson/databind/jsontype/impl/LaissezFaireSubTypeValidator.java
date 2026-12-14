package com.fasterxml.jackson.databind.jsontype.impl;

/** LaissezFaireSubTypeValidator.java */
public final class LaissezFaireSubTypeValidator extends com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Base {
    public static final com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator instance;
    private static final long serialVersionUID = 1L;

    static {
        com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator laissezFaireSubTypeValidator = new com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator();
        instance = laissezFaireSubTypeValidator;
    }

    public LaissezFaireSubTypeValidator() {
        super();
    }

    public com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity validateBaseType(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.JavaType javaType) {
        return com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.INDETERMINATE;
    }

    public com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity validateSubClassName(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.JavaType javaType, String text) {
        return com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.ALLOWED;
    }

    public com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity validateSubType(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.JavaType javaType2) {
        return com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.ALLOWED;
    }
}
