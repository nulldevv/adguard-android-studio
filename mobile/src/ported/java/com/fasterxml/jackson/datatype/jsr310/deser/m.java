package com.fasterxml.jackson.datatype.jsr310.deser;

/** R8$$SyntheticClass */
public final class m implements java.util.function.Function {
    public m() {}

    public final Object apply(Object object) {
        com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments fromDecimalArguments = (com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments) object;
        java.time.OffsetDateTime offsetDateTime = com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.h(fromDecimalArguments);
        return offsetDateTime;
    }
}
