package lowered.Z2;

/** Z2.c */
public abstract class c {
    public String a;
    /** Ly2/g; */
    public Object b;
    /** Lp2/M; */
    public Object c;
    public String d;

    /** g(Ly2/e;Ly2/g;)LM2/r; */
    public abstract Object g(Object arg1, Object arg2);

    /** h(Ly2/e;Ly2/g;)LM2/u; */
    public abstract Object h(Object arg1, Object arg2);

    /** i(Ly2/e;Ly2/g;)LM2/w; */
    public abstract Object i(Object arg1, Object arg2);

    /** j(Ly2/e;Ly2/g;)Lo3/a; */
    public abstract Object j(Object arg1, Object arg2);

    /** k()LF2/f; */
    public abstract Object k();

    /** l(Ly2/e;Ly2/g;)Lp3/a; */
    public abstract Object l(Object arg1, Object arg2);

    /** m()LB4/d; */
    public abstract Object m();

    /** n(Ly2/e;Ly2/g;)Ls3/a; */
    public abstract Object n(Object arg1, Object arg2);

    /** o(Ly2/e;Ly2/g;)Lq3/g; */
    public abstract Object o(Object arg1, Object arg2);

    /** p(Ly2/e;Ly2/g;)Lq3/h; */
    public abstract Object p(Object arg1, Object arg2);

    /** q(Ly2/e;Ly2/g;)Lq3/j; */
    public abstract Object q(Object arg1, Object arg2);

    /** r(Ly2/e;Ly2/g;)Lr3/b; */
    public abstract Object r(Object arg1, Object arg2);

    /** s(Ly2/e;Ly2/g;)Ls3/d; */
    public abstract Object s(Object arg1, Object arg2);

    /** t(Ly2/e;Ly2/g;)Lt3/a; */
    public abstract Object t(Object arg1, Object arg2);

    /** w()V */
    public abstract void w();

    /** <init>(Ljava/lang/String;Ly2/g;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.Z2.c) self).a = arg1;
        ((api.Z2.c) self).b = arg2;
        ((api.Z2.c) self).c = arg3;
        api.o2.e.a();
        arg1 = "boot";
        ((api.Z2.c) self).d = arg1;
        return;
    }

    /** f(LZ2/c;)Lp2/M; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.Z2.c) arg1).c;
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
                    o1 = ((api.Z2.c) self).u();
                    o4 = api.Z2.c$a.$allocate();
                    ((api.Z2.c$a) o4).$init(self);
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    o0 = o7;
                    api.y2.d.h(o0, o1, o2, i3, o4, i5, o6);
                    o0 = api.p2.M.class;
                    o0 = api.kotlin.jvm.internal.G.b(o0);
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.y2.d) o7).f(o0, o1);
                    o1 = ((api.Z2.c) self).c;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.Z2.c) self).u();
                    o1 = ((api.Z2.c) self).d;
                    o2 = api.Z2.c$b.$allocate();
                    ((api.Z2.c$b) o2).$init(self);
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
        ((api.Z2.c) self).w();
        o0 = api.y2.d.a;
        o1 = api.F2.o.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        i2 = 0;
        o2 = null;
        o0 = ((api.y2.d) o0).f(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.F2.o.class);
        ((api.F2.o) o0).a();
        return;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        o0 = api.y2.d.a;
        o1 = ((api.Z2.c) self).u();
        o4 = api.Z2.c$c.$allocate();
        ((api.Z2.c$c) o4).$init(self);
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
        o0 = ((api.Z2.c) self).a;
        return o0;
    }

    /** u()Ly2/g; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z2.c) self).b;
        return o0;
    }

    /** v()Ljava/lang/String; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z2.c) self).d;
        return o0;
    }
}
