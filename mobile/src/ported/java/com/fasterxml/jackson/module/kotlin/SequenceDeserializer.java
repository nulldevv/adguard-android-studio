package com.fasterxml.jackson.module.kotlin;

/** KotlinDeserializers.kt */
public final class SequenceDeserializer extends com.fasterxml.jackson.databind.deser.std.StdDeserializer {
    public static final com.fasterxml.jackson.module.kotlin.SequenceDeserializer INSTANCE;

    static {
        com.fasterxml.jackson.module.kotlin.SequenceDeserializer sequenceDeserializer = new com.fasterxml.jackson.module.kotlin.SequenceDeserializer();
        INSTANCE = sequenceDeserializer;
    }

    private SequenceDeserializer() {
        super(M8.h.class);
    }

    public M8.h deserializeTyped(com.fasterxml.jackson.core.JsonParser p, com.fasterxml.jackson.databind.DeserializationContext ctxt) {
        kotlin.jvm.internal.p.g((Object) p, "p");
        kotlin.jvm.internal.p.g((Object) ctxt, "ctxt");
        Class type = java.util.List.class;
        Object object = ctxt.readValue(p, type);
        kotlin.jvm.internal.p.f(object, "ctxt.readValue(p, List::class.java)");
        Iterable iterable = (Iterable) object;
        return f7.q.Z(iterable);
    }

    public Object deserialize(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        M8.h item = this.deserializeTyped(jsonParser, deserializationContext);
        return item;
    }
}
