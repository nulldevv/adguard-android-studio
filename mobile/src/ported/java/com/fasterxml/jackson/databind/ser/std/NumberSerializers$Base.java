package com.fasterxml.jackson.databind.ser.std;

/** NumberSerializers.java */
public abstract class NumberSerializers$Base extends com.fasterxml.jackson.databind.ser.std.StdScalarSerializer implements com.fasterxml.jackson.databind.ser.ContextualSerializer {
    protected final boolean _isInt;
    protected final com.fasterxml.jackson.core.JsonParser$NumberType _numberType;
    protected final String _schemaType;

    public NumberSerializers$Base(Class type, com.fasterxml.jackson.core.JsonParser$NumberType numberType, String text) {
        super(type, false);
        this._numberType = numberType;
        this._schemaType = text;
        com.fasterxml.jackson.core.JsonParser$NumberType numberType2 = com.fasterxml.jackson.core.JsonParser$NumberType.INT;
        if (numberType == numberType2) {
            this._isInt = true;
            return;
        }
        com.fasterxml.jackson.core.JsonParser$NumberType numberType3 = com.fasterxml.jackson.core.JsonParser$NumberType.LONG;
        if (numberType == numberType3) {
            this._isInt = true;
            return;
        }
        com.fasterxml.jackson.core.JsonParser$NumberType numberType4 = com.fasterxml.jackson.core.JsonParser$NumberType.BIG_INTEGER;
        if (numberType != numberType4) {
            this._isInt = false;
            return;
        }
        this._isInt = true;
    }

    public void acceptJsonFormatVisitor(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper jsonFormatVisitorWrapper, com.fasterxml.jackson.databind.JavaType javaType) {
        boolean flag = this._isInt;
        if (!flag) {
            com.fasterxml.jackson.core.JsonParser$NumberType numberType = this._numberType;
            this.visitFloatFormat(jsonFormatVisitorWrapper, javaType, numberType);
            return;
        }
        com.fasterxml.jackson.core.JsonParser$NumberType numberType2 = this._numberType;
        this.visitIntFormat(jsonFormatVisitorWrapper, javaType, numberType2);
    }

    public com.fasterxml.jackson.databind.JsonSerializer createContextual(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        Class type = this.handledType();
        com.fasterxml.jackson.annotation.JsonFormat$Value value = this.findFormatOverrides(serializerProvider, beanProperty, type);
        if (value == null) {
            return this;
        }
        int[] array = com.fasterxml.jackson.databind.ser.std.NumberSerializers$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape;
        com.fasterxml.jackson.annotation.JsonFormat$Shape shape = value.getShape();
        int value2 = ((Enum) shape).ordinal();
        int value3 = array[value2];
        if (value3 == 1) {
            Class type2 = this.handledType();
            Class type3 = java.math.BigDecimal.class;
            if (type2 != type3) {
                com.fasterxml.jackson.databind.ser.std.ToStringSerializer toStringSerializer = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.instance;
                return toStringSerializer;
            }
            return com.fasterxml.jackson.databind.ser.std.NumberSerializer.bigDecimalAsStringSerializer();
        }
        return this;
    }

    public com.fasterxml.jackson.databind.JsonNode getSchema(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, java.lang.reflect.Type type) {
        String text = this._schemaType;
        com.fasterxml.jackson.databind.node.ObjectNode objectNode = this.createSchemaNode(text, true);
        return objectNode;
    }
}
