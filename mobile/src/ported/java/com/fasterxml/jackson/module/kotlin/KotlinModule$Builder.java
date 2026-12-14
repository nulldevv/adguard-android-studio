package com.fasterxml.jackson.module.kotlin;

/** KotlinModule.kt */
public final class KotlinModule$Builder {
    private boolean nullIsSameAsDefault;
    private boolean nullToEmptyCollection;
    private boolean nullToEmptyMap;
    private int reflectionCacheSize;
    private com.fasterxml.jackson.module.kotlin.SingletonSupport singletonSupport;
    private boolean strictNullChecks;

    public KotlinModule$Builder() {
        this.reflectionCacheSize = 512;
        com.fasterxml.jackson.module.kotlin.SingletonSupport singletonSupport = com.fasterxml.jackson.module.kotlin.SingletonSupport.DISABLED;
        this.singletonSupport = singletonSupport;
    }

    public final com.fasterxml.jackson.module.kotlin.KotlinModule build() {
        return new com.fasterxml.jackson.module.kotlin.KotlinModule(this, (kotlin.jvm.internal.h) null);
    }

    public final boolean getNullIsSameAsDefault() {
        return this.nullIsSameAsDefault;
    }

    public final boolean getNullToEmptyCollection() {
        return this.nullToEmptyCollection;
    }

    public final boolean getNullToEmptyMap() {
        return this.nullToEmptyMap;
    }

    public final int getReflectionCacheSize() {
        return this.reflectionCacheSize;
    }

    public final com.fasterxml.jackson.module.kotlin.SingletonSupport getSingletonSupport() {
        return this.singletonSupport;
    }

    public final boolean getStrictNullChecks() {
        return this.strictNullChecks;
    }

    public final com.fasterxml.jackson.module.kotlin.KotlinModule$Builder nullIsSameAsDefault(boolean flag) {
        this.nullIsSameAsDefault = flag;
        return this;
    }

    public final com.fasterxml.jackson.module.kotlin.KotlinModule$Builder nullToEmptyCollection(boolean flag) {
        this.nullToEmptyCollection = flag;
        return this;
    }

    public final com.fasterxml.jackson.module.kotlin.KotlinModule$Builder nullToEmptyMap(boolean flag) {
        this.nullToEmptyMap = flag;
        return this;
    }

    public final com.fasterxml.jackson.module.kotlin.KotlinModule$Builder reflectionCacheSize(int value) {
        this.reflectionCacheSize = value;
        return this;
    }

    public final com.fasterxml.jackson.module.kotlin.KotlinModule$Builder singletonSupport(com.fasterxml.jackson.module.kotlin.SingletonSupport singletonSupport) {
        kotlin.jvm.internal.p.g((Object) singletonSupport, "singletonSupport");
        this.singletonSupport = singletonSupport;
        return this;
    }

    public final com.fasterxml.jackson.module.kotlin.KotlinModule$Builder strictNullChecks(boolean flag) {
        this.strictNullChecks = flag;
        return this;
    }
}
