package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonPointer;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.util.List;

public abstract class ValueNode extends BaseJsonNode {
    private static final long serialVersionUID = 1L;

    public JsonNode _at(JsonPointer jsonPointer) {
        return MissingNode.getInstance();
    }

    public abstract JsonToken asToken();

    public JsonNode deepCopy() {
        return this;
    }

    public final ObjectNode findParent(String text) {
        return null;
    }

    public final List findParents(String text, List list) {
        return list;
    }

    public final JsonNode findValue(String text) {
        return null;
    }

    public final List findValues(String text, List list) {
        return list;
    }

    public final List findValuesAsText(String text, List list) {
        return list;
    }

    public final JsonNode get(int number) {
        return null;
    }

    public final JsonNode get(String text) {
        return null;
    }

    public final boolean has(int number) {
        return false;
    }

    public final boolean has(String text) {
        return false;
    }

    public final boolean hasNonNull(int number) {
        return false;
    }

    public final boolean hasNonNull(String text) {
        return false;
    }

    public boolean isEmpty() {
        return true;
    }

    public final JsonNode path(int number) {
        return MissingNode.getInstance();
    }

    public final JsonNode path(String text) {
        return MissingNode.getInstance();
    }

    public void serializeWithType(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        WritableTypeId writableTypeId = typeSerializer.writeTypePrefix(jsonGenerator, typeSerializer.typeId(this, this.asToken()));
        this.serialize(jsonGenerator, serializerProvider);
        typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId);
    }
}
