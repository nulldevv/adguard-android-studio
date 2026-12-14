package lowered.I2;

/** I2.n */
public final class n {
    /** Lo/a; */
    public Object b;
    /** Lm3/N; */
    public Object c;
    /** Lg5/l; */
    public Object d;

    /** <init>(Lo/a;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "androidPermissionManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.M5.a) self).$init(arg2);
        ((api.I2.n) self).b = arg1;
        ((api.I2.n) self).c = arg3;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.n) self).d = arg1;
        return;
    }

    /** c(LI2/n;)Lo/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.n) arg1).b;
        return arg1;
    }

    /** d(Z)Lm3/H; */
    public static Object d(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        long l2 = 0L;
        o0 = ((api.I2.n) self).c;
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.I2.n$a.$allocate();
        ((api.I2.n$a) o1).$init(self, arg1);
        l2 = 0L;
        oA1 = ((api.m3.P) o0).a(l2, o1);
        return oA1;
    }

    /** e()Lg5/l; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.n) self).d;
        return o0;
    }

    /** f()Lm3/H; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        o0 = ((api.I2.n) self).d(i0);
        return o0;
    }

    /** g()Lm3/H; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = ((api.I2.n) self).d(i0);
        return o0;
    }
}
