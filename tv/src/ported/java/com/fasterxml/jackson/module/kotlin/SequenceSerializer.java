package com.fasterxml.jackson.module.kotlin;

/** KotlinSerializers.kt */
public final class SequenceSerializer extends com.fasterxml.jackson.databind.ser.std.StdSerializer {
    public static final com.fasterxml.jackson.module.kotlin.SequenceSerializer INSTANCE;

    static {
        com.fasterxml.jackson.module.kotlin.SequenceSerializer sequenceSerializer = new com.fasterxml.jackson.module.kotlin.SequenceSerializer();
        INSTANCE = sequenceSerializer;
    }

    private SequenceSerializer() {
        super(U7.h.class);
    }

    public void serialize(U7.h value, com.fasterxml.jackson.core.JsonGenerator gen, com.fasterxml.jackson.databind.SerializerProvider provider) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        kotlin.jvm.internal.p.f((Object) gen, "gen");
        kotlin.jvm.internal.p.f((Object) provider, "provider");
        java.util.List list = U7.k.E(value);
        provider.defaultSerializeValue((Object) list, gen);
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        U7.h item = (U7.h) object;
        this.serialize(item, jsonGenerator, serializerProvider);
    }
}
