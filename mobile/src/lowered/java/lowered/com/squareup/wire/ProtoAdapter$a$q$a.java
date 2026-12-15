package lowered.com.squareup.wire;

/** ProtoAdapter.kt (com.squareup.wire.q$a) */
public final class ProtoAdapter$a$q$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.squareup.wire.ProtoAdapter$a$q$a) self).$init();
        return;
    }

    /** a(Lcom/squareup/wire/m;)Lcom/squareup/wire/q; */
    public static Object a(Object self, Object message) throws Throwable {
        Object o0 = null;
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.g(message, o0);
        message = ((api.java.lang.Object) message).$getClass();
        message = ((api.com.squareup.wire.ProtoAdapter$a$q$a) self).b(message);
        return message;
    }

    /** b(Ljava/lang/Class;)Lcom/squareup/wire/q; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "#ADAPTER";
                    o1 = "failed to access ";
                    o2 = "type";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o2);
                case 1:
                    try {
                        o2 = "ADAPTER";
                        o2 = ((api.java.lang.Class) arg1).getField(o2);
                        i3 = 0;
                        o3 = null;
                        o2 = ((api.java.lang.reflect.Field) o2).get(o3);
                        o3 = "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<M of com.squareup.wire.ProtoAdapter.Companion.get>";
                        api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                        o2 = bridge.Runtime.cast(o2, api.com.squareup.wire.q.class);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o2;
                case 3:
                    o2 = caughtError;
                    block = 5; continue;
                case 4:
                    o2 = caughtError;
                    block = 6; continue;
                case 5:
                    o3 = api.java.lang.IllegalArgumentException.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o4).append(arg1);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.lang.IllegalArgumentException) o3).$init(arg1, o2);
                    throw (Throwable) o3;
                case 6:
                    o3 = api.java.lang.IllegalArgumentException.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o4).append(arg1);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.lang.IllegalArgumentException) o3).$init(arg1, o2);
                    throw (Throwable) o3;
            }
        }
    }

    /** c(Ljava/lang/String;)Lcom/squareup/wire/q; */
    public static Object c(Object self, Object adapterString) throws Throwable {
        Object o0 = null;
        o0 = "adapterString";
        api.kotlin.jvm.internal.Intrinsics.g(adapterString, o0);
        o0 = api.com.squareup.wire.q.class;
        o0 = ((api.java.lang.Class) o0).getClassLoader();
        adapterString = ((api.com.squareup.wire.ProtoAdapter$a$q$a) self).d(adapterString, o0);
        return adapterString;
    }

    /** d(Ljava/lang/String;Ljava/lang/ClassLoader;)Lcom/squareup/wire/q; */
    public static Object d(Object self, Object adapterString, Object classLoader) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "substring(...)";
                    o1 = "failed to access ";
                    o2 = "adapterString";
                    api.kotlin.jvm.internal.Intrinsics.g(adapterString, o2);
                    i7 = 6;
                    i8 = 0;
                    o8 = null;
                    i4 = 35;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = adapterString;
                case 1:
                    try {
                        i2 = api.N8.o.b0(o3, i4, i5, i6, i7, o8);
                        i3 = 0;
                        o3 = null;
                        o3 = ((api.java.lang.String) adapterString).substring(i3, i2);
                        api.kotlin.jvm.internal.Intrinsics.f(o3, o0);
                        i4 = 1;
                        i2 = i2 + i4;
                        o2 = ((api.java.lang.String) adapterString).substring(i2);
                        api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
                        classLoader = api.java.lang.Class.forName(o3, i4, classLoader);
                        classLoader = ((api.java.lang.Class) classLoader).getField(o2);
                        i0 = 0;
                        o0 = null;
                        classLoader = ((api.java.lang.reflect.Field) classLoader).get(o0);
                        o0 = "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>";
                        api.kotlin.jvm.internal.Intrinsics.e(classLoader, o0);
                        classLoader = bridge.Runtime.cast(classLoader, api.com.squareup.wire.q.class);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return classLoader;
                case 3:
                    classLoader = caughtError;
                    block = 6; continue;
                case 4:
                    classLoader = caughtError;
                    block = 7; continue;
                case 5:
                    classLoader = caughtError;
                    block = 8; continue;
                case 6:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(adapterString);
                    adapterString = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(adapterString, classLoader);
                    throw (Throwable) o0;
                case 7:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(adapterString);
                    adapterString = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(adapterString, classLoader);
                    throw (Throwable) o0;
                case 8:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(adapterString);
                    adapterString = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(adapterString, classLoader);
                    throw (Throwable) o0;
            }
        }
    }

    /** e(Ljava/lang/Class;)Lcom/squareup/wire/c; */
    public static Object e(Object self, Object type) throws Throwable {
        Object o0 = null;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(type, o0);
        o0 = api.com.squareup.wire.RuntimeEnumAdapter.$allocate();
        ((api.com.squareup.wire.RuntimeEnumAdapter) o0).$init(type);
        return o0;
    }

    /** f(Lcom/squareup/wire/q;Lcom/squareup/wire/q;)Lcom/squareup/wire/q; */
    public static Object f(Object self, Object keyAdapter, Object valueAdapter) throws Throwable {
        Object o0 = null;
        o0 = "keyAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(keyAdapter, o0);
        o0 = "valueAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(valueAdapter, o0);
        o0 = api.com.squareup.wire.l.$allocate();
        ((api.com.squareup.wire.l) o0).$init(keyAdapter, valueAdapter);
        return o0;
    }

    /** g(Ljava/lang/Class;)Lcom/squareup/wire/q; */
    public static Object g(Object self, Object type) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(type, o0);
        o3 = api.com.squareup.wire.Syntax.PROTO_2;
        i6 = 24;
        i7 = 0;
        o7 = null;
        i2 = 0;
        o2 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o1 = type;
        type = api.E6.j.b(o1, o2, o3, o4, i5, i6, o7);
        return type;
    }

    /** h(Ljava/lang/Class;Ljava/lang/String;)Lcom/squareup/wire/q; */
    public static Object h(Object self, Object type, Object typeUrl) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(type, o0);
        o0 = "typeUrl";
        api.kotlin.jvm.internal.Intrinsics.g(typeUrl, o0);
        o3 = api.com.squareup.wire.Syntax.PROTO_2;
        i6 = 24;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o1 = type;
        o2 = typeUrl;
        type = api.E6.j.b(o1, o2, o3, o4, i5, i6, o7);
        return type;
    }

    /** i(Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;)Lcom/squareup/wire/q; */
    public static Object i(Object self, Object type, Object typeUrl, Object syntax) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(type, o0);
        o0 = "typeUrl";
        api.kotlin.jvm.internal.Intrinsics.g(typeUrl, o0);
        o0 = "syntax";
        api.kotlin.jvm.internal.Intrinsics.g(syntax, o0);
        i6 = 24;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o1 = type;
        o2 = typeUrl;
        o3 = syntax;
        type = api.E6.j.b(o1, o2, o3, o4, i5, i6, o7);
        return type;
    }

    /** j(Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/ClassLoader;)Lcom/squareup/wire/q; */
    public static Object j(Object self, Object type, Object typeUrl, Object syntax, Object classLoader) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i5 = 0, i6 = 0, i7 = 0;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(type, o0);
        o0 = "typeUrl";
        api.kotlin.jvm.internal.Intrinsics.g(typeUrl, o0);
        o0 = "syntax";
        api.kotlin.jvm.internal.Intrinsics.g(syntax, o0);
        i6 = 16;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        o1 = type;
        o2 = typeUrl;
        o3 = syntax;
        o4 = classLoader;
        type = api.E6.j.b(o1, o2, o3, o4, i5, i6, o7);
        return type;
    }
}
