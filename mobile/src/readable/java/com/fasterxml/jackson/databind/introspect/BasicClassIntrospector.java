package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver;
import com.fasterxml.jackson.databind.type.SimpleType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;

public class BasicClassIntrospector extends ClassIntrospector implements Serializable {
    protected static final BasicBeanDescription BOOLEAN_DESC;
    private static final Class CLS_JSON_NODE = JsonNode.class;
    private static final Class CLS_OBJECT = Object.class;
    private static final Class CLS_STRING = String.class;
    protected static final BasicBeanDescription INT_DESC;
    protected static final BasicBeanDescription LONG_DESC;
    protected static final BasicBeanDescription OBJECT_DESC = BasicBeanDescription.forOtherUse(
        null, SimpleType.constructUnsafe(Object.class), AnnotatedClassResolver.createPrimordial(Object.class)
    );
    protected static final BasicBeanDescription STRING_DESC = BasicBeanDescription.forOtherUse(
        null, SimpleType.constructUnsafe(String.class), AnnotatedClassResolver.createPrimordial(String.class)
    );
    private static final long serialVersionUID = 2L;

    static {
        Class type = boolean.class;
        BOOLEAN_DESC = BasicBeanDescription.forOtherUse(null, SimpleType.constructUnsafe(type), AnnotatedClassResolver.createPrimordial(type));
        type = int.class;
        INT_DESC = BasicBeanDescription.forOtherUse(null, SimpleType.constructUnsafe(type), AnnotatedClassResolver.createPrimordial(type));
        type = long.class;
        LONG_DESC = BasicBeanDescription.forOtherUse(null, SimpleType.constructUnsafe(type), AnnotatedClassResolver.createPrimordial(type));
    }

    public BasicBeanDescription _findStdJdkCollectionDesc(MapperConfig mapperConfig, JavaType javaType) {
        return this._isStdJDKCollection(javaType) ? BasicBeanDescription.forOtherUse(mapperConfig, javaType, this._resolveAnnotatedClass(mapperConfig, javaType, mapperConfig)) : null;
    }

    public BasicBeanDescription _findStdTypeDesc(MapperConfig mapperConfig, JavaType javaType) {
        Class rawClass = javaType.getRawClass();
        if (rawClass.isPrimitive()) {
            if (rawClass == int.class) {
                return INT_DESC;
            }

            if (rawClass == long.class) {
                return LONG_DESC;
            }

            if (rawClass == boolean.class) {
                return BOOLEAN_DESC;
            }
        } else if (ClassUtil.isJDKClass(rawClass)) {
            if (rawClass == CLS_OBJECT) {
                return OBJECT_DESC;
            }

            if (rawClass == CLS_STRING) {
                return STRING_DESC;
            }

            if (rawClass == Integer.class) {
                return INT_DESC;
            }

            if (rawClass == Long.class) {
                return LONG_DESC;
            }

            if (rawClass == Boolean.class) {
                return BOOLEAN_DESC;
            }
        } else if (CLS_JSON_NODE.isAssignableFrom(rawClass)) {
            return BasicBeanDescription.forOtherUse(mapperConfig, javaType, AnnotatedClassResolver.createPrimordial(rawClass));
        }

        return null;
    }

    public boolean _isStdJDKCollection(JavaType javaType) {
        if (javaType.isContainerType() && !javaType.isArrayType()) {
            Class rawClass = javaType.getRawClass();
            if (ClassUtil.isJDKClass(rawClass) && (Collection.class.isAssignableFrom(rawClass) || Map.class.isAssignableFrom(rawClass))) {
                return true;
            }
        }

        return false;
    }

    public AnnotatedClass _resolveAnnotatedClass(MapperConfig mapperConfig, JavaType javaType, ClassIntrospector$MixInResolver mixInResolver) {
        return AnnotatedClassResolver.resolve(mapperConfig, javaType, mixInResolver);
    }

    public AnnotatedClass _resolveAnnotatedWithoutSuperTypes(MapperConfig mapperConfig, JavaType javaType, ClassIntrospector$MixInResolver mixInResolver) {
        return AnnotatedClassResolver.resolveWithoutSuperTypes(mapperConfig, javaType, mixInResolver);
    }

    public POJOPropertiesCollector collectProperties(MapperConfig mapperConfig, JavaType javaType, ClassIntrospector$MixInResolver mixInResolver, boolean flag) {
        AnnotatedClass annotatedClass = this._resolveAnnotatedClass(mapperConfig, javaType, mixInResolver);
        AccessorNamingStrategy accessorNaming;
        if (javaType.isRecordType()) {
            accessorNaming = mapperConfig.getAccessorNaming().forRecord(mapperConfig, annotatedClass);
        } else {
            accessorNaming = mapperConfig.getAccessorNaming().forPOJO(mapperConfig, annotatedClass);
        }

        return this.constructPropertyCollector(mapperConfig, annotatedClass, javaType, flag, accessorNaming);
    }

