package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.BeanDeserializerModifier;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KotlinBeanDeserializerModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19800bv = {1, 0, 3}, m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¨\u0006\u000b"}, m19802d2 = {"Lcom/fasterxml/jackson/module/kotlin/KotlinBeanDeserializerModifier;", "Lcom/fasterxml/jackson/databind/deser/BeanDeserializerModifier;", "()V", "modifyDeserializer", "Lcom/fasterxml/jackson/databind/JsonDeserializer;", "", "config", "Lcom/fasterxml/jackson/databind/DeserializationConfig;", "beanDesc", "Lcom/fasterxml/jackson/databind/BeanDescription;", "deserializer", "jackson-module-kotlin"}, m19803k = 1, m19804mv = {1, 4, 0})
public final class KotlinBeanDeserializerModifier extends BeanDeserializerModifier {
    public static final KotlinBeanDeserializerModifier INSTANCE = new KotlinBeanDeserializerModifier();

    private KotlinBeanDeserializerModifier() {
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerModifier
    public JsonDeserializer<? extends Object> modifyDeserializer(DeserializationConfig config, BeanDescription beanDesc, JsonDeserializer<?> deserializer) {
        Intrinsics.m19859f(config, "config");
        Intrinsics.m19859f(beanDesc, "beanDesc");
        Intrinsics.m19859f(deserializer, "deserializer");
        JsonDeserializer modifiedFromParent = super.modifyDeserializer(config, beanDesc, deserializer);
        Class<?> beanClass = beanDesc.getBeanClass();
        Intrinsics.m19858e(beanClass, "beanDesc.beanClass");
        Object objObjectSingletonInstance = KotlinBeanDeserializerModifier2.objectSingletonInstance(beanClass);
        if (objObjectSingletonInstance != null) {
            Intrinsics.m19858e(modifiedFromParent, "modifiedFromParent");
            return new KotlinObjectSingletonDeserializer(objObjectSingletonInstance, modifiedFromParent);
        }
        Intrinsics.m19858e(modifiedFromParent, "modifiedFromParent");
        return modifiedFromParent;
    }
}
