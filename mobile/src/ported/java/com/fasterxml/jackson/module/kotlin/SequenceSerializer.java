package com.fasterxml.jackson.module.kotlin;

/** KotlinSerializers.kt */
public final class SequenceSerializer extends com.fasterxml.jackson.databind.ser.std.StdSerializer {
    public static final com.fasterxml.jackson.module.kotlin.SequenceSerializer INSTANCE;

    static {
        com.fasterxml.jackson.module.kotlin.SequenceSerializer sequenceSerializer = new com.fasterxml.jackson.module.kotlin.SequenceSerializer();
        INSTANCE = sequenceSerializer;
    }

    private SequenceSerializer() {
        super(M8.h.class);
    }

    public void serialize(M8.h value, com.fasterxml.jackson.core.JsonGenerator gen, com.fasterxml.jackson.databind.SerializerProvider provider) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        kotlin.jvm.internal.p.g((Object) gen, "gen");
        kotlin.jvm.internal.p.g((Object) provider, "provider");
        java.util.List list = M8.k.F(value);
        provider.defaultSerializeValue((Object) list, gen);
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        M8.h item = (M8.h) object;
        this.serialize(item, jsonGenerator, serializerProvider);
    }
}
