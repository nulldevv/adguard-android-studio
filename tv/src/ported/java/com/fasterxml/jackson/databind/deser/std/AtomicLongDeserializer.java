package com.fasterxml.jackson.databind.deser.std;

/** AtomicLongDeserializer.java */
public class AtomicLongDeserializer extends com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer {
    private static final long serialVersionUID = 1L;

    public AtomicLongDeserializer() {
        super(java.util.concurrent.atomic.AtomicLong.class);
    }

    public Object deserialize(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        java.util.concurrent.atomic.AtomicLong atomicLong = this.deserializeTyped(jsonParser, deserializationContext);
        return atomicLong;
    }

    public java.util.concurrent.atomic.AtomicLong deserializeTyped(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        boolean flag = jsonParser.isExpectedNumberIntToken();
        if (!flag) {
            Class type = java.util.concurrent.atomic.AtomicLong.class;
            Long item = this._parseLong(jsonParser, deserializationContext, type);
            if (item != null) {
                int value = item.intValue();
                long value2 = (long) value;
                java.util.concurrent.atomic.AtomicLong atomicLong = new java.util.concurrent.atomic.AtomicLong(value2);
                return atomicLong;
            }
            return null;
        }
        long value3 = jsonParser.getLongValue();
        return new java.util.concurrent.atomic.AtomicLong(value3);
    }

    public Object getEmptyValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        java.util.concurrent.atomic.AtomicLong atomicLong = new java.util.concurrent.atomic.AtomicLong();
        return atomicLong;
    }

    public com.fasterxml.jackson.databind.type.LogicalType logicalType() {
        return com.fasterxml.jackson.databind.type.LogicalType.Integer;
    }
}
