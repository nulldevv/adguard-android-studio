package com.fasterxml.jackson.databind.deser.std;

/** AtomicIntegerDeserializer.java */
public class AtomicIntegerDeserializer extends com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer {
    private static final long serialVersionUID = 1L;

    public AtomicIntegerDeserializer() {
        super(java.util.concurrent.atomic.AtomicInteger.class);
    }

    public Object deserialize(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = this.deserializeTyped(jsonParser, deserializationContext);
        return atomicInteger;
    }

    public java.util.concurrent.atomic.AtomicInteger deserializeTyped(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        boolean flag = jsonParser.isExpectedNumberIntToken();
        if (!flag) {
            Class type = java.util.concurrent.atomic.AtomicInteger.class;
            Integer integer = this._parseInteger(jsonParser, deserializationContext, type);
            if (integer != null) {
                int value = integer.intValue();
                java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger(value);
                return atomicInteger;
            }
            return null;
        }
        int value2 = jsonParser.getIntValue();
        return new java.util.concurrent.atomic.AtomicInteger(value2);
    }

    public Object getEmptyValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger();
        return atomicInteger;
    }

    public com.fasterxml.jackson.databind.type.LogicalType logicalType() {
        return com.fasterxml.jackson.databind.type.LogicalType.Integer;
    }
}
