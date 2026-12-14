package com.fasterxml.jackson.module.kotlin;

/** KotlinDeserializers.kt */
public final class KotlinDeserializers extends com.fasterxml.jackson.databind.deser.Deserializers$Base {
    public KotlinDeserializers() {
        super();
    }

    public com.fasterxml.jackson.databind.JsonDeserializer findBeanDeserializer(com.fasterxml.jackson.databind.JavaType type, com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription) {
        kotlin.jvm.internal.p.g((Object) type, "type");
        boolean flag = type.isInterface();
        if (!flag) {
            Class type2 = type.getRawClass();
            Class type3 = N8.k.class;
            boolean flag2 = kotlin.jvm.internal.p.b((Object) type2, (Object) type3);
            if (!flag2) {
                return null;
            }
            com.fasterxml.jackson.module.kotlin.RegexDeserializer regexDeserializer = com.fasterxml.jackson.module.kotlin.RegexDeserializer.INSTANCE;
            return regexDeserializer;
        }
        Class type4 = type.getRawClass();
        Class type5 = M8.h.class;
        boolean flag3 = kotlin.jvm.internal.p.b((Object) type4, (Object) type5);
        if (!flag3) {
            Class type6 = type.getRawClass();
            Class type7 = N8.k.class;
            boolean flag4 = kotlin.jvm.internal.p.b((Object) type6, (Object) type7);
            if (!flag4) {
                return null;
            }
            com.fasterxml.jackson.module.kotlin.RegexDeserializer regexDeserializer2 = com.fasterxml.jackson.module.kotlin.RegexDeserializer.INSTANCE;
            return regexDeserializer2;
        }
        com.fasterxml.jackson.module.kotlin.SequenceDeserializer sequenceDeserializer = com.fasterxml.jackson.module.kotlin.SequenceDeserializer.INSTANCE;
        return sequenceDeserializer;
    }
}
