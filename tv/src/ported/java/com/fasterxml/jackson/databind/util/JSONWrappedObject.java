package com.fasterxml.jackson.databind.util;

/** JSONWrappedObject.java */
public class JSONWrappedObject implements com.fasterxml.jackson.databind.JsonSerializable {
    protected final String _prefix;
    protected final com.fasterxml.jackson.databind.JavaType _serializationType;
    protected final String _suffix;
    protected final Object _value;

    public JSONWrappedObject(String text, String text2, Object object) {
        this(text, text2, object, (com.fasterxml.jackson.databind.JavaType) null);
    }

    public JSONWrappedObject(String text, String text2, Object object, com.fasterxml.jackson.databind.JavaType javaType) {
        this._prefix = text;
        this._suffix = text2;
        this._value = object;
        this._serializationType = javaType;
    }

    public String getPrefix() {
        return this._prefix;
    }

    public com.fasterxml.jackson.databind.JavaType getSerializationType() {
        return this._serializationType;
    }

    public String getSuffix() {
        return this._suffix;
    }

    public Object getValue() {
        return this._value;
    }

    public void serialize(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        String text = this._prefix;
        if (text == null) {
            Object object = this._value;
            if (object != null) {
                com.fasterxml.jackson.databind.JavaType javaType = this._serializationType;
                if (javaType == null) {
                    Class type = object.getClass();
                    com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = serializerProvider.findTypedValueSerializer(type, true, (com.fasterxml.jackson.databind.BeanProperty) null);
                    Object object2 = this._value;
                    jsonSerializer.serialize(object2, jsonGenerator, serializerProvider);
                    String text2 = this._suffix;
                    if (text2 == null) {
                        return;
                    }
                    jsonGenerator.writeRaw(text2);
                    return;
                }
                com.fasterxml.jackson.databind.JsonSerializer jsonSerializer2 = serializerProvider.findTypedValueSerializer(javaType, true, (com.fasterxml.jackson.databind.BeanProperty) null);
                Object object3 = this._value;
                jsonSerializer2.serialize(object3, jsonGenerator, serializerProvider);
                String text3 = this._suffix;
                if (text3 == null) {
                    return;
                }
                jsonGenerator.writeRaw(text3);
                return;
            }
            serializerProvider.defaultSerializeNull(jsonGenerator);
            String text4 = this._suffix;
            if (text4 == null) {
                return;
            }
            jsonGenerator.writeRaw(text4);
            return;
        }
        jsonGenerator.writeRaw(text);
        Object object4 = this._value;
        if (object4 != null) {
            com.fasterxml.jackson.databind.JavaType javaType2 = this._serializationType;
            if (javaType2 == null) {
                Class type2 = object4.getClass();
                com.fasterxml.jackson.databind.JsonSerializer jsonSerializer3 = serializerProvider.findTypedValueSerializer(type2, true, (com.fasterxml.jackson.databind.BeanProperty) null);
                Object object5 = this._value;
                jsonSerializer3.serialize(object5, jsonGenerator, serializerProvider);
                String text5 = this._suffix;
                if (text5 == null) {
                    return;
                }
                jsonGenerator.writeRaw(text5);
                return;
            }
            com.fasterxml.jackson.databind.JsonSerializer jsonSerializer4 = serializerProvider.findTypedValueSerializer(javaType2, true, (com.fasterxml.jackson.databind.BeanProperty) null);
            Object object6 = this._value;
            jsonSerializer4.serialize(object6, jsonGenerator, serializerProvider);
            String text6 = this._suffix;
            if (text6 == null) {
                return;
            }
            jsonGenerator.writeRaw(text6);
            return;
        }
        serializerProvider.defaultSerializeNull(jsonGenerator);
        String text7 = this._suffix;
        if (text7 == null) {
            return;
        }
        jsonGenerator.writeRaw(text7);
    }

    public void serializeWithType(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        this.serialize(jsonGenerator, serializerProvider);
    }
}
