package com.fasterxml.jackson.module.kotlin;

/** ReflectionCache.kt */
public final class ReflectionCache$BooleanTriState$Companion {
    private ReflectionCache$BooleanTriState$Companion() {}

    public ReflectionCache$BooleanTriState$Companion(kotlin.jvm.internal.h item) {
        this();
    }

    public final com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState fromBoolean(Boolean item) {
        if (item != null) {
            Boolean item2 = Boolean.TRUE;
            boolean flag = kotlin.jvm.internal.p.b((Object) item, (Object) item2);
            if (!flag) {
                Boolean item3 = Boolean.FALSE;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item, (Object) item3);
                if (!flag2) {
                    e7.l item4 = new e7.l();
                    throw item4;
                }
                com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$False item5 = com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState.access$getFALSE$cp();
                return item5;
            }
            com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$True item6 = com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState.access$getTRUE$cp();
            return item6;
        }
        com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$Empty empty = com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState.access$getEMPTY$cp();
        return empty;
    }
}
