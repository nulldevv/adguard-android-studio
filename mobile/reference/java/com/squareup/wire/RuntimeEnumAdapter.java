package com.squareup.wire;

import com.squareup.wire.WireEnum;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p047E6.C0482d;
import p477s7.JvmClassMapping;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: com.squareup.wire.x, reason: use source file name */
/* JADX INFO: compiled from: RuntimeEnumAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001d*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0017B\u001f\b\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0017\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\b\u0010\nJ\u0017\u0010\r\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m34209d2 = {"Lcom/squareup/wire/x;", "Lcom/squareup/wire/z;", "E", "Lcom/squareup/wire/c;", "Ljava/lang/Class;", "javaType", "Lcom/squareup/wire/y;", "syntax", "<init>", "(Ljava/lang/Class;Lcom/squareup/wire/y;)V", "(Ljava/lang/Class;)V", "", "value", "fromValue", "(I)Lcom/squareup/wire/z;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Ljava/lang/reflect/Method;", "a", "()Ljava/lang/reflect/Method;", "Ljava/lang/Class;", "b", "Ljava/lang/reflect/Method;", "fromValueMethod", "c", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RuntimeEnumAdapter<E extends WireEnum> extends EnumAdapter<E> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Class<E> javaType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Method fromValueMethod;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RuntimeEnumAdapter(Class<E> javaType, Syntax syntax) {
        super((KClass<WireEnum>) JvmClassMapping.m37986e(javaType), syntax, C0482d.m2952d(javaType));
        Intrinsics3.m34267g(javaType, "javaType");
        Intrinsics3.m34267g(syntax, "syntax");
        this.javaType = javaType;
    }

    /* JADX INFO: renamed from: a */
    public final Method m26324a() throws NoSuchMethodException {
        Method method = this.fromValueMethod;
        if (method != null) {
            return method;
        }
        Method method2 = this.javaType.getMethod("fromValue", Integer.TYPE);
        this.fromValueMethod = method2;
        Intrinsics3.m34266f(method2, "also(...)");
        return method2;
    }

    public boolean equals(Object other) {
        return (other instanceof RuntimeEnumAdapter) && Intrinsics3.m34262b(((RuntimeEnumAdapter) other).getType(), getType());
    }

    @Override // com.squareup.wire.EnumAdapter
    public E fromValue(int value) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = m26324a().invoke(null, Integer.valueOf(value));
        Intrinsics3.m34265e(objInvoke, "null cannot be cast to non-null type E of com.squareup.wire.RuntimeEnumAdapter");
        return (E) objInvoke;
    }

    public int hashCode() {
        KClass<?> type = getType();
        if (type != null) {
            return type.hashCode();
        }
        return 0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RuntimeEnumAdapter(Class<E> javaType) {
        this(javaType, Syntax.PROTO_2);
        Intrinsics3.m34267g(javaType, "javaType");
    }
}
