package com.fasterxml.jackson.datatype.jsr310.deser;

/** R8$$SyntheticClass */
public final class j implements java.util.function.Function {
    public j() {}

    public final Object apply(Object object) {
        com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments fromDecimalArguments = (com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments) object;
        java.time.Instant instant = com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.i(fromDecimalArguments);
        return instant;
    }
}
