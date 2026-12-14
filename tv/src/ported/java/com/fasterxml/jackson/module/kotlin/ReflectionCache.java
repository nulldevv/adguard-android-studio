package com.fasterxml.jackson.module.kotlin;

/** ReflectionCache.kt */
public final class ReflectionCache {
    private final com.fasterxml.jackson.databind.util.LRUMap javaClassToKotlin;
    private final com.fasterxml.jackson.databind.util.LRUMap javaConstructorIsCreatorAnnotated;
    private final com.fasterxml.jackson.databind.util.LRUMap javaConstructorToKotlin;
    private final com.fasterxml.jackson.databind.util.LRUMap javaMemberIsRequired;
    private final com.fasterxml.jackson.databind.util.LRUMap javaMethodToKotlin;
    private final com.fasterxml.jackson.databind.util.LRUMap kotlinGeneratedMethod;

    public ReflectionCache(int value) {
        com.fasterxml.jackson.databind.util.LRUMap lRUMap = new com.fasterxml.jackson.databind.util.LRUMap(value, value);
        this.javaClassToKotlin = lRUMap;
        com.fasterxml.jackson.databind.util.LRUMap lRUMap2 = new com.fasterxml.jackson.databind.util.LRUMap(value, value);
        this.javaConstructorToKotlin = lRUMap2;
        com.fasterxml.jackson.databind.util.LRUMap lRUMap3 = new com.fasterxml.jackson.databind.util.LRUMap(value, value);
        this.javaMethodToKotlin = lRUMap3;
        com.fasterxml.jackson.databind.util.LRUMap lRUMap4 = new com.fasterxml.jackson.databind.util.LRUMap(value, value);
        this.javaConstructorIsCreatorAnnotated = lRUMap4;
        com.fasterxml.jackson.databind.util.LRUMap lRUMap5 = new com.fasterxml.jackson.databind.util.LRUMap(value, value);
        this.javaMemberIsRequired = lRUMap5;
        com.fasterxml.jackson.databind.util.LRUMap lRUMap6 = new com.fasterxml.jackson.databind.util.LRUMap(value, value);
        this.kotlinGeneratedMethod = lRUMap6;
    }

