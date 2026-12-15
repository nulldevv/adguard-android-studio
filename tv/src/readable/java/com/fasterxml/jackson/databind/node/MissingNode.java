package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;

public final class MissingNode extends ValueNode {
    private static final MissingNode instance = new MissingNode();
    private static final long serialVersionUID = 1L;

    public static MissingNode getInstance() {
        return instance;
    }

    public String asText() {
        return "";
    }

    public String asText(String text) {
        return text;
    }

    public JsonToken asToken() {
        return JsonToken.NOT_AVAILABLE;
    }

    public JsonNode deepCopy() {
        return this;
    }

    public boolean equals(Object value) {
        boolean flag = value == this;

        return flag;
    }

    public JsonNodeType getNodeType() {
        return JsonNodeType.MISSING;
    }

    public int hashCode() {
        return JsonNodeType.MISSING.ordinal();
    }

    public boolean isMissingNode() {
        return true;
    }

    public Object readResolve() {
        return instance;
    }

    public JsonNode require() {
        return (JsonNode)this._reportRequiredViolation("require() called on `MissingNode`", new Object[0]);
    }

    public JsonNode requireNonNull() {
        return (JsonNode)this._reportRequiredViolation("requireNonNull() called on `MissingNode`", new Object[0]);
    }

    public final void serialize(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.writeNull();
    }

    public void serializeWithType(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        jsonGenerator.writeNull();
    }

    public String toPrettyString() {
        return "";
    }

    public String toString() {
        return "";
    }
}
