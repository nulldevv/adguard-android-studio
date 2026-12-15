package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BigDecimalDeserializer;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BooleanDeserializer;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers$CharacterDeserializer;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers$DoubleDeserializer;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers$IntegerDeserializer;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers$LongDeserializer;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers$NumberDeserializer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashSet;

public class NumberDeserializers {
    private static final HashSet _classNames = new HashSet();

    static {
        for (int index = 0; index < 11; index++) {
            Class type = new Class[]{
                Boolean.class,
                Byte.class,
                Short.class,
                Character.class,
                Integer.class,
                Long.class,
                Float.class,
                Double.class,
                Number.class,
                BigDecimal.class,
                BigInteger.class
            }[index];
            _classNames.add(type.getName());
        }
    }

    public static JsonDeserializer find(Class type, String text) {
        if (type.isPrimitive()) {
            if (type == int.class) {
                return NumberDeserializers$IntegerDeserializer.primitiveInstance;
            }

            if (type == boolean.class) {
                return NumberDeserializers$BooleanDeserializer.primitiveInstance;
            }

            if (type == long.class) {
                return NumberDeserializers$LongDeserializer.primitiveInstance;
            }

            if (type == double.class) {
                return NumberDeserializers$DoubleDeserializer.primitiveInstance;
            }

            if (type == char.class) {
                return NumberDeserializers$CharacterDeserializer.primitiveInstance;
            }

            if (type == byte.class) {
                return NumberDeserializers$ByteDeserializer.primitiveInstance;
            }

            if (type == short.class) {
                return NumberDeserializers$ShortDeserializer.primitiveInstance;
            }

            if (type == float.class) {
                return NumberDeserializers$FloatDeserializer.primitiveInstance;
            }

            if (type == void.class) {
                return NullifyingDeserializer.instance;
            }
        } else {
            if (!_classNames.contains(text)) {
                return null;
            }

            if (type == Integer.class) {
                return NumberDeserializers$IntegerDeserializer.wrapperInstance;
            }

            if (type == Boolean.class) {
                return NumberDeserializers$BooleanDeserializer.wrapperInstance;
            }

            if (type == Long.class) {
                return NumberDeserializers$LongDeserializer.wrapperInstance;
            }

            if (type == Double.class) {
                return NumberDeserializers$DoubleDeserializer.wrapperInstance;
            }

            if (type == Character.class) {
                return NumberDeserializers$CharacterDeserializer.wrapperInstance;
            }

            if (type == Byte.class) {
                return NumberDeserializers$ByteDeserializer.wrapperInstance;
            }

            if (type == Short.class) {
                return NumberDeserializers$ShortDeserializer.wrapperInstance;
            }

            if (type == Float.class) {
                return NumberDeserializers$FloatDeserializer.wrapperInstance;
            }

            if (type == Number.class) {
                return NumberDeserializers$NumberDeserializer.instance;
            }

            if (type == BigDecimal.class) {
                return NumberDeserializers$BigDecimalDeserializer.instance;
            }

            if (type == BigInteger.class) {
                return NumberDeserializers$BigIntegerDeserializer.instance;
            }
        }

        StringBuilder builder = new StringBuilder();
        builder.append("Internal error: can't find deserializer for ");
        builder.append(type.getName());
        throw new IllegalArgumentException(builder.toString());
    }
}
