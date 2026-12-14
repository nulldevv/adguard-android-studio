package com.fasterxml.jackson.module.kotlin;

/** ReflectionCache.kt */
public abstract class ReflectionCache$BooleanTriState {
    public static final com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$Companion Companion;
    private static final com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$Empty EMPTY;
    private static final com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$False FALSE;
    private static final com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$True TRUE;
    private final Boolean value;

    static {
        com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$Companion companion = new com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
        com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$True item = new com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$True();
        TRUE = item;
        com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$False item2 = new com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$False();
        FALSE = item2;
        com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$Empty empty = new com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$Empty();
        EMPTY = empty;
    }

    private ReflectionCache$BooleanTriState(Boolean item) {
        this.value = item;
    }

    public ReflectionCache$BooleanTriState(Boolean item, kotlin.jvm.internal.h item2) {
        this(item);
    }

    public static final com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$Empty access$getEMPTY$cp() {
        return com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState.EMPTY;
    }

    public static final com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$False access$getFALSE$cp() {
        return com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState.FALSE;
    }

    public static final com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$True access$getTRUE$cp() {
        return com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState.TRUE;
    }

    public final Boolean getValue() {
        return this.value;
    }
}
