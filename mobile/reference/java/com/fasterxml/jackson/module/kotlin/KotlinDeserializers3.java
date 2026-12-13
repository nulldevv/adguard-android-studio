package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.databind.JsonNode;
import p139N8.Regex6;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.RegexDeserializer$deserialize$options$1, reason: use source file name */
/* JADX INFO: compiled from: KotlinDeserializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/fasterxml/jackson/databind/JsonNode;", "kotlin.jvm.PlatformType", "it", "LN8/m;", "invoke", "(Lcom/fasterxml/jackson/databind/JsonNode;)LN8/m;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 4, 0})
public final class KotlinDeserializers3 extends Lambda implements Function1<JsonNode, Regex6> {
    public static final KotlinDeserializers3 INSTANCE = new KotlinDeserializers3();

    public KotlinDeserializers3() {
        super(1);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public final Regex6 invoke(JsonNode jsonNode) {
        String strAsText = jsonNode.asText();
        Intrinsics3.m34266f(strAsText, "it.asText()");
        return Regex6.valueOf(strAsText);
    }
}
