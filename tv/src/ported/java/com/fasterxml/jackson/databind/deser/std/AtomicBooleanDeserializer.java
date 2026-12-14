package com.fasterxml.jackson.databind.deser.std;

/** AtomicBooleanDeserializer.java */
public class AtomicBooleanDeserializer extends com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer {
    private static final long serialVersionUID = 1L;

    public AtomicBooleanDeserializer() {
        super(java.util.concurrent.atomic.AtomicBoolean.class);
    }

    public Object deserialize(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.deserializeTyped(jsonParser, deserializationContext);
        return atomicBoolean;
    }

    public java.util.concurrent.atomic.AtomicBoolean deserializeTyped(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        com.fasterxml.jackson.core.JsonToken jsonToken = jsonParser.currentToken();
        com.fasterxml.jackson.core.JsonToken jsonToken2 = com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
        if (jsonToken != jsonToken2) {
            com.fasterxml.jackson.core.JsonToken jsonToken3 = com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
            if (jsonToken != jsonToken3) {
                Class type = java.util.concurrent.atomic.AtomicBoolean.class;
                Boolean item = this._parseBoolean(jsonParser, deserializationContext, type);
                if (item != null) {
                    boolean flag = item.booleanValue();
                    java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(flag);
                    return atomicBoolean;
                }
                return null;
            }
            return new java.util.concurrent.atomic.AtomicBoolean(false);
        }
        return new java.util.concurrent.atomic.AtomicBoolean(true);
    }

    public Object getEmptyValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(false);
        return atomicBoolean;
    }

    public com.fasterxml.jackson.databind.type.LogicalType logicalType() {
        return com.fasterxml.jackson.databind.type.LogicalType.Boolean;
    }
}
