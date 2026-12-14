package lowered.D7;

/** D7.c */
public final class c {
    /** LD7/a; */
    public static Object a;
    /** LD7/a; */
    public static Object b;
    /** LD7/a; */
    public static Object c;
    /** LD7/a; */
    public static Object d;
    /** LD7/a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.D7.c$d.e;
        o0 = api.D7.b.a(o0);
        api.D7.c.a = o0;
        o0 = api.D7.c$e.e;
        o0 = api.D7.b.a(o0);
        api.D7.c.b = o0;
        o0 = api.D7.c$a.e;
        o0 = api.D7.b.a(o0);
        api.D7.c.c = o0;
        o0 = api.D7.c$c.e;
        o0 = api.D7.b.a(o0);
        api.D7.c.d = o0;
        o0 = api.D7.c$b.e;
        o0 = api.D7.b.a(o0);
        api.D7.c.e = o0;
        return;
    }

    /** a(Ljava/lang/Class;)LD7/k; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "jClass";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.D7.c.a;
        arg1 = ((api.D7.a) o0).a(arg1);
        o0 = "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.D7.k.class);
        return arg1;
    }

    /** b(Ljava/lang/Class;)LA7/e; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "jClass";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.D7.c.b;
        arg1 = ((api.D7.a) o0).a(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.A7.e.class);
        return arg1;
    }
}
