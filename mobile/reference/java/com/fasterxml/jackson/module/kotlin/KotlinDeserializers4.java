package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import java.util.List;
import p129M8.Sequence2;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.SequenceDeserializer, reason: use source file name */
/* JADX INFO: compiled from: KotlinDeserializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/fasterxml/jackson/module/kotlin/SequenceDeserializer;", "Lcom/fasterxml/jackson/databind/deser/std/StdDeserializer;", "LM8/h;", "<init>", "()V", "Lcom/fasterxml/jackson/core/JsonParser;", "p", "Lcom/fasterxml/jackson/databind/DeserializationContext;", "ctxt", "deserialize", "(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)LM8/h;", "jackson-module-kotlin"}, m34210k = 1, m34211mv = {1, 4, 0})
public final class KotlinDeserializers4 extends StdDeserializer<Sequence2<?>> {
    public static final KotlinDeserializers4 INSTANCE = new KotlinDeserializers4();

    private KotlinDeserializers4() {
        super((Class<?>) Sequence2.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Sequence2<?> deserialize(JsonParser p10, DeserializationContext ctxt) {
        Intrinsics3.m34267g(p10, "p");
        Intrinsics3.m34267g(ctxt, "ctxt");
        Object value = ctxt.readValue(p10, (Class<Object>) List.class);
        Intrinsics3.m34266f(value, "ctxt.readValue(p, List::class.java)");
        return _Collections.m28193Z((Iterable) value);
    }
}
