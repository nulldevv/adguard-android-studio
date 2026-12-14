package lowered.g0;

/** g0.c */
public final class c {
    /** Lg0/c$a; */
    public static Object o;
    /** LF2/n; */
    public static Object p;
    /** Landroid/content/Context; */
    public Object h;
    /** Lo3/a; */
    public Object i;
    /** Lu3/b; */
    public Object j;
    /** La3/c; */
    public Object k;
    /** Lp2/M; */
    public Object l;
    /** La3/a; */
    public Object m;
    /** La3/a; */
    public Object n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.g0.c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.g0.c$a) o0).$init(o1);
        api.g0.c.o = o0;
        o0 = api.F2.q.a;
        o1 = api.g0.c.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.g0.c.p = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lo3/a;Lu3/b;La3/c;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "zipperFactory";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = api.u1.c.$allocate();
        ((api.u1.c) o0).$init();
        o1 = ((api.u3.b) arg3).a(arg2);
        i2 = 85;
        ((api.g0.g) self).$init(i2, o0, o1);
        ((api.g0.c) self).h = arg1;
        ((api.g0.c) self).i = arg2;
        ((api.g0.c) self).j = arg3;
        ((api.g0.c) self).k = arg4;
        ((api.g0.c) self).l = arg5;
        arg1 = api.e3.a.$allocate();
        arg2 = api.g0.c$b.e;
        ((api.e3.a) arg1).$init(arg2);
        ((api.g0.c) self).m = arg1;
        arg1 = api.e3.a.$allocate();
        arg2 = api.g0.c$c.e;
        ((api.e3.a) arg1).$init(arg2);
        ((api.g0.c) self).n = arg1;
        return;
    }
}
