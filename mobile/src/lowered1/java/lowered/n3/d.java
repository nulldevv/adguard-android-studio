package lowered.n3;

/** n3.d */
public final class d {
    /** Ln3/d$b; */
    public static Object d;
    /** LC3/n; */
    public static Object e;
    /** Lj3/a; */
    public Object a;
    /** Ln3/b; */
    public Object b;
    /** Lkotlin/jvm/functions/Function1; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.n3.d$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.n3.d$b) o0).$init(o1);
        api.n3.d.d = o0;
        o0 = api.C3.q.a;
        o1 = api.n3.d.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.n3.d.e = o0;
        return;
    }

    /** <init>(Lj3/a;Ln3/a;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "data";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "busType";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = api.n3.b.$allocate();
        ((api.n3.b) o0).$init(arg2);
        ((api.n3.d) self).$init$2(arg1, o0, arg3);
        return;
    }

    /** <init>(Lj3/a;Ln3/b;Lm3/N;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "data";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "busWrapper";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.n3.d) self).a = arg1;
        ((api.n3.d) self).b = arg2;
        arg1 = api.n3.d$a.$allocate();
        ((api.n3.d$a) arg1).$init(arg3);
        ((api.n3.d) self).c = arg1;
        return;
    }

    /** a()LC3/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.n3.d.e;
        return o0;
    }

    /** f()LC3/n; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.n3.d.d;
        o0 = ((api.n3.d$b) o0).a();
        return o0;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.n3.d) self).b;
        o0 = ((api.n3.b) o0).b();
        o1 = api.m3.j.b();
        ((api.P6.f) o0).c(o1);
        o0 = ((api.n3.d) self).b;
        o1 = api.n3.e.Finished;
        ((api.n3.b) o0).g(o1);
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n3.d) self).a;
        ((api.j3.a) o0).b();
        ((api.n3.d) self).b();
        return;
    }

    /** d()Ln3/b; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n3.d) self).b;
        return o0;
    }

    /** e()Lj3/a; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n3.d) self).a;
        return o0;
    }

    /** g(Ljava/lang/Object;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "data";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.n3.d) self).b;
        o0 = ((api.n3.b) o0).b();
        ((api.P6.f) o0).c(arg1);
        return;
    }

    /** h(Lkotlin/jvm/functions/Function1;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "processLambda";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.n3.d) self).c;
        o1 = api.n3.d$c.$allocate();
        ((api.n3.d$c) o1).$init(self, arg1);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }
}
