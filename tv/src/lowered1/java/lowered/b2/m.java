package lowered.b2;

/** b2.m */
public final class m {
    /** Ln/a; */
    public Object a;
    /** LW0/d; */
    public Object b;
    /** LE/l; */
    public Object c;
    /** Lp2/K; */
    public Object d;

    /** <init>(Ln/a;LW0/d;LE/l;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "batteryManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "filteringLogManager";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.m) self).a = arg1;
        ((api.b2.m) self).b = arg2;
        ((api.b2.m) self).c = arg3;
        arg1 = "tv-clear-statistics-dialog-view-model";
        arg1 = ((api.p2.M) arg4).b(arg1);
        ((api.b2.m) self).d = arg1;
        return;
    }

    /** a(Lb2/m;)Ln/a; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.b2.m) arg1).a;
        return arg1;
    }

    /** b(Lb2/m;)LE/l; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.b2.m) arg1).c;
        return arg1;
    }

    /** c(Lb2/m;)LW0/d; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.b2.m) arg1).b;
        return arg1;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.m) self).d;
        o1 = api.b2.m$a.$allocate();
        ((api.b2.m$a) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }
}
