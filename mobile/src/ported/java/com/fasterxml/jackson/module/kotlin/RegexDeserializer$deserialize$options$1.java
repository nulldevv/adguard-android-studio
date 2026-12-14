package com.fasterxml.jackson.module.kotlin;

/** KotlinDeserializers.kt */
final class RegexDeserializer$deserialize$options$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.fasterxml.jackson.module.kotlin.RegexDeserializer$deserialize$options$1 INSTANCE;

    static {
        com.fasterxml.jackson.module.kotlin.RegexDeserializer$deserialize$options$1 item = new com.fasterxml.jackson.module.kotlin.RegexDeserializer$deserialize$options$1();
        INSTANCE = item;
    }

    public RegexDeserializer$deserialize$options$1() {
        super(1);
    }

    public final N8.m invoke(com.fasterxml.jackson.databind.JsonNode jsonNode) {
        String text = jsonNode.asText();
        kotlin.jvm.internal.p.f((Object) text, "it.asText()");
        return N8.m.valueOf(text);
    }

    public Object invoke(Object object) {
        com.fasterxml.jackson.databind.JsonNode jsonNode = (com.fasterxml.jackson.databind.JsonNode) object;
        N8.m item = this.invoke(jsonNode);
        return item;
    }
}
