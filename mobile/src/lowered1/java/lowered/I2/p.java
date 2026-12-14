package lowered.I2;

/** I2.p */
public final class p {
    /** Lo2/m; */
    public Object b;

    /** <init>(LJ3/t;Lm3/e;Lo2/l;Ljava/lang/String;Lo2/G0;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "store";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "threadName";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "catalog";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o6 = api.I2.p$a.$allocate();
        ((api.I2.p$a) o6).$init(arg5, arg3);
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        o7 = arg6;
        ((api.I2.p) o1).$init(o2, o3, o4, o5, o6, o7);
        return;
    }

    /** <init>(LJ3/t;Lm3/e;Lo2/l;Ljava/lang/String;Lt7/a;Lm3/N;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "store";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "threadName";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "seed";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        ((api.M5.a) self).$init(arg1);
        arg1 = api.o2.m.$allocate();
        o6 = api.I2.p$b.$allocate();
        ((api.I2.p$b) o6).$init(self);
        o1 = arg1;
        o2 = arg2;
        o3 = arg4;
        o4 = arg3;
        o5 = arg5;
        o7 = arg6;
        ((api.o2.m) o1).$init(o2, o3, o4, o5, o6, o7);
        ((api.I2.p) self).b = arg1;
        return;
    }

    /** c()Lg5/l; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.p) self).b;
        o0 = ((api.o2.m) o0).r();
        return o0;
    }

    /** d()Lo2/m; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.p) self).b;
        return o0;
    }

    /** e(Lo2/n;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "updated";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        return;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.p) self).b;
        ((api.o2.m) o0).w();
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.p) self).b;
        ((api.o2.m) o0).o();
        ((api.M5.c) self).$parent$onCleared();
        return;
    }
}
