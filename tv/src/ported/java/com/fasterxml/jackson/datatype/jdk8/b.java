package com.fasterxml.jackson.datatype.jdk8;

/** R8$$SyntheticClass */
public final class b implements java.util.function.IntConsumer {
    public final com.fasterxml.jackson.core.JsonGenerator a;

    public b(com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        this.a = jsonGenerator;
    }

    public final void accept(int value) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.a;
        com.fasterxml.jackson.datatype.jdk8.IntStreamSerializer.a(jsonGenerator, value);
    }
}
