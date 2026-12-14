package com.fasterxml.jackson.databind.deser;

/** DefaultDeserializationContext.java */
public final class DefaultDeserializationContext$Impl extends com.fasterxml.jackson.databind.deser.DefaultDeserializationContext {
    private static final long serialVersionUID = 1L;

    private DefaultDeserializationContext$Impl(com.fasterxml.jackson.databind.deser.DefaultDeserializationContext$Impl impl) {
        super((com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) impl);
    }

    private DefaultDeserializationContext$Impl(com.fasterxml.jackson.databind.deser.DefaultDeserializationContext$Impl impl, com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig) {
        super((com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) impl, deserializationConfig);
    }

    private DefaultDeserializationContext$Impl(com.fasterxml.jackson.databind.deser.DefaultDeserializationContext$Impl impl, com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.InjectableValues injectableValues) {
        super((com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) impl, deserializationConfig, jsonParser, injectableValues);
    }

    private DefaultDeserializationContext$Impl(com.fasterxml.jackson.databind.deser.DefaultDeserializationContext$Impl impl, com.fasterxml.jackson.databind.deser.DeserializerFactory deserializerFactory) {
        super((com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) impl, deserializerFactory);
    }

    public DefaultDeserializationContext$Impl(com.fasterxml.jackson.databind.deser.DeserializerFactory deserializerFactory) {
        super(deserializerFactory, (com.fasterxml.jackson.databind.deser.DeserializerCache) null);
    }

    public com.fasterxml.jackson.databind.deser.DefaultDeserializationContext copy() {
        Class type = com.fasterxml.jackson.databind.deser.DefaultDeserializationContext$Impl.class;
        com.fasterxml.jackson.databind.util.ClassUtil.verifyMustOverride(type, (Object) this, "copy");
        com.fasterxml.jackson.databind.deser.DefaultDeserializationContext$Impl impl = new com.fasterxml.jackson.databind.deser.DefaultDeserializationContext$Impl(this);
        return impl;
    }

    public com.fasterxml.jackson.databind.deser.DefaultDeserializationContext createDummyInstance(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig) {
        com.fasterxml.jackson.databind.deser.DefaultDeserializationContext$Impl impl = new com.fasterxml.jackson.databind.deser.DefaultDeserializationContext$Impl(this, deserializationConfig);
        return impl;
    }

    public com.fasterxml.jackson.databind.deser.DefaultDeserializationContext createInstance(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.InjectableValues injectableValues) {
        com.fasterxml.jackson.databind.deser.DefaultDeserializationContext$Impl impl = new com.fasterxml.jackson.databind.deser.DefaultDeserializationContext$Impl(this, deserializationConfig, jsonParser, injectableValues);
        return impl;
    }

    public com.fasterxml.jackson.databind.deser.DefaultDeserializationContext with(com.fasterxml.jackson.databind.deser.DeserializerFactory deserializerFactory) {
        com.fasterxml.jackson.databind.deser.DefaultDeserializationContext$Impl impl = new com.fasterxml.jackson.databind.deser.DefaultDeserializationContext$Impl(this, deserializerFactory);
        return impl;
    }
}
