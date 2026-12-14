package com.fasterxml.jackson.databind.module;

/** SimpleAbstractTypeResolver.java */
public class SimpleAbstractTypeResolver extends com.fasterxml.jackson.databind.AbstractTypeResolver implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected final java.util.HashMap _mappings;

    public SimpleAbstractTypeResolver() {
        super();
        java.util.HashMap hashMap = new java.util.HashMap();
        this._mappings = hashMap;
    }

    public com.fasterxml.jackson.databind.module.SimpleAbstractTypeResolver addMapping(Class type, Class type2) {
        if (type == type2) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Cannot add mapping from class to itself");
            throw illegalArgumentException;
        }
        boolean flag = type.isAssignableFrom(type2);
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot add mapping from class ");
            String text = type.getName();
            stringBuilder.append(text);
            stringBuilder.append(" to ");
            String text2 = type2.getName();
            stringBuilder.append(text2);
            stringBuilder.append(", as latter is not a subtype of former");
            String text3 = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text3);
            throw illegalArgumentException2;
        }
        int value = type.getModifiers();
        boolean flag2 = java.lang.reflect.Modifier.isAbstract(value);
        if (!flag2) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Cannot add mapping from class ");
            String text4 = type.getName();
            stringBuilder2.append(text4);
            stringBuilder2.append(" since it is not abstract");
            String text5 = stringBuilder2.toString();
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text5);
            throw illegalArgumentException3;
        }
        java.util.HashMap hashMap = this._mappings;
        com.fasterxml.jackson.databind.type.ClassKey classKey = new com.fasterxml.jackson.databind.type.ClassKey(type);
        hashMap.put((Object) classKey, (Object) type2);
        return this;
    }

    public com.fasterxml.jackson.databind.JavaType findTypeMapping(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.JavaType javaType) {
        Class type = javaType.getRawClass();
        java.util.HashMap hashMap = this._mappings;
        com.fasterxml.jackson.databind.type.ClassKey classKey = new com.fasterxml.jackson.databind.type.ClassKey(type);
        Object object = hashMap.get((Object) classKey);
        Class type2 = (Class) object;
        if (type2 != null) {
            com.fasterxml.jackson.databind.type.TypeFactory typeFactory = ((com.fasterxml.jackson.databind.cfg.MapperConfig) deserializationConfig).getTypeFactory();
            return typeFactory.constructSpecializedType(javaType, type2);
        }
        return null;
    }

    public com.fasterxml.jackson.databind.JavaType resolveAbstractType(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription) {
        return null;
    }

    public com.fasterxml.jackson.databind.JavaType resolveAbstractType(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.JavaType javaType) {
        return null;
    }
}
