package lowered.W3;

/** W3.c */
public abstract class c {
    public String a;
    /** Lv3/g; */
    public Object b;
    /** Lm3/N; */
    public Object c;
    public String d;

    /** g(Lv3/e;Lv3/g;)LJ3/s; */
    public abstract Object g(Object arg1, Object arg2);

    /** h(Lv3/e;Lv3/g;)LJ3/v; */
    public abstract Object h(Object arg1, Object arg2);

    /** i(Lv3/e;Lv3/g;)LJ3/x; */
    public abstract Object i(Object arg1, Object arg2);

    /** j(Lv3/e;Lv3/g;)Ll4/c; */
    public abstract Object j(Object arg1, Object arg2);

    /** k()LC3/f; */
    public abstract Object k();

    /** l(Lv3/e;Lv3/g;)Lm4/a; */
    public abstract Object l(Object arg1, Object arg2);

    /** m()LF5/d; */
    public abstract Object m();

    /** n(Lv3/e;Lv3/g;)Lp4/a; */
    public abstract Object n(Object arg1, Object arg2);

    /** o(Lv3/e;Lv3/g;)Ln4/g; */
    public abstract Object o(Object arg1, Object arg2);

    /** p(Lv3/e;Lv3/g;)Ln4/h; */
    public abstract Object p(Object arg1, Object arg2);

    /** q(Lv3/e;Lv3/g;)Ln4/j; */
    public abstract Object q(Object arg1, Object arg2);

    /** r(Lv3/e;Lv3/g;)Lo4/b; */
    public abstract Object r(Object arg1, Object arg2);

    /** s(Lv3/e;Lv3/g;)Lp4/d; */
    public abstract Object s(Object arg1, Object arg2);

    /** t(Lv3/e;Lv3/g;)Lq4/a; */
    public abstract Object t(Object arg1, Object arg2);

    /** w()V */
    public abstract void w();

    /** <init>(Ljava/lang/String;Lv3/g;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.W3.c) self).a = arg1;
        ((api.W3.c) self).b = arg2;
        ((api.W3.c) self).c = arg3;
        api.l3.e.a();
        arg1 = "boot";
        ((api.W3.c) self).d = arg1;
        return;
    }

    /** f(LW3/c;)Lm3/N; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.W3.c) arg1).c;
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
                    o1 = ((api.W3.c) self).u();
                    o4 = api.W3.c$a.$allocate();
                    ((api.W3.c$a) o4).$init(self);
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    o0 = o7;
                    api.v3.d.h(o0, o1, o2, i3, o4, i5, o6);
                    o0 = api.m3.N.class;
                    o0 = api.kotlin.jvm.internal.H.b(o0);
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.v3.d) o7).f(o0, o1);
                    o1 = ((api.W3.c) self).c;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.W3.c) self).u();
                    o1 = ((api.W3.c) self).d;
                    o2 = api.W3.c$b.$allocate();
                    ((api.W3.c$b) o2).$init(self);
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
        ((api.W3.c) self).w();
        o0 = api.v3.d.a;
        o1 = api.C3.o.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        i2 = 0;
        o2 = null;
        o0 = ((api.v3.d) o0).f(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.C3.o.class);
        ((api.C3.o) o0).a();
        return;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        o0 = api.v3.d.a;
        o1 = ((api.W3.c) self).u();
        o4 = api.W3.c$c.$allocate();
        ((api.W3.c$c) o4).$init(self);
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
        o0 = ((api.W3.c) self).a;
        return o0;
    }

    /** u()Lv3/g; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W3.c) self).b;
        return o0;
    }

    /** v()Ljava/lang/String; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W3.c) self).d;
        return o0;
    }
}
