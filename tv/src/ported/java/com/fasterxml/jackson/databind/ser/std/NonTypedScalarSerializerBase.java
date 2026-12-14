package com.fasterxml.jackson.databind.ser.std;

/** NonTypedScalarSerializerBase.java */
public abstract class NonTypedScalarSerializerBase extends com.fasterxml.jackson.databind.ser.std.StdScalarSerializer {
    public NonTypedScalarSerializerBase(Class type) {
        super(type);
    }

    public NonTypedScalarSerializerBase(Class type, boolean flag) {
        super(type, flag);
    }

    public final void serializeWithType(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        this.serialize(object, jsonGenerator, serializerProvider);
    }
}
