package com.fasterxml.jackson.datatype.jsr310.deser;

/** R8$$SyntheticClass */
public final class i implements java.util.function.Function {
    public i() {}

    public final Object apply(Object object) {
        com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromIntegerArguments fromIntegerArguments = (com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromIntegerArguments) object;
        java.time.Instant instant = com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.f(fromIntegerArguments);
        return instant;
    }
}
