package com.fasterxml.jackson.databind.ser.impl;

/** WritableObjectId.java */
public final class WritableObjectId {
    public final com.fasterxml.jackson.annotation.ObjectIdGenerator generator;
    public Object id;
    protected boolean idWritten;

    public WritableObjectId(com.fasterxml.jackson.annotation.ObjectIdGenerator objectIdGenerator) {
        this.idWritten = false;
        this.generator = objectIdGenerator;
    }

    public Object generateId(Object object) {
        Object object2 = this.id;
        if (object2 != null) {
            return this.id;
        }
        com.fasterxml.jackson.annotation.ObjectIdGenerator objectIdGenerator = this.generator;
        Object object3 = objectIdGenerator.generateId(object);
        this.id = object3;
        return this.id;
    }

    public void writeAsField(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter objectIdWriter) {
        this.idWritten = true;
        boolean flag = jsonGenerator.canWriteObjectId();
        if (!flag) {
            com.fasterxml.jackson.core.SerializableString serializableString = objectIdWriter.propertyName;
            if (serializableString == null) {
                return;
            }
            jsonGenerator.writeFieldName(serializableString);
            com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = objectIdWriter.serializer;
            Object object = this.id;
            jsonSerializer.serialize(object, jsonGenerator, serializerProvider);
            return;
        }
        Object object2 = this.id;
        if (object2 != null) {
            String text = String.valueOf(object2);
            jsonGenerator.writeObjectId((Object) text);
            return;
        }
        jsonGenerator.writeObjectId((Object) null);
    }

    public boolean writeAsId(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter objectIdWriter) {
        Object object = this.id;
        if (object == null) {
            return false;
        }
        boolean flag = this.idWritten;
        if (flag) {
            boolean flag2 = jsonGenerator.canWriteObjectId();
            if (!flag2) {
                com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = objectIdWriter.serializer;
                Object object2 = this.id;
                jsonSerializer.serialize(object2, jsonGenerator, serializerProvider);
                return true;
            }
            Object object3 = this.id;
            String text = String.valueOf(object3);
            jsonGenerator.writeObjectRef((Object) text);
            return true;
        }
        boolean flag3 = objectIdWriter.alwaysAsId;
        if (!flag3) {
            return false;
        }
        boolean flag4 = jsonGenerator.canWriteObjectId();
        if (!flag4) {
            com.fasterxml.jackson.databind.JsonSerializer jsonSerializer2 = objectIdWriter.serializer;
            Object object4 = this.id;
            jsonSerializer2.serialize(object4, jsonGenerator, serializerProvider);
            return true;
        }
        Object object5 = this.id;
        String text2 = String.valueOf(object5);
        jsonGenerator.writeObjectRef((Object) text2);
        return true;
    }
}
