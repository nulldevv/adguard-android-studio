package lowered.B2;

/** B2.b$d */
public final class b$d {
    public String e;
    /** Landroid/app/Activity; */
    public Object i;
    /** Lt7/a; */
    public Object j;
    /** Lt7/a; */
    public Object k;
    /** Lt7/a; */
    public Object l;

    /** <init>(Ljava/lang/String;Landroid/app/Activity;Lt7/a;Lt7/a;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.B2.b$d) self).e = arg1;
        ((api.B2.b$d) self).i = arg2;
        ((api.B2.b$d) self).j = arg3;
        ((api.B2.b$d) self).k = arg4;
        ((api.B2.b$d) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lt7/a;Ly4/b;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.B2.b$d.e(arg1, arg2);
        return;
    }

    /** b(Lt7/a;Ly4/b;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.B2.b$d.d(arg1, arg2);
        return;
    }

    /** d(Lt7/a;Ly4/b;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$onShow";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "it";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.t7.a) arg1).invoke();
        return;
    }

    /** e(Lt7/a;Ly4/b;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$onDismissAction";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "it";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.t7.a) arg1).invoke();
        return;
    }

    /** c(LC4/b;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = "$this$defaultDialog";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = api.e.g.T;
        i1 = 0;
        o1 = null;
        i2 = 2;
        api.C4.b.E(arg1, i0, o1, i2, o1);
        o0 = ((api.C4.a) arg1).v();
        i1 = api.e.l.ov;
        ((api.i5.d) o0).h(i1);
        o0 = ((api.C4.a) arg1).o();
        o1 = api.B2.b$d$a.$allocate();
        o2 = ((api.B2.b$d) self).e;
        ((api.B2.b$d$a) o1).$init(o2);
        ((api.C4.f) o0).i(o1);
        o0 = api.B2.b$d$b.$allocate();
        o1 = ((api.B2.b$d) self).i;
        o2 = ((api.B2.b$d) self).j;
        ((api.B2.b$d$b) o0).$init(o1, o2);
        ((api.C4.b) arg1).A(o0);
        o0 = ((api.B2.b$d) self).k;
        o1 = api.B2.e.$allocate();
        ((api.B2.e) o1).$init(o0);
        ((api.C4.a) arg1).x(o1);
        o0 = ((api.B2.b$d) self).l;
        o1 = api.B2.f.$allocate();
        ((api.B2.f) o1).$init(o0);
        ((api.C4.a) arg1).w(o1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.b.class);
        ((api.B2.b$d) self).c(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
