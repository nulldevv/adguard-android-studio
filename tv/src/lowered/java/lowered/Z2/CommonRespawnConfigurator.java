package lowered.Z2;

/** CommonRespawnConfigurator.kt (Z2.c) */
public abstract class CommonRespawnConfigurator {
    public String name;
    /** Ly2/g; */
    public Object requisite;
    /** Lp2/M; */
    public Object threading;
    public String _bootScopeName;

    /** g(Ly2/e;Ly2/g;)LM2/r; */
    public abstract Object g(Object bundle, Object requisite);

    /** h(Ly2/e;Ly2/g;)LM2/u; */
    public abstract Object h(Object bundle, Object requisite);

    /** i(Ly2/e;Ly2/g;)LM2/w; */
    public abstract Object i(Object bundle, Object requisite);

    /** j(Ly2/e;Ly2/g;)Lo3/a; */
    public abstract Object j(Object bundle, Object requisite);

    /** k()LF2/f; */
    public abstract Object k();

    /** l(Ly2/e;Ly2/g;)Lp3/a; */
    public abstract Object l(Object bundle, Object requisite);

    /** m()LB4/d; */
    public abstract Object m();

    /** n(Ly2/e;Ly2/g;)Ls3/a; */
    public abstract Object n(Object bundle, Object requisite);

    /** o(Ly2/e;Ly2/g;)Lq3/g; */
    public abstract Object o(Object bundle, Object requisite);

    /** p(Ly2/e;Ly2/g;)Lq3/h; */
    public abstract Object p(Object bundle, Object requisite);

    /** q(Ly2/e;Ly2/g;)Lq3/j; */
    public abstract Object q(Object bundle, Object requisite);

    /** r(Ly2/e;Ly2/g;)Lr3/b; */
    public abstract Object r(Object bundle, Object requisite);

    /** s(Ly2/e;Ly2/g;)Ls3/d; */
    public abstract Object s(Object bundle, Object requisite);

    /** t(Ly2/e;Ly2/g;)Lt3/a; */
    public abstract Object t(Object bundle, Object requisite);

    /** w()V */
    public abstract void w();

    /** <init>(Ljava/lang/String;Ly2/g;Lp2/M;)V */
    public static void initialize(Object self, Object name, Object requisite, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.f(requisite, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.Z2.CommonRespawnConfigurator) self).name = name;
        ((api.Z2.CommonRespawnConfigurator) self).requisite = requisite;
        ((api.Z2.CommonRespawnConfigurator) self).threading = threading;
        api.o2.KitLogging.a();
        name = "boot";
        ((api.Z2.CommonRespawnConfigurator) self)._bootScopeName = name;
        return;
    }

    /** f(LZ2/c;)Lp2/M; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.Z2.CommonRespawnConfigurator) arg1).threading;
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
                    o7 = api.y2.d.a;
                    o1 = ((api.Z2.CommonRespawnConfigurator) self).getRequisite();
                    o4 = api.Z2.CommonRespawnConfigurator$a.$allocate();
                    ((api.Z2.CommonRespawnConfigurator$a) o4).$init(self);
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    o0 = o7;
                    api.y2.d.h(o0, o1, o2, i3, o4, i5, o6);
                    o0 = api.p2.Threading.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.y2.d) o7).f(o0, o1);
                    o1 = ((api.Z2.CommonRespawnConfigurator) self).threading;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.Z2.CommonRespawnConfigurator) self).getRequisite();
                    o1 = ((api.Z2.CommonRespawnConfigurator) self)._bootScopeName;
                    o2 = api.Z2.CommonRespawnConfigurator$b.$allocate();
                    ((api.Z2.CommonRespawnConfigurator$b) o2).$init(self);
                    i3 = 1;
                    ((api.y2.d) o7).g(o0, o1, i3, o2);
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
        ((api.Z2.CommonRespawnConfigurator) self).w();
        o0 = api.y2.d.a;
        o1 = api.F2.LoggerConfigurator.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        i2 = 0;
        o2 = null;
        o0 = ((api.y2.d) o0).f(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.F2.LoggerConfigurator.class);
        ((api.F2.LoggerConfigurator) o0).a();
        return;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        o0 = api.y2.d.a;
        o1 = ((api.Z2.CommonRespawnConfigurator) self).getRequisite();
        o4 = api.Z2.CommonRespawnConfigurator$c.$allocate();
        ((api.Z2.CommonRespawnConfigurator$c) o4).$init(self);
        i5 = 2;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 1;
        api.y2.d.h(o0, o1, o2, i3, o4, i5, o6);
        return;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        return;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z2.CommonRespawnConfigurator) self).name;
        return o0;
    }

    /** u()Ly2/g; */
    public static Object getRequisite(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z2.CommonRespawnConfigurator) self).requisite;
        return o0;
    }

    /** v()Ljava/lang/String; */
    public static Object get_bootScopeName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z2.CommonRespawnConfigurator) self)._bootScopeName;
        return o0;
    }
}
