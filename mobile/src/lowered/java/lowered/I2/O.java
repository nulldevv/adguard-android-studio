package lowered.I2;

/** I2.O */
public final class O {
    /** Landroid/content/Context; */
    public Object b;
    /** Lo/a; */
    public Object c;
    /** LJ3/t; */
    public Object d;
    /** Lm3/e; */
    public Object e;
    /** Lm3/N; */
    public Object f;
    /** Lg5/l; */
    public Object g;

    /** <init>(Landroid/content/Context;Lo/a;LJ3/t;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "androidPermissionManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        ((api.M5.a) self).$init(arg3);
        ((api.I2.O) self).b = arg1;
        ((api.I2.O) self).c = arg2;
        ((api.I2.O) self).d = arg3;
        ((api.I2.O) self).e = arg4;
        ((api.I2.O) self).f = arg5;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.O) self).g = arg1;
        return;
    }

    /** c(LI2/O;)Lm3/e; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.O) arg1).e;
        return arg1;
    }

    /** d(LI2/O;)Lm3/N; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.O) arg1).f;
        return arg1;
    }

    /** f(LI2/O;JILjava/lang/Object;)Lm3/H; */
    public static Object f(Object arg1, long arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0L;
                case 2:
                    arg1 = ((api.I2.O) arg1).e(arg2);
                    return arg1;
            }
        }
    }

    /** e(J)Lm3/H; */
    public static Object e(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.I2.O) self).f;
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.I2.O$c.$allocate();
        ((api.I2.O$c) o1).$init(self);
        oA1 = ((api.m3.P) o0).a(arg1, o1);
        return oA1;
    }

    /** g()Lo/a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.O) self).c;
        return o0;
    }

    /** h()Lg5/l; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.O) self).g;
        return o0;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.O) self).g;
        o1 = api.I2.O$b$f.a;
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }
}
