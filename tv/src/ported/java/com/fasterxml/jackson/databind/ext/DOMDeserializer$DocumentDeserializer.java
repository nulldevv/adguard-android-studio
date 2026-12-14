package com.fasterxml.jackson.databind.ext;

/** DOMDeserializer.java */
public class DOMDeserializer$DocumentDeserializer extends com.fasterxml.jackson.databind.ext.DOMDeserializer {
    private static final long serialVersionUID = 1L;

    public DOMDeserializer$DocumentDeserializer() {
        super(org.w3c.dom.Document.class);
    }

    public Object _deserialize(String text, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        org.w3c.dom.Document document = this._deserializeTyped(text, deserializationContext);
        return document;
    }

    public org.w3c.dom.Document _deserializeTyped(String text, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        return this.parse(text);
    }
}
