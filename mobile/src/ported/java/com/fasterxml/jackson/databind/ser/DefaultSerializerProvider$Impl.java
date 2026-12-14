package com.fasterxml.jackson.databind.ser;

/** DefaultSerializerProvider.java */
public final class DefaultSerializerProvider$Impl extends com.fasterxml.jackson.databind.ser.DefaultSerializerProvider {
    private static final long serialVersionUID = 1L;

    public DefaultSerializerProvider$Impl() {
        super();
    }

    public DefaultSerializerProvider$Impl(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.ser.SerializerFactory serializerFactory) {
        super(serializerProvider, serializationConfig, serializerFactory);
    }

    public DefaultSerializerProvider$Impl(com.fasterxml.jackson.databind.ser.DefaultSerializerProvider$Impl impl) {
        super((com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) impl);
    }

    public com.fasterxml.jackson.databind.ser.DefaultSerializerProvider copy() {
        com.fasterxml.jackson.databind.ser.DefaultSerializerProvider$Impl impl = new com.fasterxml.jackson.databind.ser.DefaultSerializerProvider$Impl(this);
        return impl;
    }

    public com.fasterxml.jackson.databind.ser.DefaultSerializerProvider$Impl createInstanceTyped(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.ser.SerializerFactory serializerFactory) {
        return new com.fasterxml.jackson.databind.ser.DefaultSerializerProvider$Impl((com.fasterxml.jackson.databind.SerializerProvider) this, serializationConfig, serializerFactory);
    }

    public com.fasterxml.jackson.databind.ser.DefaultSerializerProvider createInstance(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.ser.SerializerFactory serializerFactory) {
        com.fasterxml.jackson.databind.ser.DefaultSerializerProvider$Impl impl = this.createInstanceTyped(serializationConfig, serializerFactory);
        return impl;
    }
}
