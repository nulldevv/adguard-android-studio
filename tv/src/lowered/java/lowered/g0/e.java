package lowered.g0;

/** g0.e */
public final class e {
    /** Lg0/e$a; */
    public static Object n;
    /** LF2/n; */
    public static Object o;
    /** Landroid/content/Context; */
    public Object h;
    /** Lo3/a; */
    public Object i;
    /** La3/c; */
    public Object j;
    /** Lp2/M; */
    public Object k;
    /** La3/a; */
    public Object l;
    /** La3/a; */
    public Object m;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.g0.e$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.g0.e$a) o0).$init(o1);
        api.g0.e.n = o0;
        o0 = api.F2.q.a;
        o1 = api.g0.e.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.g0.e.o = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lo3/a;Lu3/b;La3/c;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i1 = 0;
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
        o0 = api.u1.k.$allocate();
        ((api.u1.k) o0).$init();
        arg3 = ((api.u3.b) arg3).a(arg2);
        i1 = 87;
        ((api.g0.g) self).$init(i1, o0, arg3);
        ((api.g0.e) self).h = arg1;
        ((api.g0.e) self).i = arg2;
        ((api.g0.e) self).j = arg4;
        ((api.g0.e) self).k = arg5;
        arg1 = api.e3.a.$allocate();
        arg2 = api.g0.e$b.e;
        ((api.e3.a) arg1).$init(arg2);
        ((api.g0.e) self).l = arg1;
        arg1 = api.e3.a.$allocate();
        arg2 = api.g0.e$c.e;
        ((api.e3.a) arg1).$init(arg2);
        ((api.g0.e) self).m = arg1;
        return;
    }
}
