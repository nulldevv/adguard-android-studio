package com.fasterxml.jackson.datatype.jdk8;

/** Jdk8Deserializers.java */
public class Jdk8Deserializers extends com.fasterxml.jackson.databind.deser.Deserializers$Base implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    public Jdk8Deserializers() {
        super();
    }

    public com.fasterxml.jackson.databind.JsonDeserializer findReferenceDeserializer(com.fasterxml.jackson.databind.type.ReferenceType referenceType, com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        Class type = java.util.Optional.class;
        boolean flag = ((com.fasterxml.jackson.databind.JavaType) referenceType).hasRawClass(type);
        if (!flag) {
            Class type2 = java.util.OptionalInt.class;
            boolean flag2 = ((com.fasterxml.jackson.databind.JavaType) referenceType).hasRawClass(type2);
            if (!flag2) {
                Class type3 = java.util.OptionalLong.class;
                boolean flag3 = ((com.fasterxml.jackson.databind.JavaType) referenceType).hasRawClass(type3);
                if (!flag3) {
                    Class type4 = java.util.OptionalDouble.class;
                    boolean flag4 = ((com.fasterxml.jackson.databind.JavaType) referenceType).hasRawClass(type4);
                    if (!flag4) {
                        return null;
                    }
                    com.fasterxml.jackson.datatype.jdk8.OptionalDoubleDeserializer optionalDoubleDeserializer = com.fasterxml.jackson.datatype.jdk8.OptionalDoubleDeserializer.INSTANCE;
                    return optionalDoubleDeserializer;
                }
                com.fasterxml.jackson.datatype.jdk8.OptionalLongDeserializer optionalLongDeserializer = com.fasterxml.jackson.datatype.jdk8.OptionalLongDeserializer.INSTANCE;
                return optionalLongDeserializer;
            }
            com.fasterxml.jackson.datatype.jdk8.OptionalIntDeserializer optionalIntDeserializer = com.fasterxml.jackson.datatype.jdk8.OptionalIntDeserializer.INSTANCE;
            return optionalIntDeserializer;
        }
        com.fasterxml.jackson.datatype.jdk8.OptionalDeserializer optionalDeserializer = new com.fasterxml.jackson.datatype.jdk8.OptionalDeserializer((com.fasterxml.jackson.databind.JavaType) referenceType, (com.fasterxml.jackson.databind.deser.ValueInstantiator) null, typeDeserializer, jsonDeserializer);
        return optionalDeserializer;
    }
}
