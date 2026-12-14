package lowered.M5;

/** M5.i */
public final class i {
    /** Ljava/lang/reflect/Field; */
    public Object b;
    /** Lcom/squareup/wire/o$a; */
    public Object c;
    public boolean d;
    /** Ljava/lang/reflect/Field; */
    public Object e;

    /** <init>(Ljava/lang/reflect/Field;Ljava/lang/Class;Lcom/squareup/wire/o$a;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = "messageField";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "builderType";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.M5.b) self).$init();
        ((api.M5.i) self).b = arg1;
        ((api.M5.i) self).c = arg3;
        ((api.M5.i) self).d = arg4;
        arg1 = ((api.java.lang.reflect.Field) arg1).getName();
        arg1 = ((api.java.lang.Class) arg2).getDeclaredField(arg1);
        arg2 = "getDeclaredField(...)";
        api.kotlin.jvm.internal.p.e(arg1, arg2);
        ((api.M5.i) self).e = arg1;
        return;
    }

    /** a(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.m.class);
        arg1 = ((api.M5.i) self).p(arg1);
        return arg1;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M5.i) self).c;
        o0 = ((api.com.squareup.wire.o$a) o0).b();
        return o0;
    }

    /** d(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.m$a.class);
        arg1 = ((api.M5.i) self).q(arg1);
        return arg1;
    }

    /** e()Lcom/squareup/wire/q; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M5.i) self).r();
        o0 = bridge.Runtime.cast(o0, api.com.squareup.wire.q.class);
        return o0;
    }

    /** f()Lcom/squareup/wire/A$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.squareup.wire.A$a.OPTIONAL;
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M5.i) self).c;
        o0 = ((api.com.squareup.wire.o$a) o0).b();
        return o0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.M5.i) self).c;
        i0 = ((api.com.squareup.wire.o$a) o0).d();
        return i0;
    }

    /** i()Lcom/squareup/wire/q; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.i) self).c;
        o0 = ((api.com.squareup.wire.o$a) o0).a();
        o1 = "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>";
        api.kotlin.jvm.internal.p.d(o0, o1);
        return o0;
    }

    /** j()I */
    public static int j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.M5.i) self).c;
        i0 = ((api.com.squareup.wire.o$a) o0).e();
        return i0;
    }

    /** k()Ljava/lang/String; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M5.i) self).c;
        o0 = ((api.com.squareup.wire.o$a) o0).c();
        return o0;
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M5.i) self).i();
                    o0 = ((api.com.squareup.wire.q) o0).getType();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.A6.a.c(o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = api.com.squareup.wire.m.class;
                    i0 = ((api.java.lang.Class) o1).isAssignableFrom(o0);
                    return i0;
            }
        }
    }

    /** n(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.m$a.class);
        ((api.M5.i) self).s(arg1, arg2);
        return;
    }

    /** o(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.m$a.class);
        ((api.M5.i) self).t(arg1, arg2);
        return;
    }

    /** p(Lcom/squareup/wire/m;)Ljava/lang/Object; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "message";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.M5.i) self).b;
                    arg1 = ((api.java.lang.reflect.Field) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.o.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.M5.i) self).c;
                    arg1 = ((api.com.squareup.wire.o) arg1).a(o0);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** q(Lcom/squareup/wire/m$a;)Ljava/lang/Object; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "builder";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.M5.i) self).e;
                    arg1 = ((api.java.lang.reflect.Field) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.o.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.M5.i) self).c;
                    arg1 = ((api.com.squareup.wire.o) arg1).a(o0);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** r()Ljava/lang/Void; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        o1 = "not a map";
        o1 = ((api.java.lang.Object) o1).$toString();
        ((api.java.lang.IllegalStateException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** s(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V */
    public static void s(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "builder";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.M5.i) self).e;
        o1 = api.com.squareup.wire.o.$allocate();
        o2 = ((api.M5.i) self).c;
        o3 = "null cannot be cast to non-null type com.squareup.wire.OneOf.Key<kotlin.Any>";
        api.kotlin.jvm.internal.p.d(o2, o3);
        api.kotlin.jvm.internal.p.c(arg2);
        ((api.com.squareup.wire.o) o1).$init(o2, arg2);
        ((api.java.lang.reflect.Field) o0).set(arg1, o1);
        return;
    }

    /** t(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V */
    public static void t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "builder";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.M5.i) self).s(arg1, arg2);
        return;
    }
}
