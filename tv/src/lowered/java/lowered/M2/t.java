package lowered.M2;

/** M2.t */
public final class t {
    /** LM2/t$b; */
    public static Object i;
    /** LF2/n; */
    public static Object j;
    /** LM2/u; */
    public Object a;
    /** LM2/r; */
    public Object b;
    /** LM2/w; */
    public Object c;
    /** LN2/d; */
    public Object d;
    /** Lp2/K; */
    public Object e;
    /** Lp2/K; */
    public Object f;
    /** Lx2/a; */
    public Object g;
    public boolean h;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.M2.t$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.M2.t$b) o0).$init(o1);
        api.M2.t.i = o0;
        o0 = api.F2.q.a;
        o1 = api.M2.s.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.M2.t.j = o0;
        return;
    }

    /** <init>(LM2/u;LM2/r;LM2/w;LN2/d;Lp2/K;Lp2/K;Lx2/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.M2.t) self).a = arg1;
        ((api.M2.t) self).b = arg2;
        ((api.M2.t) self).c = arg3;
        ((api.M2.t) self).d = arg4;
        ((api.M2.t) self).e = arg5;
        ((api.M2.t) self).f = arg6;
        ((api.M2.t) self).g = arg7;
        arg2 = api.M2.t$a.$allocate();
        ((api.M2.t$a) arg2).$init(self);
        ((api.M2.u) arg1).c(arg2);
        arg1 = api.M2.i.Init;
        ((api.M2.t) self).s(arg1);
        return;
    }

    /** <init>(LM2/u;LM2/r;LM2/w;Lp2/M;LN2/d;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = "propertiesProvider";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "dataSource";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "sender";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "events-manager";
        o6 = ((api.p2.M) arg4).b(o0);
        o0 = "events-sender";
        o7 = ((api.p2.M) arg4).b(o0);
        o8 = api.x2.a.$allocate();
        o0 = "data-model-calculate-event-properties";
        arg4 = ((api.p2.M) arg4).b(o0);
        o0 = "event-properties";
        ((api.x2.a) o8).$init(o0, arg4);
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg5;
        ((api.M2.t) o1).$init(o2, o3, o4, o5, o6, o7, o8);
        return;
    }

    /** c(LM2/t;LM2/b;LM2/g;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.M2.t) arg1).q(arg2, arg3);
        return;
    }

    /** d()LM2/t$b; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.M2.t.i;
        return o0;
    }

    /** e(LM2/t;)LM2/r; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.M2.t) arg1).b;
        return arg1;
    }

    /** f()LF2/n; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.M2.t.j;
        return o0;
    }

    /** g(LM2/t;)Lp2/K; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.M2.t) arg1).e;
        return arg1;
    }

    /** h(LM2/t;)Lx2/a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.M2.t) arg1).g;
        return arg1;
    }

    /** i(LM2/t;)LM2/u; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.M2.t) arg1).a;
        return arg1;
    }

    /** j(LM2/t;)LM2/w; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.M2.t) arg1).c;
        return arg1;
    }

    /** k(LM2/t;)Lp2/K; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.M2.t) arg1).f;
        return arg1;
    }

    /** l(LM2/t;Z)LM2/t$c; */
    public static Object l(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.M2.t) arg1).r(arg2);
        return arg1;
    }

    /** m(LM2/t;LM2/i;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        ((api.M2.t) arg1).s(arg2);
        return;
    }

    /** n(LM2/t;LM2/t$c;)LN2/i; */
    public static Object n(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.M2.t) arg1).t(arg2);
        return arg1;
    }

    /** p(LM2/t;LM2/b;LM2/g;ILjava/lang/Object;)LM2/c; */
    public static Object p(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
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
                    arg1 = ((api.M2.t) arg1).o(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M2.t) self).e;
        o1 = api.M2.t$g.$allocate();
        ((api.M2.t$g) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** b(LM2/b;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "event";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.M2.t) self).e;
        o1 = api.M2.t$e.$allocate();
        ((api.M2.t$e) o1).$init(self, arg1);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** o(LM2/b;LM2/g;)LM2/c; */
    public static Object o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M2.t) self).g;
                    o0 = ((api.x2.a) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.M2.h.class);
                    o9 = api.M2.c.$allocate();
                    o1 = ((api.M2.t) self).b;
                    o2 = ((api.M2.r) o1).f();
                    o1 = ((api.M2.t) self).b;
                    o3 = ((api.M2.r) o1).i();
                    o1 = ((api.M2.t) self).b;
                    o4 = ((api.M2.r) o1).getVersion();
                    o1 = ((api.M2.t) self).b;
                    o5 = ((api.M2.r) o1).g();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.M2.t) self).u(o0);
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
                    ((api.M2.c) o1).$init(o2, o3, o4, o5, o6, o7, o8);
                    return o9;
            }
        }
    }

    /** q(LM2/b;LM2/g;)V */
    public static void q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg1 = ((api.M2.t) self).o(arg1, arg2);
        arg2 = ((api.M2.t) self).f;
        o0 = api.M2.t$d.$allocate();
        ((api.M2.t$d) o0).$init(self, arg1);
        ((api.p2.O) arg2).a(o0);
        return;
    }

    /** r(Z)LM2/t$c; */
    public static Object r(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M2.t) self).d;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = ((api.M2.t) self).h;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    oA1 = api.M2.t.j;
                    o0 = "Session-start already requested in this process, skipping experiment resolution";
                    ((api.F2.n) oA1).debug(o0);
                    return o1;
                case 4:
                    if (arg1 == 0) { block = 7; continue; }
                case 5:
                    oA1 = ((api.M2.t) self).b;
                    arg1 = ((api.M2.r) oA1).h();
                    if (arg1 != 0) { block = 7; continue; }
                case 6:
                    oA1 = api.M2.t.j;
                    o0 = "Telemetry disabled, skipping experiment resolution";
                    ((api.F2.n) oA1).debug(o0);
                    return o1;
                case 7:
                    arg1 = 1;
                    ((api.M2.t) self).h = arg1;
                    oA1 = ((api.N2.d) o0).c();
                    o2 = api.M2.t.j;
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
                    ((api.F2.n) o2).info(o3);
                    o2 = api.M2.t$c.$allocate();
                    i3 = 3;
                    o1 = api.M2.t.p(self, o1, o1, i3, o1);
                    ((api.M2.t$c) o2).$init(o0, oA1, o1);
                    return o2;
            }
        }
    }

    /** s(LM2/i;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M2.t) self).e;
        o1 = api.M2.t$f.$allocate();
        ((api.M2.t$f) o1).$init(arg1, self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** t(LM2/t$c;)LN2/i; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.M2.t) self).c;
                        o1 = ((api.M2.t$c) arg1).a();
                        arg1 = ((api.M2.t$c) arg1).c();
                        arg1 = ((api.M2.w) o0).b(o1, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    o0 = api.M2.t.j;
                    o1 = ((api.N2.i) arg1).a();
                    i1 = ((api.java.util.Map) o1).size();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Session-start response: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = " version(s)";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o0).info(o1);
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.M2.t.j;
                    o1 = "Session-start request failed, using defaults";
                    ((api.F2.n) o0).error(o1, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** u(LM2/h;)LM2/d; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o16 = api.M2.d.$allocate();
                    o1 = ((api.M2.t) o0).b;
                    o2 = ((api.M2.r) o1).a();
                    o1 = ((api.M2.t) o0).b;
                    o3 = ((api.M2.r) o1).b();
                    o4 = ((api.M2.h) arg1).d();
                    o5 = ((api.M2.h) arg1).c();
                    o6 = ((api.M2.h) arg1).g();
                    o1 = ((api.M2.t) o0).b;
                    o7 = ((api.M2.r) o1).e();
                    o8 = ((api.M2.h) arg1).a();
                    o9 = ((api.M2.h) arg1).h();
                    o10 = ((api.M2.h) arg1).b();
                    o11 = ((api.M2.h) arg1).f();
                    o12 = ((api.M2.h) arg1).e();
                    o1 = ((api.M2.t) o0).d;
                    i13 = 0;
                    o13 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i14 = 1;
                    o1 = ((api.N2.d) o1).a(i14);
                    o14 = o1;
                    block = 3; continue;
                case 2:
                    o14 = o13;
                case 3:
                    o1 = ((api.M2.t) o0).d;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i15 = 2;
                    o1 = ((api.N2.d) o1).a(i15);
                    o15 = o1;
                    block = 6; continue;
                case 5:
                    o15 = o13;
                case 6:
                    o1 = ((api.M2.t) o0).d;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    i13 = 3;
                    o1 = ((api.N2.d) o1).a(i13);
                    o17 = o1;
                    block = 9; continue;
                case 8:
                    o17 = o13;
                case 9:
                    o1 = o16;
                    o13 = o14;
                    o14 = o15;
                    o15 = o17;
                    ((api.M2.d) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15);
                    return o16;
            }
        }
    }
}
