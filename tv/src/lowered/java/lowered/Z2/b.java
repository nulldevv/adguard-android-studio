package lowered.Z2;

/** Z2.b */
public final class b {
    /** LZ2/b$a; */
    public static Object e;
    /** LF2/n; */
    public static Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.Z2.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Z2.b$a) o0).$init(o1);
        api.Z2.b.e = o0;
        o0 = api.F2.q.a;
        o1 = api.Z2.b.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.Z2.b.f = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ly2/g;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.Z2.c) self).$init(arg1, arg2, arg3);
        return;
    }

    /** x(Ls3/a;)Ljava/util/List; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = api.Z2.b.y(arg1);
        return arg1;
    }

    /** y(Ls3/a;)Ljava/util/List; */
    public static Object y(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.F2.t.$allocate();
        arg1 = ((api.s3.a) arg1).a();
        arg1 = ((api.o3.c) arg1).a();
        ((api.F2.t) o0).$init(arg1);
        arg1 = api.n6.q.e(o0);
        return arg1;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        ((api.Z2.c) self).$parent$b();
        o0 = api.y2.d.a;
        o1 = ((api.Z2.c) self).u();
        o4 = api.Z2.b$b.e;
        i5 = 2;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 1;
        api.y2.d.h(o0, o1, o2, i3, o4, i5, o6);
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
                    ((api.Z2.c) self).$parent$d();
                    o0 = api.b3.a.a;
                    o0 = ((api.b3.a) o0).b();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.Z2.b.f;
                    o2 = "The error occurred while loading \'jsoner_jni\' lib";
                    ((api.F2.n) o1).error(o2, o0);
                case 2:
                    o3 = api.y2.d.a;
                    o4 = ((api.Z2.c) self).u();
                    o7 = api.Z2.b$c.$allocate();
                    ((api.Z2.b$c) o7).$init(self);
                    i8 = 2;
                    i9 = 0;
                    o9 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 1;
                    api.y2.d.h(o3, o4, o5, i6, o7, i8, o9);
                    return;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        ((api.Z2.c) self).$parent$e();
        o0 = api.y2.d.a;
        o1 = api.y2.g.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        i2 = 0;
        o2 = null;
        o1 = ((api.y2.d) o0).f(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.y2.g.class);
        o1 = ((api.y2.g) o1).a();
        api.B5.a.a(o1);
        o1 = api.Q3.b.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        ((api.y2.d) o0).f(o1, o2);
        o1 = api.T2.i.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        ((api.y2.d) o0).f(o1, o2);
        return;
    }

    /** j(Ly2/e;Ly2/g;)Lo3/a; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "requisite";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = api.o3.b.$allocate();
        arg2 = ((api.y2.g) arg2).a();
        ((api.o3.b) arg1).$init(arg2);
        return arg1;
    }

    /** k()LF2/f; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Z2.a.$allocate();
        ((api.Z2.a) o0).$init();
        return o0;
    }

    /** l(Ly2/e;Ly2/g;)Lp3/a; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = api.com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl.$allocate();
        o0 = ((api.Z2.c) self).v();
        o1 = api.o3.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        arg1 = ((api.y2.e) arg1).b(o1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.o3.a.class);
        ((api.com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl) arg2).$init(arg1);
        return arg2;
    }

    /** m()LB4/d; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.B4.b.$allocate();
        o1 = ((api.Z2.c) self).u();
        o1 = ((api.y2.g) o1).a();
        ((api.B4.b) o0).$init(o1);
        return o0;
    }

    /** n(Ly2/e;Ly2/g;)Ls3/a; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = api.s3.b.$allocate();
        o0 = api.s3.d.class;
        o0 = api.kotlin.jvm.internal.G.b(o0);
        i1 = 0;
        o1 = null;
        arg1 = ((api.y2.e) arg1).b(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.s3.d.class);
        ((api.s3.b) arg2).$init(arg1);
        return arg2;
    }

    /** o(Ly2/e;Ly2/g;)Lq3/g; */
    public static Object o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = api.q3.d.$allocate();
        o0 = ((api.Z2.c) self).v();
        o1 = api.o3.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.y2.e) arg1).b(o1, o0);
        o0 = bridge.Runtime.cast(o0, api.o3.a.class);
        o1 = api.h3.f.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        i2 = 0;
        o2 = null;
        o1 = ((api.y2.e) arg1).b(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.h3.f.class);
        o3 = api.p2.M.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
        arg1 = ((api.y2.e) arg1).b(o3, o2);
        arg1 = bridge.Runtime.cast(arg1, api.p2.M.class);
        ((api.q3.d) arg2).$init(o0, o1, arg1);
        return arg2;
    }

    /** q(Ly2/e;Ly2/g;)Lq3/j; */
    public static Object q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = api.q3.j.$allocate();
        o0 = ((api.Z2.c) self).v();
        o1 = api.o3.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        arg1 = ((api.y2.e) arg1).b(o1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.o3.a.class);
        ((api.q3.j) arg2).$init(arg1);
        return arg2;
    }

    /** r(Ly2/e;Ly2/g;)Lr3/b; */
    public static Object r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.p2.e.class;
        o0 = api.kotlin.jvm.internal.G.b(o0);
        i1 = 0;
        o1 = null;
        o0 = ((api.y2.e) arg1).b(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.p2.e.class);
        o2 = api.r3.c$a.$allocate();
        o3 = ((api.y2.g) arg2).b();
        arg2 = ((api.y2.g) arg2).a();
        ((api.r3.c$a) o2).$init(o3, arg2);
        arg2 = api.r3.e.$allocate();
        o3 = api.Z2.b$d.$allocate();
        ((api.Z2.b$d) o3).$init(o0);
        ((api.r3.e) arg2).$init(o2, o3);
        o0 = api.j3.a.$allocate();
        o2 = api.i3.a.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        o2 = ((api.y2.e) arg1).b(o2, o1);
        o2 = bridge.Runtime.cast(o2, api.i3.a.class);
        o3 = api.p2.M.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
        arg1 = ((api.y2.e) arg1).b(o3, o1);
        arg1 = bridge.Runtime.cast(arg1, api.p2.M.class);
        ((api.j3.a) o0).$init(arg2, o2, arg1);
        return o0;
    }

    /** s(Ly2/e;Ly2/g;)Ls3/d; */
    public static Object s(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = api.s3.e.$allocate();
        o0 = ((api.Z2.c) self).v();
        o1 = api.o3.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        arg1 = ((api.y2.e) arg1).b(o1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.o3.a.class);
        ((api.s3.e) arg2).$init(arg1);
        return arg2;
    }

    /** t(Ly2/e;Ly2/g;)Lt3/a; */
    public static Object t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = api.t3.b.$allocate();
        o0 = ((api.Z2.c) self).v();
        o1 = api.o3.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.y2.e) arg1).b(o1, o0);
        o0 = bridge.Runtime.cast(o0, api.o3.a.class);
        ((api.t3.b) arg2).$init(o0);
        o0 = api.j3.b.$allocate();
        o1 = api.i3.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        i2 = 0;
        o2 = null;
        o1 = ((api.y2.e) arg1).b(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.i3.a.class);
        o3 = api.p2.M.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
        arg1 = ((api.y2.e) arg1).b(o3, o2);
        arg1 = bridge.Runtime.cast(arg1, api.p2.M.class);
        ((api.j3.b) o0).$init(arg2, o1, arg1);
        return o0;
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.y2.d.a;
        o1 = api.z4.c.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        i2 = 0;
        o2 = null;
        o0 = ((api.y2.d) o0).f(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.z4.c.class);
        ((api.Z2.b) self).z(o0);
        return;
    }

    /** z(Lz4/c;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.Thread.getDefaultUncaughtExceptionHandler();
        o1 = api.Z2.b$e.$allocate();
        ((api.Z2.b$e) o1).$init(o0, arg1);
        api.p2.k.a(o1);
        return;
    }
}
