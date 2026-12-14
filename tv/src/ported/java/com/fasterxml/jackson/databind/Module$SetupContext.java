package com.fasterxml.jackson.databind;

/** Module.java */
public interface Module$SetupContext {
    void addAbstractTypeResolver(com.fasterxml.jackson.databind.AbstractTypeResolver abstractTypeResolver);

    void addBeanDeserializerModifier(com.fasterxml.jackson.databind.deser.BeanDeserializerModifier beanDeserializerModifier);

    void addBeanSerializerModifier(com.fasterxml.jackson.databind.ser.BeanSerializerModifier beanSerializerModifier);

    void addDeserializationProblemHandler(com.fasterxml.jackson.databind.deser.DeserializationProblemHandler deserializationProblemHandler);

    void addDeserializers(com.fasterxml.jackson.databind.deser.Deserializers deserializers);

    void addKeyDeserializers(com.fasterxml.jackson.databind.deser.KeyDeserializers keyDeserializers);

    void addKeySerializers(com.fasterxml.jackson.databind.ser.Serializers serializers);

    void addSerializers(com.fasterxml.jackson.databind.ser.Serializers serializers);

    void addTypeModifier(com.fasterxml.jackson.databind.type.TypeModifier typeModifier);

    void addValueInstantiators(com.fasterxml.jackson.databind.deser.ValueInstantiators valueInstantiators);

    void appendAnnotationIntrospector(com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector);

    com.fasterxml.jackson.databind.cfg.MutableConfigOverride configOverride(Class type);

    com.fasterxml.jackson.core.Version getMapperVersion();

    com.fasterxml.jackson.core.ObjectCodec getOwner();

    com.fasterxml.jackson.databind.type.TypeFactory getTypeFactory();

    void insertAnnotationIntrospector(com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector);

    boolean isEnabled(com.fasterxml.jackson.core.JsonFactory$Feature feature);

    boolean isEnabled(com.fasterxml.jackson.core.JsonGenerator$Feature feature);

    boolean isEnabled(com.fasterxml.jackson.core.JsonParser$Feature feature);

    boolean isEnabled(com.fasterxml.jackson.databind.DeserializationFeature deserializationFeature);

    boolean isEnabled(com.fasterxml.jackson.databind.MapperFeature mapperFeature);

    boolean isEnabled(com.fasterxml.jackson.databind.SerializationFeature serializationFeature);

    void registerSubtypes(java.util.Collection collection);

    void registerSubtypes(com.fasterxml.jackson.databind.jsontype.NamedType[] array);

    void registerSubtypes(Class[] array);

    void setClassIntrospector(com.fasterxml.jackson.databind.introspect.ClassIntrospector classIntrospector);

    void setMixInAnnotations(Class type, Class type2);

    void setNamingStrategy(com.fasterxml.jackson.databind.PropertyNamingStrategy propertyNamingStrategy);
}
