package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.databind.JsonDeserializer;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.KotlinObjectSingletonDeserializerKt, reason: use source file name */
/* JADX INFO: compiled from: KotlinObjectSingletonDeserializer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19800bv = {1, 0, 3}, m19801d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, m19802d2 = {"asSingletonDeserializer", "Lcom/fasterxml/jackson/module/kotlin/KotlinObjectSingletonDeserializer;", "Lcom/fasterxml/jackson/databind/JsonDeserializer;", "singleton", "", "jackson-module-kotlin"}, m19803k = 2, m19804mv = {1, 4, 0})
public final class KotlinObjectSingletonDeserializer2 {
    public static final KotlinObjectSingletonDeserializer asSingletonDeserializer(JsonDeserializer<?> asSingletonDeserializer, Object singleton) {
        Intrinsics.m19859f(asSingletonDeserializer, "$this$asSingletonDeserializer");
        Intrinsics.m19859f(singleton, "singleton");
        return new KotlinObjectSingletonDeserializer(singleton, asSingletonDeserializer);
    }
}
