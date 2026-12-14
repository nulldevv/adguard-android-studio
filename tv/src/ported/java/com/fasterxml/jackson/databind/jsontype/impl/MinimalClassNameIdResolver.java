package com.fasterxml.jackson.databind.jsontype.impl;

/** MinimalClassNameIdResolver.java */
public class MinimalClassNameIdResolver extends com.fasterxml.jackson.databind.jsontype.impl.ClassNameIdResolver {
    protected final String _basePackageName;
    protected final String _basePackagePrefix;

    public MinimalClassNameIdResolver(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.type.TypeFactory typeFactory, com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator) {
        super(javaType, typeFactory, polymorphicTypeValidator);
        Class type = javaType.getRawClass();
        String text = type.getName();
        int value = text.lastIndexOf(46);
        if (value >= 0) {
            int value2 = (value + 1);
            String text2 = text.substring(0, value2);
            this._basePackagePrefix = text2;
            String text3 = text.substring(0, value);
            this._basePackageName = text3;
            return;
        }
        this._basePackageName = "";
        this._basePackagePrefix = ".";
    }

    public static com.fasterxml.jackson.databind.jsontype.impl.MinimalClassNameIdResolver construct(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator polymorphicTypeValidator) {
        com.fasterxml.jackson.databind.type.TypeFactory typeFactory = mapperConfig.getTypeFactory();
        return new com.fasterxml.jackson.databind.jsontype.impl.MinimalClassNameIdResolver(javaType, typeFactory, polymorphicTypeValidator);
    }

    public com.fasterxml.jackson.databind.JavaType _typeFromId(String text, com.fasterxml.jackson.databind.DatabindContext databindContext) {
        boolean flag = text.startsWith(".");
        if (!flag) {
            return super._typeFromId(text, databindContext);
        }
        int value = text.length();
        String text2 = this._basePackageName;
        int value2 = text2.length();
        int value3 = (value + value2);
        StringBuilder stringBuilder = new StringBuilder(value3);
        String text3 = this._basePackageName;
        boolean flag2 = text3.isEmpty();
        if (!flag2) {
            String text4 = this._basePackageName;
            stringBuilder.append(text4);
            stringBuilder.append(text);
            String text5 = stringBuilder.toString();
            return super._typeFromId(text5, databindContext);
        }
        String text6 = text.substring(1);
        stringBuilder.append(text6);
        String text7 = stringBuilder.toString();
        return super._typeFromId(text7, databindContext);
    }

    public com.fasterxml.jackson.annotation.JsonTypeInfo$Id getMechanism() {
        return com.fasterxml.jackson.annotation.JsonTypeInfo$Id.MINIMAL_CLASS;
    }

    public String idFromValue(Object object) {
        Class type = object.getClass();
        String text = type.getName();
        String text2 = this._basePackagePrefix;
        boolean flag = text.startsWith(text2);
        if (!flag) {
            return text;
        }
        String text3 = this._basePackagePrefix;
        int value = text3.length();
        int value2 = (value + -1);
        return text.substring(value2);
    }
}
