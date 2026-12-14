package lowered.W3;

/** W3.b */
public final class b {
    /** LW3/b$a; */
    public static Object e;
    /** LC3/n; */
    public static Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.W3.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.W3.b$a) o0).$init(o1);
        api.W3.b.e = o0;
        o0 = api.C3.q.a;
        o1 = api.W3.b.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.W3.b.f = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Lv3/g;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.W3.c) self).$init(arg1, arg2, arg3);
        return;
    }

    /** x(Lp4/a;)Ljava/util/List; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = api.W3.b.y(arg1);
        return arg1;
    }

    /** y(Lp4/a;)Ljava/util/List; */
    public static Object y(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.C3.t.$allocate();
        arg1 = ((api.p4.a) arg1).a();
        arg1 = ((api.l4.e) arg1).a();
        ((api.C3.t) o0).$init(arg1);
        arg1 = api.f7.q.e(o0);
        return arg1;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        ((api.W3.c) self).$parent$b();
        o0 = api.v3.d.a;
        o1 = ((api.W3.c) self).u();
        o4 = api.W3.b$b.e;
        i5 = 2;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 1;
        api.v3.d.h(o0, o1, o2, i3, o4, i5, o6);
        return;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o9 = null;
        int i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.W3.c) self).$parent$d();
                    o0 = api.Y3.a.a;
                    o0 = ((api.Y3.a) o0).b();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.W3.b.f;
                    o2 = "The error occurred while loading \'jsoner_jni\' lib";
                    ((api.C3.n) o1).error(o2, o0);
                case 2:
                    o3 = api.v3.d.a;
                    o4 = ((api.W3.c) self).u();
                    o7 = api.W3.b$c.$allocate();
                    ((api.W3.b$c) o7).$init(self);
                    i8 = 2;
                    i9 = 0;
                    o9 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 1;
                    api.v3.d.h(o3, o4, o5, i6, o7, i8, o9);
                    return;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        ((api.W3.c) self).$parent$e();
        o0 = api.v3.d.a;
        o1 = api.v3.g.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        i2 = 0;
        o2 = null;
        o1 = ((api.v3.d) o0).f(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.v3.g.class);
        o1 = ((api.v3.g) o1).a();
        api.s6.a.a(o1);
        o1 = api.T4.b.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        ((api.v3.d) o0).f(o1, o2);
        o1 = api.Q3.i.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        ((api.v3.d) o0).f(o1, o2);
        return;
    }

    /** j(Lv3/e;Lv3/g;)Ll4/c; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "requisite";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        arg1 = api.l4.d.$allocate();
        arg2 = ((api.v3.g) arg2).a();
        ((api.l4.d) arg1).$init(arg2);
        return arg1;
    }

    /** k()LC3/f; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.W3.a.$allocate();
        ((api.W3.a) o0).$init();
        return o0;
    }

    /** l(Lv3/e;Lv3/g;)Lm4/a; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        arg2 = api.com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl.$allocate();
        o0 = ((api.W3.c) self).v();
        o1 = api.l4.c.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        arg1 = ((api.v3.e) arg1).b(o1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.l4.c.class);
        ((api.com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl) arg2).$init(arg1);
        return arg2;
    }

    /** m()LF5/d; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.F5.b.$allocate();
        o1 = ((api.W3.c) self).u();
        o1 = ((api.v3.g) o1).a();
        ((api.F5.b) o0).$init(o1);
        return o0;
    }

    /** n(Lv3/e;Lv3/g;)Lp4/a; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        arg2 = api.p4.b.$allocate();
        o0 = api.p4.d.class;
        o0 = api.kotlin.jvm.internal.H.b(o0);
        i1 = 0;
        o1 = null;
        arg1 = ((api.v3.e) arg1).b(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.p4.d.class);
        ((api.p4.b) arg2).$init(arg1);
        return arg2;
    }

    /** o(Lv3/e;Lv3/g;)Ln4/g; */
    public static Object o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        arg2 = api.n4.d.$allocate();
        o0 = ((api.W3.c) self).v();
        o1 = api.l4.c.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.v3.e) arg1).b(o1, o0);
        o0 = bridge.Runtime.cast(o0, api.l4.c.class);
        o1 = api.e4.f.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        i2 = 0;
        o2 = null;
        o1 = ((api.v3.e) arg1).b(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.e4.f.class);
        o3 = api.m3.N.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        arg1 = ((api.v3.e) arg1).b(o3, o2);
        arg1 = bridge.Runtime.cast(arg1, api.m3.N.class);
        ((api.n4.d) arg2).$init(o0, o1, arg1);
        return arg2;
    }

    /** q(Lv3/e;Lv3/g;)Ln4/j; */
    public static Object q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        arg2 = api.n4.j.$allocate();
        o0 = ((api.W3.c) self).v();
        o1 = api.l4.c.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        arg1 = ((api.v3.e) arg1).b(o1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.l4.c.class);
        ((api.n4.j) arg2).$init(arg1);
        return arg2;
    }

    /** r(Lv3/e;Lv3/g;)Lo4/b; */
    public static Object r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.m3.e.class;
        o0 = api.kotlin.jvm.internal.H.b(o0);
        i1 = 0;
        o1 = null;
        o0 = ((api.v3.e) arg1).b(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.m3.e.class);
        o2 = api.o4.c$a.$allocate();
        o3 = ((api.v3.g) arg2).b();
        arg2 = ((api.v3.g) arg2).a();
        ((api.o4.c$a) o2).$init(o3, arg2);
        arg2 = api.o4.e.$allocate();
        o3 = api.W3.b$d.$allocate();
        ((api.W3.b$d) o3).$init(o0);
        ((api.o4.e) arg2).$init(o2, o3);
        o0 = api.g4.a.$allocate();
        o2 = api.f4.a.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o2 = ((api.v3.e) arg1).b(o2, o1);
        o2 = bridge.Runtime.cast(o2, api.f4.a.class);
        o3 = api.m3.N.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        arg1 = ((api.v3.e) arg1).b(o3, o1);
        arg1 = bridge.Runtime.cast(arg1, api.m3.N.class);
        ((api.g4.a) o0).$init(arg2, o2, arg1);
        return o0;
    }

    /** s(Lv3/e;Lv3/g;)Lp4/d; */
    public static Object s(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        arg2 = api.p4.e.$allocate();
        o0 = ((api.W3.c) self).v();
        o1 = api.l4.c.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        arg1 = ((api.v3.e) arg1).b(o1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.l4.c.class);
        ((api.p4.e) arg2).$init(arg1);
        return arg2;
    }

    /** t(Lv3/e;Lv3/g;)Lq4/a; */
    public static Object t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        arg2 = api.q4.b.$allocate();
        o0 = ((api.W3.c) self).v();
        o1 = api.l4.c.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.v3.e) arg1).b(o1, o0);
        o0 = bridge.Runtime.cast(o0, api.l4.c.class);
        ((api.q4.b) arg2).$init(o0);
        o0 = api.g4.b.$allocate();
        o1 = api.f4.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        i2 = 0;
        o2 = null;
        o1 = ((api.v3.e) arg1).b(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.f4.a.class);
        o3 = api.m3.N.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        arg1 = ((api.v3.e) arg1).b(o3, o2);
        arg1 = bridge.Runtime.cast(arg1, api.m3.N.class);
        ((api.g4.b) o0).$init(arg2, o1, arg1);
        return o0;
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.v3.d.a;
        o1 = api.D5.c.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        i2 = 0;
        o2 = null;
        o0 = ((api.v3.d) o0).f(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.D5.c.class);
        ((api.W3.b) self).z(o0);
        return;
    }

    /** z(LD5/c;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.Thread.getDefaultUncaughtExceptionHandler();
        o1 = api.W3.b$e.$allocate();
        ((api.W3.b$e) o1).$init(o0, arg1);
        api.m3.l.a(o1);
        return;
    }
}
