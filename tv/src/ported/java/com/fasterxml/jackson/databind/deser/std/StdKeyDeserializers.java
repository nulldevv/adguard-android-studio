package com.fasterxml.jackson.databind.deser.std;

/** StdKeyDeserializers.java */
public class StdKeyDeserializers implements com.fasterxml.jackson.databind.deser.KeyDeserializers, java.io.Serializable {
    private static final long serialVersionUID = 1L;

    public StdKeyDeserializers() {}

    public static com.fasterxml.jackson.databind.KeyDeserializer constructDelegatingKeyDeserializer(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        Class type = javaType.getRawClass();
        com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$DelegatingKD delegatingKD = new com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$DelegatingKD(type, jsonDeserializer);
        return delegatingKD;
    }

    public static com.fasterxml.jackson.databind.KeyDeserializer constructEnumKeyDeserializer(com.fasterxml.jackson.databind.util.EnumResolver enumResolver) {
        com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$EnumKD enumKD = new com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$EnumKD(enumResolver, (com.fasterxml.jackson.databind.introspect.AnnotatedMethod) null);
        return enumKD;
    }

    public static com.fasterxml.jackson.databind.KeyDeserializer constructEnumKeyDeserializer(com.fasterxml.jackson.databind.util.EnumResolver enumResolver, com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod) {
        com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$EnumKD enumKD = new com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$EnumKD(enumResolver, annotatedMethod);
        return enumKD;
    }

    public static com.fasterxml.jackson.databind.KeyDeserializer findStringBasedKeyDeserializer(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.BeanDescription beanDescription = deserializationConfig.introspect(javaType);
        Class type = String.class;
        Class[] array = new Class[] {type};
        java.lang.reflect.Constructor constructor = beanDescription.findSingleArgConstructor(array);
        if (constructor == null) {
            Class[] array2 = new Class[] {type};
            java.lang.reflect.Method method = beanDescription.findFactoryMethod(array2);
            if (method == null) {
                return null;
            }
            boolean flag = ((com.fasterxml.jackson.databind.cfg.MapperConfig) deserializationConfig).canOverrideAccessModifiers();
            if (!flag) {
                com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringFactoryKeyDeserializer stringFactoryKeyDeserializer = new com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringFactoryKeyDeserializer(method);
                return stringFactoryKeyDeserializer;
            }
            com.fasterxml.jackson.databind.MapperFeature mapperFeature = com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
            boolean flag2 = ((com.fasterxml.jackson.databind.cfg.MapperConfig) deserializationConfig).isEnabled(mapperFeature);
            com.fasterxml.jackson.databind.util.ClassUtil.checkAndFixAccess((java.lang.reflect.Member) method, flag2);
            com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringFactoryKeyDeserializer stringFactoryKeyDeserializer2 = new com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringFactoryKeyDeserializer(method);
            return stringFactoryKeyDeserializer2;
        }
        boolean flag3 = ((com.fasterxml.jackson.databind.cfg.MapperConfig) deserializationConfig).canOverrideAccessModifiers();
        if (!flag3) {
            com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringCtorKeyDeserializer stringCtorKeyDeserializer = new com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringCtorKeyDeserializer(constructor);
            return stringCtorKeyDeserializer;
        }
        com.fasterxml.jackson.databind.MapperFeature mapperFeature2 = com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
        boolean flag4 = ((com.fasterxml.jackson.databind.cfg.MapperConfig) deserializationConfig).isEnabled(mapperFeature2);
        com.fasterxml.jackson.databind.util.ClassUtil.checkAndFixAccess((java.lang.reflect.Member) constructor, flag4);
        com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringCtorKeyDeserializer stringCtorKeyDeserializer2 = new com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringCtorKeyDeserializer(constructor);
        return stringCtorKeyDeserializer2;
    }

    public com.fasterxml.jackson.databind.KeyDeserializer findKeyDeserializer(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig, com.fasterxml.jackson.databind.BeanDescription beanDescription) {
        Class type = javaType.getRawClass();
        boolean flag = type.isPrimitive();
        if (!flag) {
            com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer stdKeyDeserializer = com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer.forType(type);
            return stdKeyDeserializer;
        }
        Class type2 = com.fasterxml.jackson.databind.util.ClassUtil.wrapperType(type);
        com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer stdKeyDeserializer2 = com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer.forType(type2);
        return stdKeyDeserializer2;
    }
}
