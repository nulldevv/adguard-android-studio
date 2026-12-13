package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import java.util.List;
import p188U7.Sequence2;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.SequenceDeserializer, reason: use source file name */
/* JADX INFO: compiled from: KotlinDeserializers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Lcom/fasterxml/jackson/module/kotlin/SequenceDeserializer;", "Lcom/fasterxml/jackson/databind/deser/std/StdDeserializer;", "LU7/h;", "<init>", "()V", "Lcom/fasterxml/jackson/core/JsonParser;", "p", "Lcom/fasterxml/jackson/databind/DeserializationContext;", "ctxt", "deserialize", "(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)LU7/h;", "jackson-module-kotlin"}, m19803k = 1, m19804mv = {1, 4, 0})
public final class KotlinDeserializers4 extends StdDeserializer<Sequence2<?>> {
    public static final KotlinDeserializers4 INSTANCE = new KotlinDeserializers4();

    private KotlinDeserializers4() {
        super((Class<?>) Sequence2.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Sequence2<?> deserialize(JsonParser p9, DeserializationContext ctxt) {
        Intrinsics.m19859f(p9, "p");
        Intrinsics.m19859f(ctxt, "ctxt");
        Object value = ctxt.readValue(p9, (Class<Object>) List.class);
        Intrinsics.m19858e(value, "ctxt.readValue(p, List::class.java)");
        return _Collections.m21901Z((Iterable) value);
    }
}
