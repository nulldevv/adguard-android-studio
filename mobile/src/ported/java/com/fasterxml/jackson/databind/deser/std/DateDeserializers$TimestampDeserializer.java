package com.fasterxml.jackson.databind.deser.std;

/** DateDeserializers.java */
public class DateDeserializers$TimestampDeserializer extends com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer {
    public DateDeserializers$TimestampDeserializer() {
        super(java.sql.Timestamp.class);
    }

    public DateDeserializers$TimestampDeserializer(com.fasterxml.jackson.databind.deser.std.DateDeserializers$TimestampDeserializer timestampDeserializer, java.text.DateFormat dateFormat, String text) {
        super((com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) timestampDeserializer, dateFormat, text);
    }

    public com.fasterxml.jackson.databind.JsonDeserializer createContextual(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        return super.createContextual(deserializationContext, beanProperty);
    }

    public Object deserialize(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        java.sql.Timestamp timestamp = this.deserializeTyped(jsonParser, deserializationContext);
        return timestamp;
    }

    public java.sql.Timestamp deserializeTyped(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        java.util.Date date = this._parseDate(jsonParser, deserializationContext);
        if (date != null) {
            long value = date.getTime();
            java.sql.Timestamp timestamp = new java.sql.Timestamp(value);
            return timestamp;
        }
        return null;
    }

    public Object getEmptyValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        java.sql.Timestamp timestamp = new java.sql.Timestamp(0L);
        return timestamp;
    }

    public com.fasterxml.jackson.databind.type.LogicalType logicalType() {
        return super.logicalType();
    }

    public com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer withDateFormat(java.text.DateFormat dateFormat, String text) {
        com.fasterxml.jackson.databind.deser.std.DateDeserializers$TimestampDeserializer timestampDeserializer = this.withDateFormatTyped(dateFormat, text);
        return timestampDeserializer;
    }

    public com.fasterxml.jackson.databind.deser.std.DateDeserializers$TimestampDeserializer withDateFormatTyped(java.text.DateFormat dateFormat, String text) {
        return new com.fasterxml.jackson.databind.deser.std.DateDeserializers$TimestampDeserializer(this, dateFormat, text);
    }
}
