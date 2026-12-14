package com.fasterxml.jackson.databind.cfg;

/** HandlerInstantiator.java */
public abstract class HandlerInstantiator {
    public HandlerInstantiator() {}

    public com.fasterxml.jackson.databind.util.Converter converterInstance(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated, Class type) {
        return null;
    }

    public abstract com.fasterxml.jackson.databind.JsonDeserializer deserializerInstance(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated, Class type);

    public Object includeFilterInstance(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition beanPropertyDefinition, Class type) {
        return null;
    }

    public abstract com.fasterxml.jackson.databind.KeyDeserializer keyDeserializerInstance(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated, Class type);

    public com.fasterxml.jackson.databind.PropertyNamingStrategy namingStrategyInstance(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated, Class type) {
        return null;
    }

    public com.fasterxml.jackson.annotation.ObjectIdGenerator objectIdGeneratorInstance(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated, Class type) {
        return null;
    }

    public com.fasterxml.jackson.annotation.ObjectIdResolver resolverIdGeneratorInstance(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated, Class type) {
        return null;
    }

    public abstract com.fasterxml.jackson.databind.JsonSerializer serializerInstance(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated, Class type);

    public abstract com.fasterxml.jackson.databind.jsontype.TypeIdResolver typeIdResolverInstance(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated, Class type);

    public abstract com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilderInstance(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated, Class type);

    public com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiatorInstance(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated, Class type) {
        return null;
    }

    public com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter virtualPropertyWriterInstance(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, Class type) {
        return null;
    }
}
