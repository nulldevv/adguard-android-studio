package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import java.util.Iterator;
import java.util.Set;
import p129M8.C1287n;
import p129M8._Sequences;
import p139N8.Regex4;
import p139N8.Regex6;
import p334f7.Sets2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.RegexDeserializer, reason: use source file name */
/* JADX INFO: compiled from: KotlinDeserializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/fasterxml/jackson/module/kotlin/RegexDeserializer;", "Lcom/fasterxml/jackson/databind/deser/std/StdDeserializer;", "LN8/k;", "<init>", "()V", "Lcom/fasterxml/jackson/core/JsonParser;", "p", "Lcom/fasterxml/jackson/databind/DeserializationContext;", "ctxt", "deserialize", "(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)LN8/k;", "jackson-module-kotlin"}, m34210k = 1, m34211mv = {1, 4, 0})
public final class KotlinDeserializers2 extends StdDeserializer<Regex4> {
    public static final KotlinDeserializers2 INSTANCE = new KotlinDeserializers2();

    private KotlinDeserializers2() {
        super((Class<?>) Regex4.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Regex4 deserialize(JsonParser p10, DeserializationContext ctxt) {
        Set setM28321d;
        Intrinsics3.m34267g(p10, "p");
        Intrinsics3.m34267g(ctxt, "ctxt");
        JsonNode node = ctxt.readTree(p10);
        Intrinsics3.m34266f(node, "node");
        if (node.isTextual()) {
            String strAsText = node.asText();
            Intrinsics3.m34266f(strAsText, "node.asText()");
            return new Regex4(strAsText);
        }
        if (!node.isObject()) {
            throw new IllegalStateException("Expected a string or an object to deserialize a Regex, but type was " + node.getNodeType());
        }
        String pattern = node.get("pattern").asText();
        if (node.has("options")) {
            JsonNode optionsNode = node.get("options");
            Intrinsics3.m34266f(optionsNode, "optionsNode");
            if (!optionsNode.isArray()) {
                throw new IllegalStateException("Expected an array of strings for RegexOptions, but type was " + node.getNodeType());
            }
            Iterator<JsonNode> itElements = optionsNode.elements();
            Intrinsics3.m34266f(itElements, "optionsNode.elements()");
            setM28321d = _Sequences.m8224H(_Sequences.m8239y(C1287n.m8208c(itElements), KotlinDeserializers3.INSTANCE));
        } else {
            setM28321d = Sets2.m28321d();
        }
        Intrinsics3.m34266f(pattern, "pattern");
        return new Regex4(pattern, (Set<? extends Regex6>) setM28321d);
    }
}
