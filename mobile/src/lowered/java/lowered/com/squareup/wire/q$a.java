package lowered.com.squareup.wire;

/** com.squareup.wire.q$a */
public final class q$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.squareup.wire.q$a) self).$init();
        return;
    }

    /** a(Lcom/squareup/wire/m;)Lcom/squareup/wire/q; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "message";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        arg1 = ((api.com.squareup.wire.q$a) self).b(arg1);
        return arg1;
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
                    api.kotlin.jvm.internal.p.g(arg1, o2);
                case 1:
                    try {
                        o2 = "ADAPTER";
                        o2 = ((api.java.lang.Class) arg1).getField(o2);
                        i3 = 0;
                        o3 = null;
                        o2 = ((api.java.lang.reflect.Field) o2).get(o3);
                        o3 = "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<M of com.squareup.wire.ProtoAdapter.Companion.get>";
                        api.kotlin.jvm.internal.p.e(o2, o3);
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
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "adapterString";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.com.squareup.wire.q.class;
        o0 = ((api.java.lang.Class) o0).getClassLoader();
        arg1 = ((api.com.squareup.wire.q$a) self).d(arg1, o0);
        return arg1;
    }

    /** d(Ljava/lang/String;Ljava/lang/ClassLoader;)Lcom/squareup/wire/q; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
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
                    api.kotlin.jvm.internal.p.g(arg1, o2);
                    i7 = 6;
                    i8 = 0;
                    o8 = null;
                    i4 = 35;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = arg1;
                case 1:
                    try {
                        i2 = api.N8.o.b0(o3, i4, i5, i6, i7, o8);
                        i3 = 0;
                        o3 = null;
                        o3 = ((api.java.lang.String) arg1).substring(i3, i2);
                        api.kotlin.jvm.internal.p.f(o3, o0);
                        i4 = 1;
                        i2 = i2 + i4;
                        o2 = ((api.java.lang.String) arg1).substring(i2);
                        api.kotlin.jvm.internal.p.f(o2, o0);
                        arg2 = api.java.lang.Class.forName(o3, i4, arg2);
                        arg2 = ((api.java.lang.Class) arg2).getField(o2);
                        i0 = 0;
                        o0 = null;
                        arg2 = ((api.java.lang.reflect.Field) arg2).get(o0);
                        o0 = "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>";
                        api.kotlin.jvm.internal.p.e(arg2, o0);
                        arg2 = bridge.Runtime.cast(arg2, api.com.squareup.wire.q.class);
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
                    return arg2;
                case 3:
                    arg2 = caughtError;
                    block = 6; continue;
                case 4:
                    arg2 = caughtError;
                    block = 7; continue;
                case 5:
                    arg2 = caughtError;
                    block = 8; continue;
                case 6:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1, arg2);
                    throw (Throwable) o0;
                case 7:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1, arg2);
                    throw (Throwable) o0;
                case 8:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1, arg2);
                    throw (Throwable) o0;
            }
        }
    }

    /** e(Ljava/lang/Class;)Lcom/squareup/wire/c; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.com.squareup.wire.x.$allocate();
        ((api.com.squareup.wire.x) o0).$init(arg1);
        return o0;
    }

    /** f(Lcom/squareup/wire/q;Lcom/squareup/wire/q;)Lcom/squareup/wire/q; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "keyAdapter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "valueAdapter";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.com.squareup.wire.l.$allocate();
        ((api.com.squareup.wire.l) o0).$init(arg1, arg2);
        return o0;
    }

    /** g(Ljava/lang/Class;)Lcom/squareup/wire/q; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "type";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o3 = api.com.squareup.wire.y.PROTO_2;
        i6 = 24;
        i7 = 0;
        o7 = null;
        i2 = 0;
        o2 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o1 = arg1;
        arg1 = api.E6.j.b(o1, o2, o3, o4, i5, i6, o7);
        return arg1;
    }

    /** h(Ljava/lang/Class;Ljava/lang/String;)Lcom/squareup/wire/q; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "type";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "typeUrl";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o3 = api.com.squareup.wire.y.PROTO_2;
        i6 = 24;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o1 = arg1;
        o2 = arg2;
        arg1 = api.E6.j.b(o1, o2, o3, o4, i5, i6, o7);
        return arg1;
    }

    /** i(Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;)Lcom/squareup/wire/q; */
    public static Object i(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "type";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "typeUrl";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "syntax";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        i6 = 24;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        arg1 = api.E6.j.b(o1, o2, o3, o4, i5, i6, o7);
        return arg1;
    }

    /** j(Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/ClassLoader;)Lcom/squareup/wire/q; */
    public static Object j(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i5 = 0, i6 = 0, i7 = 0;
        o0 = "type";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "typeUrl";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "syntax";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        i6 = 16;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        arg1 = api.E6.j.b(o1, o2, o3, o4, i5, i6, o7);
        return arg1;
    }
}
