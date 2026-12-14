package com.fasterxml.jackson.databind.deser.std;

/** ArrayBlockingQueueDeserializer.java */
public class ArrayBlockingQueueDeserializer extends com.fasterxml.jackson.databind.deser.std.CollectionDeserializer {
    private static final long serialVersionUID = 1L;

    public ArrayBlockingQueueDeserializer(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer, com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator) {
        super(javaType, jsonDeserializer, typeDeserializer, valueInstantiator);
    }

    public ArrayBlockingQueueDeserializer(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer, com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer2, com.fasterxml.jackson.databind.deser.NullValueProvider nullValueProvider, Boolean item) {
        super(javaType, jsonDeserializer, typeDeserializer, valueInstantiator, jsonDeserializer2, nullValueProvider, item);
    }

    public ArrayBlockingQueueDeserializer(com.fasterxml.jackson.databind.deser.std.ArrayBlockingQueueDeserializer arrayBlockingQueueDeserializer) {
        super((com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) arrayBlockingQueueDeserializer);
    }

    public java.util.Collection _deserializeFromArray(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, java.util.Collection collection) {
        if (collection != null) {
            java.util.Collection collection2 = super._deserializeFromArray(jsonParser, deserializationContext, collection);
            boolean flag = collection2.isEmpty();
            if (!flag) {
                int value = collection2.size();
                java.util.concurrent.ArrayBlockingQueue arrayBlockingQueue = new java.util.concurrent.ArrayBlockingQueue(value, false, collection2);
                return arrayBlockingQueue;
            }
            java.util.concurrent.ArrayBlockingQueue arrayBlockingQueue2 = new java.util.concurrent.ArrayBlockingQueue(1, false);
            return arrayBlockingQueue2;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Collection collection3 = super._deserializeFromArray(jsonParser, deserializationContext, (java.util.Collection) arrayList);
        boolean flag2 = collection3.isEmpty();
        if (!flag2) {
            int value2 = collection3.size();
            java.util.concurrent.ArrayBlockingQueue arrayBlockingQueue3 = new java.util.concurrent.ArrayBlockingQueue(value2, false, collection3);
            return arrayBlockingQueue3;
        }
        java.util.concurrent.ArrayBlockingQueue arrayBlockingQueue4 = new java.util.concurrent.ArrayBlockingQueue(1, false);
        return arrayBlockingQueue4;
    }

    public java.util.Collection createDefaultInstance(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        return null;
    }

    public Object deserializeWithType(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer) {
        return typeDeserializer.deserializeTypedFromArray(jsonParser, deserializationContext);
    }

    public com.fasterxml.jackson.databind.deser.std.ArrayBlockingQueueDeserializer withResolvedTyped(com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer2, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer, com.fasterxml.jackson.databind.deser.NullValueProvider nullValueProvider, Boolean item) {
        com.fasterxml.jackson.databind.JavaType javaType = this._containerType;
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this._valueInstantiator;
        com.fasterxml.jackson.databind.deser.std.ArrayBlockingQueueDeserializer arrayBlockingQueueDeserializer = new com.fasterxml.jackson.databind.deser.std.ArrayBlockingQueueDeserializer(javaType, jsonDeserializer2, typeDeserializer, valueInstantiator, jsonDeserializer, nullValueProvider, item);
        return arrayBlockingQueueDeserializer;
    }

    public com.fasterxml.jackson.databind.deser.std.CollectionDeserializer withResolved(com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer2, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer, com.fasterxml.jackson.databind.deser.NullValueProvider nullValueProvider, Boolean item) {
        com.fasterxml.jackson.databind.deser.std.ArrayBlockingQueueDeserializer arrayBlockingQueueDeserializer = this.withResolvedTyped(jsonDeserializer, jsonDeserializer2, typeDeserializer, nullValueProvider, item);
        return arrayBlockingQueueDeserializer;
    }
}
