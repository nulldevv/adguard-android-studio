package com.fasterxml.jackson.databind.deser;

/** DeserializerFactory.java */
public abstract class DeserializerFactory {
    protected static final com.fasterxml.jackson.databind.deser.Deserializers[] NO_DESERIALIZERS;

    static {
        com.fasterxml.jackson.databind.deser.Deserializers[] array = new com.fasterxml.jackson.databind.deser.Deserializers[0];
        NO_DESERIALIZERS = array;
    }

    public DeserializerFactory() {}

    public abstract com.fasterxml.jackson.databind.JsonDeserializer createArrayDeserializer(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.type.ArrayType arrayType, com.fasterxml.jackson.databind.BeanDescription beanDescription);

    public abstract com.fasterxml.jackson.databind.JsonDeserializer createBeanDeserializer(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.BeanDescription beanDescription);

    public abstract com.fasterxml.jackson.databind.JsonDeserializer createBuilderBasedDeserializer(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.BeanDescription beanDescription, Class type);

    public abstract com.fasterxml.jackson.databind.JsonDeserializer createCollectionDeserializer(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.type.CollectionType collectionType, com.fasterxml.jackson.databind.BeanDescription beanDescription);

    public abstract com.fasterxml.jackson.databind.JsonDeserializer createCollectionLikeDeserializer(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.type.CollectionLikeType collectionLikeType, com.fasterxml.jackson.databind.BeanDescription beanDescription);

    public abstract com.fasterxml.jackson.databind.JsonDeserializer createEnumDeserializer(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.BeanDescription beanDescription);

    public abstract com.fasterxml.jackson.databind.KeyDeserializer createKeyDeserializer(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.JavaType javaType);

    public abstract com.fasterxml.jackson.databind.JsonDeserializer createMapDeserializer(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.type.MapType mapType, com.fasterxml.jackson.databind.BeanDescription beanDescription);

    public abstract com.fasterxml.jackson.databind.JsonDeserializer createMapLikeDeserializer(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.type.MapLikeType mapLikeType, com.fasterxml.jackson.databind.BeanDescription beanDescription);

    public abstract com.fasterxml.jackson.databind.JsonDeserializer createReferenceDeserializer(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.type.ReferenceType referenceType, com.fasterxml.jackson.databind.BeanDescription beanDescription);

    public abstract com.fasterxml.jackson.databind.JsonDeserializer createTreeDeserializer(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.BeanDescription beanDescription);

    public abstract com.fasterxml.jackson.databind.jsontype.TypeDeserializer findTypeDeserializer(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.JavaType javaType);

    public abstract com.fasterxml.jackson.databind.deser.ValueInstantiator findValueInstantiator(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.BeanDescription beanDescription);

    public abstract boolean hasExplicitDeserializerFor(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, Class type);

    public abstract com.fasterxml.jackson.databind.JavaType mapAbstractType(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.JavaType javaType);

    public abstract com.fasterxml.jackson.databind.deser.DeserializerFactory withAbstractTypeResolver(com.fasterxml.jackson.databind.AbstractTypeResolver abstractTypeResolver);

    public abstract com.fasterxml.jackson.databind.deser.DeserializerFactory withAdditionalDeserializers(com.fasterxml.jackson.databind.deser.Deserializers deserializers);

    public abstract com.fasterxml.jackson.databind.deser.DeserializerFactory withAdditionalKeyDeserializers(com.fasterxml.jackson.databind.deser.KeyDeserializers keyDeserializers);

    public abstract com.fasterxml.jackson.databind.deser.DeserializerFactory withDeserializerModifier(com.fasterxml.jackson.databind.deser.BeanDeserializerModifier beanDeserializerModifier);

    public abstract com.fasterxml.jackson.databind.deser.DeserializerFactory withValueInstantiators(com.fasterxml.jackson.databind.deser.ValueInstantiators valueInstantiators);
}
