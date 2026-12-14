package com.fasterxml.jackson.datatype.jdk8;

/** Jdk8Serializers.java */
public class Jdk8Serializers extends com.fasterxml.jackson.databind.ser.Serializers$Base implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    public Jdk8Serializers() {
        super();
    }

    public com.fasterxml.jackson.databind.JsonSerializer findReferenceSerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.type.ReferenceType referenceType, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        Class type = ((com.fasterxml.jackson.databind.JavaType) referenceType).getRawClass();
        Class type2 = java.util.Optional.class;
        boolean flag = type2.isAssignableFrom(type);
        if (!flag) {
            Class type3 = java.util.OptionalInt.class;
            boolean flag2 = type3.isAssignableFrom(type);
            if (!flag2) {
                Class type4 = java.util.OptionalLong.class;
                boolean flag3 = type4.isAssignableFrom(type);
                if (!flag3) {
                    Class type5 = java.util.OptionalDouble.class;
                    boolean flag4 = type5.isAssignableFrom(type);
                    if (!flag4) {
                        return null;
                    }
                    com.fasterxml.jackson.datatype.jdk8.OptionalDoubleSerializer optionalDoubleSerializer = com.fasterxml.jackson.datatype.jdk8.OptionalDoubleSerializer.INSTANCE;
                    return optionalDoubleSerializer;
                }
                com.fasterxml.jackson.datatype.jdk8.OptionalLongSerializer optionalLongSerializer = com.fasterxml.jackson.datatype.jdk8.OptionalLongSerializer.INSTANCE;
                return optionalLongSerializer;
            }
            com.fasterxml.jackson.datatype.jdk8.OptionalIntSerializer optionalIntSerializer = com.fasterxml.jackson.datatype.jdk8.OptionalIntSerializer.INSTANCE;
            return optionalIntSerializer;
        }
        if (typeSerializer != null) {
            com.fasterxml.jackson.datatype.jdk8.OptionalSerializer optionalSerializer = new com.fasterxml.jackson.datatype.jdk8.OptionalSerializer(referenceType, false, typeSerializer, jsonSerializer);
            return optionalSerializer;
        }
        com.fasterxml.jackson.databind.MapperFeature mapperFeature = com.fasterxml.jackson.databind.MapperFeature.USE_STATIC_TYPING;
        boolean flag5 = ((com.fasterxml.jackson.databind.cfg.MapperConfig) serializationConfig).isEnabled(mapperFeature);
        if (!flag5) {
            com.fasterxml.jackson.datatype.jdk8.OptionalSerializer optionalSerializer2 = new com.fasterxml.jackson.datatype.jdk8.OptionalSerializer(referenceType, false, typeSerializer, jsonSerializer);
            return optionalSerializer2;
        }
        com.fasterxml.jackson.datatype.jdk8.OptionalSerializer optionalSerializer3 = new com.fasterxml.jackson.datatype.jdk8.OptionalSerializer(referenceType, true, typeSerializer, jsonSerializer);
        return optionalSerializer3;
    }

    public com.fasterxml.jackson.databind.JsonSerializer findSerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.BeanDescription beanDescription) {
        Class type = javaType.getRawClass();
        Class type2 = java.util.stream.LongStream.class;
        boolean flag = type2.isAssignableFrom(type);
        if (!flag) {
            Class type3 = java.util.stream.IntStream.class;
            boolean flag2 = type3.isAssignableFrom(type);
            if (!flag2) {
                Class type4 = java.util.stream.DoubleStream.class;
                boolean flag3 = type4.isAssignableFrom(type);
                if (!flag3) {
                    Class type5 = java.util.stream.Stream.class;
                    boolean flag4 = type5.isAssignableFrom(type);
                    if (!flag4) {
                        return null;
                    }
                    com.fasterxml.jackson.databind.type.TypeFactory typeFactory = ((com.fasterxml.jackson.databind.cfg.MapperConfig) serializationConfig).getTypeFactory();
                    com.fasterxml.jackson.databind.JavaType[] array = typeFactory.findTypeParameters(javaType, type5);
                    if (array == null) {
                        com.fasterxml.jackson.databind.JavaType javaType2 = com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
                        com.fasterxml.jackson.databind.type.TypeFactory typeFactory2 = ((com.fasterxml.jackson.databind.cfg.MapperConfig) serializationConfig).getTypeFactory();
                        com.fasterxml.jackson.databind.JavaType[] array2 = new com.fasterxml.jackson.databind.JavaType[] {javaType2};
                        com.fasterxml.jackson.databind.JavaType javaType3 = typeFactory2.constructParametricType(type5, array2);
                        com.fasterxml.jackson.datatype.jdk8.StreamSerializer streamSerializer = new com.fasterxml.jackson.datatype.jdk8.StreamSerializer(javaType3, javaType2);
                        return streamSerializer;
                    }
                    int length = array.length;
                    if (length == 1) {
                        com.fasterxml.jackson.databind.JavaType javaType4 = array[0];
                        com.fasterxml.jackson.databind.type.TypeFactory typeFactory3 = ((com.fasterxml.jackson.databind.cfg.MapperConfig) serializationConfig).getTypeFactory();
                        com.fasterxml.jackson.databind.JavaType[] array3 = new com.fasterxml.jackson.databind.JavaType[] {javaType4};
                        com.fasterxml.jackson.databind.JavaType javaType5 = typeFactory3.constructParametricType(type5, array3);
                        com.fasterxml.jackson.datatype.jdk8.StreamSerializer streamSerializer2 = new com.fasterxml.jackson.datatype.jdk8.StreamSerializer(javaType5, javaType4);
                        return streamSerializer2;
                    }
                    com.fasterxml.jackson.databind.JavaType javaType6 = com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
                    com.fasterxml.jackson.databind.type.TypeFactory typeFactory4 = ((com.fasterxml.jackson.databind.cfg.MapperConfig) serializationConfig).getTypeFactory();
                    com.fasterxml.jackson.databind.JavaType[] array4 = new com.fasterxml.jackson.databind.JavaType[] {javaType6};
                    com.fasterxml.jackson.databind.JavaType javaType7 = typeFactory4.constructParametricType(type5, array4);
                    com.fasterxml.jackson.datatype.jdk8.StreamSerializer streamSerializer3 = new com.fasterxml.jackson.datatype.jdk8.StreamSerializer(javaType7, javaType6);
                    return streamSerializer3;
                }
                com.fasterxml.jackson.datatype.jdk8.DoubleStreamSerializer doubleStreamSerializer = com.fasterxml.jackson.datatype.jdk8.DoubleStreamSerializer.INSTANCE;
                return doubleStreamSerializer;
            }
            com.fasterxml.jackson.datatype.jdk8.IntStreamSerializer intStreamSerializer = com.fasterxml.jackson.datatype.jdk8.IntStreamSerializer.INSTANCE;
            return intStreamSerializer;
        }
        com.fasterxml.jackson.datatype.jdk8.LongStreamSerializer longStreamSerializer = com.fasterxml.jackson.datatype.jdk8.LongStreamSerializer.INSTANCE;
        return longStreamSerializer;
    }
}
