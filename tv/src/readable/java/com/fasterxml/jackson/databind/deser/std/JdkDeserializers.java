package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class JdkDeserializers {
    private static final HashSet _classNames = new HashSet();

    static {
        byte octet = 0;

        for (int index = 0; index < 7; index++) {
            Class type = new Class[]{
                UUID.class, AtomicBoolean.class, AtomicInteger.class, AtomicLong.class, StackTraceElement.class, ByteBuffer.class, Void.class
            }[index];
            _classNames.add(type.getName());
        }

        Class[] values = FromStringDeserializer.types();
        int number = values.length;

        for (int index2 = octet; index2 < number; index2++) {
            Class type2 = values[index2];
            _classNames.add(type2.getName());
        }
    }

    public static JsonDeserializer find(Class type, String text) {
        if (_classNames.contains(text)) {
            FromStringDeserializer fromStringDeserializer = FromStringDeserializer.findDeserializer(type);
            if (fromStringDeserializer != null) {
                return fromStringDeserializer;
            }

            if (type == UUID.class) {
                return new UUIDDeserializer();
            }

            if (type == StackTraceElement.class) {
                return new StackTraceElementDeserializer();
            }

            if (type == AtomicBoolean.class) {
                return new AtomicBooleanDeserializer();
            }

            if (type == AtomicInteger.class) {
                return new AtomicIntegerDeserializer();
            }

            if (type == AtomicLong.class) {
                return new AtomicLongDeserializer();
            }

            if (type == ByteBuffer.class) {
                return new ByteBufferDeserializer();
            }

            if (type == Void.class) {
                return NullifyingDeserializer.instance;
            }
        }

        return null;
    }

    public static boolean hasDeserializerFor(Class type) {
        return _classNames.contains(type.getName());
    }
}
