package com.fasterxml.jackson.module.kotlin;

/** KotlinObjectSingletonDeserializer.kt */
public final class KotlinObjectSingletonDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer implements com.fasterxml.jackson.databind.deser.ContextualDeserializer, com.fasterxml.jackson.databind.deser.ResolvableDeserializer {
    private final com.fasterxml.jackson.databind.JsonDeserializer defaultDeserializer;
    private final Object singletonInstance;

    public KotlinObjectSingletonDeserializer(Object singletonInstance, com.fasterxml.jackson.databind.JsonDeserializer defaultDeserializer) {
        super();
        kotlin.jvm.internal.p.f(singletonInstance, "singletonInstance");
        kotlin.jvm.internal.p.f((Object) defaultDeserializer, "defaultDeserializer");
        this.singletonInstance = singletonInstance;
        this.defaultDeserializer = defaultDeserializer;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer createContextual(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this.defaultDeserializer;
        boolean flag = jsonDeserializer instanceof com.fasterxml.jackson.databind.deser.ContextualDeserializer;
        if (!flag) {
            return this;
        }
        com.fasterxml.jackson.databind.deser.ContextualDeserializer contextualDeserializer = (com.fasterxml.jackson.databind.deser.ContextualDeserializer) jsonDeserializer;
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer2 = contextualDeserializer.createContextual(deserializationContext, beanProperty);
        kotlin.jvm.internal.p.e((Object) jsonDeserializer2, "defaultDeserializer.crea\u2026ontextual(ctxt, property)");
        Object object = this.singletonInstance;
        com.fasterxml.jackson.module.kotlin.KotlinObjectSingletonDeserializer kotlinObjectSingletonDeserializer = com.fasterxml.jackson.module.kotlin.KotlinObjectSingletonDeserializerKt.asSingletonDeserializer(jsonDeserializer2, object);
        return kotlinObjectSingletonDeserializer;
    }

    public Object deserialize(com.fasterxml.jackson.core.JsonParser p, com.fasterxml.jackson.databind.DeserializationContext ctxt) {
        kotlin.jvm.internal.p.f((Object) p, "p");
        kotlin.jvm.internal.p.f((Object) ctxt, "ctxt");
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this.defaultDeserializer;
        jsonDeserializer.deserialize(p, ctxt);
        return this.singletonInstance;
    }

    public void resolve(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this.defaultDeserializer;
        boolean flag = jsonDeserializer instanceof com.fasterxml.jackson.databind.deser.ResolvableDeserializer;
        if (!flag) {
            return;
        }
        com.fasterxml.jackson.databind.deser.ResolvableDeserializer resolvableDeserializer = (com.fasterxml.jackson.databind.deser.ResolvableDeserializer) jsonDeserializer;
        resolvableDeserializer.resolve(deserializationContext);
    }
}
