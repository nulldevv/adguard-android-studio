package com.fasterxml.jackson.datatype.jsr310.ser;

/** JSR310SerializerBase.java */
abstract class JSR310SerializerBase extends com.fasterxml.jackson.databind.ser.std.StdSerializer {
    private static final long serialVersionUID = 1L;

    public JSR310SerializerBase(Class type) {
        super(type, false);
    }

    public abstract com.fasterxml.jackson.core.JsonToken serializationShape(com.fasterxml.jackson.databind.SerializerProvider serializerProvider);

    public void serializeWithType(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        com.fasterxml.jackson.core.JsonToken jsonToken = this.serializationShape(serializerProvider);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = typeSerializer.typeId(object, jsonToken);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId2 = typeSerializer.writeTypePrefix(jsonGenerator, writableTypeId);
        this.serialize(object, jsonGenerator, serializerProvider);
        typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
    }
}
