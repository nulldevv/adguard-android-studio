package com.fasterxml.jackson.databind.ser.std;

/** InetAddressSerializer.java */
public class InetAddressSerializer extends com.fasterxml.jackson.databind.ser.std.StdScalarSerializer implements com.fasterxml.jackson.databind.ser.ContextualSerializer {
    protected final boolean _asNumeric;

    public InetAddressSerializer() {
        this(false);
    }

    public InetAddressSerializer(boolean flag) {
        super(java.net.InetAddress.class);
        this._asNumeric = flag;
    }

    public com.fasterxml.jackson.databind.JsonSerializer createContextual(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        Class type = this.handledType();
        com.fasterxml.jackson.annotation.JsonFormat$Value value = this.findFormatOverrides(serializerProvider, beanProperty, type);
        if (value == null) {
            boolean flag = this._asNumeric;
            if (false == flag) {
                return this;
            }
            com.fasterxml.jackson.databind.ser.std.InetAddressSerializer inetAddressSerializer = new com.fasterxml.jackson.databind.ser.std.InetAddressSerializer(false);
            return inetAddressSerializer;
        }
        com.fasterxml.jackson.annotation.JsonFormat$Shape shape = value.getShape();
        boolean flag2 = shape.isNumeric();
        if (flag2) {
            boolean flag3 = this._asNumeric;
            if (true == flag3) {
                return this;
            }
            com.fasterxml.jackson.databind.ser.std.InetAddressSerializer inetAddressSerializer2 = new com.fasterxml.jackson.databind.ser.std.InetAddressSerializer(true);
            return inetAddressSerializer2;
        }
        com.fasterxml.jackson.annotation.JsonFormat$Shape shape2 = com.fasterxml.jackson.annotation.JsonFormat$Shape.ARRAY;
        if (shape != shape2) {
            boolean flag4 = this._asNumeric;
            if (false == flag4) {
                return this;
            }
            com.fasterxml.jackson.databind.ser.std.InetAddressSerializer inetAddressSerializer3 = new com.fasterxml.jackson.databind.ser.std.InetAddressSerializer(false);
            return inetAddressSerializer3;
        }
        boolean flag5 = this._asNumeric;
        if (true == flag5) {
            return this;
        }
        com.fasterxml.jackson.databind.ser.std.InetAddressSerializer inetAddressSerializer4 = new com.fasterxml.jackson.databind.ser.std.InetAddressSerializer(true);
        return inetAddressSerializer4;
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        java.net.InetAddress inetAddress = (java.net.InetAddress) object;
        this.serialize(inetAddress, jsonGenerator, serializerProvider);
    }

    public void serialize(java.net.InetAddress inetAddress, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        boolean flag = this._asNumeric;
        if (!flag) {
            String text = inetAddress.toString();
            String text2 = text.trim();
            int value = text2.indexOf(47);
            if (value < 0) {
                jsonGenerator.writeString(text2);
                return;
            }
            if (value != 0) {
                String text3 = text2.substring(0, value);
                jsonGenerator.writeString(text3);
                return;
            }
            String text4 = text2.substring(1);
            jsonGenerator.writeString(text4);
            return;
        }
        String text5 = inetAddress.getHostAddress();
        jsonGenerator.writeString(text5);
    }

    public void serializeWithType(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        java.net.InetAddress inetAddress = (java.net.InetAddress) object;
        this.serializeWithType(inetAddress, jsonGenerator, serializerProvider, typeSerializer);
    }

    public void serializeWithType(java.net.InetAddress inetAddress, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        Class type = java.net.InetAddress.class;
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = typeSerializer.typeId((Object) inetAddress, type, jsonToken);
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId2 = typeSerializer.writeTypePrefix(jsonGenerator, writableTypeId);
        this.serialize(inetAddress, jsonGenerator, serializerProvider);
        typeSerializer.writeTypeSuffix(jsonGenerator, writableTypeId2);
    }
}
