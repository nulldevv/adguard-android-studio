package lowered.W3;

/** CommonRespawnConfigurator.kt (W3.c) */
public abstract class CommonRespawnConfigurator {
    public String name;
    /** Lv3/g; */
    public Object requisite;
    /** Lm3/N; */
    public Object threading;
    public String _bootScopeName;

    /** g(Lv3/e;Lv3/g;)LJ3/s; */
    public abstract Object g(Object bundle, Object requisite);

    /** h(Lv3/e;Lv3/g;)LJ3/v; */
    public abstract Object h(Object bundle, Object requisite);

    /** i(Lv3/e;Lv3/g;)LJ3/x; */
    public abstract Object i(Object bundle, Object requisite);

    /** j(Lv3/e;Lv3/g;)Ll4/c; */
    public abstract Object j(Object bundle, Object requisite);

    /** k()LC3/f; */
    public abstract Object k();

    /** l(Lv3/e;Lv3/g;)Lm4/a; */
    public abstract Object l(Object bundle, Object requisite);

    /** m()LF5/d; */
    public abstract Object m();

    /** n(Lv3/e;Lv3/g;)Lp4/a; */
    public abstract Object n(Object bundle, Object requisite);

    /** o(Lv3/e;Lv3/g;)Ln4/g; */
    public abstract Object o(Object bundle, Object requisite);

    /** p(Lv3/e;Lv3/g;)Ln4/h; */
    public abstract Object p(Object bundle, Object requisite);

    /** q(Lv3/e;Lv3/g;)Ln4/j; */
    public abstract Object q(Object bundle, Object requisite);

    /** r(Lv3/e;Lv3/g;)Lo4/b; */
    public abstract Object r(Object bundle, Object requisite);

    /** s(Lv3/e;Lv3/g;)Lp4/d; */
    public abstract Object s(Object bundle, Object requisite);

    /** t(Lv3/e;Lv3/g;)Lq4/a; */
    public abstract Object t(Object bundle, Object requisite);

    /** w()V */
    public abstract void w();

    /** <init>(Ljava/lang/String;Lv3/g;Lm3/N;)V */
    public static void initialize(Object self, Object name, Object requisite, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.g(requisite, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.W3.CommonRespawnConfigurator) self).name = name;
        ((api.W3.CommonRespawnConfigurator) self).requisite = requisite;
        ((api.W3.CommonRespawnConfigurator) self).threading = threading;
        api.l3.KitLogging.a();
        name = "boot";
        ((api.W3.CommonRespawnConfigurator) self)._bootScopeName = name;
        return;
    }

    /** f(LW3/c;)Lm3/N; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.W3.CommonRespawnConfigurator) arg1).threading;
        return arg1;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        return;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = api.v3.d.a;
                    o1 = ((api.W3.CommonRespawnConfigurator) self).getRequisite();
                    o4 = api.W3.CommonRespawnConfigurator$a.$allocate();
                    ((api.W3.CommonRespawnConfigurator$a) o4).$init(self);
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    o0 = o7;
                    api.v3.d.h(o0, o1, o2, i3, o4, i5, o6);
                    o0 = api.m3.Threading.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.v3.d) o7).f(o0, o1);
                    o1 = ((api.W3.CommonRespawnConfigurator) self).threading;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.W3.CommonRespawnConfigurator) self).getRequisite();
                    o1 = ((api.W3.CommonRespawnConfigurator) self)._bootScopeName;
                    o2 = api.W3.CommonRespawnConfigurator$b.$allocate();
                    ((api.W3.CommonRespawnConfigurator$b) o2).$init(self);
                    i3 = 1;
                    ((api.v3.d) o7).g(o0, o1, i3, o2);
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Boot DI has a different Threading instance: keep one Threading through respawn";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        ((api.W3.CommonRespawnConfigurator) self).w();
        o0 = api.v3.d.a;
        o1 = api.C3.LoggerConfigurator.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        i2 = 0;
        o2 = null;
        o0 = ((api.v3.d) o0).f(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.C3.LoggerConfigurator.class);
        ((api.C3.LoggerConfigurator) o0).a();
        return;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        o0 = api.v3.d.a;
        o1 = ((api.W3.CommonRespawnConfigurator) self).getRequisite();
        o4 = api.W3.CommonRespawnConfigurator$c.$allocate();
        ((api.W3.CommonRespawnConfigurator$c) o4).$init(self);
        i5 = 2;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 1;
        api.v3.d.h(o0, o1, o2, i3, o4, i5, o6);
        return;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        return;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W3.CommonRespawnConfigurator) self).name;
        return o0;
    }

    /** u()Lv3/g; */
    public static Object getRequisite(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W3.CommonRespawnConfigurator) self).requisite;
        return o0;
    }

    /** v()Ljava/lang/String; */
    public static Object get_bootScopeName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W3.CommonRespawnConfigurator) self)._bootScopeName;
        return o0;
    }
}
