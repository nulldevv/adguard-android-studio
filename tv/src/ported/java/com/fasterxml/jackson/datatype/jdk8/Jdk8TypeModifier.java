package com.fasterxml.jackson.datatype.jdk8;

/** Jdk8TypeModifier.java */
public class Jdk8TypeModifier extends com.fasterxml.jackson.databind.type.TypeModifier implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    public Jdk8TypeModifier() {
        super();
    }

    public com.fasterxml.jackson.databind.JavaType modifyType(com.fasterxml.jackson.databind.JavaType javaType, java.lang.reflect.Type type, com.fasterxml.jackson.databind.type.TypeBindings typeBindings, com.fasterxml.jackson.databind.type.TypeFactory typeFactory) {
        boolean flag = ((com.fasterxml.jackson.core.type.ResolvedType) javaType).isReferenceType();
        if (flag) {
            return javaType;
        }
        boolean flag2 = javaType.isContainerType();
        if (!flag2) {
            Class type2 = javaType.getRawClass();
            Class type3 = java.util.Optional.class;
            if (type2 != type3) {
                Class type4 = java.util.OptionalInt.class;
                if (type2 != type4) {
                    Class type5 = java.util.OptionalLong.class;
                    if (type2 != type5) {
                        Class type6 = java.util.OptionalDouble.class;
                        if (type2 != type6) {
                            return javaType;
                        }
                        Class type7 = Double.TYPE;
                        com.fasterxml.jackson.databind.JavaType javaType2 = typeFactory.constructType((java.lang.reflect.Type) type7);
                        com.fasterxml.jackson.databind.type.ReferenceType referenceType = com.fasterxml.jackson.databind.type.ReferenceType.upgradeFrom(javaType, javaType2);
                        return referenceType;
                    }
                    Class type8 = Long.TYPE;
                    com.fasterxml.jackson.databind.JavaType javaType3 = typeFactory.constructType((java.lang.reflect.Type) type8);
                    com.fasterxml.jackson.databind.type.ReferenceType referenceType2 = com.fasterxml.jackson.databind.type.ReferenceType.upgradeFrom(javaType, javaType3);
                    return referenceType2;
                }
                Class type9 = Integer.TYPE;
                com.fasterxml.jackson.databind.JavaType javaType4 = typeFactory.constructType((java.lang.reflect.Type) type9);
                com.fasterxml.jackson.databind.type.ReferenceType referenceType3 = com.fasterxml.jackson.databind.type.ReferenceType.upgradeFrom(javaType, javaType4);
                return referenceType3;
            }
            com.fasterxml.jackson.databind.JavaType javaType5 = javaType.containedTypeOrUnknown(0);
            com.fasterxml.jackson.databind.type.ReferenceType referenceType4 = com.fasterxml.jackson.databind.type.ReferenceType.upgradeFrom(javaType, javaType5);
            return referenceType4;
        }
        return javaType;
    }
}
