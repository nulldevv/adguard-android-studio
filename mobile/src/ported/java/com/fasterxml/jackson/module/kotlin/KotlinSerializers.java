package com.fasterxml.jackson.module.kotlin;

/** KotlinSerializers.kt */
public final class KotlinSerializers extends com.fasterxml.jackson.databind.ser.Serializers$Base {
    public KotlinSerializers() {
        super();
    }

    public com.fasterxml.jackson.databind.JsonSerializer findSerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.JavaType type, com.fasterxml.jackson.databind.BeanDescription beanDescription) {
        kotlin.jvm.internal.p.g((Object) type, "type");
        Class type2 = M8.h.class;
        Class type3 = type.getRawClass();
        boolean flag = type2.isAssignableFrom(type3);
        if (!flag) {
            return null;
        }
        com.fasterxml.jackson.module.kotlin.SequenceSerializer sequenceSerializer = com.fasterxml.jackson.module.kotlin.SequenceSerializer.INSTANCE;
        return sequenceSerializer;
    }
}
