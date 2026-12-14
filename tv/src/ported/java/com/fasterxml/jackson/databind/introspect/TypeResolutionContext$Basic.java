package com.fasterxml.jackson.databind.introspect;

/** TypeResolutionContext.java */
public class TypeResolutionContext$Basic implements com.fasterxml.jackson.databind.introspect.TypeResolutionContext {
    private final com.fasterxml.jackson.databind.type.TypeBindings _bindings;
    private final com.fasterxml.jackson.databind.type.TypeFactory _typeFactory;

    public TypeResolutionContext$Basic(com.fasterxml.jackson.databind.type.TypeFactory typeFactory, com.fasterxml.jackson.databind.type.TypeBindings typeBindings) {
        this._typeFactory = typeFactory;
        this._bindings = typeBindings;
    }

    public com.fasterxml.jackson.databind.JavaType resolveType(java.lang.reflect.Type type) {
        com.fasterxml.jackson.databind.type.TypeFactory typeFactory = this._typeFactory;
        com.fasterxml.jackson.databind.type.TypeBindings typeBindings = this._bindings;
        return typeFactory.resolveMemberType(type, typeBindings);
    }
}
