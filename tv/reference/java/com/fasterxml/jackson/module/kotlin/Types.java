package com.fasterxml.jackson.module.kotlin;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import p007A6.JvmClassMapping;
import p079I6.KType;
import p097K6.KTypesJvm;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.TypesKt, reason: use source file name */
/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001*\u00020\u0005H\u0000¢\u0006\u0004\b\u0003\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"Ljava/lang/reflect/Type;", "Ljava/lang/Class;", "", "erasedType", "(Ljava/lang/reflect/Type;)Ljava/lang/Class;", "LI6/n;", "(LI6/n;)Ljava/lang/Class;", "jackson-module-kotlin"}, m19803k = 2, m19804mv = {1, 4, 0})
public final class Types {
    public static final Class<Object> erasedType(Type erasedType) {
        Intrinsics.m19859f(erasedType, "$this$erasedType");
        if (erasedType instanceof Class) {
            return (Class) erasedType;
        }
        if (erasedType instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) erasedType).getRawType();
            Intrinsics.m19858e(rawType, "this.getRawType()");
            return erasedType(rawType);
        }
        if (erasedType instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) erasedType).getGenericComponentType();
            Intrinsics.m19858e(genericComponentType, "this.getGenericComponentType()");
            Object testArray = Array.newInstance((Class<?>) erasedType(genericComponentType), 0);
            Intrinsics.m19858e(testArray, "testArray");
            return testArray.getClass();
        }
        if (erasedType instanceof TypeVariable) {
            throw new IllegalStateException("Not sure what to do here yet");
        }
        if (!(erasedType instanceof WildcardType)) {
            throw new IllegalStateException("Should not get here.");
        }
        Type type = ((WildcardType) erasedType).getUpperBounds()[0];
        Intrinsics.m19858e(type, "this.getUpperBounds()[0]");
        return erasedType(type);
    }

    public static final Class<? extends Object> erasedType(KType erasedType) {
        Intrinsics.m19859f(erasedType, "$this$erasedType");
        return JvmClassMapping.m219b(KTypesJvm.m3376b(erasedType));
    }
}
