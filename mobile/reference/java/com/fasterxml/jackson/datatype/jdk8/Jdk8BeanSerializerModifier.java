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

/* JADX INFO: loaded from: classes3.dex */
public class Jdk8BeanSerializerModifier extends BeanSerializerModifier {
    @Override // com.fasterxml.jackson.databind.ser.BeanSerializerModifier
    public List<BeanPropertyWriter> changeProperties(SerializationConfig serializationConfig, BeanDescription beanDescription, List<BeanPropertyWriter> list) {
        Object objEmpty;
        for (int i10 = 0; i10 < list.size(); i10++) {
            BeanPropertyWriter beanPropertyWriter = list.get(i10);
            JavaType type = beanPropertyWriter.getType();
            if (type.isTypeOrSubTypeOf(Optional.class)) {
                objEmpty = Optional.empty();
            } else if (type.hasRawClass(OptionalLong.class)) {
                objEmpty = OptionalLong.empty();
            } else if (type.hasRawClass(OptionalInt.class)) {
                objEmpty = OptionalInt.empty();
            } else {
                if (type.hasRawClass(OptionalDouble.class)) {
                    objEmpty = OptionalDouble.empty();
                }
            }
            list.set(i10, new Jdk8OptionalBeanPropertyWriter(beanPropertyWriter, objEmpty));
        }
        return list;
    }
}
