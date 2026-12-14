package lowered.h;

/** h.b */
public final class b {
    /** Lh/b$a; */
    public static Object g;
    /** LC3/n; */
    public static Object h;
    /** Lp/a; */
    public Object a;
    /** LT0/g; */
    public Object b;
    /** Lc1/n; */
    public Object c;
    /** LG/n; */
    public Object d;
    /** LG0/c; */
    public Object e;
    /** Lm3/L; */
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
        o0 = api.C3.q.a;
        o1 = api.h.b.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.h.b.h = o0;
        return;
    }

    /** <init>(Lp/a;LT0/g;Lc1/n;LG/n;LG0/c;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        o0 = "batteryManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "protectionManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "filteringLogManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "notificationManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        ((api.java.lang.Object) self).$init();
        ((api.h.b) self).a = arg1;
        ((api.h.b) self).b = arg2;
        ((api.h.b) self).c = arg3;
        ((api.h.b) self).d = arg4;
        ((api.h.b) self).e = arg5;
        arg1 = "application-exit";
        arg1 = ((api.m3.N) arg6).b(arg1);
        ((api.h.b) self).f = arg1;
        return;
    }

    /** b(Lh/b;)Lp/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.h.b) arg1).a;
        return arg1;
    }

    /** c(Lh/b;)LG/n; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.h.b) arg1).d;
        return arg1;
    }

    /** d()LC3/n; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.h.b.h;
        return o0;
    }

    /** e(Lh/b;)LG0/c; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.h.b) arg1).e;
        return arg1;
    }

    /** f(Lh/b;)LT0/g; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.h.b) arg1).b;
        return arg1;
    }

    /** g(Lh/b;)Lc1/n; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.h.b) arg1).c;
        return arg1;
    }

    /** a(Landroid/content/Context;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.h.b) self).f;
        o1 = api.h.b$b.$allocate();
        ((api.h.b$b) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
