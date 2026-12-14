package com.fasterxml.jackson.core;

/** ObjectCodec.java */
public abstract class ObjectCodec extends com.fasterxml.jackson.core.TreeCodec implements com.fasterxml.jackson.core.Versioned {
    public ObjectCodec() {
        super();
    }

    public abstract com.fasterxml.jackson.core.TreeNode createArrayNode();

    public abstract com.fasterxml.jackson.core.TreeNode createObjectNode();

    public com.fasterxml.jackson.core.JsonFactory getFactory() {
        return this.getJsonFactory();
    }

    public com.fasterxml.jackson.core.JsonFactory getJsonFactory() {
        return this.getFactory();
    }

    public abstract com.fasterxml.jackson.core.TreeNode readTree(com.fasterxml.jackson.core.JsonParser jsonParser);

    public abstract Object readValue(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.core.type.ResolvedType resolvedType);

    public abstract Object readValue(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.core.type.TypeReference typeReference);

    public abstract Object readValue(com.fasterxml.jackson.core.JsonParser jsonParser, Class type);

    public abstract java.util.Iterator readValues(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.core.type.ResolvedType resolvedType);

    public abstract java.util.Iterator readValues(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.core.type.TypeReference typeReference);

    public abstract java.util.Iterator readValues(com.fasterxml.jackson.core.JsonParser jsonParser, Class type);

    public abstract com.fasterxml.jackson.core.JsonParser treeAsTokens(com.fasterxml.jackson.core.TreeNode treeNode);

    public abstract Object treeToValue(com.fasterxml.jackson.core.TreeNode treeNode, Class type);

    public abstract com.fasterxml.jackson.core.Version version();

    public abstract void writeTree(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.core.TreeNode treeNode);

    public abstract void writeValue(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, Object object);
}
