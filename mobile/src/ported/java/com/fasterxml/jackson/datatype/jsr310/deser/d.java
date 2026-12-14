package com.fasterxml.jackson.datatype.jsr310.deser;

/** R8$$SyntheticClass */
public final class d implements java.util.function.Function {
    public d() {}

    public final Object apply(Object object) {
        com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromIntegerArguments fromIntegerArguments = (com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromIntegerArguments) object;
        java.time.ZonedDateTime zonedDateTime = com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.c(fromIntegerArguments);
        return zonedDateTime;
    }
}
