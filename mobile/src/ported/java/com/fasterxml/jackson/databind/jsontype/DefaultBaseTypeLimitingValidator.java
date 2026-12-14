package com.fasterxml.jackson.databind.jsontype;

/** DefaultBaseTypeLimitingValidator.java */
public class DefaultBaseTypeLimitingValidator extends com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    public DefaultBaseTypeLimitingValidator() {
        super();
    }

    public boolean isSafeSubType(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.JavaType javaType2) {
        return true;
    }

    public boolean isUnsafeBaseType(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.jsontype.DefaultBaseTypeLimitingValidator$UnsafeBaseTypes unsafeBaseTypes = com.fasterxml.jackson.databind.jsontype.DefaultBaseTypeLimitingValidator$UnsafeBaseTypes.instance;
        Class type = javaType.getRawClass();
        return unsafeBaseTypes.isUnsafeBaseType(type);
    }

    public com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity validateBaseType(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.JavaType javaType) {
        boolean flag = this.isUnsafeBaseType(mapperConfig, javaType);
        if (!flag) {
            return com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.INDETERMINATE;
        }
        return com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.DENIED;
    }

    public com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity validateSubClassName(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.JavaType javaType, String text) {
        return com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.INDETERMINATE;
    }

    public com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity validateSubType(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.JavaType javaType2) {
        boolean flag = this.isSafeSubType(mapperConfig, javaType, javaType2);
        if (!flag) {
            return com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.DENIED;
        }
        com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity validity = com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.ALLOWED;
        return validity;
    }
}
