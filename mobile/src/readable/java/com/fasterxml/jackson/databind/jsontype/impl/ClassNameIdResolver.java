package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo$Id;
import com.fasterxml.jackson.databind.DatabindContext;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.util.EnumMap;
import java.util.EnumSet;

public class ClassNameIdResolver extends TypeIdResolverBase {
    private static final String JAVA_UTIL_PKG = "java.util.";
    protected final PolymorphicTypeValidator _subTypeValidator;

    public ClassNameIdResolver(JavaType javaType, TypeFactory typeFactory) {
        this(javaType, typeFactory, LaissezFaireSubTypeValidator.instance);
    }

    public ClassNameIdResolver(JavaType javaType, TypeFactory typeFactory, PolymorphicTypeValidator polymorphicTypeValidator) {
        super(javaType, typeFactory);
        this._subTypeValidator = polymorphicTypeValidator;
    }

    public static ClassNameIdResolver construct(JavaType javaType, MapperConfig mapperConfig, PolymorphicTypeValidator polymorphicTypeValidator) {
        return new ClassNameIdResolver(javaType, mapperConfig.getTypeFactory(), polymorphicTypeValidator);
    }

    public String _idFrom(Object value, Class type, TypeFactory typeFactory) {
        Class superclass = type;
        if (ClassUtil.isEnumType(type)) {
            superclass = type;
            if (!type.isEnum()) {
                superclass = type.getSuperclass();
            }
        }

        String name = superclass.getName();
        String rawClass;
        if (name.startsWith("java.util.")) {
            if (value instanceof EnumSet) {
                rawClass = typeFactory.constructCollectionType(EnumSet.class, ClassUtil.findEnumType((EnumSet)value)).toCanonical();
            } else {
                rawClass = name;
                if (value instanceof EnumMap) {
                    rawClass = typeFactory.constructMapType(EnumMap.class, ClassUtil.findEnumType((EnumMap)value), Object.class).toCanonical();
                }
            }
        } else {
            rawClass = name;
            if (name.indexOf(36) >= 0) {
                rawClass = name;
                if (ClassUtil.getOuterClass(superclass) != null) {
                    rawClass = name;
                    if (ClassUtil.getOuterClass(super._baseType.getRawClass()) == null) {
                        rawClass = super._baseType.getRawClass().getName();
                    }
                }
            }
        }

        return rawClass;
    }

    public JavaType _typeFromId(String text, DatabindContext databindContext) {
        JavaType javaType = databindContext.resolveAndValidateSubType(super._baseType, text, this._subTypeValidator);
        return javaType == null && databindContext instanceof DeserializationContext
            ? ((DeserializationContext)databindContext).handleUnknownTypeId(super._baseType, text, this, "no such class found")
            : javaType;
    }

    public String getDescForKnownTypeIds() {
        return "class name used as type id";
    }

    public JsonTypeInfo$Id getMechanism() {
        return JsonTypeInfo$Id.CLASS;
    }

    public String idFromValue(Object value) {
        return this._idFrom(value, value.getClass(), super._typeFactory);
    }

    public String idFromValueAndType(Object value, Class type) {
        return this._idFrom(value, type, super._typeFactory);
    }

    public void registerSubtype(Class type, String text) {
    }

    public JavaType typeFromId(DatabindContext databindContext, String text) {
        return this._typeFromId(text, databindContext);
    }
}
