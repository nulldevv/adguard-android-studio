package com.fasterxml.jackson.datatype.jsr310;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.ValueInstantiators$Base;
import com.fasterxml.jackson.databind.deser.std.StdValueInstantiator;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import java.time.ZoneId;

/** JavaTimeModule.java */
class JavaTimeModule$1 extends ValueInstantiators$Base {
    final JavaTimeModule this$0;

    public JavaTimeModule$1(JavaTimeModule this$0) {
        this.this$0 = this$0;
    }

    public ValueInstantiator findValueInstantiator(DeserializationConfig deserializationConfig, BeanDescription beanDescription, ValueInstantiator valueInstantiator) {
        Class type = beanDescription.getType().getRawClass();
        if (ZoneId.class.isAssignableFrom(type) && valueInstantiator instanceof StdValueInstantiator) {
            StdValueInstantiator stdValueInstantiator = (StdValueInstantiator)valueInstantiator;
            AnnotatedClass classInfo;
            if (type == ZoneId.class) {
                classInfo = beanDescription.getClassInfo();
            } else {
                classInfo = AnnotatedClassResolver.resolve(deserializationConfig, deserializationConfig.constructType(ZoneId.class), deserializationConfig);
            }

            if (!stdValueInstantiator.canCreateFromString()) {
                AnnotatedMethod annotatedMethod = this.this$0._findFactory(classInfo, "of", new Class[]{String.class});
                if (annotatedMethod != null) {
                    stdValueInstantiator.configureFromStringCreator(annotatedMethod);
                }
            }
        }

        return valueInstantiator;
    }
}
