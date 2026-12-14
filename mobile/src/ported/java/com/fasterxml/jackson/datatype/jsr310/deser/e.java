package com.fasterxml.jackson.datatype.jsr310.deser;

/** R8$$SyntheticClass */
public final class e implements java.util.function.Function {
    public e() {}

    public final Object apply(Object object) {
        com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments fromDecimalArguments = (com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments) object;
        java.time.ZonedDateTime zonedDateTime = com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.a(fromDecimalArguments);
        return zonedDateTime;
    }
}
