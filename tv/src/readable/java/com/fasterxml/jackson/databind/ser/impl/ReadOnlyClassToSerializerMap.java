package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket;
import com.fasterxml.jackson.databind.util.TypeKey;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public final class ReadOnlyClassToSerializerMap {
    private final ReadOnlyClassToSerializerMap$Bucket[] _buckets;
    private final int _mask;
    private final int _size;

    public ReadOnlyClassToSerializerMap(Map map) {
        int number = findSize(map.size());
        this._size = number;
        this._mask = number - 1;
        ReadOnlyClassToSerializerMap$Bucket[] values = new ReadOnlyClassToSerializerMap$Bucket[number];

        for (Object elementOfvar6 : map.entrySet()) {
            Entry entry = (Entry) elementOfvar6;
            TypeKey typeKey = (TypeKey)entry.getKey();
            number = typeKey.hashCode() & this._mask;
            values[number] = new ReadOnlyClassToSerializerMap$Bucket(values[number], typeKey, (JsonSerializer)entry.getValue());
        }

        this._buckets = values;
    }

    private static final int findSize(int number) {
        if (number <= 64) {
            number += number;
        } else {
            number += number >> 2;
        }

        byte octet = 8;

        while (octet < number) {
            octet += octet;
        }

        return octet;
    }

    public static ReadOnlyClassToSerializerMap from(HashMap hashMap) {
        return new ReadOnlyClassToSerializerMap(hashMap);
    }

    public int size() {
        return this._size;
    }

    public JsonSerializer typedValueSerializer(JavaType javaType) {
        ReadOnlyClassToSerializerMap$Bucket bucket = this._buckets[TypeKey.typedHash(javaType) & this._mask];
        if (bucket == null) {
            return null;
        } else {
            ReadOnlyClassToSerializerMap$Bucket bucket2 = bucket;
            if (bucket.matchesTyped(javaType)) {
                return bucket.value;
            } else {
                do {
                    bucket = bucket2.next;
                    if (bucket == null) {
                        return null;
                    }

                    bucket2 = bucket;
                } while (!bucket.matchesTyped(javaType));

                return bucket.value;
            }
        }
    }

    public JsonSerializer typedValueSerializer(Class type) {
        ReadOnlyClassToSerializerMap$Bucket bucket = this._buckets[TypeKey.typedHash(type) & this._mask];
        if (bucket == null) {
            return null;
        } else {
            ReadOnlyClassToSerializerMap$Bucket bucket2 = bucket;
            if (bucket.matchesTyped(type)) {
                return bucket.value;
            } else {
                do {
                    bucket = bucket2.next;
                    if (bucket == null) {
                        return null;
                    }

                    bucket2 = bucket;
                } while (!bucket.matchesTyped(type));

                return bucket.value;
            }
        }
    }

    public JsonSerializer untypedValueSerializer(JavaType javaType) {
        ReadOnlyClassToSerializerMap$Bucket bucket = this._buckets[TypeKey.untypedHash(javaType) & this._mask];
        if (bucket == null) {
            return null;
        } else {
            ReadOnlyClassToSerializerMap$Bucket bucket2 = bucket;
            if (bucket.matchesUntyped(javaType)) {
                return bucket.value;
            } else {
                do {
                    bucket = bucket2.next;
                    if (bucket == null) {
                        return null;
                    }

                    bucket2 = bucket;
                } while (!bucket.matchesUntyped(javaType));

                return bucket.value;
            }
        }
    }

    public JsonSerializer untypedValueSerializer(Class type) {
        ReadOnlyClassToSerializerMap$Bucket bucket = this._buckets[TypeKey.untypedHash(type) & this._mask];
        if (bucket == null) {
            return null;
        } else {
            ReadOnlyClassToSerializerMap$Bucket bucket2 = bucket;
            if (bucket.matchesUntyped(type)) {
                return bucket.value;
            } else {
                do {
                    bucket = bucket2.next;
                    if (bucket == null) {
                        return null;
                    }

                    bucket2 = bucket;
                } while (!bucket.matchesUntyped(type));

                return bucket.value;
            }
        }
    }
}
