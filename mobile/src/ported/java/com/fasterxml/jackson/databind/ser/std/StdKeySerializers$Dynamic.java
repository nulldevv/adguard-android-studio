package com.fasterxml.jackson.databind.ser.std;

/** StdKeySerializers.java */
public class StdKeySerializers$Dynamic extends com.fasterxml.jackson.databind.ser.std.StdSerializer {
    protected transient com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap _dynamicSerializers;

    public StdKeySerializers$Dynamic() {
        super(String.class, false);
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap propertySerializerMap = com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap.emptyForProperties();
        this._dynamicSerializers = propertySerializerMap;
    }

    public com.fasterxml.jackson.databind.JsonSerializer _findAndAddDynamic(com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap propertySerializerMap, Class type, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        Class type2 = Object.class;
        if (type != type2) {
            com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult serializerAndMapResult = propertySerializerMap.findAndAddKeySerializer(type, serializerProvider, (com.fasterxml.jackson.databind.BeanProperty) null);
            com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap propertySerializerMap2 = serializerAndMapResult.map;
            if (propertySerializerMap == propertySerializerMap2) {
                return serializerAndMapResult.serializer;
            }
            this._dynamicSerializers = propertySerializerMap2;
            return serializerAndMapResult.serializer;
        }
        com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(8, type);
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap propertySerializerMap3 = propertySerializerMap.newWith(type, (com.fasterxml.jackson.databind.JsonSerializer) item);
        this._dynamicSerializers = propertySerializerMap3;
        return item;
    }

    public void acceptJsonFormatVisitor(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper jsonFormatVisitorWrapper, com.fasterxml.jackson.databind.JavaType javaType) {
        this.visitStringFormat(jsonFormatVisitorWrapper, javaType);
    }

    public Object readResolve() {
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap propertySerializerMap = com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap.emptyForProperties();
        this._dynamicSerializers = propertySerializerMap;
        return this;
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        Class type = object.getClass();
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap propertySerializerMap = this._dynamicSerializers;
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = propertySerializerMap.serializerFor(type);
        if (jsonSerializer != null) {
            jsonSerializer.serialize(object, jsonGenerator, serializerProvider);
            return;
        }
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer2 = this._findAndAddDynamic(propertySerializerMap, type, serializerProvider);
        jsonSerializer2.serialize(object, jsonGenerator, serializerProvider);
    }
}
