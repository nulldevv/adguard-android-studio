package com.fasterxml.jackson.datatype.jdk8;

/** R8$$SyntheticClass */
public final class a implements java.util.function.DoubleConsumer {
    public final com.fasterxml.jackson.core.JsonGenerator a;

    public a(com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        this.a = jsonGenerator;
    }

    public final void accept(double value) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.a;
        com.fasterxml.jackson.datatype.jdk8.DoubleStreamSerializer.a(jsonGenerator, value);
    }
}
