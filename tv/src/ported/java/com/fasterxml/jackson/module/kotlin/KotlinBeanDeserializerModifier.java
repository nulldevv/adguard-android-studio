package com.fasterxml.jackson.module.kotlin;

/** KotlinBeanDeserializerModifier.kt */
public final class KotlinBeanDeserializerModifier extends com.fasterxml.jackson.databind.deser.BeanDeserializerModifier {
    public static final com.fasterxml.jackson.module.kotlin.KotlinBeanDeserializerModifier INSTANCE;

    static {
        com.fasterxml.jackson.module.kotlin.KotlinBeanDeserializerModifier kotlinBeanDeserializerModifier = new com.fasterxml.jackson.module.kotlin.KotlinBeanDeserializerModifier();
        INSTANCE = kotlinBeanDeserializerModifier;
    }

    private KotlinBeanDeserializerModifier() {
        super();
    }

    public com.fasterxml.jackson.databind.JsonDeserializer modifyDeserializer(com.fasterxml.jackson.databind.DeserializationConfig config, com.fasterxml.jackson.databind.BeanDescription beanDesc, com.fasterxml.jackson.databind.JsonDeserializer deserializer) {
        kotlin.jvm.internal.p.f((Object) config, "config");
        kotlin.jvm.internal.p.f((Object) beanDesc, "beanDesc");
        kotlin.jvm.internal.p.f((Object) deserializer, "deserializer");
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = super.modifyDeserializer(config, beanDesc, deserializer);
        Class type = beanDesc.getBeanClass();
        kotlin.jvm.internal.p.e((Object) type, "beanDesc.beanClass");
        Object object = com.fasterxml.jackson.module.kotlin.KotlinBeanDeserializerModifierKt.access$objectSingletonInstance(type);
        if (object == null) {
            kotlin.jvm.internal.p.e((Object) jsonDeserializer, "modifiedFromParent");
            return jsonDeserializer;
        }
        kotlin.jvm.internal.p.e((Object) jsonDeserializer, "modifiedFromParent");
        com.fasterxml.jackson.module.kotlin.KotlinObjectSingletonDeserializer kotlinObjectSingletonDeserializer = new com.fasterxml.jackson.module.kotlin.KotlinObjectSingletonDeserializer(object, jsonDeserializer);
        return kotlinObjectSingletonDeserializer;
    }
}
