package com.fasterxml.jackson.databind.deser.impl;

/** ObjectIdReader.java */
public class ObjectIdReader implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected final com.fasterxml.jackson.databind.JsonDeserializer _deserializer;
    protected final com.fasterxml.jackson.databind.JavaType _idType;
    public final com.fasterxml.jackson.annotation.ObjectIdGenerator generator;
    public final com.fasterxml.jackson.databind.deser.SettableBeanProperty idProperty;
    public final com.fasterxml.jackson.databind.PropertyName propertyName;
    public final com.fasterxml.jackson.annotation.ObjectIdResolver resolver;

    public ObjectIdReader(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.PropertyName propertyName, com.fasterxml.jackson.annotation.ObjectIdGenerator objectIdGenerator, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer, com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty, com.fasterxml.jackson.annotation.ObjectIdResolver objectIdResolver) {
        this._idType = javaType;
        this.propertyName = propertyName;
        this.generator = objectIdGenerator;
        this.resolver = objectIdResolver;
        this._deserializer = jsonDeserializer;
        this.idProperty = settableBeanProperty;
    }

    public static com.fasterxml.jackson.databind.deser.impl.ObjectIdReader construct(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.PropertyName propertyName, com.fasterxml.jackson.annotation.ObjectIdGenerator objectIdGenerator, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer, com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty, com.fasterxml.jackson.annotation.ObjectIdResolver objectIdResolver) {
        com.fasterxml.jackson.databind.deser.impl.ObjectIdReader objectIdReader = new com.fasterxml.jackson.databind.deser.impl.ObjectIdReader(javaType, propertyName, objectIdGenerator, jsonDeserializer, settableBeanProperty, objectIdResolver);
        return objectIdReader;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer getDeserializer() {
        return this._deserializer;
    }

    public com.fasterxml.jackson.databind.JavaType getIdType() {
        return this._idType;
    }

    public boolean isValidReferencePropertyName(String text, com.fasterxml.jackson.core.JsonParser jsonParser) {
        com.fasterxml.jackson.annotation.ObjectIdGenerator objectIdGenerator = this.generator;
        return objectIdGenerator.isValidReferencePropertyName(text, (Object) jsonParser);
    }

    public boolean maySerializeAsObject() {
        com.fasterxml.jackson.annotation.ObjectIdGenerator objectIdGenerator = this.generator;
        return objectIdGenerator.maySerializeAsObject();
    }

    public Object readObjectReference(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._deserializer;
        return jsonDeserializer.deserialize(jsonParser, deserializationContext);
    }
}
