package com.fasterxml.jackson.datatype.jdk8;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.BeanSerializerModifier;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;

public class Jdk8BeanSerializerModifier extends BeanSerializerModifier {
    public List changeProperties(SerializationConfig serializationConfig, BeanDescription beanDescription, List list) {
        for (int index = 0; index < list.size(); index++) {
            BeanPropertyWriter beanPropertyWriter = (BeanPropertyWriter)list.get(index);
            JavaType type = beanPropertyWriter.getType();
            Object value;
            if (type.isTypeOrSubTypeOf(Optional.class)) {
                value = Optional.empty();
            } else if (type.hasRawClass(OptionalLong.class)) {
                value = OptionalLong.empty();
            } else if (type.hasRawClass(OptionalInt.class)) {
                value = OptionalInt.empty();
            } else {
                if (!type.hasRawClass(OptionalDouble.class)) {
                    continue;
                }

                value = OptionalDouble.empty();
            }

            list.set(index, new Jdk8OptionalBeanPropertyWriter(beanPropertyWriter, value));
        }

        return list;
    }
}
