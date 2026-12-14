package com.fasterxml.jackson.databind.type;

/** TypeModifier.java */
public abstract class TypeModifier {
    public TypeModifier() {}

    public abstract com.fasterxml.jackson.databind.JavaType modifyType(com.fasterxml.jackson.databind.JavaType javaType, java.lang.reflect.Type type, com.fasterxml.jackson.databind.type.TypeBindings typeBindings, com.fasterxml.jackson.databind.type.TypeFactory typeFactory);
}
