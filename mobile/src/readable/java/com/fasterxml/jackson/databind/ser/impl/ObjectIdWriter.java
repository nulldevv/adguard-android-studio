package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.io.SerializedString;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.PropertyName;

public final class ObjectIdWriter {
    public final boolean alwaysAsId;
    public final ObjectIdGenerator generator;
    public final JavaType idType;
    public final SerializableString propertyName;
    public final JsonSerializer serializer;

    public ObjectIdWriter(JavaType idType, SerializableString propertyName, ObjectIdGenerator generator, JsonSerializer serializer, boolean alwaysAsId) {
        this.idType = idType;
        this.propertyName = propertyName;
        this.generator = generator;
        this.serializer = serializer;
        this.alwaysAsId = alwaysAsId;
    }

    public static ObjectIdWriter construct(JavaType javaType, PropertyName propertyName, ObjectIdGenerator objectIdGenerator, boolean flag) {
        Object value = null;
        String simpleName;
        if (propertyName == null) {
            simpleName = null;
        } else {
            simpleName = propertyName.getSimpleName();
        }

        SerializedString serializedString;
        if (simpleName == null) {
            serializedString = (SerializedString)value;
        } else {
            serializedString = new SerializedString(simpleName);
        }

        return new ObjectIdWriter(javaType, serializedString, objectIdGenerator, null, flag);
    }

    public ObjectIdWriter withAlwaysAsId(boolean flag) {
        return flag == this.alwaysAsId ? this : new ObjectIdWriter(this.idType, this.propertyName, this.generator, this.serializer, flag);
    }

    public ObjectIdWriter withSerializer(JsonSerializer jsonSerializer) {
        return new ObjectIdWriter(this.idType, this.propertyName, this.generator, jsonSerializer, this.alwaysAsId);
    }
}
