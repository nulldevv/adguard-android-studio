package com.fasterxml.jackson.databind.introspect;

/** TypeResolutionContext.java */
public class TypeResolutionContext$Empty implements com.fasterxml.jackson.databind.introspect.TypeResolutionContext {
    private final com.fasterxml.jackson.databind.type.TypeFactory _typeFactory;

    public TypeResolutionContext$Empty(com.fasterxml.jackson.databind.type.TypeFactory typeFactory) {
        this._typeFactory = typeFactory;
    }

    public com.fasterxml.jackson.databind.JavaType resolveType(java.lang.reflect.Type type) {
        com.fasterxml.jackson.databind.type.TypeFactory typeFactory = this._typeFactory;
        return typeFactory.constructType(type);
    }
}
