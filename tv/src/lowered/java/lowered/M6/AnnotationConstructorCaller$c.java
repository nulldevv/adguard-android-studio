package lowered.M6;

/** AnnotationConstructorCaller.kt (M6.c) */
public final class AnnotationConstructorCaller$c {

    /** a(ILjava/lang/String;Ljava/lang/Class;)Ljava/lang/Void; */
    public static Object a(int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA0 = null;
        oA0 = api.M6.AnnotationConstructorCaller$c.j(arg1, arg2, arg3);
        return oA0;
    }

    /** b(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        arg1 = api.M6.AnnotationConstructorCaller$c.k(arg1, arg2);
        return arg1;
    }

    /** c(Ljava/lang/Class;Ljava/util/Map;Lm6/g;Lm6/g;Ljava/util/List;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        arg1 = api.M6.AnnotationConstructorCaller$c.i(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8);
        return arg1;
    }

    /** d(Ljava/lang/Class;Ljava/util/Map;Ljava/util/List;)Ljava/lang/Object; */
    public static Object d(Object annotationClass, Object values, Object methods) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = "annotationClass";
        api.kotlin.jvm.internal.Intrinsics.f(annotationClass, o0);
        o0 = "values";
        api.kotlin.jvm.internal.Intrinsics.f(values, o0);
        o0 = "methods";
        api.kotlin.jvm.internal.Intrinsics.f(methods, o0);
        o0 = api.M6.AnnotationConstructorCaller$a$c$a.$allocate();
        ((api.M6.AnnotationConstructorCaller$a$c$a) o0).$init(values);
        o5 = api.m6.h.a(o0);
        o0 = api.M6.AnnotationConstructorCaller$b$c$b.$allocate();
        ((api.M6.AnnotationConstructorCaller$b$c$b) o0).$init(annotationClass, values);
        o4 = api.m6.h.a(o0);
        o0 = ((api.java.lang.Class) annotationClass).getClassLoader();
        o7 = new api.java.lang.Class[] {(api.java.lang.Class) annotationClass};
        o8 = api.M6.b.$allocate();
        o1 = o8;
        o2 = annotationClass;
        o3 = values;
        o6 = methods;
        ((api.M6.b) o1).$init(o2, o3, o4, o5, o6);
        annotationClass = api.java.lang.reflect.Proxy.newProxyInstance(o0, o7, o8);
        values = "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance";
        api.kotlin.jvm.internal.Intrinsics.d(annotationClass, values);
        return annotationClass;
    }

    /** e(Ljava/lang/Class;Ljava/util/Map;Ljava/util/List;ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object e(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 5; continue; }
                case 1:
                    arg3 = ((api.java.util.Map) arg2).keySet();
                    oA3 = api.java.util.ArrayList.$allocate();
                    iA4 = 10;
                    iA4 = api.n6.q.x(arg3, iA4);
                    ((api.java.util.ArrayList) oA3).$init(iA4);
                    arg3 = ((api.java.lang.Iterable) arg3).iterator();
                case 2:
                    iA4 = ((api.java.util.Iterator) arg3).hasNext();
                    if (iA4 == 0) { block = 4; continue; }
                case 3:
                    arg5 = ((api.java.util.Iterator) arg3).next();
                    arg5 = bridge.Runtime.cast(arg5, api.java.lang.String.class);
                    i0 = 0;
                    o0 = null;
                    arg5 = ((api.java.lang.Class) arg1).getDeclaredMethod(arg5, o0);
                    ((api.java.util.Collection) oA3).add(arg5);
                    block = 2; continue;
                case 4:
                    arg3 = oA3;
                case 5:
                    arg1 = api.M6.AnnotationConstructorCaller$c.d(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** f(Ljava/lang/Class;Ljava/util/List;Ljava/util/Map;Ljava/lang/Object;)Z */
    public static int f(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg4 instanceof api.java.lang.annotation.Annotation ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg4;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.annotation.Annotation.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o0 = api.A6.JvmClassMapping.a(o0);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = api.A6.JvmClassMapping.b(o0);
                    block = 7; continue;
                case 6:
                    o0 = o1;
                case 7:
                    iA0 = api.kotlin.jvm.internal.Intrinsics.a(o0, arg1);
                    if (iA0 == 0) { block = 35; continue; }
                case 8:
                    iA0 = (arg2 instanceof api.java.util.Collection ? 1 : 0);
                    if (iA0 == 0) { block = 11; continue; }
                case 9:
                    iA0 = ((api.java.util.Collection) arg2).isEmpty();
                    if (iA0 == 0) { block = 11; continue; }
                case 10:
                    block = 34; continue;
                case 11:
                    arg1 = ((api.java.lang.Iterable) arg2).iterator();
                case 12:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 == 0) { block = 34; continue; }
                case 13:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.reflect.Method.class);
                    o0 = ((api.java.lang.reflect.Method) arg2).getName();
                    o0 = ((api.java.util.Map) arg3).get(o0);
                    arg2 = ((api.java.lang.reflect.Method) arg2).invoke(arg4, o1);
                    i2 = (o0 instanceof boolean[] ? 1 : 0);
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    o0 = bridge.Runtime.cast(o0, boolean[].class);
                    o2 = "null cannot be cast to non-null type kotlin.BooleanArray";
                    api.kotlin.jvm.internal.Intrinsics.d(arg2, o2);
                    arg2 = bridge.Runtime.cast(arg2, boolean[].class);
                    iA1 = api.java.util.Arrays.$equals$3(o0, arg2);
                    block = 32; continue;
                case 15:
                    i2 = (o0 instanceof char[] ? 1 : 0);
                    if (i2 == 0) { block = 17; continue; }
                case 16:
                    o0 = bridge.Runtime.cast(o0, char[].class);
                    o2 = "null cannot be cast to non-null type kotlin.CharArray";
                    api.kotlin.jvm.internal.Intrinsics.d(arg2, o2);
                    arg2 = bridge.Runtime.cast(arg2, char[].class);
                    iA1 = api.java.util.Arrays.$equals$4(o0, arg2);
                    block = 32; continue;
                case 17:
                    i2 = (o0 instanceof byte[] ? 1 : 0);
                    if (i2 == 0) { block = 19; continue; }
                case 18:
                    o0 = bridge.Runtime.cast(o0, byte[].class);
                    o2 = "null cannot be cast to non-null type kotlin.ByteArray";
                    api.kotlin.jvm.internal.Intrinsics.d(arg2, o2);
                    arg2 = bridge.Runtime.cast(arg2, byte[].class);
                    iA1 = api.java.util.Arrays.$equals(o0, arg2);
                    block = 32; continue;
                case 19:
                    i2 = (o0 instanceof short[] ? 1 : 0);
                    if (i2 == 0) { block = 21; continue; }
                case 20:
                    o0 = bridge.Runtime.cast(o0, short[].class);
                    o2 = "null cannot be cast to non-null type kotlin.ShortArray";
                    api.kotlin.jvm.internal.Intrinsics.d(arg2, o2);
                    arg2 = bridge.Runtime.cast(arg2, short[].class);
                    iA1 = api.java.util.Arrays.$equals$5(o0, arg2);
                    block = 32; continue;
                case 21:
                    i2 = (o0 instanceof int[] ? 1 : 0);
                    if (i2 == 0) { block = 23; continue; }
                case 22:
                    o0 = bridge.Runtime.cast(o0, int[].class);
                    o2 = "null cannot be cast to non-null type kotlin.IntArray";
                    api.kotlin.jvm.internal.Intrinsics.d(arg2, o2);
                    arg2 = bridge.Runtime.cast(arg2, int[].class);
                    iA1 = api.java.util.Arrays.$equals$6(o0, arg2);
                    block = 32; continue;
                case 23:
                    i2 = (o0 instanceof float[] ? 1 : 0);
                    if (i2 == 0) { block = 25; continue; }
                case 24:
                    o0 = bridge.Runtime.cast(o0, float[].class);
                    o2 = "null cannot be cast to non-null type kotlin.FloatArray";
                    api.kotlin.jvm.internal.Intrinsics.d(arg2, o2);
                    arg2 = bridge.Runtime.cast(arg2, float[].class);
                    iA1 = api.java.util.Arrays.$equals$7(o0, arg2);
                    block = 32; continue;
                case 25:
                    i2 = (o0 instanceof long[] ? 1 : 0);
                    if (i2 == 0) { block = 27; continue; }
                case 26:
                    o0 = bridge.Runtime.cast(o0, long[].class);
                    o2 = "null cannot be cast to non-null type kotlin.LongArray";
                    api.kotlin.jvm.internal.Intrinsics.d(arg2, o2);
                    arg2 = bridge.Runtime.cast(arg2, long[].class);
                    iA1 = api.java.util.Arrays.$equals$8(o0, arg2);
                    block = 32; continue;
                case 27:
                    i2 = (o0 instanceof double[] ? 1 : 0);
                    if (i2 == 0) { block = 29; continue; }
                case 28:
                    o0 = bridge.Runtime.cast(o0, double[].class);
                    o2 = "null cannot be cast to non-null type kotlin.DoubleArray";
                    api.kotlin.jvm.internal.Intrinsics.d(arg2, o2);
                    arg2 = bridge.Runtime.cast(arg2, double[].class);
                    iA1 = api.java.util.Arrays.$equals$9(o0, arg2);
                    block = 32; continue;
                case 29:
                    i2 = (o0 instanceof api.java.lang.Object[] ? 1 : 0);
                    if (i2 == 0) { block = 31; continue; }
                case 30:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
                    o2 = "null cannot be cast to non-null type kotlin.Array<*>";
                    api.kotlin.jvm.internal.Intrinsics.d(arg2, o2);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Object[].class);
                    iA1 = api.java.util.Arrays.$equals$2(o0, arg2);
                    block = 32; continue;
                case 31:
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, arg2);
                case 32:
                    if (iA1 != 0) { block = 12; continue; }
                case 33:
                    block = 35; continue;
                case 34:
                    iA0 = 1;
                    block = 36; continue;
                case 35:
                    iA0 = 0;
                    arg1 = null;
                case 36:
                    return iA0;
            }
        }
    }

    /** g(Lm6/g;)I */
    public static int g(Object arg1) throws Throwable {
        int iA0 = 0;
        arg1 = ((api.m6.Lazy$g) arg1).getValue();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA0 = ((api.java.lang.Number) arg1).intValue();
        return iA0;
    }

    /** h(Lm6/g;)Ljava/lang/String; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.m6.Lazy$g) arg1).getValue();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        return arg1;
    }

    /** i(Ljava/lang/Class;Ljava/util/Map;Lm6/g;Lm6/g;Ljava/util/List;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object i(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = "$annotationClass";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg6);
                    arg6 = "$values";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, arg6);
                    arg6 = "$toString$delegate";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, arg6);
                    arg6 = "$hashCode$delegate";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, arg6);
                    arg6 = "$methods";
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, arg6);
                    arg6 = ((api.java.lang.reflect.Method) arg7).getName();
                    if (arg6 == null) { block = 13; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg6).$hashCode();
                    i1 = -1776922004;
                    if (i0 == i1) { block = 10; continue; }
                case 2:
                    iA2 = 0x8cdac1b;
                    if (i0 == iA2) { block = 7; continue; }
                case 3:
                    iA2 = 0x5620bf09;
                    if (i0 == iA2) { block = 5; continue; }
                case 4:
                    block = 13; continue;
                case 5:
                    arg3 = "annotationType";
                    iA2 = ((api.java.lang.String) arg6).$equals(arg3);
                    if (iA2 != 0) { block = 19; continue; }
                case 6:
                    block = 13; continue;
                case 7:
                    arg3 = "hashCode";
                    iA2 = ((api.java.lang.String) arg6).$equals(arg3);
                    if (iA2 != 0) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    iA0 = api.M6.AnnotationConstructorCaller$c.g(arg4);
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    block = 19; continue;
                case 10:
                    arg4 = "toString";
                    iA3 = ((api.java.lang.String) arg6).$equals(arg4);
                    if (iA3 != 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    arg1 = api.M6.AnnotationConstructorCaller$c.h(arg3);
                    block = 19; continue;
                case 13:
                    arg3 = "equals";
                    iA2 = api.kotlin.jvm.internal.Intrinsics.a(arg6, arg3);
                    if (iA2 == 0) { block = 17; continue; }
                case 14:
                    if (arg8 == null) { block = 17; continue; }
                case 15:
                    iA2 = java.lang.reflect.Array.getLength(arg8);
                    iA3 = 1;
                    if (iA2 != iA3) { block = 17; continue; }
                case 16:
                    api.kotlin.jvm.internal.Intrinsics.c(arg8);
                    arg3 = api.n6.i.h0(arg8);
                    iA0 = api.M6.AnnotationConstructorCaller$c.f(arg1, arg5, arg2, arg3);
                    arg1 = api.java.lang.Boolean.valueOf(iA0);
                    block = 19; continue;
                case 17:
                    iA0 = ((api.java.util.Map) arg2).containsKey(arg6);
                    if (iA0 == 0) { block = 20; continue; }
                case 18:
                    arg1 = ((api.java.util.Map) arg2).get(arg6);
                case 19:
                    return arg1;
                case 20:
                    arg1 = api.L6.KotlinReflectionInternalError.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "Method is not supported: ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg7);
                    arg3 = " (args: ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    if (arg8 != null) { block = 22; continue; }
                case 21:
                    iA2 = 0;
                    arg3 = null;
                    arg8 = new api.java.lang.Object[iA2];
                case 22:
                    arg3 = api.n6.i.u0(arg8);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg3);
                    iA2 = 41;
                    ((api.java.lang.StringBuilder) arg2).append$2(iA2);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.L6.KotlinReflectionInternalError) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** j(ILjava/lang/String;Ljava/lang/Class;)Ljava/lang/Void; */
    public static Object j(int index, Object name, Object expectedJvmType) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Class.class;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(expectedJvmType, o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    expectedJvmType = api.kotlin.reflect.KClass.class;
                    expectedJvmType = api.kotlin.jvm.internal.Reflection.b(expectedJvmType);
                    block = 6; continue;
                case 2:
                    i1 = ((api.java.lang.Class) expectedJvmType).isArray();
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = ((api.java.lang.Class) expectedJvmType).getComponentType();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o1, o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    expectedJvmType = api.kotlin.reflect.KClass[].class;
                    expectedJvmType = api.kotlin.jvm.internal.Reflection.b(expectedJvmType);
                    block = 6; continue;
                case 5:
                    expectedJvmType = api.A6.JvmClassMapping.e(expectedJvmType);
                case 6:
                    o0 = ((api.kotlin.reflect.KClass) expectedJvmType).getQualifiedName();
                    o1 = api.java.lang.Object[].class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o1 = ((api.kotlin.reflect.KClass) o1).getQualifiedName();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.kotlin.reflect.KClass) expectedJvmType).getQualifiedName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 60;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    expectedJvmType = api.A6.JvmClassMapping.b(expectedJvmType);
                    expectedJvmType = ((api.java.lang.Class) expectedJvmType).getComponentType();
                    o1 = "getComponentType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(expectedJvmType, o1);
                    expectedJvmType = api.A6.JvmClassMapping.e(expectedJvmType);
                    expectedJvmType = ((api.kotlin.reflect.KClass) expectedJvmType).getQualifiedName();
                    ((api.java.lang.StringBuilder) o0).append(expectedJvmType);
                    iA2 = 62;
                    ((api.java.lang.StringBuilder) o0).append$2(iA2);
                    expectedJvmType = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 9; continue;
                case 8:
                    expectedJvmType = ((api.kotlin.reflect.KClass) expectedJvmType).getQualifiedName();
                case 9:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Argument #";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(index);
                    index = 32;
                    ((api.java.lang.StringBuilder) o1).append$2(index);
                    ((api.java.lang.StringBuilder) o1).append(name);
                    oA0 = " is not of the required type ";
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    ((api.java.lang.StringBuilder) o1).append(expectedJvmType);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** k(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object k(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.Class ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = (arg1 instanceof api.kotlin.reflect.KClass ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.kotlin.reflect.KClass.class);
                    arg1 = api.A6.JvmClassMapping.b(arg1);
                    block = 13; continue;
                case 4:
                    i0 = (arg1 instanceof api.java.lang.Object[] ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 5:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
                    i2 = (o0 instanceof api.java.lang.Class[] ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    i2 = (o0 instanceof api.kotlin.reflect.KClass[] ? 1 : 0);
                    if (i2 == 0) { block = 12; continue; }
                case 8:
                    o0 = "null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.kotlin.reflect.KClass[].class);
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 9:
                    if (i4 >= i2) { block = 11; continue; }
                case 10:
                    o5 = ((Object[]) arg1)[i4];
                    o5 = api.A6.JvmClassMapping.b(o5);
                    ((api.java.util.Collection) o0).add(o5);
                    i4 = i4 + 1;
                    block = 9; continue;
                case 11:
                    arg1 = new api.java.lang.Class[i3];
                    arg1 = ((api.java.util.Collection) o0).toArray(arg1);
                    block = 13; continue;
                case 12:
                    arg1 = o0;
                case 13:
                    iA1 = ((api.java.lang.Class) arg2).isInstance(arg1);
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    o1 = arg1;
                case 15:
                    return o1;
            }
        }
    }
}
