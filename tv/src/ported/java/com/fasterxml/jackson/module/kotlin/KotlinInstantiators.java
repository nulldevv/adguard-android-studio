package com.fasterxml.jackson.module.kotlin;

/** KotlinValueInstantiator.kt */
public final class KotlinInstantiators implements com.fasterxml.jackson.databind.deser.ValueInstantiators {
    private final com.fasterxml.jackson.module.kotlin.ReflectionCache cache;
    private final boolean nullIsSameAsDefault;
    private final boolean nullToEmptyCollection;
    private final boolean nullToEmptyMap;
    private final boolean strictNullChecks;

    public KotlinInstantiators(com.fasterxml.jackson.module.kotlin.ReflectionCache cache, boolean flag, boolean flag2, boolean flag3, boolean flag4) {
        kotlin.jvm.internal.p.f((Object) cache, "cache");
        this.cache = cache;
        this.nullToEmptyCollection = flag;
        this.nullToEmptyMap = flag2;
        this.nullIsSameAsDefault = flag3;
        this.strictNullChecks = flag4;
    }

    public com.fasterxml.jackson.databind.deser.ValueInstantiator findValueInstantiator(com.fasterxml.jackson.databind.DeserializationConfig deserConfig, com.fasterxml.jackson.databind.BeanDescription beanDescriptor, com.fasterxml.jackson.databind.deser.ValueInstantiator defaultInstantiator) {
        kotlin.jvm.internal.p.f((Object) deserConfig, "deserConfig");
        kotlin.jvm.internal.p.f((Object) beanDescriptor, "beanDescriptor");
        kotlin.jvm.internal.p.f((Object) defaultInstantiator, "defaultInstantiator");
        Class type = beanDescriptor.getBeanClass();
        kotlin.jvm.internal.p.e((Object) type, "beanDescriptor.beanClass");
        boolean flag = com.fasterxml.jackson.module.kotlin.KotlinModuleKt.isKotlinClass(type);
        if (!flag) {
            return defaultInstantiator;
        }
        boolean flag2 = defaultInstantiator instanceof com.fasterxml.jackson.databind.deser.std.StdValueInstantiator;
        if (!flag2) {
            IllegalStateException illegalStateException = new IllegalStateException("KotlinValueInstantiator requires that the default ValueInstantiator is StdValueInstantiator");
            throw illegalStateException;
        }
        com.fasterxml.jackson.databind.deser.std.StdValueInstantiator stdValueInstantiator = (com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) defaultInstantiator;
        com.fasterxml.jackson.module.kotlin.ReflectionCache reflectionCache = this.cache;
        boolean flag3 = this.nullToEmptyCollection;
        boolean flag4 = this.nullToEmptyMap;
        boolean flag5 = this.nullIsSameAsDefault;
        boolean flag6 = this.strictNullChecks;
        com.fasterxml.jackson.module.kotlin.KotlinValueInstantiator kotlinValueInstantiator = new com.fasterxml.jackson.module.kotlin.KotlinValueInstantiator(stdValueInstantiator, reflectionCache, flag3, flag4, flag5, flag6);
        return kotlinValueInstantiator;
    }
}
