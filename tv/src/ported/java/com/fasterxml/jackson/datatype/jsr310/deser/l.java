package com.fasterxml.jackson.datatype.jsr310.deser;

/** R8$$SyntheticClass */
public final class l implements java.util.function.Function {
    public l() {}

    public final Object apply(Object object) {
        com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromIntegerArguments fromIntegerArguments = (com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromIntegerArguments) object;
        java.time.OffsetDateTime offsetDateTime = com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.e(fromIntegerArguments);
        return offsetDateTime;
    }
}
