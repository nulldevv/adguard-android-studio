package com.fasterxml.jackson.module.kotlin;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import p008A7.KType;
import p028C7.KTypesJvm;
import p477s7.JvmClassMapping;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.TypesKt, reason: use source file name */
/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001*\u00020\u0005H\u0000¢\u0006\u0004\b\u0003\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Ljava/lang/reflect/Type;", "Ljava/lang/Class;", "", "erasedType", "(Ljava/lang/reflect/Type;)Ljava/lang/Class;", "LA7/n;", "(LA7/n;)Ljava/lang/Class;", "jackson-module-kotlin"}, m34210k = 2, m34211mv = {1, 4, 0})
public final class Types {
    public static final Class<Object> erasedType(Type erasedType) {
        Intrinsics3.m34267g(erasedType, "$this$erasedType");
        if (erasedType instanceof Class) {
            return (Class) erasedType;
        }
        if (erasedType instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) erasedType).getRawType();
            Intrinsics3.m34266f(rawType, "this.getRawType()");
            return erasedType(rawType);
        }
        if (erasedType instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) erasedType).getGenericComponentType();
            Intrinsics3.m34266f(genericComponentType, "this.getGenericComponentType()");
            Object testArray = Array.newInstance((Class<?>) erasedType(genericComponentType), 0);
            Intrinsics3.m34266f(testArray, "testArray");
            return testArray.getClass();
        }
        if (erasedType instanceof TypeVariable) {
            throw new IllegalStateException("Not sure what to do here yet");
        }
        if (!(erasedType instanceof WildcardType)) {
            throw new IllegalStateException("Should not get here.");
        }
        Type type = ((WildcardType) erasedType).getUpperBounds()[0];
        Intrinsics3.m34266f(type, "this.getUpperBounds()[0]");
        return erasedType(type);
    }

    public static final Class<? extends Object> erasedType(KType erasedType) {
        Intrinsics3.m34267g(erasedType, "$this$erasedType");
        return JvmClassMapping.m37983b(KTypesJvm.m1378b(erasedType));
    }
}
