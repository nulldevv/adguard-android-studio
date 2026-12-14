package lowered.b2;

/** b2.w */
public final class w {
    /** Lb2/w$b; */
    public static Object s;
    /** LF2/a; */
    public static Object t;
    /** LW0/d; */
    public Object a;
    /** LE0/a; */
    public Object b;
    /** LN0/g; */
    public Object c;
    /** Lp2/e; */
    public Object d;
    /** Li0/c; */
    public Object e;
    /** Ld1/c; */
    public Object f;
    /** Lc4/h; */
    public Object g;
    /** Lc4/h; */
    public Object h;
    /** Lc4/h; */
    public Object i;
    /** Lc4/h; */
    public Object j;
    /** Ly4/b; */
    public Object k;
    /** Ly4/b; */
    public Object l;
    /** Ly4/a; */
    public Object m;
    /** Lp2/K; */
    public Object n;
    /** Lp2/K; */
    public Object o;
    /** Lp2/K; */
    public Object p;
    /** Lp2/K; */
    public Object q;
    /** Ljava/util/ArrayList; */
    public Object r;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.b2.w$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.b2.w$b) o0).$init(o1);
        api.b2.w.s = o0;
        o0 = api.F2.a.$allocate();
        o1 = api.F2.q.a;
        o2 = api.b2.w.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        o1 = ((api.F2.q) o1).b(o2);
        ((api.F2.a) o0).$init(o1);
        api.b2.w.t = o0;
        return;
    }

    /** <init>(LW0/d;LE0/a;LN0/g;Lp2/e;Li0/c;Ld1/c;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0;
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "protectionManager";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "integrationManager";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg7, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.w) self).a = arg1;
        ((api.b2.w) self).b = arg2;
        ((api.b2.w) self).c = arg3;
        ((api.b2.w) self).d = arg4;
        ((api.b2.w) self).e = arg5;
        ((api.b2.w) self).f = arg6;
        arg1 = api.c4.h.$allocate();
        ((api.c4.h) arg1).$init();
        ((api.b2.w) self).g = arg1;
        arg1 = api.c4.h.$allocate();
        ((api.c4.h) arg1).$init();
        ((api.b2.w) self).h = arg1;
        arg1 = api.c4.h.$allocate();
        ((api.c4.h) arg1).$init();
        ((api.b2.w) self).i = arg1;
        arg1 = api.c4.h.$allocate();
        ((api.c4.h) arg1).$init();
        ((api.b2.w) self).j = arg1;
        arg1 = api.y4.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.y4.b) arg1).$init(arg2, iA3, arg2);
        ((api.b2.w) self).k = arg1;
        arg1 = api.y4.b.$allocate();
        ((api.y4.b) arg1).$init(arg2, iA3, arg2);
        ((api.b2.w) self).l = arg1;
        arg1 = api.y4.a.$allocate();
        arg2 = api.N0.i.$allocate();
        arg3 = api.N0.i$d.Stopped;
        ((api.N0.i) arg2).$init(arg3);
        ((api.y4.a) arg1).$init(arg2);
        ((api.b2.w) self).m = arg1;
        arg1 = "home-statistics";
        arg1 = ((api.p2.M) arg7).b(arg1);
        ((api.b2.w) self).n = arg1;
        arg1 = "home-plus-state";
        arg1 = ((api.p2.M) arg7).b(arg1);
        ((api.b2.w) self).o = arg1;
        arg1 = "home-state-info";
        arg1 = ((api.p2.M) arg7).b(arg1);
        ((api.b2.w) self).p = arg1;
        arg1 = "home-integration";
        arg1 = ((api.p2.M) arg7).b(arg1);
        ((api.b2.w) self).q = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.b2.w) self).r = arg1;
        arg7 = api.b2.w$a.$allocate();
        ((api.b2.w$a) arg7).$init(self);
        arg2 = api.N0.i.class;
        arg3 = api.kotlin.jvm.internal.G.b(arg2);
        iA5 = 0;
        arg5 = null;
        iA6 = 1;
        i0 = 1;
        arg2 = arg4;
        iA4 = iA5;
        iA5 = iA6;
        iA6 = i0;
        arg2 = ((api.p2.e) arg2).c(arg3, iA4, iA5, iA6, arg7);
        ((api.java.util.ArrayList) arg1).add(arg2);
        arg1 = api.b2.w.t;
        arg2 = "Tv Home View Model is initialized";
        ((api.F2.a) arg1).info(arg2);
        return;
    }

    /** a(Lb2/w;)Ly4/b; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.b2.w) arg1).l;
        return arg1;
    }

    /** b(Lb2/w;)Li0/c; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.b2.w) arg1).e;
        return arg1;
    }

    /** c()LF2/a; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.b2.w.t;
        return o0;
    }

    /** d(Lb2/w;)LE0/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.b2.w) arg1).b;
        return arg1;
    }

    /** e(Lb2/w;)Ly4/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.b2.w) arg1).m;
        return arg1;
    }

    /** f(Lb2/w;)Lb2/w$c; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.b2.w) arg1).n();
        return arg1;
    }

    /** g(Lb2/w;)Ly4/b; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.b2.w) arg1).k;
        return arg1;
    }

    /** h(Lb2/w;)Ld1/c; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.b2.w) arg1).f;
        return arg1;
    }

    /** i(Lb2/w;LN0/i;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.b2.w) arg1).q(arg2);
        return;
    }

    /** j()Z */
    public static int j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.w) self).f;
                    i0 = ((api.d1.c) o0).A1();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    o0 = ((api.b2.w) self).f;
                    i1 = 1;
                    ((api.d1.c) o0).B1(i1);
                    return i1;
            }
        }
    }

    /** k()Ly4/a; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.w) self).m;
        o1 = ((api.b2.w) self).c;
        o1 = ((api.N0.g) o1).s0();
        ((api.y4.a) o0).b(o1);
        o0 = ((api.b2.w) self).m;
        return o0;
    }

    /** l()Lc4/h; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.w) self).g;
        return o0;
    }

    /** m()Lc4/h; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.w) self).i;
        return o0;
    }

    /** n()Lb2/w$c; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o9 = null;
        int i1 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = api.b2.w$c.$allocate();
                    l5 = 0L;
                    l7 = 0L;
                    l1 = 0L;
                    l3 = 0L;
                    o0 = o9;
                    ((api.b2.w$c) o0).$init(l1, l3, l5, l7);
                    o0 = ((api.b2.w) self).a;
                    o1 = api.com.adguard.android.storage.DatePeriod.AllTime;
                    o1 = api.g.c.a(o1);
                    o0 = ((api.W0.d) o0).x(o1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.b1.a.class);
                    l2 = ((api.b2.w$c) o9).b();
                    l4 = ((api.b1.a) o1).e();
                    l2 = l2 + l4;
                    ((api.b2.w$c) o9).f(l2);
                    l2 = ((api.b2.w$c) o9).a();
                    l4 = ((api.b1.a) o1).b();
                    l2 = l2 + l4;
                    ((api.b2.w$c) o9).e(l2);
                    l2 = ((api.b2.w$c) o9).c();
                    l4 = ((api.b1.a) o1).h();
                    l2 = l2 + l4;
                    ((api.b2.w$c) o9).g(l2);
                    l2 = ((api.b2.w$c) o9).d();
                    l4 = ((api.b1.a) o1).d();
                    l2 = l2 + l4;
                    ((api.b2.w$c) o9).h(l2);
                    block = 1; continue;
                case 3:
                    return o9;
            }
        }
    }

    /** o()Lc4/h; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.w) self).h;
        return o0;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.b2.w) self).d;
        o1 = ((api.b2.w) self).r;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.p2.e$a.b(o0, o1, i4, i2, o3);
        return;
    }

    /** p()Lc4/h; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.w) self).j;
        return o0;
    }

    /** q(LN0/i;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.w) self).p;
        o1 = api.b2.w$e.$allocate();
        ((api.b2.w$e) o1).$init(arg1, self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.w) self).o;
        o1 = api.b2.w$f.$allocate();
        ((api.b2.w$f) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.w) self).q;
        o1 = api.b2.w$g.$allocate();
        ((api.b2.w$g) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.w) self).p;
        o1 = api.b2.w$h.$allocate();
        ((api.b2.w$h) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.w) self).n;
        o1 = api.b2.w$i.$allocate();
        ((api.b2.w$i) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.b2.w) self).c;
        i1 = 0;
        o1 = null;
        i2 = 1;
        api.N0.h$a.a(o0, o1, i2, o1);
        return;
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.w) self).c;
        ((api.N0.g) o0).d1();
        return;
    }
}
