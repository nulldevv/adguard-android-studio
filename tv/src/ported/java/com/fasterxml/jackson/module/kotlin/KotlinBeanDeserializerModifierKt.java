package com.fasterxml.jackson.module.kotlin;

/** KotlinBeanDeserializerModifier.kt */
public final class KotlinBeanDeserializerModifierKt {
    private KotlinBeanDeserializerModifierKt() {}

    public static final Object access$objectSingletonInstance(Class type) {
        return com.fasterxml.jackson.module.kotlin.KotlinBeanDeserializerModifierKt.objectSingletonInstance(type);
    }

    private static final Object objectSingletonInstance(Class type) {
        boolean flag = com.fasterxml.jackson.module.kotlin.KotlinModuleKt.isKotlinClass(type);
        if (flag) {
            kotlin.reflect.KClass kClass = A6.a.e(type);
            return kClass.p();
        }
        return null;
    }
}