    public final boolean checkConstructorIsCreatorAnnotated(com.fasterxml.jackson.databind.introspect.AnnotatedConstructor key, kotlin.jvm.functions.Function1 calc) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        kotlin.jvm.internal.p.f((Object) calc, "calc");
        com.fasterxml.jackson.databind.util.LRUMap lRUMap = this.javaConstructorIsCreatorAnnotated;
        Object object = lRUMap.get((Object) key);
        Boolean item = (Boolean) object;
        if (item == null) {
            Object object2 = calc.invoke((Object) key);
            Boolean item2 = (Boolean) object2;
            boolean flag = item2.booleanValue();
            com.fasterxml.jackson.databind.util.LRUMap lRUMap2 = this.javaConstructorIsCreatorAnnotated;
            Object object3 = lRUMap2.putIfAbsent((Object) key, (Object) item2);
            Boolean item3 = (Boolean) object3;
            if (item3 == null) {
                return flag;
            }
            boolean flag2 = item3.booleanValue();
            return flag2;
        }
        boolean flag3 = item.booleanValue();
        return flag3;
    }

    public final boolean isKotlinGeneratedMethod(com.fasterxml.jackson.databind.introspect.AnnotatedMethod key, kotlin.jvm.functions.Function1 calc) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        kotlin.jvm.internal.p.f((Object) calc, "calc");
        com.fasterxml.jackson.databind.util.LRUMap lRUMap = this.kotlinGeneratedMethod;
        Object object = lRUMap.get((Object) key);
        Boolean item = (Boolean) object;
        if (item == null) {
            Object object2 = calc.invoke((Object) key);
            Boolean item2 = (Boolean) object2;
            boolean flag = item2.booleanValue();
            com.fasterxml.jackson.databind.util.LRUMap lRUMap2 = this.kotlinGeneratedMethod;
            Object object3 = lRUMap2.putIfAbsent((Object) key, (Object) item2);
            Boolean item3 = (Boolean) object3;
            if (item3 == null) {
                return flag;
            }
            boolean flag2 = item3.booleanValue();
            return flag2;
        }
        boolean flag3 = item.booleanValue();
        return flag3;
    }

    public final Boolean javaMemberIsRequired(com.fasterxml.jackson.databind.introspect.AnnotatedMember key, kotlin.jvm.functions.Function1 calc) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        kotlin.jvm.internal.p.f((Object) calc, "calc");
        com.fasterxml.jackson.databind.util.LRUMap lRUMap = this.javaMemberIsRequired;
        Object object = lRUMap.get((Object) key);
        com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState booleanTriState = (com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState) object;
        if (booleanTriState == null) {
            Object object2 = calc.invoke((Object) key);
            Boolean item = (Boolean) object2;
            com.fasterxml.jackson.databind.util.LRUMap lRUMap2 = this.javaMemberIsRequired;
            com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$Companion companion = com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState.Companion;
            com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState booleanTriState2 = companion.fromBoolean(item);
            Object object3 = lRUMap2.putIfAbsent((Object) key, (Object) booleanTriState2);
            com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState booleanTriState3 = (com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState) object3;
            if (booleanTriState3 == null) {
                return item;
            }
            Boolean item2 = booleanTriState3.getValue();
            if (item2 == null) {
                return item;
            }
            return item2;
        }
        Boolean item3 = booleanTriState.getValue();
        if (item3 == null) {
            Object object4 = calc.invoke((Object) key);
            Boolean item4 = (Boolean) object4;
            com.fasterxml.jackson.databind.util.LRUMap lRUMap3 = this.javaMemberIsRequired;
            com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState$Companion companion2 = com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState.Companion;
            com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState booleanTriState4 = companion2.fromBoolean(item4);
            Object object5 = lRUMap3.putIfAbsent((Object) key, (Object) booleanTriState4);
            com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState booleanTriState5 = (com.fasterxml.jackson.module.kotlin.ReflectionCache$BooleanTriState) object5;
            if (booleanTriState5 == null) {
                return item4;
            }
            Boolean item5 = booleanTriState5.getValue();
            if (item5 == null) {
                return item4;
            }
            return item5;
        }
        return item3;
    }

    public final I6.f kotlinFromJava(java.lang.reflect.Constructor key) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        com.fasterxml.jackson.databind.util.LRUMap lRUMap = this.javaConstructorToKotlin;
        Object object = lRUMap.get((Object) key);
        I6.f item = (I6.f) object;
        if (item == null) {
            I6.f item2 = K6.c.j(key);
            if (item2 == null) {
                return null;
            }
            com.fasterxml.jackson.databind.util.LRUMap lRUMap2 = this.javaConstructorToKotlin;
            Object object2 = lRUMap2.putIfAbsent((Object) key, (Object) item2);
            I6.f item3 = (I6.f) object2;
            if (item3 == null) {
                return item2;
            }
            return item3;
        }
        return item;
    }

    public final I6.f kotlinFromJava(java.lang.reflect.Method key) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        com.fasterxml.jackson.databind.util.LRUMap lRUMap = this.javaMethodToKotlin;
        Object object = lRUMap.get((Object) key);
        I6.f item = (I6.f) object;
        if (item == null) {
            I6.f item2 = K6.c.k(key);
            if (item2 == null) {
                return null;
            }
            com.fasterxml.jackson.databind.util.LRUMap lRUMap2 = this.javaMethodToKotlin;
            Object object2 = lRUMap2.putIfAbsent((Object) key, (Object) item2);
            I6.f item3 = (I6.f) object2;
            if (item3 == null) {
                return item2;
            }
            return item3;
        }
        return item;
    }

    public final kotlin.reflect.KClass kotlinFromJava(Class key) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        com.fasterxml.jackson.databind.util.LRUMap lRUMap = this.javaClassToKotlin;
        Object object = lRUMap.get((Object) key);
        kotlin.reflect.KClass kClass = (kotlin.reflect.KClass) object;
        if (kClass == null) {
            kotlin.reflect.KClass kClass2 = A6.a.e(key);
            com.fasterxml.jackson.databind.util.LRUMap lRUMap2 = this.javaClassToKotlin;
            Object object2 = lRUMap2.putIfAbsent((Object) key, (Object) kClass2);
            kotlin.reflect.KClass kClass3 = (kotlin.reflect.KClass) object2;
            if (kClass3 == null) {
                return kClass2;
            }
            return kClass3;
        }
        return kClass;
    }
}
