package com.fasterxml.jackson.datatype.jdk8;

/** R8$$SyntheticClass */
public final class d implements java.util.function.Consumer {
    public final com.fasterxml.jackson.datatype.jdk8.StreamSerializer e;
    public final com.fasterxml.jackson.databind.SerializerProvider i;
    public final com.fasterxml.jackson.core.JsonGenerator j;

    public d(com.fasterxml.jackson.datatype.jdk8.StreamSerializer streamSerializer, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        this.e = streamSerializer;
        this.i = serializerProvider;
        this.j = jsonGenerator;
    }

    public final void accept(Object object) {
        com.fasterxml.jackson.datatype.jdk8.StreamSerializer streamSerializer = this.e;
        com.fasterxml.jackson.databind.SerializerProvider serializerProvider = this.i;
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.j;
        com.fasterxml.jackson.datatype.jdk8.StreamSerializer.a(streamSerializer, serializerProvider, jsonGenerator, object);
    }
}
