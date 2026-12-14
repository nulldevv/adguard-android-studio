package com.fasterxml.jackson.databind.ser.std;

/** UUIDSerializer.java */
public class UUIDSerializer extends com.fasterxml.jackson.databind.ser.std.StdScalarSerializer implements com.fasterxml.jackson.databind.ser.ContextualSerializer {
    static final char[] HEX_CHARS;
    protected final Boolean _asBinary;

    static {
        char[] array = "0123456789abcdef".toCharArray();
        HEX_CHARS = array;
    }

    public UUIDSerializer() {
        this((Boolean) null);
    }

    public UUIDSerializer(Boolean item) {
        super(java.util.UUID.class);
        this._asBinary = item;
    }

    private static final void _appendInt(int value, byte[] array, int value2) {
        int value3 = (value >> 24);
        byte value4 = (byte) value3;
        array[value2] = value4;
        int value5 = (value2 + 1);
        int value6 = (value >> 16);
        byte value7 = (byte) value6;
        array[value5] = value7;
        int value8 = (value2 + 2);
        int value9 = (value >> 8);
        byte value10 = (byte) value9;
        array[value8] = value10;
        int value11 = (value2 + 3);
        byte value12 = (byte) value;
        array[value11] = value12;
    }

    private static void _appendInt(int value, char[] array, int value2) {
        int value3 = (value >> 16);
        com.fasterxml.jackson.databind.ser.std.UUIDSerializer._appendShort(value3, array, value2);
        int value4 = (value2 + 4);
        com.fasterxml.jackson.databind.ser.std.UUIDSerializer._appendShort(value, array, value4);
    }

    private static void _appendShort(int value, char[] array, int value2) {
        char[] array2 = com.fasterxml.jackson.databind.ser.std.UUIDSerializer.HEX_CHARS;
        int value3 = (value >> 12);
        int value4 = (value3 & 15);
        char value5 = array2[value4];
        array[value2] = value5;
        int value6 = (value2 + 1);
        int value7 = (value >> 8);
        int value8 = (value7 & 15);
        char value9 = array2[value8];
        array[value6] = value9;
        int value10 = (value2 + 2);
        int value11 = (value >> 4);
        int value12 = (value11 & 15);
        char value13 = array2[value12];
        array[value10] = value13;
        int value14 = (value2 + 3);
        int value15 = (value & 15);
        char value16 = array2[value15];
        array[value14] = value16;
    }

    private static final byte[] _asBytes(java.util.UUID uUID) {
        byte[] array = new byte[16];
        long value = uUID.getMostSignificantBits();
        long value2 = uUID.getLeastSignificantBits();
        long value3 = (value >> 32);
        int value4 = (int) value3;
        com.fasterxml.jackson.databind.ser.std.UUIDSerializer._appendInt(value4, array, 0);
        int value5 = (int) value;
        com.fasterxml.jackson.databind.ser.std.UUIDSerializer._appendInt(value5, array, 4);
        long value6 = (value2 >> 32);
        int value7 = (int) value6;
        com.fasterxml.jackson.databind.ser.std.UUIDSerializer._appendInt(value7, array, 8);
        int value8 = (int) value2;
        com.fasterxml.jackson.databind.ser.std.UUIDSerializer._appendInt(value8, array, 12);
        return array;
    }

    public boolean _writeAsBinary(com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        Boolean item = this._asBinary;
        if (item == null) {
            boolean flag = jsonGenerator instanceof com.fasterxml.jackson.databind.util.TokenBuffer;
            if (flag) {
                return false;
            }
            boolean flag2 = jsonGenerator.canWriteBinaryNatively();
            if (!flag2) {
                return false;
            }
            return true;
        }
        return item.booleanValue();
    }

    public void acceptJsonFormatVisitor(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper jsonFormatVisitorWrapper, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat jsonValueFormat = com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat.UUID;
        this.visitStringFormat(jsonFormatVisitorWrapper, javaType, jsonValueFormat);
    }

