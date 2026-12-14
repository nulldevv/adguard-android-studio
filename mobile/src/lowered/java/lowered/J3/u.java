package lowered.J3;

/** J3.u */
public final class u {
    /** LJ3/u$b; */
    public static Object i;
    /** LC3/n; */
    public static Object j;
    /** LJ3/v; */
    public Object a;
    /** LJ3/s; */
    public Object b;
    /** LJ3/x; */
    public Object c;
    /** LK3/d; */
    public Object d;
    /** Lm3/L; */
    public Object e;
    /** Lm3/L; */
    public Object f;
    /** Lu3/a; */
    public Object g;
    public boolean h;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.J3.u$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.J3.u$b) o0).$init(o1);
        api.J3.u.i = o0;
        o0 = api.C3.q.a;
        o1 = api.J3.t.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.J3.u.j = o0;
        return;
    }

    /** <init>(LJ3/v;LJ3/s;LJ3/x;LK3/d;Lm3/L;Lm3/L;Lu3/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.J3.u) self).a = arg1;
        ((api.J3.u) self).b = arg2;
        ((api.J3.u) self).c = arg3;
        ((api.J3.u) self).d = arg4;
        ((api.J3.u) self).e = arg5;
        ((api.J3.u) self).f = arg6;
        ((api.J3.u) self).g = arg7;
        arg2 = api.J3.u$a.$allocate();
        ((api.J3.u$a) arg2).$init(self);
        ((api.J3.v) arg1).c(arg2);
        arg1 = api.J3.j.Init;
        ((api.J3.u) self).t(arg1);
        return;
    }

    /** <init>(LJ3/v;LJ3/s;LJ3/x;Lm3/N;LK3/d;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = "propertiesProvider";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "dataSource";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "sender";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "events-manager";
        o6 = ((api.m3.N) arg4).b(o0);
        o0 = "events-sender";
        o7 = ((api.m3.N) arg4).b(o0);
        o8 = api.u3.a.$allocate();
        o0 = "data-model-calculate-event-properties";
        arg4 = ((api.m3.N) arg4).b(o0);
        o0 = "event-properties";
        ((api.u3.a) o8).$init(o0, arg4);
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg5;
        ((api.J3.u) o1).$init(o2, o3, o4, o5, o6, o7, o8);
        return;
    }

    /** d(LJ3/u;LJ3/b;LJ3/h;)V */
    public static void d(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.J3.u) arg1).r(arg2, arg3);
        return;
    }

    /** e()LJ3/u$b; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.J3.u.i;
        return o0;
    }

    /** f(LJ3/u;)LJ3/s; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.J3.u) arg1).b;
        return arg1;
    }

    /** g()LC3/n; */
    public static Object g() throws Throwable {
        Object o0 = null;
        o0 = api.J3.u.j;
        return o0;
    }

    /** h(LJ3/u;)Lm3/L; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.J3.u) arg1).e;
        return arg1;
    }

    /** i(LJ3/u;)Lu3/a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.J3.u) arg1).g;
        return arg1;
    }

    /** j(LJ3/u;)LJ3/v; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.J3.u) arg1).a;
        return arg1;
    }

    /** k(LJ3/u;)LJ3/x; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.J3.u) arg1).c;
        return arg1;
    }

    /** l(LJ3/u;)Lm3/L; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.J3.u) arg1).f;
        return arg1;
    }

    /** m(LJ3/u;Z)LJ3/u$c; */
    public static Object m(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.J3.u) arg1).s(arg2);
        return arg1;
    }

    /** n(LJ3/u;LJ3/j;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.J3.u) arg1).t(arg2);
        return;
    }

    /** o(LJ3/u;LJ3/u$c;)LK3/i; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.J3.u) arg1).u(arg2);
        return arg1;
    }

    /** q(LJ3/u;LJ3/b;LJ3/h;ILjava/lang/Object;)LJ3/c; */
    public static Object q(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = o0;
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = o0;
                case 4:
                    arg1 = ((api.J3.u) arg1).p(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.J3.u) self).e;
        o1 = api.J3.u$h.$allocate();
        ((api.J3.u$h) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** b(LJ3/h;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "pageView";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.J3.u) self).e;
        o1 = api.J3.u$f.$allocate();
        ((api.J3.u$f) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** c(LJ3/b;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "event";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.J3.u) self).e;
        o1 = api.J3.u$e.$allocate();
        ((api.J3.u$e) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** p(LJ3/b;LJ3/h;)LJ3/c; */
    public static Object p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J3.u) self).g;
                    o0 = ((api.u3.a) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.J3.i.class);
                    o9 = api.J3.c.$allocate();
                    o1 = ((api.J3.u) self).b;
                    o2 = ((api.J3.s) o1).c();
                    o1 = ((api.J3.u) self).b;
                    o3 = ((api.J3.s) o1).g();
                    o1 = ((api.J3.u) self).b;
                    o4 = ((api.J3.s) o1).getVersion();
                    o1 = ((api.J3.u) self).b;
                    o5 = ((api.J3.s) o1).d();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.J3.u) self).v(o0);
                case 2:
                    o8 = o0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o1 = o9;
                    o6 = arg2;
                    o7 = arg1;
                    ((api.J3.c) o1).$init(o2, o3, o4, o5, o6, o7, o8);
                    return o9;
            }
        }
    }

    /** r(LJ3/b;LJ3/h;)V */
    public static void r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg1 = ((api.J3.u) self).p(arg1, arg2);
        arg2 = ((api.J3.u) self).f;
        o0 = api.J3.u$d.$allocate();
        ((api.J3.u$d) o0).$init(self, arg1);
        ((api.m3.P) arg2).d(o0);
        return;
    }

    /** s(Z)LJ3/u$c; */
    public static Object s(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J3.u) self).d;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = ((api.J3.u) self).h;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    oA1 = api.J3.u.j;
                    o0 = "Session-start already requested in this process, skipping experiment resolution";
                    ((api.C3.n) oA1).debug(o0);
                    return o1;
                case 4:
                    if (arg1 == 0) { block = 7; continue; }
                case 5:
                    oA1 = ((api.J3.u) self).b;
                    arg1 = ((api.J3.s) oA1).f();
                    if (arg1 != 0) { block = 7; continue; }
                case 6:
                    oA1 = api.J3.u.j;
                    o0 = "Telemetry disabled, skipping experiment resolution";
                    ((api.C3.n) oA1).debug(o0);
                    return o1;
                case 7:
                    arg1 = 1;
                    ((api.J3.u) self).h = arg1;
                    oA1 = ((api.K3.d) o0).b();
                    o2 = api.J3.u.j;
                    i3 = ((api.java.util.Map) oA1).size();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Requesting experiment resolution: ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(oA1);
                    o5 = " (count=";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i3);
                    o3 = ")";
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.n) o2).info(o3);
                    o2 = api.J3.u$c.$allocate();
                    i3 = 3;
                    o1 = api.J3.u.q(self, o1, o1, i3, o1);
                    ((api.J3.u$c) o2).$init(o0, oA1, o1);
                    return o2;
            }
        }
    }

    /** t(LJ3/j;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.J3.u) self).e;
        o1 = api.J3.u$g.$allocate();
        ((api.J3.u$g) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** u(LJ3/u$c;)LK3/i; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.J3.u) self).c;
                        o1 = ((api.J3.u$c) arg1).a();
                        arg1 = ((api.J3.u$c) arg1).c();
                        arg1 = ((api.J3.x) o0).b(o1, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    o0 = api.J3.u.j;
                    o1 = ((api.K3.i) arg1).a();
                    i1 = ((api.java.util.Map) o1).size();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Session-start response: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = " version(s)";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o0).info(o1);
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.J3.u.j;
                    o1 = "Session-start request failed, using defaults";
                    ((api.C3.n) o0).error(o1, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** v(LJ3/i;)LJ3/d; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o16 = api.J3.d.$allocate();
                    o1 = ((api.J3.u) o0).b;
                    o2 = ((api.J3.s) o1).a();
                    o1 = ((api.J3.u) o0).b;
                    o3 = ((api.J3.s) o1).b();
                    o4 = ((api.J3.i) arg1).d();
                    o5 = ((api.J3.i) arg1).c();
                    o6 = ((api.J3.i) arg1).g();
                    o1 = ((api.J3.u) o0).b;
                    o7 = ((api.J3.s) o1).e();
                    o8 = ((api.J3.i) arg1).a();
                    o9 = ((api.J3.i) arg1).h();
                    o10 = ((api.J3.i) arg1).b();
                    o11 = ((api.J3.i) arg1).f();
                    o12 = ((api.J3.i) arg1).e();
                    o1 = ((api.J3.u) o0).d;
                    i13 = 0;
                    o13 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i14 = 1;
                    o1 = ((api.K3.d) o1).a(i14);
                    o14 = o1;
                    block = 3; continue;
                case 2:
                    o14 = o13;
                case 3:
                    o1 = ((api.J3.u) o0).d;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i15 = 2;
                    o1 = ((api.K3.d) o1).a(i15);
                    o15 = o1;
                    block = 6; continue;
                case 5:
                    o15 = o13;
                case 6:
                    o1 = ((api.J3.u) o0).d;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    i13 = 3;
                    o1 = ((api.K3.d) o1).a(i13);
                    o17 = o1;
                    block = 9; continue;
                case 8:
                    o17 = o13;
                case 9:
                    o1 = o16;
                    o13 = o14;
                    o14 = o15;
                    o15 = o17;
                    ((api.J3.d) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15);
                    return o16;
            }
        }
    }
}
