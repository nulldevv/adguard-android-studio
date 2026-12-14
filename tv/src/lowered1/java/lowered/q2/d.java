package lowered.q2;

/** q2.d */
public final class d {
    /** Lq2/d$b; */
    public static Object d;
    /** LF2/n; */
    public static Object e;
    /** Lm2/a; */
    public Object a;
    /** Lq2/b; */
    public Object b;
    /** Lkotlin/jvm/functions/Function1; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.q2.d$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.q2.d$b) o0).$init(o1);
        api.q2.d.d = o0;
        o0 = api.F2.q.a;
        o1 = api.q2.d.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.q2.d.e = o0;
        return;
    }

    /** <init>(Lm2/a;Lq2/a;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "data";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "busType";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = api.q2.b.$allocate();
        ((api.q2.b) o0).$init(arg2);
        ((api.q2.d) self).$init$2(arg1, o0, arg3);
        return;
    }

    /** <init>(Lm2/a;Lq2/b;Lp2/M;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "data";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "busWrapper";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.q2.d) self).a = arg1;
        ((api.q2.d) self).b = arg2;
        arg1 = api.q2.d$a.$allocate();
        ((api.q2.d$a) arg1).$init(arg3);
        ((api.q2.d) self).c = arg1;
        return;
    }

    /** a()LF2/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.q2.d.e;
        return o0;
    }

    /** f()LF2/n; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.q2.d.d;
        o0 = ((api.q2.d$b) o0).a();
        return o0;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.q2.d) self).b;
        o0 = ((api.q2.b) o0).b();
        o1 = api.p2.i.b();
        ((api.X5.f) o0).c(o1);
        o0 = ((api.q2.d) self).b;
        o1 = api.q2.e.Finished;
        ((api.q2.b) o0).g(o1);
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q2.d) self).a;
        ((api.m2.a) o0).b();
        ((api.q2.d) self).b();
        return;
    }

    /** d()Lq2/b; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q2.d) self).b;
        return o0;
    }

    /** e()Lm2/a; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q2.d) self).a;
        return o0;
    }

    /** g(Ljava/lang/Object;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "data";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.q2.d) self).b;
        o0 = ((api.q2.b) o0).b();
        ((api.X5.f) o0).c(arg1);
        return;
    }

    /** h(Lkotlin/jvm/functions/Function1;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "processLambda";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.q2.d) self).c;
        o1 = api.q2.d$c.$allocate();
        ((api.q2.d$c) o1).$init(self, arg1);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }
}