    public com.fasterxml.jackson.databind.JsonSerializer createContextual(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        Class type = this.handledType();
        com.fasterxml.jackson.annotation.JsonFormat$Value value = this.findFormatOverrides(serializerProvider, beanProperty, type);
        if (value == null) {
            Boolean item = this._asBinary;
            boolean flag = java.util.Objects.equals((Object) null, (Object) item);
            if (flag) {
                return this;
            }
            com.fasterxml.jackson.databind.ser.std.UUIDSerializer uUIDSerializer = new com.fasterxml.jackson.databind.ser.std.UUIDSerializer((Boolean) null);
            return uUIDSerializer;
        }
        com.fasterxml.jackson.annotation.JsonFormat$Shape shape = value.getShape();
        com.fasterxml.jackson.annotation.JsonFormat$Shape shape2 = com.fasterxml.jackson.annotation.JsonFormat$Shape.BINARY;
        if (shape != shape2) {
            com.fasterxml.jackson.annotation.JsonFormat$Shape shape3 = com.fasterxml.jackson.annotation.JsonFormat$Shape.STRING;
            if (shape != shape3) {
                Boolean item2 = this._asBinary;
                boolean flag2 = java.util.Objects.equals((Object) null, (Object) item2);
                if (flag2) {
                    return this;
                }
                com.fasterxml.jackson.databind.ser.std.UUIDSerializer uUIDSerializer2 = new com.fasterxml.jackson.databind.ser.std.UUIDSerializer((Boolean) null);
                return uUIDSerializer2;
            }
            Boolean item3 = Boolean.FALSE;
            Boolean item4 = this._asBinary;
            boolean flag3 = java.util.Objects.equals((Object) item3, (Object) item4);
            if (flag3) {
                return this;
            }
            com.fasterxml.jackson.databind.ser.std.UUIDSerializer uUIDSerializer3 = new com.fasterxml.jackson.databind.ser.std.UUIDSerializer(item3);
            return uUIDSerializer3;
        }
        Boolean item5 = Boolean.TRUE;
        Boolean item6 = this._asBinary;
        boolean flag4 = java.util.Objects.equals((Object) item5, (Object) item6);
        if (flag4) {
            return this;
        }
        com.fasterxml.jackson.databind.ser.std.UUIDSerializer uUIDSerializer4 = new com.fasterxml.jackson.databind.ser.std.UUIDSerializer(item5);
        return uUIDSerializer4;
    }

    public boolean isEmpty(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, Object object) {
        java.util.UUID uUID = (java.util.UUID) object;
        return this.isEmpty(serializerProvider, uUID);
    }

    public boolean isEmpty(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, java.util.UUID uUID) {
        long value = uUID.getLeastSignificantBits();
        int value2 = Long.compare(value, 0L);
        if (value2 != 0) {
            return false;
        }
        long value3 = uUID.getMostSignificantBits();
        int value4 = Long.compare(value3, 0L);
        if (value4 != 0) {
            return false;
        }
        return true;
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        java.util.UUID uUID = (java.util.UUID) object;
        this.serialize(uUID, jsonGenerator, serializerProvider);
    }

    public void serialize(java.util.UUID uUID, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        boolean flag = this._writeAsBinary(jsonGenerator);
        if (!flag) {
            char[] array = new char[36];
            long value = uUID.getMostSignificantBits();
            long value2 = (value >> 32);
            int value3 = (int) value2;
            com.fasterxml.jackson.databind.ser.std.UUIDSerializer._appendInt(value3, array, 0);
            array[8] = (char) 45;
            int value4 = (int) value;
            int value5 = (value4 >>> 16);
            com.fasterxml.jackson.databind.ser.std.UUIDSerializer._appendShort(value5, array, 9);
            array[13] = (char) 45;
            com.fasterxml.jackson.databind.ser.std.UUIDSerializer._appendShort(value4, array, 14);
            array[18] = (char) 45;
            long value6 = uUID.getLeastSignificantBits();
            long value7 = (value6 >>> 48);
            int value8 = (int) value7;
            com.fasterxml.jackson.databind.ser.std.UUIDSerializer._appendShort(value8, array, 19);
            array[23] = (char) 45;
            long value9 = (value6 >>> 32);
            int value10 = (int) value9;
            com.fasterxml.jackson.databind.ser.std.UUIDSerializer._appendShort(value10, array, 24);
            int value11 = (int) value6;
            com.fasterxml.jackson.databind.ser.std.UUIDSerializer._appendInt(value11, array, 28);
            jsonGenerator.writeString(array, 0, 36);
            return;
        }
        byte[] array2 = com.fasterxml.jackson.databind.ser.std.UUIDSerializer._asBytes(uUID);
        jsonGenerator.writeBinary(array2);
    }
}
