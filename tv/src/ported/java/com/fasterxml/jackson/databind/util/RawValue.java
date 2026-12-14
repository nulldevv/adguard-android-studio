package com.fasterxml.jackson.databind.util;

/** RawValue.java */
public class RawValue implements com.fasterxml.jackson.databind.JsonSerializable {
    protected Object _value;

    public RawValue(com.fasterxml.jackson.core.SerializableString serializableString) {
        this._value = serializableString;
    }

    public RawValue(com.fasterxml.jackson.databind.JsonSerializable jsonSerializable) {
        this._value = jsonSerializable;
    }

    public RawValue(Object object, boolean flag) {
        this._value = object;
    }

    public RawValue(String text) {
        this._value = text;
    }

    public void _serialize(com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        Object object = this._value;
        boolean flag = object instanceof com.fasterxml.jackson.core.SerializableString;
        if (!flag) {
            String text = String.valueOf(object);
            jsonGenerator.writeRawValue(text);
            return;
        }
        com.fasterxml.jackson.core.SerializableString serializableString = (com.fasterxml.jackson.core.SerializableString) object;
        jsonGenerator.writeRawValue(serializableString);
    }

    public boolean equals(Object object) {
        if (object != this) {
            boolean flag = object instanceof com.fasterxml.jackson.databind.util.RawValue;
            if (flag) {
                com.fasterxml.jackson.databind.util.RawValue rawValue = (com.fasterxml.jackson.databind.util.RawValue) object;
                Object object2 = this._value;
                Object object3 = rawValue._value;
                if (object2 != object3) {
                    if (object2 == null) {
                        return false;
                    }
                    boolean flag2 = object2.equals(object3);
                    if (!flag2) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Object object = this._value;
        if (object != null) {
            return object.hashCode();
        }
        return 0;
    }

    public Object rawValue() {
        return this._value;
    }

    public void serialize(com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        Object object = this._value;
        boolean flag = object instanceof com.fasterxml.jackson.databind.JsonSerializable;
        if (!flag) {
            this._serialize(jsonGenerator);
            return;
        }
        jsonGenerator.writeObject(object);
    }

    public void serialize(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        Object object = this._value;
        boolean flag = object instanceof com.fasterxml.jackson.databind.JsonSerializable;
        if (!flag) {
            this._serialize(jsonGenerator);
            return;
        }
        com.fasterxml.jackson.databind.JsonSerializable jsonSerializable = (com.fasterxml.jackson.databind.JsonSerializable) object;
        jsonSerializable.serialize(jsonGenerator, serializerProvider);
    }

    public void serializeWithType(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        Object object = this._value;
        boolean flag = object instanceof com.fasterxml.jackson.databind.JsonSerializable;
        if (!flag) {
            boolean flag2 = object instanceof com.fasterxml.jackson.core.SerializableString;
            if (!flag2) {
                return;
            }
            this.serialize(jsonGenerator, serializerProvider);
            return;
        }
        com.fasterxml.jackson.databind.JsonSerializable jsonSerializable = (com.fasterxml.jackson.databind.JsonSerializable) object;
        jsonSerializable.serializeWithType(jsonGenerator, serializerProvider, typeSerializer);
    }

    public String toString() {
        Object object = this._value;
        String text = com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(object);
        Object[] array = new Object[] {text};
        return String.format("[RawValue of type %s]", array);
    }
}
