package com.fasterxml.jackson.module.kotlin;

/** KotlinObjectSingletonDeserializer.kt */
public final class KotlinObjectSingletonDeserializerKt {
    private KotlinObjectSingletonDeserializerKt() {}

    public static final com.fasterxml.jackson.module.kotlin.KotlinObjectSingletonDeserializer asSingletonDeserializer(com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer, Object singleton) {
        kotlin.jvm.internal.p.g((Object) jsonDeserializer, "$this$asSingletonDeserializer");
        kotlin.jvm.internal.p.g(singleton, "singleton");
        return new com.fasterxml.jackson.module.kotlin.KotlinObjectSingletonDeserializer(singleton, jsonDeserializer);
    }
}
