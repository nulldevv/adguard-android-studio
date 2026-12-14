package com.fasterxml.jackson.databind.ext;

/** DOMDeserializer.java */
public class DOMDeserializer$NodeDeserializer extends com.fasterxml.jackson.databind.ext.DOMDeserializer {
    private static final long serialVersionUID = 1L;

    public DOMDeserializer$NodeDeserializer() {
        super(org.w3c.dom.Node.class);
    }

    public Object _deserialize(String text, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        org.w3c.dom.Node node = this._deserializeTyped(text, deserializationContext);
        return node;
    }

    public org.w3c.dom.Node _deserializeTyped(String text, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        org.w3c.dom.Document document = this.parse(text);
        return document;
    }
}
