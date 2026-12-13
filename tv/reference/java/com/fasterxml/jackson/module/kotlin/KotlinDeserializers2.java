package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import java.util.Iterator;
import java.util.Set;
import p188U7.C1583n;
import p188U7._Sequences;
import p197V7.Regex4;
import p197V7.Regex6;
import p386n6.Sets2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.RegexDeserializer, reason: use source file name */
/* JADX INFO: compiled from: KotlinDeserializers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Lcom/fasterxml/jackson/module/kotlin/RegexDeserializer;", "Lcom/fasterxml/jackson/databind/deser/std/StdDeserializer;", "LV7/k;", "<init>", "()V", "Lcom/fasterxml/jackson/core/JsonParser;", "p", "Lcom/fasterxml/jackson/databind/DeserializationContext;", "ctxt", "deserialize", "(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)LV7/k;", "jackson-module-kotlin"}, m19803k = 1, m19804mv = {1, 4, 0})
public final class KotlinDeserializers2 extends StdDeserializer<Regex4> {
    public static final KotlinDeserializers2 INSTANCE = new KotlinDeserializers2();

    private KotlinDeserializers2() {
        super((Class<?>) Regex4.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Regex4 deserialize(JsonParser p9, DeserializationContext ctxt) {
        Set setM22029d;
        Intrinsics.m19859f(p9, "p");
        Intrinsics.m19859f(ctxt, "ctxt");
        JsonNode node = ctxt.readTree(p9);
        Intrinsics.m19858e(node, "node");
        if (node.isTextual()) {
            String strAsText = node.asText();
            Intrinsics.m19858e(strAsText, "node.asText()");
            return new Regex4(strAsText);
        }
        if (!node.isObject()) {
            throw new IllegalStateException("Expected a string or an object to deserialize a Regex, but type was " + node.getNodeType());
        }
        String pattern = node.get("pattern").asText();
        if (node.has("options")) {
            JsonNode optionsNode = node.get("options");
            Intrinsics.m19858e(optionsNode, "optionsNode");
            if (!optionsNode.isArray()) {
                throw new IllegalStateException("Expected an array of strings for RegexOptions, but type was " + node.getNodeType());
            }
            Iterator<JsonNode> itElements = optionsNode.elements();
            Intrinsics.m19858e(itElements, "optionsNode.elements()");
            setM22029d = _Sequences.m6912G(_Sequences.m6927y(C1583n.m6897c(itElements), KotlinDeserializers3.INSTANCE));
        } else {
            setM22029d = Sets2.m22029d();
        }
        Intrinsics.m19858e(pattern, "pattern");
        return new Regex4(pattern, (Set<? extends Regex6>) setM22029d);
    }
}
