package com.fasterxml.jackson.databind.module;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.deser.Deserializers$Base;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.ClassKey;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class SimpleDeserializers extends Deserializers$Base implements Serializable {
    private static final long serialVersionUID = 1L;
    protected HashMap _classMappings = null;
    protected boolean _hasEnumDeserializer = false;

    public SimpleDeserializers() {
    }

    public SimpleDeserializers(Map map) {
        this.addDeserializers(map);
    }

    private final JsonDeserializer _find(JavaType javaType) {
        HashMap hashMap = this._classMappings;
        return hashMap == null ? null : (JsonDeserializer)hashMap.get(new ClassKey(javaType.getRawClass()));
    }

    public void addDeserializer(Class type, JsonDeserializer jsonDeserializer) {
        ClassKey classKey = new ClassKey(type);
        if (this._classMappings == null) {
            this._classMappings = new HashMap();
        }

        this._classMappings.put(classKey, jsonDeserializer);
        if (type == Enum.class) {
            this._hasEnumDeserializer = true;
        }
    }

    public void addDeserializers(Map map) {
        for (Object elementOfvar3 : map.entrySet()) {
            Entry entry = (Entry) elementOfvar3;
            this.addDeserializer((Class)entry.getKey(), (JsonDeserializer)entry.getValue());
        }
    }

    public JsonDeserializer findArrayDeserializer(
        ArrayType var1, DeserializationConfig var2, BeanDescription var3, TypeDeserializer var4, JsonDeserializer var5
    ) {
        return this._find(var1);
    }

    public JsonDeserializer findBeanDeserializer(JavaType javaType, DeserializationConfig deserializationConfig, BeanDescription beanDescription) {
        return this._find(javaType);
    }

    public JsonDeserializer findCollectionDeserializer(
        CollectionType var1, DeserializationConfig var2, BeanDescription var3, TypeDeserializer var4, JsonDeserializer var5
    ) {
        return this._find(var1);
    }

    public JsonDeserializer findCollectionLikeDeserializer(
        CollectionLikeType var1, DeserializationConfig var2, BeanDescription var3, TypeDeserializer var4, JsonDeserializer var5
    ) {
        return this._find(var1);
    }

    public JsonDeserializer findEnumDeserializer(Class type, DeserializationConfig deserializationConfig, BeanDescription beanDescription) {
        HashMap hashMap = this._classMappings;
        if (hashMap == null) {
            return null;
        } else {
            JsonDeserializer jsonDeserializer = (JsonDeserializer)hashMap.get(new ClassKey(type));
            JsonDeserializer jsonDeserializer2 = jsonDeserializer;
            if (jsonDeserializer == null) {
                jsonDeserializer2 = jsonDeserializer;
                if (this._hasEnumDeserializer) {
                    jsonDeserializer2 = jsonDeserializer;
                    if (type.isEnum()) {
                        jsonDeserializer2 = (JsonDeserializer)this._classMappings.get(new ClassKey(Enum.class));
                    }
                }
            }

            return jsonDeserializer2;
        }
    }

    public JsonDeserializer findMapDeserializer(
        MapType var1, DeserializationConfig var2, BeanDescription var3, KeyDeserializer var4, TypeDeserializer var5, JsonDeserializer var6
    ) {
        return this._find(var1);
    }

    public JsonDeserializer findMapLikeDeserializer(
        MapLikeType var1, DeserializationConfig var2, BeanDescription var3, KeyDeserializer var4, TypeDeserializer var5, JsonDeserializer var6
    ) {
        return this._find(var1);
    }

    public JsonDeserializer findReferenceDeserializer(
        ReferenceType var1, DeserializationConfig var2, BeanDescription var3, TypeDeserializer var4, JsonDeserializer var5
    ) {
        return this._find(var1);
    }

    public JsonDeserializer findTreeNodeDeserializer(Class type, DeserializationConfig deserializationConfig, BeanDescription beanDescription) {
        HashMap hashMap = this._classMappings;
        return hashMap == null ? null : (JsonDeserializer)hashMap.get(new ClassKey(type));
    }

    public boolean hasDeserializerFor(DeserializationConfig deserializationConfig, Class type) {
        HashMap hashMap = this._classMappings;
        boolean flag = hashMap != null && hashMap.containsKey(new ClassKey(type));

        return flag;
    }
}
