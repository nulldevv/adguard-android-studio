package com.fasterxml.jackson.databind.deser.std;

/** DateDeserializers.java */
public class DateDeserializers$SqlDateDeserializer extends com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer {
    public DateDeserializers$SqlDateDeserializer() {
        super(java.sql.Date.class);
    }

    public DateDeserializers$SqlDateDeserializer(com.fasterxml.jackson.databind.deser.std.DateDeserializers$SqlDateDeserializer sqlDateDeserializer, java.text.DateFormat dateFormat, String text) {
        super((com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) sqlDateDeserializer, dateFormat, text);
    }

    public com.fasterxml.jackson.databind.JsonDeserializer createContextual(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        return super.createContextual(deserializationContext, beanProperty);
    }

    public Object deserialize(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        java.sql.Date date = this.deserializeTyped(jsonParser, deserializationContext);
        return date;
    }

    public java.sql.Date deserializeTyped(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        java.util.Date date = this._parseDate(jsonParser, deserializationContext);
        if (date != null) {
            long value = date.getTime();
            java.sql.Date date2 = new java.sql.Date(value);
            return date2;
        }
        return null;
    }

    public Object getEmptyValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        java.sql.Date date = new java.sql.Date(0L);
        return date;
    }

    public com.fasterxml.jackson.databind.type.LogicalType logicalType() {
        return super.logicalType();
    }

    public com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer withDateFormat(java.text.DateFormat dateFormat, String text) {
        com.fasterxml.jackson.databind.deser.std.DateDeserializers$SqlDateDeserializer sqlDateDeserializer = this.withDateFormatTyped(dateFormat, text);
        return sqlDateDeserializer;
    }

    public com.fasterxml.jackson.databind.deser.std.DateDeserializers$SqlDateDeserializer withDateFormatTyped(java.text.DateFormat dateFormat, String text) {
        return new com.fasterxml.jackson.databind.deser.std.DateDeserializers$SqlDateDeserializer(this, dateFormat, text);
    }
}
