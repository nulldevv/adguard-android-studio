package com.fasterxml.jackson.databind.deser.std;

/** StdNodeBasedDeserializer.java */
public abstract class StdNodeBasedDeserializer extends com.fasterxml.jackson.databind.deser.std.StdDeserializer implements com.fasterxml.jackson.databind.deser.ResolvableDeserializer {
    private static final long serialVersionUID = 1L;
    protected com.fasterxml.jackson.databind.JsonDeserializer _treeDeserializer;

    public StdNodeBasedDeserializer(com.fasterxml.jackson.databind.JavaType javaType) {
        super(javaType);
    }

    public StdNodeBasedDeserializer(com.fasterxml.jackson.databind.deser.std.StdNodeBasedDeserializer stdNodeBasedDeserializer) {
        super((com.fasterxml.jackson.databind.deser.std.StdDeserializer) stdNodeBasedDeserializer);
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = stdNodeBasedDeserializer._treeDeserializer;
        this._treeDeserializer = jsonDeserializer;
    }

    public StdNodeBasedDeserializer(Class type) {
        super(type);
    }

    public abstract Object convert(com.fasterxml.jackson.databind.JsonNode jsonNode, com.fasterxml.jackson.databind.DeserializationContext deserializationContext);

    public Object deserialize(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._treeDeserializer;
        Object object = jsonDeserializer.deserialize(jsonParser, deserializationContext);
        com.fasterxml.jackson.databind.JsonNode jsonNode = (com.fasterxml.jackson.databind.JsonNode) object;
        return this.convert(jsonNode, deserializationContext);
    }

    public Object deserializeWithType(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer) {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._treeDeserializer;
        Object object = jsonDeserializer.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
        com.fasterxml.jackson.databind.JsonNode jsonNode = (com.fasterxml.jackson.databind.JsonNode) object;
        return this.convert(jsonNode, deserializationContext);
    }

    public void resolve(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        Class type = com.fasterxml.jackson.databind.JsonNode.class;
        com.fasterxml.jackson.databind.JavaType javaType = deserializationContext.constructType(type);
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = deserializationContext.findRootValueDeserializer(javaType);
        this._treeDeserializer = jsonDeserializer;
    }
}
