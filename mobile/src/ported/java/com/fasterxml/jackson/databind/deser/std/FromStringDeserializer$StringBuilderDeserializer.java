package com.fasterxml.jackson.databind.deser.std;

/** FromStringDeserializer.java */
class FromStringDeserializer$StringBuilderDeserializer extends com.fasterxml.jackson.databind.deser.std.FromStringDeserializer {
    public FromStringDeserializer$StringBuilderDeserializer() {
        super(StringBuilder.class);
    }

    public Object _deserialize(String text, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        StringBuilder stringBuilder = new StringBuilder(text);
        return stringBuilder;
    }

    public Object deserialize(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        String text = jsonParser.getValueAsString();
        if (text == null) {
            return super.deserialize(jsonParser, deserializationContext);
        }
        return this._deserialize(text, deserializationContext);
    }

    public Object getEmptyValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        StringBuilder stringBuilder = new StringBuilder();
        return stringBuilder;
    }

    public com.fasterxml.jackson.databind.type.LogicalType logicalType() {
        return com.fasterxml.jackson.databind.type.LogicalType.Textual;
    }
}