    public POJOPropertiesCollector collectPropertiesWithBuilder(MapperConfig mapperConfig, JavaType javaType, ClassIntrospector$MixInResolver mixInResolver, BeanDescription beanDescription, boolean flag) {
        AnnotatedClass annotatedClass = this._resolveAnnotatedClass(mapperConfig, javaType, mixInResolver);
        return this.constructPropertyCollector(mapperConfig, annotatedClass, javaType, flag, mapperConfig.getAccessorNaming().forBuilder(mapperConfig, annotatedClass, beanDescription));
    }

    public POJOPropertiesCollector constructPropertyCollector(MapperConfig mapperConfig, AnnotatedClass annotatedClass, JavaType javaType, boolean flag, AccessorNamingStrategy accessorNamingStrategy) {
        return new POJOPropertiesCollector(mapperConfig, flag, javaType, annotatedClass, accessorNamingStrategy);
    }

    public ClassIntrospector copy() {
        return new BasicClassIntrospector();
    }

    public BasicBeanDescription forClassAnnotations(MapperConfig mapperConfig, JavaType javaType, ClassIntrospector$MixInResolver mixInResolver) {
        BasicBeanDescription basicBeanDescription = this._findStdTypeDesc(mapperConfig, javaType);
        BasicBeanDescription basicBeanDescription2 = basicBeanDescription;
        if (basicBeanDescription == null) {
            basicBeanDescription2 = BasicBeanDescription.forOtherUse(mapperConfig, javaType, this._resolveAnnotatedClass(mapperConfig, javaType, mixInResolver));
        }

        return basicBeanDescription2;
    }

    public BasicBeanDescription forCreation(DeserializationConfig deserializationConfig, JavaType javaType, ClassIntrospector$MixInResolver mixInResolver) {
        BasicBeanDescription basicBeanDescription = this._findStdTypeDesc(deserializationConfig, javaType);
        BasicBeanDescription basicBeanDescription2 = basicBeanDescription;
        if (basicBeanDescription == null) {
            basicBeanDescription = this._findStdJdkCollectionDesc(deserializationConfig, javaType);
            basicBeanDescription2 = basicBeanDescription;
            if (basicBeanDescription == null) {
                basicBeanDescription2 = BasicBeanDescription.forDeserialization(this.collectProperties(deserializationConfig, javaType, mixInResolver, false));
            }
        }

        return basicBeanDescription2;
    }

    public BasicBeanDescription forDeserialization(DeserializationConfig deserializationConfig, JavaType javaType, ClassIntrospector$MixInResolver mixInResolver) {
        BasicBeanDescription basicBeanDescription = this._findStdTypeDesc(deserializationConfig, javaType);
        BasicBeanDescription basicBeanDescription2 = basicBeanDescription;
        if (basicBeanDescription == null) {
            basicBeanDescription = this._findStdJdkCollectionDesc(deserializationConfig, javaType);
            basicBeanDescription2 = basicBeanDescription;
            if (basicBeanDescription == null) {
                basicBeanDescription2 = BasicBeanDescription.forDeserialization(this.collectProperties(deserializationConfig, javaType, mixInResolver, false));
            }
        }

        return basicBeanDescription2;
    }

    public BasicBeanDescription forDeserializationWithBuilder(DeserializationConfig deserializationConfig, JavaType javaType, ClassIntrospector$MixInResolver mixInResolver) {
        return BasicBeanDescription.forDeserialization(this.collectPropertiesWithBuilder(deserializationConfig, javaType, mixInResolver, null, false));
    }

    public BasicBeanDescription forDeserializationWithBuilder(DeserializationConfig deserializationConfig, JavaType javaType, ClassIntrospector$MixInResolver mixInResolver, BeanDescription beanDescription) {
        return BasicBeanDescription.forDeserialization(this.collectPropertiesWithBuilder(deserializationConfig, javaType, mixInResolver, beanDescription, false));
    }

    public BasicBeanDescription forDirectClassAnnotations(MapperConfig mapperConfig, JavaType javaType, ClassIntrospector$MixInResolver mixInResolver) {
        BasicBeanDescription basicBeanDescription = this._findStdTypeDesc(mapperConfig, javaType);
        BasicBeanDescription basicBeanDescription2 = basicBeanDescription;
        if (basicBeanDescription == null) {
            basicBeanDescription2 = BasicBeanDescription.forOtherUse(mapperConfig, javaType, this._resolveAnnotatedWithoutSuperTypes(mapperConfig, javaType, mixInResolver));
        }

        return basicBeanDescription2;
    }

    public BasicBeanDescription forSerialization(SerializationConfig serializationConfig, JavaType javaType, ClassIntrospector$MixInResolver mixInResolver) {
        BasicBeanDescription basicBeanDescription = this._findStdTypeDesc(serializationConfig, javaType);
        BasicBeanDescription basicBeanDescription2 = basicBeanDescription;
        if (basicBeanDescription == null) {
            basicBeanDescription = this._findStdJdkCollectionDesc(serializationConfig, javaType);
            basicBeanDescription2 = basicBeanDescription;
            if (basicBeanDescription == null) {
                basicBeanDescription2 = BasicBeanDescription.forSerialization(this.collectProperties(serializationConfig, javaType, mixInResolver, true));
            }
        }

        return basicBeanDescription2;
    }
}
