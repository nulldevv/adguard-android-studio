package com.fasterxml.jackson.databind.deser.std;

/** StdScalarDeserializer.java */
public abstract class StdScalarDeserializer extends com.fasterxml.jackson.databind.deser.std.StdDeserializer {
    private static final long serialVersionUID = 1L;

    public StdScalarDeserializer(com.fasterxml.jackson.databind.JavaType javaType) {
        super(javaType);
    }

    public StdScalarDeserializer(com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer stdScalarDeserializer) {
        super((com.fasterxml.jackson.databind.deser.std.StdDeserializer) stdScalarDeserializer);
    }

    public StdScalarDeserializer(Class type) {
        super(type);
    }

    public Object deserialize(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Object object) {
        deserializationContext.handleBadMerge((com.fasterxml.jackson.databind.JsonDeserializer) this);
        return this.deserialize(jsonParser, deserializationContext);
    }

    public Object deserializeWithType(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer) {
        return typeDeserializer.deserializeTypedFromScalar(jsonParser, deserializationContext);
    }

    public com.fasterxml.jackson.databind.util.AccessPattern getEmptyAccessPattern() {
        return com.fasterxml.jackson.databind.util.AccessPattern.CONSTANT;
    }

    public com.fasterxml.jackson.databind.util.AccessPattern getNullAccessPattern() {
        return com.fasterxml.jackson.databind.util.AccessPattern.ALWAYS_NULL;
    }

    public com.fasterxml.jackson.databind.type.LogicalType logicalType() {
        return com.fasterxml.jackson.databind.type.LogicalType.OtherScalar;
    }

    public Boolean supportsUpdate(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig) {
        return Boolean.FALSE;
    }
}
