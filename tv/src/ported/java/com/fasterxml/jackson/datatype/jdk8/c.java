package com.fasterxml.jackson.datatype.jdk8;

/** R8$$SyntheticClass */
public final class c implements java.util.function.LongConsumer {
    public final com.fasterxml.jackson.core.JsonGenerator a;

    public c(com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        this.a = jsonGenerator;
    }

    public final void accept(long value) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.a;
        com.fasterxml.jackson.datatype.jdk8.LongStreamSerializer.a(jsonGenerator, value);
    }
}
