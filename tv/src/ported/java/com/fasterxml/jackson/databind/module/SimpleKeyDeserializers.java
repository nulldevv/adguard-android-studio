package com.fasterxml.jackson.databind.module;

/** SimpleKeyDeserializers.java */
public class SimpleKeyDeserializers implements com.fasterxml.jackson.databind.deser.KeyDeserializers, java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected java.util.HashMap _classMappings;

    public SimpleKeyDeserializers() {
        this._classMappings = null;
    }

    public com.fasterxml.jackson.databind.module.SimpleKeyDeserializers addDeserializer(Class type, com.fasterxml.jackson.databind.KeyDeserializer keyDeserializer) {
        java.util.HashMap hashMap = this._classMappings;
        if (hashMap != null) {
            java.util.HashMap hashMap2 = this._classMappings;
            com.fasterxml.jackson.databind.type.ClassKey classKey = new com.fasterxml.jackson.databind.type.ClassKey(type);
            hashMap2.put((Object) classKey, (Object) keyDeserializer);
            return this;
        }
        java.util.HashMap hashMap3 = new java.util.HashMap();
        this._classMappings = hashMap3;
        java.util.HashMap hashMap4 = this._classMappings;
        com.fasterxml.jackson.databind.type.ClassKey classKey2 = new com.fasterxml.jackson.databind.type.ClassKey(type);
        hashMap4.put((Object) classKey2, (Object) keyDeserializer);
        return this;
    }

    public com.fasterxml.jackson.databind.KeyDeserializer findKeyDeserializer(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription) {
        java.util.HashMap hashMap = this._classMappings;
        if (hashMap != null) {
            Class type = javaType.getRawClass();
            com.fasterxml.jackson.databind.type.ClassKey classKey = new com.fasterxml.jackson.databind.type.ClassKey(type);
            Object object = hashMap.get((Object) classKey);
            return (com.fasterxml.jackson.databind.KeyDeserializer) object;
        }
        return null;
    }
}
