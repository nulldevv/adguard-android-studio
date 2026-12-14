package lowered.H;

/** H.y */
public final class y {
    /** LH/y$d; */
    public static Object w;
    /** LC3/n; */
    public static Object x;
    /** LE1/v; */
    public Object c;
    /** LF3/h; */
    public Object d;
    /** LG3/a; */
    public Object e;
    /** LG0/c; */
    public Object f;
    /** Lh/d; */
    public Object g;
    /** LQ0/a; */
    public Object h;
    /** Lx5/n; */
    public Object i;
    /** Lm3/e; */
    public Object j;
    /** Ly2/j; */
    public Object k;
    /** Lm3/N; */
    public Object l;
    /** Ljava/lang/Object; */
    public Object m;
    /** Lm3/L; */
    public Object n;
    /** Lm3/L; */
    public Object o;
    /** Ljava/util/HashMap; */
    public Object p;
    /** Lm3/L; */
    public Object q;
    /** LH/y$g; */
    public Object r;
    /** Lj3/a; */
    public Object s;
    /** Lj3/a; */
    public Object t;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object u;
    /** Lj3/a; */
    public Object v;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.H.y$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.H.y$d) o0).$init(o1);
        api.H.y.w = o0;
        o0 = api.C3.q.a;
        o1 = api.H.x.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.H.y.x = o0;
        return;
    }

    /** <init>(LE1/v;LF3/h;LG3/a;LG0/c;Lh/d;LQ0/a;Lx5/n;Lm3/e;Ly2/j;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0;
        long l4 = 0L;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        o7 = arg7;
        o8 = arg8;
        o9 = arg9;
        o10 = arg10;
        o11 = "storage";
        api.kotlin.jvm.internal.p.g(arg1, o11);
        o11 = "connectivityStateProvider";
        api.kotlin.jvm.internal.p.g(arg2, o11);
        o11 = "deviceScreenManager";
        api.kotlin.jvm.internal.p.g(arg3, o11);
        o11 = "notificationManager";
        api.kotlin.jvm.internal.p.g(o4, o11);
        o11 = "appsProvider";
        api.kotlin.jvm.internal.p.g(o5, o11);
        o11 = "processManager";
        api.kotlin.jvm.internal.p.g(o6, o11);
        o11 = "iconCache";
        api.kotlin.jvm.internal.p.g(o7, o11);
        o11 = "bus";
        api.kotlin.jvm.internal.p.g(o8, o11);
        o11 = "notificationIntentFactory";
        api.kotlin.jvm.internal.p.g(o9, o11);
        o11 = "threading";
        api.kotlin.jvm.internal.p.g(o10, o11);
        ((api.java.lang.Object) self).$init();
        ((api.H.y) o0).c = o1;
        ((api.H.y) o0).d = o2;
        ((api.H.y) o0).e = o3;
        ((api.H.y) o0).f = o4;
        ((api.H.y) o0).g = o5;
        ((api.H.y) o0).h = o6;
        ((api.H.y) o0).i = o7;
        ((api.H.y) o0).j = o8;
        ((api.H.y) o0).k = o9;
        ((api.H.y) o0).l = o10;
        o1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o1).$init();
        ((api.H.y) o0).m = o1;
        o1 = "firewall-manager-app-rules";
        o1 = ((api.m3.N) o10).b(o1);
        ((api.H.y) o0).n = o1;
        o2 = "firewall-manager-notification-rules";
        o2 = ((api.m3.N) o10).b(o2);
        ((api.H.y) o0).o = o2;
        o2 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o2).$init();
        ((api.H.y) o0).p = o2;
        o2 = "firewall-notifications";
        o2 = ((api.m3.N) o10).b(o2);
        ((api.H.y) o0).q = o2;
        o2 = api.H.y$g.$allocate();
        ((api.H.y$g) o2).$init(self);
        ((api.H.y) o0).r = o2;
        o2 = api.j3.a.$allocate();
        o3 = api.j3.b$b.b;
        o4 = api.H.y$j.$allocate();
        ((api.H.y$j) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i9 = 0;
        o9 = null;
        arg1 = o2;
        arg2 = o3;
        iA3 = i7;
        iA4 = i9;
        arg5 = o4;
        iA6 = i5;
        arg7 = o6;
        ((api.j3.a) arg1).$init(arg2, iA3, iA4, arg5, iA6, arg7);
        ((api.H.y) o0).s = o2;
        o2 = api.j3.a.$allocate();
        o4 = api.H.y$w.$allocate();
        ((api.H.y$w) o4).$init(self);
        arg1 = o2;
        arg5 = o4;
        ((api.j3.a) arg1).$init(arg2, iA3, iA4, arg5, iA6, arg7);
        ((api.H.y) o0).t = o2;
        o2 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o2).$init();
        ((api.H.y) o0).u = o2;
        o2 = api.j3.a.$allocate();
        o3 = api.j3.b$a.$allocate();
        l4 = 5000L;
        ((api.j3.b$a) o3).$init(l4);
        o4 = api.H.y$N.$allocate();
        ((api.H.y$N) o4).$init(self);
        i5 = 4;
        arg1 = o2;
        arg2 = o3;
        arg5 = o4;
        iA6 = i5;
        ((api.j3.a) arg1).$init(arg2, iA3, iA4, arg5, iA6, arg7);
        ((api.H.y) o0).v = o2;
        o2 = api.H.y$a.$allocate();
        ((api.H.y$a) o2).$init(self);
        o3 = api.T0.i.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 1;
        arg1 = arg8;
        arg2 = o3;
        iA3 = i4;
        iA4 = i5;
        iA5 = i6;
        arg6 = o2;
        ((api.m3.e) arg1).b(arg2, iA3, iA4, iA5, arg6);
        o2 = api.H.y$b.$allocate();
        ((api.H.y$b) o2).$init(self);
        o3 = api.h.d$e.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        arg2 = o3;
        arg6 = o2;
        ((api.m3.e) arg1).b(arg2, iA3, iA4, iA5, arg6);
        o2 = api.H.y$c.$allocate();
        ((api.H.y$c) o2).$init(self);
        ((api.m3.P) o1).d(o2);
        o1 = api.H.y.x;
        o2 = "Firewall manager is initialized";
        ((api.C3.n) o1).info(o2);
        return;
    }

    /** A5(LH/y;)Ljava/util/List; */
    public static Object A5(Object arg1) throws Throwable {
        arg1 = ((api.H.y) arg1).Sb();
        return arg1;
    }

    /** Ab(LH/y;LH/w;)Z */
    public static int Ab(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.H.y) arg1).Ub(arg2);
        return iA0;
    }

    /** Bb(LH/y;)V */
    public static void Bb(Object arg1) throws Throwable {
        ((api.H.y) arg1).Vb();
        return;
    }

    /** C7(LH/y;)Ly2/j; */
    public static Object C7(Object arg1) throws Throwable {
        arg1 = ((api.H.y) arg1).k;
        return arg1;
    }

    /** Cb(LH/y;Lh/d$e;)V */
    public static void Cb(Object arg1, Object arg2) throws Throwable {
        ((api.H.y) arg1).Wb(arg2);
        return;
    }

    /** D(LH/y;IZ)V */
    public static void D(Object arg1, int arg2, int arg3) throws Throwable {
        ((api.H.y) arg1).Kb(arg2, arg3);
        return;
    }

    /** Db(LH/y;LT0/i;)V */
    public static void Db(Object arg1, Object arg2) throws Throwable {
        ((api.H.y) arg1).Xb(arg2);
        return;
    }

    /** Eb(LH/y;Ljava/util/List;)V */
    public static void Eb(Object arg1, Object arg2) throws Throwable {
        ((api.H.y) arg1).bc(arg2);
        return;
    }

    /** Fb(LH/y;Ljava/util/List;)V */
    public static void Fb(Object arg1, Object arg2) throws Throwable {
        ((api.H.y) arg1).cc(arg2);
        return;
    }

    /** Gb(LH/y;LH/w;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String; */
    public static Object Gb(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.H.y) arg1).fc(arg2, arg3, arg4);
        return arg1;
    }

    /** K1(LH/y;)Lj3/a; */
    public static Object K1(Object arg1) throws Throwable {
        arg1 = ((api.H.y) arg1).s;
        return arg1;
    }

    /** N6(LH/y;)Lx5/n; */
    public static Object N6(Object arg1) throws Throwable {
        arg1 = ((api.H.y) arg1).i;
        return arg1;
    }

    /** O2()LH/y$d; */
    public static Object O2() throws Throwable {
        Object o0 = null;
        o0 = api.H.y.w;
        return o0;
    }

    /** R0(LH/y;)Ljava/util/Map; */
    public static Object R0(Object arg1) throws Throwable {
        arg1 = ((api.H.y) arg1).Lb();
        return arg1;
    }

    /** S2(LH/y;)Ljava/util/List; */
    public static Object S2(Object arg1) throws Throwable {
        arg1 = ((api.H.y) arg1).Qb();
        return arg1;
    }

    /** T9(LH/y;)LG0/c; */
    public static Object T9(Object arg1) throws Throwable {
        arg1 = ((api.H.y) arg1).f;
        return arg1;
    }

    /** U0(LH/y;)Ljava/util/Map; */
    public static Object U0(Object arg1) throws Throwable {
        arg1 = ((api.H.y) arg1).Mb();
        return arg1;
    }

    /** Wb(Lh/d$e;)V */
    public static void Wb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.H.y.x;
        o0 = "\'Apps list changed\' event received";
        ((api.C3.n) arg1).debug(o0);
        arg1 = ((api.H.y) self).n;
        o0 = api.H.y$x.$allocate();
        ((api.H.y$x) o0).$init(self);
        ((api.m3.P) arg1).d(o0);
        return;
    }

    /** Xb(LT0/i;)V */
    public static void Xb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.y) self).q;
        o1 = api.H.y$y.$allocate();
        ((api.H.y$y) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** c2(LH/y;)Lh/d; */
    public static Object c2(Object arg1) throws Throwable {
        arg1 = ((api.H.y) arg1).g;
        return arg1;
    }

    /** e2(LH/y;)Lm3/e; */
    public static Object e2(Object arg1) throws Throwable {
        arg1 = ((api.H.y) arg1).j;
        return arg1;
    }

    /** fa(LH/y;)Ljava/util/HashMap; */
    public static Object fa(Object arg1) throws Throwable {
        arg1 = ((api.H.y) arg1).p;
        return arg1;
    }

    /** o7()LC3/n; */
    public static Object o7() throws Throwable {
        Object o0 = null;
        o0 = api.H.y.x;
        return o0;
    }

    /** s6(LH/y;)LH/B; */
    public static Object s6(Object arg1) throws Throwable {
        arg1 = ((api.H.y) arg1).Tb();
        return arg1;
    }

    /** wb(LH/y;)Lj3/a; */
    public static Object wb(Object arg1) throws Throwable {
        arg1 = ((api.H.y) arg1).t;
        return arg1;
    }

    /** xb(LH/y;)LQ0/a; */
    public static Object xb(Object arg1) throws Throwable {
        arg1 = ((api.H.y) arg1).h;
        return arg1;
    }

    /** yb(LH/y;)LE1/v; */
    public static Object yb(Object arg1) throws Throwable {
        arg1 = ((api.H.y) arg1).c;
        return arg1;
    }

    /** z(LH/y;ILH/u;)V */
    public static void z(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.H.y) arg1).Hb(arg2, arg3);
        return;
    }

    /** zb(LH/y;)Lm3/N; */
    public static Object zb(Object arg1) throws Throwable {
        arg1 = ((api.H.y) arg1).l;
        return arg1;
    }

    /** D2()Z */
    public static int D2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).c;
                    o0 = ((api.E1.v) o0).D2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** D5(Ljava/lang/String;I)V */
    public static void D5(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "packageName";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.H.y) self).r;
        ((api.H.y$g) o0).b(arg1, arg2);
        ((api.H.y) self).P7(arg2);
        return;
    }

    /** D9()Z */
    public static int D9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.y) self).c;
                        o1 = ((api.E1.v) o1).g3();
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.H.B) o1).b();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.H.y) self).Rb();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 2; continue;
                case 6:
                    bridge.Runtime.unlock(o0);
                    return i1;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** F8()Ljava/util/Map; */
    public static Object F8(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.y) self).u;
        o0 = api.f7.L.u(o0);
        return o0;
    }

    /** G2()Z */
    public static int G2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).c;
                    o0 = ((api.E1.v) o0).G2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** H6()Ljava/util/Map; */
    public static Object H6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.y) self).o;
        o1 = api.H.y$B.$allocate();
        ((api.H.y$B) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        o0 = ((api.m3.s) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** Hb(ILH/u;)V */
    public static void Hb(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H.y.S2(self);
                    o0 = api.f7.q.b1(o0);
                    o1 = ((api.H.y) self).g;
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.h.d) o1).w(i2);
                    o2 = api.java.lang.Integer.valueOf(arg1);
                    o1 = ((api.java.util.Map) o1).get(o2);
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.H.y.x;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No group associated with uid ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ", cannot update custom firewall rules list";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.n) arg2).debug(oA1);
                    return;
                case 2:
                    oA1 = api.z1.l.$allocate();
                    o4 = ((api.z1.l) arg2).c();
                    o5 = ((api.z1.l) arg2).d();
                    o6 = ((api.z1.l) arg2).e();
                    o7 = ((api.z1.l) arg2).f();
                    o8 = ((api.z1.l) arg2).g();
                    o2 = oA1;
                    ((api.z1.l) o2).$init(o3, o4, o5, o6, o7, o8);
                    ((api.java.util.List) o0).add(oA1);
                    api.H.y.Eb(self, o0);
                    return;
            }
        }
    }

    /** Ib(ILH/u;)V */
    public static void Ib(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = "firewallRule";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.H.y) self).n;
        o1 = api.H.y$i.$allocate();
        ((api.H.y$i) o1).$init(self, arg1, arg2);
        oA1 = api.m3.Q.a(o0, o1);
        ((api.m3.s) oA1).c();
        return;
    }

    /** J8(I)Z */
    public static int J8(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H.y$s.e;
                    oA1 = ((api.H.y) self).Pb(arg1, o0);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Boolean) oA1).booleanValue();
                    block = 3; continue;
                case 2:
                    oA1 = ((api.H.y) self).Tb();
                    arg1 = ((api.H.B) oA1).c();
                case 3:
                    return arg1;
            }
        }
    }

    /** Jb(LX/a;)V */
    public static void Jb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.X.a) arg1).d();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.H.y) self).G2();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.H.y) self).setEnabled(i0);
                case 3:
                    o0 = ((api.X.a) arg1).g();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.H.y) self).O1();
                    if (i1 == i0) { block = 6; continue; }
                case 5:
                    ((api.H.y) self).e8(i0);
                case 6:
                    o0 = ((api.X.a) arg1).c();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.H.y) self).Y2();
                    if (i1 == i0) { block = 9; continue; }
                case 8:
                    ((api.H.y) self).ua(i0);
                case 9:
                    o0 = ((api.X.a) arg1).h();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.H.y) self).D2();
                    if (i1 == i0) { block = 12; continue; }
                case 11:
                    ((api.H.y) self).pa(i0);
                case 12:
                    o0 = ((api.X.a) arg1).f();
                    if (o0 == null) { block = 17; continue; }
                case 13:
                    o1 = ((api.H.y) self).m;
                    bridge.Runtime.lock(o1);
                case 14:
                    try {
                        o2 = ((api.H.y) self).Tb();
                        i3 = ((api.H.B) o0).a();
                        ((api.H.B) o2).f(i3);
                        i3 = ((api.H.B) o0).b();
                        ((api.H.B) o2).g(i3);
                        i3 = ((api.H.B) o0).c();
                        ((api.H.B) o2).h(i3);
                        i3 = ((api.H.B) o0).d();
                        ((api.H.B) o2).i(i3);
                        i0 = ((api.H.B) o0).e();
                        ((api.H.B) o2).j(i0);
                        ((api.H.y) self).dc(o2);
                        o0 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    bridge.Runtime.unlock(o1);
                    block = 17; continue;
                case 16:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) arg1;
                case 17:
                    o0 = ((api.X.a) arg1).b();
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    o1 = ((api.H.y) self).n;
                    o2 = api.H.y$k.$allocate();
                    ((api.H.y$k) o2).$init(self, o0);
                    o0 = api.m3.Q.a(o1, o2);
                    ((api.m3.s) o0).c();
                case 19:
                    arg1 = ((api.X.a) arg1).e();
                    if (arg1 == null) { block = 21; continue; }
                case 20:
                    o0 = ((api.H.y) self).o;
                    o1 = api.H.y$l.$allocate();
                    ((api.H.y$l) o1).$init(self, arg1);
                    arg1 = api.m3.Q.a(o0, o1);
                    ((api.m3.s) arg1).c();
                case 21:
                    return;
            }
        }
    }

    /** Kb(IZ)V */
    public static void Kb(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null, oA2 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).g;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.d) o0).w(i1);
                    o1 = api.java.lang.Integer.valueOf(arg1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    oA2 = api.H.y.x;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to find installed app for uid ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.n) oA2).debug(oA1);
                    return;
                case 2:
                    oA1 = api.H.y.A5(self);
                    oA1 = api.f7.q.b1(oA1);
                    o1 = ((api.java.lang.Iterable) oA1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.z1.k.class);
                    o3 = ((api.z1.k) o3).d();
                    o3 = api.f7.q.d1(o3);
                    o4 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 3; continue; }
                case 6:
                    o5 = ((api.java.util.Iterator) o4).next();
                    i5 = ((api.java.util.Set) o3).contains(o5);
                    if (i5 == 0) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = 0;
                    o2 = null;
                case 9:
                    o2 = bridge.Runtime.cast(o2, api.z1.k.class);
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    ((api.z1.k) o2).e(arg2);
                    block = 12; continue;
                case 11:
                    o1 = api.z1.k.$allocate();
                    ((api.z1.k) o1).$init(o0, arg2);
                    ((api.java.util.List) oA1).add(o1);
                case 12:
                    api.H.y.Fb(self, oA1);
                    oA1 = ((api.H.y) self).t;
                    ((api.j3.a) oA1).g();
                    return;
            }
        }
    }

    /** L5()V */
    public static void L5(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.y) self).u;
        ((api.java.util.concurrent.ConcurrentHashMap) o0).clear();
        return;
    }

    /** Lb()Ljava/util/Map; */
    public static Object Lb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i3 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).Qb();
                    o1 = self;
                    o2 = ((api.H.y) o1).g;
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.h.d) o2).w(i3);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o4 = ((api.java.util.Map) o2).entrySet();
                    o4 = ((api.java.util.Set) o4).iterator();
                case 1:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    i6 = 10;
                    if (i5 == 0) { block = 6; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o7 = ((api.java.util.Map$Entry) o5).getKey();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Number.class);
                    i7 = ((api.java.lang.Number) o7).intValue();
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    o5 = bridge.Runtime.cast(o5, api.java.util.List.class);
                    o8 = api.java.util.ArrayList.$allocate();
                    i6 = api.f7.q.x(o5, i6);
                    ((api.java.util.ArrayList) o8).$init(i6);
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 3:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o9 = api.java.lang.Integer.valueOf(i7);
                    o6 = api.e7.t.a(o6, o9);
                    ((api.java.util.Collection) o8).add(o6);
                    block = 3; continue;
                case 5:
                    api.f7.q.C(o3, o8);
                    block = 1; continue;
                case 6:
                    o3 = api.f7.L.s(o3);
                    o4 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o4).$init();
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i7 = ((api.java.util.Iterator) o0).hasNext();
                    if (i7 == 0) { block = 12; continue; }
                case 8:
                    o7 = ((api.java.util.Iterator) o0).next();
                    o7 = bridge.Runtime.cast(o7, api.z1.l.class);
                    o8 = ((api.z1.l) o7).h();
                    o9 = api.java.util.ArrayList.$allocate();
                    i10 = api.f7.q.x(o8, i6);
                    ((api.java.util.ArrayList) o9).$init(i10);
                    o8 = ((api.java.lang.Iterable) o8).iterator();
                case 9:
                    i10 = ((api.java.util.Iterator) o8).hasNext();
                    if (i10 == 0) { block = 11; continue; }
                case 10:
                    o10 = ((api.java.util.Iterator) o8).next();
                    o10 = bridge.Runtime.cast(o10, api.java.lang.String.class);
                    o10 = api.e7.t.a(o10, o7);
                    ((api.java.util.Collection) o9).add(o10);
                    block = 9; continue;
                case 11:
                    api.f7.q.C(o5, o9);
                    block = 7; continue;
                case 12:
                    o0 = ((api.java.lang.Iterable) o5).iterator();
                case 13:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 20; continue; }
                case 14:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.e7.n.class);
                    o6 = ((api.e7.n) o5).a();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o5 = ((api.e7.n) o5).b();
                    o5 = bridge.Runtime.cast(o5, api.z1.l.class);
                    o7 = ((api.java.util.Map) o3).get(o6);
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Integer.class);
                    o8 = ", cannot assemble custom firewall rule bundle";
                    if (o7 == null) { block = 19; continue; }
                case 15:
                    i10 = ((api.java.lang.Integer) o7).intValue();
                    o6 = ((api.java.util.HashMap) o4).get(o7);
                    if (o6 != null) { block = 13; continue; }
                case 16:
                    o6 = ((api.java.util.Map) o2).get(o7);
                    o11 = o6;
                    o11 = bridge.Runtime.cast(o11, api.java.util.List.class);
                    if (o11 != null) { block = 18; continue; }
                case 17:
                    o5 = api.H.y.x;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "No group associated with UID ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(i10);
                    ((api.java.lang.StringBuilder) o6).append(o8);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.n) o5).debug(o6);
                    block = 13; continue;
                case 18:
                    o6 = api.H.u.$allocate();
                    o12 = ((api.z1.l) o5).c();
                    o13 = ((api.z1.l) o5).d();
                    o14 = ((api.z1.l) o5).e();
                    o15 = ((api.z1.l) o5).f();
                    o16 = ((api.z1.l) o5).g();
                    o9 = o6;
                    ((api.H.u) o9).$init(i10, o11, o12, o13, o14, o15, o16);
                    ((api.java.util.Map) o4).put(o7, o6);
                    block = 13; continue;
                case 19:
                    o5 = api.H.y.x;
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o9 = "No UID associated with packageName ";
                    ((api.java.lang.StringBuilder) o7).append(o9);
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.n) o5).debug(o6);
                    block = 13; continue;
                case 20:
                    return o4;
            }
        }
    }

    /** M6(IZ)Lm3/s; */
    public static Object M6(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.H.y) self).o;
        o1 = api.H.y$H.$allocate();
        ((api.H.y$H) o1).$init(self, arg1, arg2);
        oA1 = api.m3.Q.a(o0, o1);
        return oA1;
    }

    /** Mb()Ljava/util/Map; */
    public static Object Mb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).Sb();
                    o1 = ((api.H.y) self).g;
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.h.d) o1).w(i2);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = ((api.java.util.Map) o1).entrySet();
                    o3 = ((api.java.util.Set) o3).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    i5 = 10;
                    if (i4 == 0) { block = 6; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o4).getKey();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Number.class);
                    i6 = ((api.java.lang.Number) o6).intValue();
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    o7 = api.java.util.ArrayList.$allocate();
                    i5 = api.f7.q.x(o4, i5);
                    ((api.java.util.ArrayList) o7).$init(i5);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o8 = api.java.lang.Integer.valueOf(i6);
                    o5 = api.e7.t.a(o5, o8);
                    ((api.java.util.Collection) o7).add(o5);
                    block = 3; continue;
                case 5:
                    api.f7.q.C(o2, o7);
                    block = 1; continue;
                case 6:
                    o2 = api.f7.L.s(o2);
                    o3 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o3).$init();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i6 = ((api.java.util.Iterator) o0).hasNext();
                    if (i6 == 0) { block = 12; continue; }
                case 8:
                    o6 = ((api.java.util.Iterator) o0).next();
                    o6 = bridge.Runtime.cast(o6, api.z1.k.class);
                    o7 = ((api.z1.k) o6).d();
                    o8 = api.java.util.ArrayList.$allocate();
                    i9 = api.f7.q.x(o7, i5);
                    ((api.java.util.ArrayList) o8).$init(i9);
                    o7 = ((api.java.lang.Iterable) o7).iterator();
                case 9:
                    i9 = ((api.java.util.Iterator) o7).hasNext();
                    if (i9 == 0) { block = 11; continue; }
                case 10:
                    o9 = ((api.java.util.Iterator) o7).next();
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    o9 = api.e7.t.a(o9, o6);
                    ((api.java.util.Collection) o8).add(o9);
                    block = 9; continue;
                case 11:
                    api.f7.q.C(o4, o8);
                    block = 7; continue;
                case 12:
                    o0 = ((api.java.lang.Iterable) o4).iterator();
                case 13:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 20; continue; }
                case 14:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.e7.n.class);
                    o5 = ((api.e7.n) o4).a();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o4 = ((api.e7.n) o4).b();
                    o4 = bridge.Runtime.cast(o4, api.z1.k.class);
                    o6 = ((api.java.util.Map) o2).get(o5);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Integer.class);
                    o7 = ", cannot assemble firewall notification rules";
                    if (o6 == null) { block = 19; continue; }
                case 15:
                    i5 = ((api.java.lang.Integer) o6).intValue();
                    o8 = ((api.java.util.HashMap) o3).get(o6);
                    if (o8 != null) { block = 13; continue; }
                case 16:
                    o8 = ((api.java.util.Map) o1).get(o6);
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    if (o8 != null) { block = 18; continue; }
                case 17:
                    o4 = api.H.y.x;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o8 = "No group associated with UID ";
                    ((api.java.lang.StringBuilder) o6).append(o8);
                    ((api.java.lang.StringBuilder) o6).append(i5);
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.n) o4).debug(o5);
                    block = 13; continue;
                case 18:
                    o7 = api.H.z.$allocate();
                    i4 = ((api.z1.k) o4).c();
                    ((api.H.z) o7).$init(i5, o8, i4);
                    ((api.java.util.Map) o3).put(o6, o7);
                    block = 13; continue;
                case 19:
                    o4 = api.H.y.x;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o8 = "No UID associated with packageName ";
                    ((api.java.lang.StringBuilder) o6).append(o8);
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.n) o4).debug(o5);
                    block = 13; continue;
                case 20:
                    return o3;
            }
        }
    }

    /** N4(I)Z */
    public static int N4(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H.y$o.e;
                    oA1 = ((api.H.y) self).Pb(arg1, o0);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Boolean) oA1).booleanValue();
                    block = 3; continue;
                case 2:
                    oA1 = ((api.H.y) self).Tb();
                    arg1 = ((api.H.B) oA1).a();
                case 3:
                    return arg1;
            }
        }
    }

    /** N5(Z)V */
    public static void N5(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.y) self).Tb();
                        ((api.H.B) o1).j(arg1);
                        ((api.H.y) self).dc(o1);
                        oA1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** Nb(I)Le7/n; */
    public static Object Nb(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.H.y) self).G2();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.H.y) self).v;
                    o0 = ((api.j3.a) o0).b();
                    o2 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = ((api.H.y) self).r;
                    i0 = ((api.H.y$g) o0).d(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.H.y.x;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "App with uid ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    oA1 = " is temporary allowed";
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o0).info(oA1);
                    return o1;
                case 5:
                    o0 = ((api.H.y) self).d;
                    o0 = ((api.F3.h) o0).a();
                    o4 = ((api.F3.f) o0).b();
                    i5 = ((api.F3.f) o0).c();
                    o0 = ((api.H.y) self).e;
                    i0 = ((api.G3.a) o0).b();
                    i6 = i0 ^ 1;
                    o0 = ((api.H.y) self).n;
                    o7 = api.H.y$m.$allocate();
                    o1 = o7;
                    o2 = self;
                    i3 = arg1;
                    ((api.H.y$m) o1).$init(o2, i3, o4, i5, i6);
                    oA1 = api.m3.Q.a(o0, o7);
                    oA1 = ((api.m3.s) oA1).c();
                    oA1 = bridge.Runtime.cast(oA1, api.e7.n.class);
                    return oA1;
                case 6:
                    return o1;
            }
        }
    }

    /** O1()Z */
    public static int O1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).c;
                    o0 = ((api.E1.v) o0).O1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** Ob()LX/a; */
    public static Object Ob(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0;
        o8 = api.X.a.$allocate();
        i0 = ((api.H.y) self).G2();
        o1 = api.java.lang.Boolean.valueOf(i0);
        i0 = ((api.H.y) self).O1();
        o2 = api.java.lang.Boolean.valueOf(i0);
        i0 = ((api.H.y) self).Y2();
        o3 = api.java.lang.Boolean.valueOf(i0);
        o0 = ((api.H.y) self).c;
        o4 = ((api.E1.v) o0).g3();
        o0 = ((api.H.y) self).c;
        o5 = ((api.E1.v) o0).d3();
        i0 = ((api.H.y) self).D2();
        o6 = api.java.lang.Boolean.valueOf(i0);
        o0 = ((api.H.y) self).c;
        o7 = ((api.E1.v) o0).a3();
        o0 = o8;
        ((api.X.a) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }

    /** P7(I)V */
    public static void P7(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.y) self).q;
        o1 = api.H.y$n.$allocate();
        ((api.H.y$n) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** Pb(ILkotlin/jvm/functions/Function1;)Ljava/lang/Boolean; */
    public static Object Pb(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.H.y) self).n;
        o1 = api.H.y$q.$allocate();
        ((api.H.y$q) o1).$init(self, arg1, arg2);
        oA1 = ((api.m3.L) o0).b(o1);
        oA1 = bridge.Runtime.cast(oA1, api.C5.b.class);
        oA1 = ((api.C5.b) oA1).a();
        oA1 = bridge.Runtime.cast(oA1, api.java.lang.Boolean.class);
        return oA1;
    }

    /** Qb()Ljava/util/List; */
    public static Object Qb(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).c;
                    o0 = ((api.E1.v) o0).d3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.H.x$b.a;
                    o0 = ((api.H.x$b) o0).a();
                case 2:
                    return o0;
            }
        }
    }

    /** R5()Z */
    public static int R5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.y) self).c;
                        o1 = ((api.E1.v) o1).g3();
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.H.B) o1).c();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.H.y) self).Rb();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 2; continue;
                case 6:
                    bridge.Runtime.unlock(o0);
                    return i1;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** R6(I)Z */
    public static int R6(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H.y$p.e;
                    oA1 = ((api.H.y) self).Pb(arg1, o0);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Boolean) oA1).booleanValue();
                    block = 3; continue;
                case 2:
                    oA1 = ((api.H.y) self).Tb();
                    arg1 = ((api.H.B) oA1).b();
                case 3:
                    return arg1;
            }
        }
    }

    /** Rb()LH/B; */
    public static Object Rb(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.H.x$b.a;
        o0 = ((api.H.x$b) o0).c();
        return o0;
    }

    /** Sb()Ljava/util/List; */
    public static Object Sb(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).c;
                    o0 = ((api.E1.v) o0).a3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.H.x$b.a;
                    o0 = ((api.H.x$b) o0).b();
                case 2:
                    return o0;
            }
        }
    }

    /** T7(ILjava/lang/Boolean;)Lm3/s; */
    public static Object T7(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.H.y) self).n;
        o1 = api.H.y$L.$allocate();
        ((api.H.y$L) o1).$init(self, arg1, arg2);
        oA1 = api.m3.Q.a(o0, o1);
        return oA1;
    }

    /** Ta(I)V */
    public static void Ta(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.y) self).q;
        o1 = api.H.y$z.$allocate();
        ((api.H.y$z) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** Tb()LH/B; */
    public static Object Tb(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).c;
                    o0 = ((api.E1.v) o0).g3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.y) self).Rb();
                case 2:
                    return o0;
            }
        }
    }

    /** U3(Z)V */
    public static void U3(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.y) self).Tb();
                        ((api.H.B) o1).i(arg1);
                        ((api.H.y) self).dc(o1);
                        oA1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** U5(Z)V */
    public static void U5(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.y) self).Tb();
                        ((api.H.B) o1).g(arg1);
                        ((api.H.y) self).dc(o1);
                        oA1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** U6(ILjava/lang/Boolean;)Lm3/s; */
    public static Object U6(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.H.y) self).n;
        o1 = api.H.y$K.$allocate();
        ((api.H.y$K) o1).$init(self, arg1, arg2);
        oA1 = api.m3.Q.a(o0, o1);
        return oA1;
    }

    /** Ub(LH/w;)Z */
    public static int Ub(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.H.m ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 9; continue;
                case 2:
                    i0 = (arg1 instanceof api.H.n ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    i0 = (arg1 instanceof api.H.k ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    i0 = (arg1 instanceof api.H.o ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = (arg1 instanceof api.H.l ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    iA1 = 0;
                    arg1 = null;
                    block = 20; continue;
                case 10:
                    i0 = (arg1 instanceof api.H.r ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    block = 19; continue;
                case 12:
                    i0 = (arg1 instanceof api.H.s ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    block = 19; continue;
                case 14:
                    i0 = (arg1 instanceof api.H.p ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    block = 19; continue;
                case 16:
                    i0 = (arg1 instanceof api.H.t ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    iA1 = (arg1 instanceof api.H.q ? 1 : 0);
                    if (iA1 == 0) { block = 21; continue; }
                case 19:
                    iA1 = 1;
                case 20:
                    return iA1;
                case 21:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** V9()Ljava/lang/Object; */
    public static Object V9(Object self) throws Throwable {
        Object o0 = null;
        ((api.H.y) self).Zb();
        o0 = api.e7.E.a;
        return o0;
    }

    /** Vb()V */
    public static void Vb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).g;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.d) o0).w(i1);
                    o2 = ((api.H.y) self).Qb();
                    o3 = ((api.java.lang.Iterable) o2).iterator();
                    i4 = i1;
                case 1:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    i6 = 1;
                    if (i5 == 0) { block = 18; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.z1.l.class);
                    o7 = api.H.y$u.$allocate();
                    ((api.H.y$u) o7).$init(o5);
                    o7 = api.x3.o.a(o0, o7);
                    if (o7 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o8 = ((api.z1.l) o5).h();
                    o7 = ((api.java.util.Map$Entry) o7).getValue();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Iterable.class);
                    o7 = api.f7.q.H0(o8, o7);
                    o7 = api.f7.q.c0(o7);
                    o8 = ((api.z1.l) o5).h();
                    if (o8 != null) { block = 7; continue; }
                case 5:
                    if (o7 != null) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    if (o8 == null) { block = 17; continue; }
                case 8:
                    if (o7 != null) { block = 10; continue; }
                case 9:
                    block = 17; continue;
                case 10:
                    i9 = ((api.java.util.Collection) o8).size();
                    i10 = ((api.java.util.Collection) o7).size();
                    if (i9 == i10) { block = 12; continue; }
                case 11:
                    block = 17; continue;
                case 12:
                    o8 = api.f7.q.b1(o8);
                    o9 = ((api.java.util.Collection) o7).iterator();
                case 13:
                    i10 = ((api.java.util.Iterator) o9).hasNext();
                    if (i10 == 0) { block = 1; continue; }
                case 14:
                    o10 = ((api.java.util.Iterator) o9).next();
                    i11 = ((api.java.util.List) o8).contains(o10);
                    if (i11 != 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    ((api.java.util.List) o8).remove(o10);
                    block = 13; continue;
                case 17:
                    ((api.z1.l) o5).n(o7);
                    i4 = i6;
                    block = 1; continue;
                case 18:
                    if (i4 == 0) { block = 20; continue; }
                case 19:
                    ((api.H.y) self).bc(o2);
                case 20:
                    o2 = ((api.H.y) self).Sb();
                    o3 = ((api.java.lang.Iterable) o2).iterator();
                case 21:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 38; continue; }
                case 22:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.z1.k.class);
                    o5 = api.H.y$v.$allocate();
                    ((api.H.y$v) o5).$init(o4);
                    o5 = api.x3.o.a(o0, o5);
                    if (o5 != null) { block = 24; continue; }
                case 23:
                    block = 21; continue;
                case 24:
                    o7 = ((api.z1.k) o4).d();
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Iterable.class);
                    o5 = api.f7.q.H0(o7, o5);
                    o5 = api.f7.q.c0(o5);
                    o7 = ((api.z1.k) o4).d();
                    if (o7 != null) { block = 27; continue; }
                case 25:
                    if (o5 != null) { block = 27; continue; }
                case 26:
                    block = 21; continue;
                case 27:
                    if (o7 == null) { block = 37; continue; }
                case 28:
                    if (o5 != null) { block = 30; continue; }
                case 29:
                    block = 37; continue;
                case 30:
                    i8 = ((api.java.util.Collection) o7).size();
                    i9 = ((api.java.util.Collection) o5).size();
                    if (i8 == i9) { block = 32; continue; }
                case 31:
                    block = 37; continue;
                case 32:
                    o7 = api.f7.q.b1(o7);
                    o8 = ((api.java.util.Collection) o5).iterator();
                case 33:
                    i9 = ((api.java.util.Iterator) o8).hasNext();
                    if (i9 == 0) { block = 21; continue; }
                case 34:
                    o9 = ((api.java.util.Iterator) o8).next();
                    i10 = ((api.java.util.List) o7).contains(o9);
                    if (i10 != 0) { block = 36; continue; }
                case 35:
                    block = 37; continue;
                case 36:
                    ((api.java.util.List) o7).remove(o9);
                    block = 33; continue;
                case 37:
                    ((api.z1.k) o4).f(o5);
                    i1 = i6;
                    block = 21; continue;
                case 38:
                    if (i1 == 0) { block = 40; continue; }
                case 39:
                    ((api.H.y) self).cc(o2);
                case 40:
                    return;
            }
        }
    }

    /** W8(Z)V */
    public static void W8(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.y) self).Tb();
                        ((api.H.B) o1).h(arg1);
                        ((api.H.y) self).dc(o1);
                        oA1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** Y2()Z */
    public static int Y2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).c;
                    o0 = ((api.E1.v) o0).Y2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** Yb(ILcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V */
    public static void Yb(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H.y$h.a;
                    i1 = ((api.java.lang.Enum) arg2).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 7; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    iA2 = 3;
                    if (i0 == iA2) { block = 6; continue; }
                case 3:
                    arg1 = 4;
                    if (i0 != arg1) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    oA1 = api.e7.l.$allocate();
                    ((api.e7.l) oA1).$init();
                    throw (Throwable) oA1;
                case 6:
                    arg2 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Cellular;
                case 7:
                    o0 = ((api.H.y) self).u;
                    o1 = api.H.C.$allocate();
                    ((api.H.C) o1).$init(arg1, arg2);
                    lA1 = api.java.lang.System.currentTimeMillis();
                    oA1 = api.java.lang.Long.valueOf(lA1);
                    ((api.java.util.Map) o0).put(o1, oA1);
                    oA1 = ((api.H.y) self).j;
                    arg2 = api.H.x$c.a;
                    o0 = api.H.x$c.class;
                    o0 = api.kotlin.jvm.internal.H.b(o0);
                    ((api.m3.e) oA1).a(o0, arg2);
                    return;
            }
        }
    }

    /** Z4(I)Z */
    public static int Z4(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H.y$r.e;
                    oA1 = ((api.H.y) self).Pb(arg1, o0);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Boolean) oA1).booleanValue();
                    block = 3; continue;
                case 2:
                    oA1 = ((api.H.y) self).Tb();
                    arg1 = ((api.H.B) oA1).e();
                case 3:
                    return arg1;
            }
        }
    }

    /** Z5(ILjava/lang/Boolean;)Lm3/s; */
    public static Object Z5(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.H.y) self).n;
        o1 = api.H.y$J.$allocate();
        ((api.H.y$J) o1).$init(self, arg1, arg2);
        oA1 = api.m3.Q.a(o0, o1);
        return oA1;
    }

    /** Z6(I)LH/A; */
    public static Object Z6(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).Nb(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.e7.n) o0).d();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.class);
                    ((api.H.y) self).Yb(arg1, o1);
                    o0 = ((api.e7.n) o0).c();
                    o0 = bridge.Runtime.cast(o0, api.H.A.class);
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o1 = api.H.y.x;
                    o2 = ((api.H.A) o0).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Chosen firewall strategy for uid ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    o4 = ": \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = "\'";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o1).debug(o2);
                    i1 = (o0 instanceof api.H.w ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.H.w.class);
                    ((api.H.y) self).ec(arg1, o1);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** Zb()V */
    public static void Zb(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.y) self).n;
        o1 = api.H.y$D.$allocate();
        ((api.H.y$D) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        ((api.m3.s) o0).c();
        return;
    }

    /** a5()V */
    public static void a5(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).c;
                    i1 = 0;
                    o1 = null;
                    ((api.E1.v) o0).i3(o1);
                    o0 = ((api.H.y) self).c;
                    ((api.E1.v) o0).h3(o1);
                    o0 = ((api.H.y) self).c;
                    ((api.E1.v) o0).f3(o1);
                    o0 = ((api.H.y) self).c;
                    ((api.E1.v) o0).e3(o1);
                    ((api.H.y) self).Zb();
                    o0 = ((api.H.y) self).m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o2 = ((api.H.y) self).c;
                        ((api.E1.v) o2).Z2(o1);
                        o1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    ((api.H.y) self).ac();
                    return;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** ac()V */
    public static void ac(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.y) self).o;
        o1 = api.H.y$E.$allocate();
        ((api.H.y$E) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        ((api.m3.s) o0).c();
        return;
    }

    /** bc(Ljava/util/List;)V */
    public static void bc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.y) self).c;
        ((api.E1.v) o0).c3(arg1);
        return;
    }

    /** cc(Ljava/util/List;)V */
    public static void cc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.y) self).c;
        ((api.E1.v) o0).b3(arg1);
        return;
    }

    /** da(Z)V */
    public static void da(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.y) self).Tb();
                        ((api.H.B) o1).f(arg1);
                        ((api.H.y) self).dc(o1);
                        oA1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** dc(LH/B;)V */
    public static void dc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.y) self).c;
        ((api.E1.v) o0).Z2(arg1);
        return;
    }

    /** e5(ILjava/lang/Boolean;)Lm3/s; */
    public static Object e5(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.H.y) self).n;
        o1 = api.H.y$F.$allocate();
        ((api.H.y$F) o1).$init(self, arg1, arg2);
        oA1 = api.m3.Q.a(o0, o1);
        return oA1;
    }

    /** e8(Z)V */
    public static void e8(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.H.y) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.v) o0).h3(oA1);
        return;
    }

    /** ec(ILH/w;)V */
    public static void ec(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.y) self).q;
        o1 = api.H.y$M.$allocate();
        ((api.H.y$M) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** fc(LH/w;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String; */
    public static Object fc(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.H.k ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.l.aa;
                    block = 20; continue;
                case 2:
                    i0 = (arg1 instanceof api.H.l ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.l.ba;
                    block = 20; continue;
                case 4:
                    i0 = (arg1 instanceof api.H.n ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    iA1 = api.e.l.da;
                    block = 20; continue;
                case 6:
                    i0 = (arg1 instanceof api.H.o ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    iA1 = api.e.l.ea;
                    block = 20; continue;
                case 8:
                    i0 = (arg1 instanceof api.H.p ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    iA1 = api.e.l.fa;
                    block = 20; continue;
                case 10:
                    i0 = (arg1 instanceof api.H.q ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    iA1 = api.e.l.ga;
                    block = 20; continue;
                case 12:
                    i0 = (arg1 instanceof api.H.s ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    iA1 = api.e.l.ia;
                    block = 20; continue;
                case 14:
                    i0 = (arg1 instanceof api.H.t ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    iA1 = api.e.l.ja;
                    block = 20; continue;
                case 16:
                    i0 = (arg1 instanceof api.H.m ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    iA1 = api.e.l.ca;
                    block = 20; continue;
                case 18:
                    iA1 = (arg1 instanceof api.H.r ? 1 : 0);
                    if (iA1 == 0) { block = 21; continue; }
                case 19:
                    iA1 = api.e.l.ha;
                case 20:
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                    arg1 = ((api.android.content.Context) arg2).getString(iA1, arg3);
                    arg2 = "getString(...)";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                    return arg1;
                case 21:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** gb(I)Z */
    public static int gb(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H.y$t.e;
                    oA1 = ((api.H.y) self).Pb(arg1, o0);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Boolean) oA1).booleanValue();
                    block = 3; continue;
                case 2:
                    oA1 = ((api.H.y) self).Tb();
                    arg1 = ((api.H.B) oA1).d();
                case 3:
                    return arg1;
            }
        }
    }

    /** k7(ILjava/lang/Boolean;)Lm3/s; */
    public static Object k7(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.H.y) self).n;
        o1 = api.H.y$G.$allocate();
        ((api.H.y$G) o1).$init(self, arg1, arg2);
        oA1 = api.m3.Q.a(o0, o1);
        return oA1;
    }

    /** l5(I)LH/u; */
    public static Object l5(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.H.y) self).n;
        o1 = api.H.y$C.$allocate();
        ((api.H.y$C) o1).$init(self, arg1);
        oA1 = ((api.m3.L) o0).b(o1);
        oA1 = bridge.Runtime.cast(oA1, api.C5.b.class);
        oA1 = ((api.C5.b) oA1).a();
        oA1 = bridge.Runtime.cast(oA1, api.H.u.class);
        return oA1;
    }

    /** lb()Z */
    public static int lb(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.y) self).c;
                        o1 = ((api.E1.v) o1).g3();
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.H.B) o1).a();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.H.y) self).Rb();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 2; continue;
                case 6:
                    bridge.Runtime.unlock(o0);
                    return i1;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** m7(I)Z */
    public static int m7(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.y) self).r;
        arg1 = ((api.H.y$g) o0).d(arg1);
        return arg1;
    }

    /** n7(IZ)V */
    public static void n7(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.y) self).o;
        o1 = api.H.y$I.$allocate();
        ((api.H.y$I) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.X.a.class);
        ((api.H.y) self).Jb(arg1);
        return;
    }

    /** pa(Z)V */
    public static void pa(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.H.y) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.v) o0).e3(oA1);
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.y) self).Ob();
        return o0;
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.H.y) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.v) o0).i3(oA1);
        return;
    }

    /** u5()Z */
    public static int u5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.y) self).c;
                        o1 = ((api.E1.v) o1).g3();
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.H.B) o1).e();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.H.y) self).Rb();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 2; continue;
                case 6:
                    bridge.Runtime.unlock(o0);
                    return i1;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** ua(Z)V */
    public static void ua(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.H.y) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.v) o0).f3(oA1);
        return;
    }

    /** y6(ILH/u;)Ljava/lang/Object; */
    public static Object y6(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        ((api.H.y) self).Ib(arg1, arg2);
        oA1 = api.e7.E.a;
        return oA1;
    }

    /** y8(I)Z */
    public static int y8(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.y) self).r;
        arg1 = ((api.H.y$g) o0).e(arg1);
        return arg1;
    }

    /** z4()Z */
    public static int z4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.y) self).m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.y) self).c;
                        o1 = ((api.E1.v) o1).g3();
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.H.B) o1).d();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.H.y) self).Rb();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 2; continue;
                case 6:
                    bridge.Runtime.unlock(o0);
                    return i1;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** z8()Ljava/util/Map; */
    public static Object z8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.y) self).n;
        o1 = api.H.y$A.$allocate();
        ((api.H.y$A) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        o0 = ((api.m3.s) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }
}
