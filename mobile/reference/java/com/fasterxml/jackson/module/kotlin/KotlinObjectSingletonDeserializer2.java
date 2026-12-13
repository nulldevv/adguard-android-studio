package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.databind.JsonDeserializer;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.KotlinObjectSingletonDeserializerKt, reason: use source file name */
/* JADX INFO: compiled from: KotlinObjectSingletonDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34207bv = {1, 0, 3}, m34208d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, m34209d2 = {"asSingletonDeserializer", "Lcom/fasterxml/jackson/module/kotlin/KotlinObjectSingletonDeserializer;", "Lcom/fasterxml/jackson/databind/JsonDeserializer;", "singleton", "", "jackson-module-kotlin"}, m34210k = 2, m34211mv = {1, 4, 0})
public final class KotlinObjectSingletonDeserializer2 {
    public static final KotlinObjectSingletonDeserializer asSingletonDeserializer(JsonDeserializer<?> asSingletonDeserializer, Object singleton) {
        Intrinsics3.m34267g(asSingletonDeserializer, "$this$asSingletonDeserializer");
        Intrinsics3.m34267g(singleton, "singleton");
        return new KotlinObjectSingletonDeserializer(singleton, asSingletonDeserializer);
    }
}
