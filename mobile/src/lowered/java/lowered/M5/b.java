package lowered.M5;

/** M5.b */
public abstract class b {
    /** Lm3/L; */
    public Object b;
    /** LY4/a; */
    public Object c;
    /** Lf5/a; */
    public Object d;

    /** d()LM5/b$a; */
    public abstract Object d();

    /** <init>(LJ3/t;Ljava/lang/String;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "vmPrefixName";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg2);
        o1 = "-view-model";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        o0 = ((api.m3.N) arg3).b(o0);
        ((api.M5.b) self).$init(arg1, o0, arg2, arg3);
        return;
    }

    /** <init>(LJ3/t;Lm3/L;Ljava/lang/String;Lm3/N;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.u3.a.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "data-model-calculate-";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg3);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = ((api.m3.N) arg4).b(o1);
        ((api.u3.a) o0).$init(arg3, o1);
        arg3 = api.Y4.a.$allocate();
        arg4 = ((api.m3.N) arg4).a();
        ((api.Y4.a) arg3).$init(arg4);
        ((api.M5.b) self).$init$2(arg1, arg2, o0, arg3);
        return;
    }

    /** <init>(LJ3/t;Lm3/L;Lu3/a;LY4/a;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.M5.a) self).$init(arg1);
        ((api.M5.b) self).b = arg2;
        ((api.M5.b) self).c = arg4;
        arg1 = api.x3.i.a(arg3, arg4);
        ((api.M5.b) self).d = arg1;
        return;
    }

    /** c(LM5/b$a;)LM5/b$a; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.M5.b) self).d();
        ((api.M5.b) self).e(arg1, o0);
        return o0;
    }

    /** e(LM5/b$a;LM5/b$a;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = "configuration";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        return;
    }

    /** f()LY4/a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M5.b) self).c;
        return o0;
    }

    /** g()Lf5/a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M5.b) self).d;
        return o0;
    }

    /** h()Lm3/L; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M5.b) self).b;
        return o0;
    }

    /** i(LB3/b;Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "observer";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.M5.b) self).c;
        ((api.Y4.a) o0).c(arg1, arg2);
        return;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.b) self).b;
        o1 = api.M5.b$b.$allocate();
        ((api.M5.b$b) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
