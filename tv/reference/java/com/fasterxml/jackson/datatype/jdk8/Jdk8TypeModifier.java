package com.fasterxml.jackson.datatype.jdk8;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.ReferenceType;
import com.fasterxml.jackson.databind.type.TypeBindings;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.type.TypeModifier;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;

/* JADX INFO: loaded from: classes2.dex */
public class Jdk8TypeModifier extends TypeModifier implements Serializable {
    private static final long serialVersionUID = 1;

    @Override // com.fasterxml.jackson.databind.type.TypeModifier
    public JavaType modifyType(JavaType javaType, Type type, TypeBindings typeBindings, TypeFactory typeFactory) {
        JavaType javaTypeConstructType;
        if (javaType.isReferenceType() || javaType.isContainerType()) {
            return javaType;
        }
        Class<?> rawClass = javaType.getRawClass();
        if (rawClass == Optional.class) {
            javaTypeConstructType = javaType.containedTypeOrUnknown(0);
        } else if (rawClass == OptionalInt.class) {
            javaTypeConstructType = typeFactory.constructType(Integer.TYPE);
        } else if (rawClass == OptionalLong.class) {
            javaTypeConstructType = typeFactory.constructType(Long.TYPE);
        } else {
            if (rawClass != OptionalDouble.class) {
                return javaType;
            }
            javaTypeConstructType = typeFactory.constructType(Double.TYPE);
        }
        return ReferenceType.upgradeFrom(javaType, javaTypeConstructType);
    }
}
