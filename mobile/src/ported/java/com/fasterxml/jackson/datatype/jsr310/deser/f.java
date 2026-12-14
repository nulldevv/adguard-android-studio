package com.fasterxml.jackson.datatype.jsr310.deser;

/** R8$$SyntheticClass */
public final class f implements java.util.function.BiFunction {
    public final com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer a;
    public final com.fasterxml.jackson.databind.DeserializationContext b;

    public f(com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer instantDeserializer, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        this.a = instantDeserializer;
        this.b = deserializationContext;
    }

    public final Object apply(Object object, Object object2) {
        com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer instantDeserializer = this.a;
        com.fasterxml.jackson.databind.DeserializationContext deserializationContext = this.b;
        Long item = (Long) object;
        Integer integer = (Integer) object2;
        com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments fromDecimalArguments = com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.d(instantDeserializer, deserializationContext, item, integer);
        return fromDecimalArguments;
    }
}
