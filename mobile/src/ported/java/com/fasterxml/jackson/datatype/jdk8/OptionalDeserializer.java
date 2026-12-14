package com.fasterxml.jackson.datatype.jdk8;

/** OptionalDeserializer.java */
final class OptionalDeserializer extends com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer {
    private static final long serialVersionUID = 1L;

    public OptionalDeserializer(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        super(javaType, valueInstantiator, typeDeserializer, jsonDeserializer);
    }

    public Object getEmptyValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        java.util.Optional optional = this.getNullValueTyped(deserializationContext);
        return optional;
    }

    public Object getNullValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        java.util.Optional optional = this.getNullValueTyped(deserializationContext);
        return optional;
    }

    public java.util.Optional getNullValueTyped(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._valueDeserializer;
        Object object = jsonDeserializer.getNullValue(deserializationContext);
        return java.util.Optional.ofNullable(object);
    }

    public Object getReferenced(Object object) {
        java.util.Optional optional = (java.util.Optional) object;
        return this.getReferenced(optional);
    }

    public Object getReferenced(java.util.Optional optional) {
        return optional.get();
    }

    public Object referenceValue(Object object) {
        java.util.Optional optional = this.referenceValueTyped(object);
        return optional;
    }

    public java.util.Optional referenceValueTyped(Object object) {
        return java.util.Optional.ofNullable(object);
    }

    public Object updateReference(Object object, Object object2) {
        java.util.Optional optional = (java.util.Optional) object;
        java.util.Optional optional2 = this.updateReference(optional, object2);
        return optional2;
    }

    public java.util.Optional updateReference(java.util.Optional optional, Object object) {
        return java.util.Optional.ofNullable(object);
    }

    public com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer withResolved(com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        com.fasterxml.jackson.datatype.jdk8.OptionalDeserializer optionalDeserializer = this.withResolvedTyped(typeDeserializer, jsonDeserializer);
        return optionalDeserializer;
    }

    public com.fasterxml.jackson.datatype.jdk8.OptionalDeserializer withResolvedTyped(com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        com.fasterxml.jackson.databind.JavaType javaType = this._fullType;
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this._valueInstantiator;
        return new com.fasterxml.jackson.datatype.jdk8.OptionalDeserializer(javaType, valueInstantiator, typeDeserializer, jsonDeserializer);
    }
}
