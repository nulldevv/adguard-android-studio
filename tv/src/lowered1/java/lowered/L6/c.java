package lowered.L6;

/** L6.c */
public final class c {
    /** LL6/a; */
    public static Object a;
    /** LL6/a; */
    public static Object b;
    /** LL6/a; */
    public static Object c;
    /** LL6/a; */
    public static Object d;
    /** LL6/a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.L6.c$d.e;
        o0 = api.L6.b.a(o0);
        api.L6.c.a = o0;
        o0 = api.L6.c$e.e;
        o0 = api.L6.b.a(o0);
        api.L6.c.b = o0;
        o0 = api.L6.c$a.e;
        o0 = api.L6.b.a(o0);
        api.L6.c.c = o0;
        o0 = api.L6.c$c.e;
        o0 = api.L6.b.a(o0);
        api.L6.c.d = o0;
        o0 = api.L6.c$b.e;
        o0 = api.L6.b.a(o0);
        api.L6.c.e = o0;
        return;
    }

    /** a(Ljava/lang/Class;)LL6/k; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "jClass";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.L6.c.a;
        arg1 = ((api.L6.a) o0).a(arg1);
        o0 = "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>";
        api.kotlin.jvm.internal.p.d(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.L6.k.class);
        return arg1;
    }

    /** b(Ljava/lang/Class;)LI6/e; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "jClass";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.L6.c.b;
        arg1 = ((api.L6.a) o0).a(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.I6.e.class);
        return arg1;
    }
}
