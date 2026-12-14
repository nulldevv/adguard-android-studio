package lowered.h;

/** h.b */
public final class b {
    /** Lh/b$a; */
    public static Object g;
    /** LF2/n; */
    public static Object h;
    /** Ln/a; */
    public Object a;
    /** LN0/g; */
    public Object b;
    /** LW0/d; */
    public Object c;
    /** LE/l; */
    public Object d;
    /** LB0/c; */
    public Object e;
    /** Lp2/K; */
    public Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.h.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.h.b$a) o0).$init(o1);
        api.h.b.g = o0;
        o0 = api.F2.q.a;
        o1 = api.h.b.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.h.b.h = o0;
        return;
    }

    /** <init>(Ln/a;LN0/g;LW0/d;LE/l;LB0/c;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        o0 = "batteryManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "protectionManager";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "filteringLogManager";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "notificationManager";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        ((api.java.lang.Object) self).$init();
        ((api.h.b) self).a = arg1;
        ((api.h.b) self).b = arg2;
        ((api.h.b) self).c = arg3;
        ((api.h.b) self).d = arg4;
        ((api.h.b) self).e = arg5;
        arg1 = "application-exit";
        arg1 = ((api.p2.M) arg6).b(arg1);
        ((api.h.b) self).f = arg1;
        return;
    }

    /** b(Lh/b;)Ln/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.h.b) arg1).a;
        return arg1;
    }

    /** c(Lh/b;)LE/l; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.h.b) arg1).d;
        return arg1;
    }

    /** d()LF2/n; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.h.b.h;
        return o0;
    }

    /** e(Lh/b;)LB0/c; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.h.b) arg1).e;
        return arg1;
    }

    /** f(Lh/b;)LN0/g; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.h.b) arg1).b;
        return arg1;
    }

    /** g(Lh/b;)LW0/d; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.h.b) arg1).c;
        return arg1;
    }

    /** a(Landroid/content/Context;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.h.b) self).f;
        o1 = api.h.b$b.$allocate();
        ((api.h.b$b) o1).$init(self, arg1);
        ((api.p2.O) o0).a(o1);
        return;
    }
}
