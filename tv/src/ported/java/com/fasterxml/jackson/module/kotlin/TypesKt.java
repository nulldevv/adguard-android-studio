package com.fasterxml.jackson.module.kotlin;

/** Types.kt */
public final class TypesKt {
    private TypesKt() {}

    public static final Class erasedType(I6.n item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$erasedType");
        kotlin.reflect.KClass kClass = K6.b.b(item);
        return A6.a.b(kClass);
    }

    public static final Class erasedType(java.lang.reflect.Type testArray) {
        kotlin.jvm.internal.p.f((Object) testArray, "$this$erasedType");
        boolean flag = testArray instanceof Class;
        if (!flag) {
            boolean flag2 = testArray instanceof java.lang.reflect.ParameterizedType;
            if (!flag2) {
                boolean flag3 = testArray instanceof java.lang.reflect.GenericArrayType;
                if (!flag3) {
                    boolean flag4 = testArray instanceof java.lang.reflect.TypeVariable;
                    if (flag4) {
                        IllegalStateException illegalStateException = new IllegalStateException("Not sure what to do here yet");
                        throw illegalStateException;
                    }
                    boolean flag5 = testArray instanceof java.lang.reflect.WildcardType;
                    if (!flag5) {
                        IllegalStateException illegalStateException2 = new IllegalStateException("Should not get here.");
                        throw illegalStateException2;
                    }
                    java.lang.reflect.WildcardType wildcardType = (java.lang.reflect.WildcardType) testArray;
                    java.lang.reflect.Type[] array = wildcardType.getUpperBounds();
                    java.lang.reflect.Type type = array[0];
                    kotlin.jvm.internal.p.e((Object) type, "this.getUpperBounds()[0]");
                    return com.fasterxml.jackson.module.kotlin.TypesKt.erasedType(type);
                }
                java.lang.reflect.GenericArrayType genericArrayType = (java.lang.reflect.GenericArrayType) testArray;
                java.lang.reflect.Type type2 = genericArrayType.getGenericComponentType();
                kotlin.jvm.internal.p.e((Object) type2, "this.getGenericComponentType()");
                Class type3 = com.fasterxml.jackson.module.kotlin.TypesKt.erasedType(type2);
                Object object = java.lang.reflect.Array.newInstance(type3, 0);
                kotlin.jvm.internal.p.e(object, "testArray");
                Class type4 = object.getClass();
                return type4;
            }
            java.lang.reflect.ParameterizedType parameterizedType = (java.lang.reflect.ParameterizedType) testArray;
            java.lang.reflect.Type type5 = parameterizedType.getRawType();
            kotlin.jvm.internal.p.e((Object) type5, "this.getRawType()");
            Class type6 = com.fasterxml.jackson.module.kotlin.TypesKt.erasedType(type5);
            return type6;
        }
        Class type7 = (Class) testArray;
        return type7;
    }
}
