package com.fasterxml.jackson.databind.module;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.Serializers$Base;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.ClassKey;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class SimpleSerializers extends Serializers$Base implements Serializable {
    private static final long serialVersionUID = 3L;
    protected HashMap _classMappings = null;
    protected boolean _hasEnumSerializer;
    protected HashMap _interfaceMappings = null;

    public SimpleSerializers() {
        this._hasEnumSerializer = false;
    }

    public SimpleSerializers(List list) {
        this._hasEnumSerializer = false;
        this.addSerializers(list);
    }

    public void _addSerializer(Class type, JsonSerializer jsonSerializer) {
        ClassKey classKey = new ClassKey(type);
        if (type.isInterface()) {
            if (this._interfaceMappings == null) {
                this._interfaceMappings = new HashMap();
            }

            this._interfaceMappings.put(classKey, jsonSerializer);
        } else {
            if (this._classMappings == null) {
                this._classMappings = new HashMap();
            }

            this._classMappings.put(classKey, jsonSerializer);
            if (type == Enum.class) {
                this._hasEnumSerializer = true;
            }
        }
    }

    public JsonSerializer _findInterfaceMapping(Class type, ClassKey classKey) {
        for (Object elementOfvar5 : type.getInterfaces()) {
            Class type2 = (Class) elementOfvar5;
            classKey.reset(type2);
            JsonSerializer jsonSerializer = (JsonSerializer)this._interfaceMappings.get(classKey);
            if (jsonSerializer != null) {
                return jsonSerializer;
            }

            JsonSerializer jsonSerializer2 = this._findInterfaceMapping(type2, classKey);
            if (jsonSerializer2 != null) {
                return jsonSerializer2;
            }
        }

        return null;
    }

    public void addSerializer(JsonSerializer jsonSerializer) {
        Class type = jsonSerializer.handledType();
        if (type != null && type != Object.class) {
            this._addSerializer(type, jsonSerializer);
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("JsonSerializer of type ");
            builder.append(jsonSerializer.getClass().getName());
            builder.append(
                " does not define valid handledType() -- must either register with method that takes type argument  or make serializer extend 'com.fasterxml.jackson.databind.ser.std.StdSerializer'"
            );
            throw new IllegalArgumentException(builder.toString());
        }
    }

    public void addSerializer(Class type, JsonSerializer jsonSerializer) {
        this._addSerializer(type, jsonSerializer);
    }

    public void addSerializers(List list) {
        Iterator iterator = list.iterator();

        while (iterator.hasNext()) {
            this.addSerializer((JsonSerializer)iterator.next());
        }
    }

    public JsonSerializer findArraySerializer(SerializationConfig serializationConfig, ArrayType arrayType, BeanDescription beanDescription, TypeSerializer typeSerializer, JsonSerializer jsonSerializer) {
        return this.findSerializer(serializationConfig, arrayType, beanDescription);
    }

    public JsonSerializer findCollectionLikeSerializer(
        SerializationConfig var1, CollectionLikeType var2, BeanDescription var3, TypeSerializer var4, JsonSerializer var5
    ) {
        return this.findSerializer(var1, var2, var3);
    }

    public JsonSerializer findCollectionSerializer(
        SerializationConfig var1, CollectionType var2, BeanDescription var3, TypeSerializer var4, JsonSerializer var5
    ) {
        return this.findSerializer(var1, var2, var3);
    }

    public JsonSerializer findMapLikeSerializer(
        SerializationConfig var1, MapLikeType var2, BeanDescription var3, JsonSerializer var4, TypeSerializer var5, JsonSerializer var6
    ) {
        return this.findSerializer(var1, var2, var3);
    }

    public JsonSerializer findMapSerializer(
        SerializationConfig var1, MapType var2, BeanDescription var3, JsonSerializer var4, TypeSerializer var5, JsonSerializer var6
    ) {
        return this.findSerializer(var1, var2, var3);
    }

    public JsonSerializer findSerializer(SerializationConfig serializationConfig, JavaType javaType, BeanDescription beanDescription) {
        Class rawClass = javaType.getRawClass();
        ClassKey classKey = new ClassKey(rawClass);
        if (rawClass.isInterface()) {
            HashMap hashMap = this._interfaceMappings;
            if (hashMap != null) {
                JsonSerializer jsonSerializer = (JsonSerializer)hashMap.get(classKey);
                if (jsonSerializer != null) {
                    return jsonSerializer;
                }
            }
        } else {
            HashMap hashMap2 = this._classMappings;
            if (hashMap2 != null) {
                JsonSerializer jsonSerializer2 = (JsonSerializer)hashMap2.get(classKey);
                if (jsonSerializer2 != null) {
                    return jsonSerializer2;
                }

                if (this._hasEnumSerializer && javaType.isEnumType()) {
                    classKey.reset(Enum.class);
                    JsonSerializer jsonSerializer3 = (JsonSerializer)this._classMappings.get(classKey);
                    if (jsonSerializer3 != null) {
                        return jsonSerializer3;
                    }
                }

                for (Class superclass = rawClass; superclass != null; superclass = superclass.getSuperclass()) {
                    classKey.reset(superclass);
                    JsonSerializer jsonSerializer4 = (JsonSerializer)this._classMappings.get(classKey);
                    if (jsonSerializer4 != null) {
                        return jsonSerializer4;
                    }
                }
            }
        }

        if (this._interfaceMappings != null) {
            JsonSerializer jsonSerializer5 = this._findInterfaceMapping(rawClass, classKey);
            if (jsonSerializer5 != null) {
                return jsonSerializer5;
            }

            if (!rawClass.isInterface()) {
                while (true) {
                    rawClass = rawClass.getSuperclass();
                    if (rawClass == null) {
                        break;
                    }

                    JsonSerializer jsonSerializer6 = this._findInterfaceMapping(rawClass, classKey);
                    if (jsonSerializer6 != null) {
                        return jsonSerializer6;
                    }
                }
            }
        }

        return null;
    }
}
