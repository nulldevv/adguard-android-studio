package lowered.M5;

/** reflection.kt (M5.j) */
public final class j {

    /** a(Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/ClassLoader;Z)LM5/k; */
    public static Object a(Object messageType, Object typeUrl, Object syntax, Object classLoader, int writeIdentityValues) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = messageType;
                    o0 = "messageType";
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o0);
                    o0 = "syntax";
                    o8 = syntax;
                    api.kotlin.jvm.internal.Intrinsics.f(o8, o0);
                    o9 = api.M5.j.c(messageType);
                    o10 = api.M5.j$a.$allocate();
                    ((api.M5.j$a) o10).$init(o9, o7);
                    o11 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o11).$init();
                    o12 = ((api.java.lang.Class) messageType).getDeclaredFields();
                    o0 = "getDeclaredFields(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o12, o0);
                    i13 = java.lang.reflect.Array.getLength(o12);
                    i0 = 0;
                    o0 = null;
                    i14 = i0;
                case 1:
                    if (i14 >= i13) { block = 10; continue; }
                case 2:
                    o3 = ((Object[]) o12)[i14];
                    o0 = api.com.squareup.wire.WireField.class;
                    o0 = ((api.java.lang.reflect.Field) o3).getAnnotation(o0);
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.com.squareup.wire.WireField.class);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.com.squareup.wire.WireField) o1).tag();
                    o15 = api.java.lang.Integer.valueOf(i0);
                    o6 = api.M5.FieldBinding.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    o0 = o6;
                    o2 = messageType;
                    o4 = o9;
                    i5 = writeIdentityValues;
                    o7 = o6;
                    o6 = classLoader;
                    ((api.M5.FieldBinding) o0).$init(o1, o2, o3, o4, i5, o6);
                    ((api.java.util.Map) o11).put(o15, o7);
                    block = 9; continue;
                case 4:
                    o0 = ((api.java.lang.reflect.Field) o3).getType();
                    o1 = api.com.squareup.wire.OneOf.class;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    o0 = api.M5.j.d(o3);
                    o0 = ((api.java.util.Set) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.squareup.wire.OneOf$a.class);
                    i2 = ((api.com.squareup.wire.OneOf$a) o1).getTag();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o4 = api.M5.OneOfBinding.$allocate();
                    i5 = writeIdentityValues;
                    ((api.M5.OneOfBinding) o4).$init(o3, o9, o1, i5);
                    ((api.java.util.Map) o11).put(o2, o4);
                    block = 6; continue;
                case 8:
                    i5 = writeIdentityValues;
                case 9:
                    i14 = i14 + 1;
                    o7 = messageType;
                    block = 1; continue;
                case 10:
                    o0 = api.M5.RuntimeMessageAdapter.$allocate();
                    o12 = api.M5.l.$allocate();
                    o2 = api.A6.JvmClassMapping.e(messageType);
                    o5 = api.java.util.Collections.unmodifiableMap(o11);
                    o1 = "unmodifiableMap(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o1);
                    o1 = o12;
                    o3 = o9;
                    o4 = o10;
                    o6 = typeUrl;
                    o7 = syntax;
                    ((api.M5.l) o1).$init(o2, o3, o4, o5, o6, o7);
                    ((api.M5.RuntimeMessageAdapter) o0).$init(o12);
                    return o0;
            }
        }
    }

    /** b(Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/ClassLoader;ZILjava/lang/Object;)LM5/k; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object oA4 = null;
        int iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 8;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg4 = ((api.java.lang.Class) arg1).getClassLoader();
                case 2:
                    arg6 = arg6 & 16;
                    if (arg6 == 0) { block = 4; continue; }
                case 3:
                    arg5 = 0;
                    oA4 = null;
                case 4:
                    arg1 = api.M5.j.a(arg1, arg2, arg3, arg4, arg5);
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object c(Object messageType) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.m6.Result$o.e;
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        messageType = ((api.java.lang.Class) messageType).getName();
                        ((api.java.lang.StringBuilder) o0).append(messageType);
                        messageType = "$Builder";
                        ((api.java.lang.StringBuilder) o0).append(messageType);
                        messageType = ((api.java.lang.StringBuilder) o0).$toString();
                        messageType = api.java.lang.Class.forName(messageType);
                        o0 = "null cannot be cast to non-null type java.lang.Class<B of com.squareup.wire.internal.ReflectionKt.getBuilderType$lambda$0>";
                        api.kotlin.jvm.internal.Intrinsics.d(messageType, o0);
                        messageType = api.m6.Result$o.a(messageType);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    messageType = caughtError;
                    o0 = api.m6.Result$o.e;
                    messageType = api.m6.Result$p.a(messageType);
                    messageType = api.m6.Result$o.a(messageType);
                case 3:
                    i0 = api.m6.Result$o.c(messageType);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    iA0 = 0;
                    messageType = null;
                case 5:
                    messageType = bridge.Runtime.cast(messageType, api.java.lang.Class.class);
                    if (messageType != null) { block = 7; continue; }
                case 6:
                    messageType = api.com.squareup.wire.KotlinConstructorBuilder$h.class;
                case 7:
                    return messageType;
            }
        }
    }

    /** d(Ljava/lang/reflect/Field;)Ljava/util/Set; */
    public static Object d(Object messageField) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.java.lang.reflect.Field) messageField).getDeclaringClass();
        messageField = ((api.java.lang.reflect.Field) messageField).getName();
        o1 = "getName(...)";
        api.kotlin.jvm.internal.Intrinsics.e(messageField, o1);
        messageField = api.M5.d.b(messageField);
        messageField = ((api.java.lang.Class) o0).getDeclaredField(messageField);
        i0 = 1;
        ((api.java.lang.reflect.AccessibleObject) messageField).setAccessible(i0);
        i0 = 0;
        o0 = null;
        messageField = ((api.java.lang.reflect.Field) messageField).get(o0);
        o0 = "null cannot be cast to non-null type kotlin.collections.Set<com.squareup.wire.OneOf.Key<*>>";
        api.kotlin.jvm.internal.Intrinsics.d(messageField, o0);
        messageField = bridge.Runtime.cast(messageField, api.java.util.Set.class);
        return messageField;
    }
}
