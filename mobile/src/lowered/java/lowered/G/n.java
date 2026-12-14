package lowered.G;

/** G.n */
public final class n {
    /** LG/n$c; */
    public static Object s;
    /** LC3/n; */
    public static Object t;
    /** LA1/c; */
    public Object c;
    /** Lm3/e; */
    public Object d;
    /** LD1/a; */
    public Object e;
    /** Lq4/a; */
    public Object f;
    /** Lr4/b; */
    public Object g;
    /** Lh/l; */
    public Object h;
    /** LX3/c; */
    public Object i;
    /** LG/c; */
    public Object j;
    /** Lm3/N; */
    public Object k;
    /** Lm3/L; */
    public Object l;
    /** LG/n$b; */
    public Object m;
    /** Lm3/H; */
    public Object n;
    /** Lcom/adguard/corelibs/proxy/DefaultFilteringSettings; */
    public Object o;
    /** LG/b; */
    public Object p;
    /** Le7/g; */
    public Object q;
    /** Le7/g; */
    public Object r;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.G.n$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.G.n$c) o0).$init(o1);
        api.G.n.s = o0;
        o0 = api.C3.q.a;
        o1 = api.G.n.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.G.n.t = o0;
        return;
    }

    /** <init>(LA1/c;Lm3/e;LD1/a;Lq4/a;Lr4/b;Lh/l;LX3/c;LG/c;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "zipperFactory";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "filterAppsStore";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        ((api.java.lang.Object) self).$init();
        ((api.G.n) self).c = arg1;
        ((api.G.n) self).d = arg2;
        ((api.G.n) self).e = arg3;
        ((api.G.n) self).f = arg4;
        ((api.G.n) self).g = arg5;
        ((api.G.n) self).h = arg6;
        ((api.G.n) self).i = arg7;
        ((api.G.n) self).j = arg8;
        ((api.G.n) self).k = arg9;
        arg1 = "filtering-log";
        arg1 = ((api.m3.N) arg9).b(arg1);
        ((api.G.n) self).l = arg1;
        arg3 = api.G.n$b.$allocate();
        ((api.G.n$b) arg3).$init();
        ((api.G.n) self).m = arg3;
        arg3 = api.com.adguard.corelibs.proxy.ProxyUtils.getDefaultFilteringSettings();
        ((api.G.n) self).o = arg3;
        arg3 = api.G.b.$allocate();
        ((api.G.b) arg3).$init(arg2, arg6, arg8, arg9);
        ((api.G.n) self).p = arg3;
        arg2 = api.G.n$j.$allocate();
        ((api.G.n$j) arg2).$init(self);
        arg2 = api.e7.h.b(arg2);
        ((api.G.n) self).q = arg2;
        arg2 = api.G.n$n.$allocate();
        ((api.G.n$n) arg2).$init(self);
        arg2 = api.e7.h.b(arg2);
        ((api.G.n) self).r = arg2;
        arg2 = api.G.n$a.e;
        ((api.m3.P) arg1).d(arg2);
        return;
    }

    /** Ab(LG/n;)Lq4/a; */
    public static Object Ab(Object arg1) throws Throwable {
        arg1 = ((api.G.n) arg1).f;
        return arg1;
    }

    /** Bb(LG/n;)LG/n$h; */
    public static Object Bb(Object arg1) throws Throwable {
        arg1 = ((api.G.n) arg1).Vb();
        return arg1;
    }

    /** Cb(LG/n;)LX3/c; */
    public static Object Cb(Object arg1) throws Throwable {
        arg1 = ((api.G.n) arg1).i;
        return arg1;
    }

    /** Db()LC3/n; */
    public static Object Db() throws Throwable {
        Object o0 = null;
        o0 = api.G.n.t;
        return o0;
    }

    /** Eb(LG/n;)Lm3/L; */
    public static Object Eb(Object arg1) throws Throwable {
        arg1 = ((api.G.n) arg1).l;
        return arg1;
    }

    /** Fb(LG/n;)LA1/c; */
    public static Object Fb(Object arg1) throws Throwable {
        arg1 = ((api.G.n) arg1).c;
        return arg1;
    }

    /** Gb(LG/n;)Lm3/H; */
    public static Object Gb(Object arg1) throws Throwable {
        arg1 = ((api.G.n) arg1).n;
        return arg1;
    }

    /** Hb(LG/n;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V */
    public static void Hb(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.G.n) arg1).ac(arg2, arg3);
        return;
    }

    /** Ib(LG/n;)V */
    public static void Ib(Object arg1) throws Throwable {
        ((api.G.n) arg1).jc();
        return;
    }

    /** Jb(LG/n;Lm3/H;)V */
    public static void Jb(Object arg1, Object arg2) throws Throwable {
        ((api.G.n) arg1).n = arg2;
        return;
    }

    /** Kb(LG/n;Ljava/util/List;)Ljava/util/List; */
    public static Object Kb(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.G.n) arg1).lc(arg2);
        return arg1;
    }

    /** Lb(LG/n;)V */
    public static void Lb(Object arg1) throws Throwable {
        ((api.G.n) arg1).mc();
        return;
    }

    /** bc(LG/n;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void bc(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 1;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 500;
                    arg2 = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    ((api.G.n) arg1).ac(arg2, arg3);
                    return;
            }
        }
    }

    /** wb(LG/n;LB1/g;)LG/h; */
    public static Object wb(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.G.n) arg1).Pb(arg2);
        return arg1;
    }

    /** xb(LG/n;Landroid/net/Uri;LG/n$g;)V */
    public static void xb(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.G.n) arg1).Rb(arg2, arg3);
        return;
    }

    /** yb(LG/n;)Lm3/e; */
    public static Object yb(Object arg1) throws Throwable {
        arg1 = ((api.G.n) arg1).d;
        return arg1;
    }

    /** zb(LG/n;)Ljava/util/ArrayDeque; */
    public static Object zb(Object arg1) throws Throwable {
        arg1 = ((api.G.n) arg1).Ub();
        return arg1;
    }

    /** A5()Ljava/util/Set; */
    public static Object A5(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.n) self).c;
                    o0 = ((api.A1.c) o0).T2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.G.n) self).m;
                    o0 = ((api.G.n$b) o0).d();
                case 2:
                    return o0;
            }
        }
    }

    /** C7()Z */
    public static int C7(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.n) self).T9();
                    o1 = ((api.G.n) self).m;
                    o1 = ((api.G.n$b) o1).e();
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.G.n) self).A5();
                    o1 = ((api.G.n) self).m;
                    o1 = ((api.G.n$b) o1).d();
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 9; continue; }
                case 2:
                    o0 = ((api.G.n) self).S2();
                    o1 = ((api.G.n) self).m;
                    o1 = ((api.G.n$b) o1).c();
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 9; continue; }
                case 3:
                    o0 = ((api.G.n) self).R0();
                    o1 = ((api.G.n) self).m;
                    o1 = ((api.G.n$b) o1).f();
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    o0 = ((api.G.n) self).U0();
                    o1 = ((api.G.n) self).m;
                    o1 = ((api.G.n$b) o1).a();
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 9; continue; }
                case 5:
                    o0 = ((api.G.n) self).K1();
                    o1 = ((api.G.n) self).m;
                    o1 = ((api.G.n$b) o1).b();
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    i0 = ((api.G.n) self).z();
                    o1 = ((api.G.n) self).m;
                    i1 = ((api.G.n$b) o1).g();
                    if (i0 == i1) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                    block = 10; continue;
                case 9:
                    i0 = 1;
                case 10:
                    return i0;
            }
        }
    }

    /** D(Ljava/util/Set;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.G.n) self).p;
        ((api.G.b) o0).f(arg1);
        return;
    }

    /** K1()Ljava/util/Set; */
    public static Object K1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.n) self).c;
                    o0 = ((api.A1.c) o0).K1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.G.n) self).m;
                    o0 = ((api.G.n$b) o0).b();
                case 2:
                    return o0;
            }
        }
    }

    /** Mb(LW/a;)V */
    public static void Mb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.W.a) arg1).g();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.G.n) self).c;
                    ((api.A1.c) o1).a3(o0);
                case 2:
                    o0 = ((api.W.a) arg1).f();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.G.n) self).c;
                    ((api.A1.c) o1).Z2(o0);
                case 4:
                    o0 = ((api.W.a) arg1).e();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.G.n) self).c;
                    ((api.A1.c) o1).O2(o0);
                case 6:
                    o0 = ((api.W.a) arg1).h();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.G.n) self).c;
                    ((api.A1.c) o1).e2(o0);
                case 8:
                    o0 = ((api.W.a) arg1).c();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = ((api.G.n) self).p;
                    ((api.G.b) o1).f(o0);
                case 10:
                    o0 = ((api.W.a) arg1).d();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = ((api.G.n) self).c;
                    ((api.A1.c) o1).c2(o0);
                case 12:
                    arg1 = ((api.W.a) arg1).i();
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    o0 = ((api.G.n) self).c;
                    ((api.A1.c) o0).U2(arg1);
                case 14:
                    return;
            }
        }
    }

    /** N6()V */
    public static void N6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.G.n) self).c;
        i1 = 0;
        o1 = null;
        ((api.A1.c) o0).a3(o1);
        o0 = ((api.G.n) self).c;
        ((api.A1.c) o0).Z2(o1);
        o0 = ((api.G.n) self).c;
        ((api.A1.c) o0).O2(o1);
        o0 = ((api.G.n) self).c;
        ((api.A1.c) o0).e2(o1);
        o0 = ((api.G.n) self).p;
        ((api.G.b) o0).f(o1);
        o0 = ((api.G.n) self).c;
        ((api.A1.c) o0).c2(o1);
        o0 = ((api.G.n) self).c;
        ((api.A1.c) o0).U2(o1);
        return;
    }

    /** Nb()V */
    public static void Nb(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.G.n) self).l;
        o1 = api.G.n$i.$allocate();
        ((api.G.n$i) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** O2(Ljava/util/Set;)V */
    public static void O2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.G.n) self).c;
        ((api.A1.c) o0).O2(arg1);
        return;
    }

    /** Ob()LW/a; */
    public static Object Ob(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.W.a.$allocate();
        ((api.W.a) o0).$init();
        o1 = ((api.G.n) self).c;
        o1 = ((api.A1.c) o1).W2();
        ((api.W.a) o0).n(o1);
        o1 = ((api.G.n) self).c;
        o1 = ((api.A1.c) o1).T2();
        ((api.W.a) o0).m(o1);
        o1 = ((api.G.n) self).c;
        o1 = ((api.A1.c) o1).S2();
        ((api.W.a) o0).l(o1);
        o1 = ((api.G.n) self).c;
        o1 = ((api.A1.c) o1).R0();
        ((api.W.a) o0).o(o1);
        o1 = ((api.G.n) self).p;
        o1 = ((api.G.b) o1).b();
        ((api.W.a) o0).j(o1);
        o1 = ((api.G.n) self).c;
        o1 = ((api.A1.c) o1).K1();
        ((api.W.a) o0).k(o1);
        o1 = ((api.G.n) self).c;
        o1 = ((api.A1.c) o1).z();
        ((api.W.a) o0).p(o1);
        return o0;
    }

    /** Pb(LB1/g;)LG/h; */
    public static Object Pb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.n) self).i;
                    o1 = ((api.B1.g) arg1).a();
                    o2 = api.G.h.e;
                    o0 = ((api.X3.c) o0).b(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.h.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.G.n.t;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to deserialize event ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).warn(arg1);
                    i0 = 0;
                    o0 = null;
                case 2:
                    return o0;
            }
        }
    }

    /** Qb(Landroid/net/Uri;)V */
    public static void Qb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.G.n) self).k;
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.G.n$k.$allocate();
        ((api.G.n$k) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** R0()Ljava/util/Set; */
    public static Object R0(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.n) self).c;
                    o0 = ((api.A1.c) o0).R0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.G.n) self).m;
                    o0 = ((api.G.n$b) o0).f();
                case 2:
                    return o0;
            }
        }
    }

    /** Rb(Landroid/net/Uri;LG/n$g;)V */
    public static void Rb(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G.n.t;
                    o1 = "Recent activity export is starting...";
                    ((api.C3.n) o0).info(o1);
                    ((api.G.n$g) arg2).c();
                case 1:
                    try {
                        o1 = ((api.G.n) self).ic();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    o2 = "Request \'provide filtering log events as JSON\' received";
                    ((api.C3.n) o0).info(o2);
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.e7.n.class);
                    o3 = ((api.e7.n) o2).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    l3 = ((api.java.lang.Number) o3).longValue();
                    o2 = ((api.e7.n) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.G.h.class);
                    o5 = api.G.n$e.$allocate();
                    ((api.G.n$e) o5).$init(l3, o2);
                    ((api.java.util.Collection) o0).add(o5);
                    block = 3; continue;
                case 5:
                    o1 = ((api.G.n) self).i;
                    o2 = api.a4.b.$allocate();
                    ((api.a4.b) o2).$init(o0);
                    o0 = ((api.X3.c) o1).c(o2);
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = "[]";
                case 7:
                    l1 = 4630826316843712512L;
                    ((api.G.n$g) arg2).d(Double.longBitsToDouble(l1));
                    o1 = ((api.G.n) self).g;
                    o2 = ((api.G.n) self).f;
                    o1 = ((api.r4.b) o1).a(o2);
                    o2 = api.r4.k$c.$allocate();
                    o3 = "recent_activity.json";
                    ((api.r4.k$c) o2).$init(o0, o3);
                    o0 = api.f7.q.e(o2);
                    o2 = api.r4.h.BestCompression;
                    o3 = api.G.n$l.$allocate();
                    ((api.G.n$l) o3).$init(arg2);
                    iA1 = ((api.r4.a) o1).b(o0, arg1, o2, o3);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    l0 = 4636385447633747968L;
                    ((api.G.n$g) arg2).d(Double.longBitsToDouble(l0));
                    ((api.G.n$g) arg2).a();
                    return;
                case 9:
                    arg1 = api.java.io.IOException.$allocate();
                    arg2 = "Failed to create ZIP archive";
                    ((api.java.io.IOException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 10:
                    arg1 = caughtError;
                    arg2 = api.l3.f.a();
                    o0 = "filtering-log";
                    ((api.kotlin.jvm.functions.Function2) arg2).invoke(arg1, o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** S2()Ljava/util/Set; */
    public static Object S2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.n) self).c;
                    o0 = ((api.A1.c) o0).S2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.G.n) self).m;
                    o0 = ((api.G.n$b) o0).c();
                case 2:
                    return o0;
            }
        }
    }

    /** Sb()Lm3/s; */
    public static Object Sb(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.G.n) self).l;
        o1 = api.G.n$m.$allocate();
        ((api.G.n$m) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        return o0;
    }

    /** T9()Ljava/util/Set; */
    public static Object T9(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.n) self).c;
                    o0 = ((api.A1.c) o0).W2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.G.n) self).m;
                    o0 = ((api.G.n$b) o0).e();
                case 2:
                    return o0;
            }
        }
    }

    /** Tb()Ljava/lang/String; */
    public static Object Tb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        o0 = api.java.text.SimpleDateFormat.$allocate();
        o1 = "ddMM_HHmmss";
        o2 = api.java.util.Locale.US;
        ((api.java.text.SimpleDateFormat) o0).$init(o1, o2);
        o1 = api.java.util.Date.$allocate();
        ((api.java.util.Date) o1).$init();
        o0 = ((api.java.text.DateFormat) o0).format(o1);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "adguard_";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = "recent_activity";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = "_";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o3 = ((api.G.n) self).e;
        o3 = ((api.D1.a) o3).b();
        ((api.java.lang.StringBuilder) o1).append(o3);
        ((api.java.lang.StringBuilder) o1).append(o2);
        o3 = ((api.G.n) self).e;
        i3 = ((api.D1.a) o3).e();
        ((api.java.lang.StringBuilder) o1).append(i3);
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = api.B5.a.Zip;
        o0 = ((api.B5.a) o0).getExtensionWithDot();
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = "toString(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        return o0;
    }

    /** U0()Ljava/util/Set; */
    public static Object U0(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.n) self).p;
                    o0 = ((api.G.b) o0).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.G.n) self).m;
                    o0 = ((api.G.n$b) o0).a();
                case 2:
                    return o0;
            }
        }
    }

    /** Ub()Ljava/util/ArrayDeque; */
    public static Object Ub(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.n) self).q;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.ArrayDeque.class);
        return o0;
    }

    /** Vb()LG/n$h; */
    public static Object Vb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.n) self).r;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.G.n$h.class);
        return o0;
    }

    /** Wb(Lcom/adguard/corelibs/proxy/CookieModifiedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;Ljava/lang/String;)V */
    public static void Wb(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "event";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "requestEvent";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "packageName";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = ((api.G.n) self).l;
        o1 = api.G.n$o.$allocate();
        ((api.G.n$o) o1).$init(self, arg3, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** Xb(Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;Landroid/util/SparseArray;)V */
    public static void Xb(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "event";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "upstreams";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.G.n) self).l;
        o1 = api.G.n$p.$allocate();
        ((api.G.n$p) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** Yb(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;)V */
    public static void Yb(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "connectionInfo";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "protocol";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.G.n) self).l;
        o1 = api.G.n$r.$allocate();
        ((api.G.n$r) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** Zb(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;Ljava/lang/String;)V */
    public static void Zb(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "event";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "requestEvent";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "packageName";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = ((api.G.n) self).l;
        o1 = api.G.n$s.$allocate();
        ((api.G.n$s) o1).$init(self, arg3, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** ac(Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V */
    public static void ac(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    block = 3; continue;
                case 2:
                    iA1 = i0;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    o2 = ((api.G.n) self).c;
                    o2 = ((api.A1.c) o2).X2(iA1, i1);
                    i3 = ((api.java.util.List) o2).isEmpty();
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(o2);
                    if (iA1 == i0) { block = 8; continue; }
                case 7:
                    i1 = i1 + iA1;
                    block = 4; continue;
                case 8:
                    return;
            }
        }
    }

    /** c2(Ljava/util/Set;)V */
    public static void c2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.G.n) self).c;
        ((api.A1.c) o0).c2(arg1);
        return;
    }

    /** cc(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V */
    public static void cc(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).host;
                    o1 = ((api.G.n) self).o;
                    o1 = ((api.com.adguard.corelibs.proxy.DefaultFilteringSettings) o1).getInjectionsHost();
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.G.n) self).l;
                    o1 = api.G.n$t.$allocate();
                    ((api.G.n$t) o1).$init(self, arg1, arg2);
                    ((api.m3.P) o0).d(o1);
                    return;
            }
        }
    }

    /** dc(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;LH/w;)V */
    public static void dc(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "connectionInfo";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "protocol";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "firewallBlockingStrategy";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = ((api.G.n) self).l;
        o1 = api.G.n$u.$allocate();
        ((api.G.n$u) o1).$init(self, arg1, arg2, arg3);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** e2(Ljava/util/Set;)V */
    public static void e2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.G.n) self).c;
        ((api.A1.c) o0).e2(arg1);
        return;
    }

    /** ec(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/filter/NativeFilterRule;Lcom/adguard/corelibs/network/Protocol;)V */
    public static void ec(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "connectionInfo";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "protocol";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = ((api.G.n) self).l;
        o1 = api.G.n$v.$allocate();
        ((api.G.n$v) o1).$init(self, arg1, arg3, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** fa(Z)V */
    public static void fa(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.G.n) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.A1.c) o0).U2(oA1);
        return;
    }

    /** fc(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;JJ)V */
    public static void fc(Object self, Object arg1, Object arg2, long arg3, long arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o9 = null, o10 = null;
        long l5 = 0L, l7 = 0L;
        o0 = "connectionInfo";
        o3 = arg1;
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "protocol";
        o4 = arg2;
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = self;
        o9 = ((api.G.n) o0).l;
        o10 = api.G.n$w.$allocate();
        o1 = o10;
        o2 = self;
        l5 = arg3;
        l7 = arg4;
        ((api.G.n$w) o1).$init(o2, o3, o4, l5, l7);
        ((api.m3.P) o9).d(o10);
        return;
    }

    /** gc(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;Lcom/adguard/filter/NativeFilterRule;JJ)V */
    public static void gc(Object self, Object arg1, Object arg2, Object arg3, long arg4, long arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o10 = null, o11 = null;
        long l6 = 0L, l8 = 0L;
        o0 = "connectionInfo";
        o3 = arg1;
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "protocol";
        o4 = arg2;
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "rule";
        o5 = arg3;
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = self;
        o10 = ((api.G.n) o0).l;
        o11 = api.G.n$x.$allocate();
        o1 = o11;
        o2 = self;
        l6 = arg4;
        l8 = arg5;
        ((api.G.n$x) o1).$init(o2, o3, o4, o5, l6, l8);
        ((api.m3.P) o10).d(o11);
        return;
    }

    /** hc(J)LG/h; */
    public static Object hc(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.G.n) self).l;
        o1 = api.G.n$y.$allocate();
        ((api.G.n$y) o1).$init(self, arg1);
        oA1 = ((api.m3.L) o0).b(o1);
        oA1 = bridge.Runtime.cast(oA1, api.C5.b.class);
        oA1 = ((api.C5.b) oA1).a();
        oA1 = bridge.Runtime.cast(oA1, api.G.h.class);
        return oA1;
    }

    /** ic()Ljava/util/List; */
    public static Object ic(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.G.n) self).l;
        o1 = api.G.n$z.$allocate();
        ((api.G.n$z) o1).$init(self);
        o0 = ((api.m3.L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** jc()V */
    public static void jc(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.n) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.G.n) self).k;
                    o0 = ((api.m3.N) o0).getBackground();
                    o1 = api.G.n$A.$allocate();
                    ((api.G.n$A) o1).$init(self);
                    l2 = 300000L;
                    o0 = ((api.m3.P) o0).a(l2, o1);
                    ((api.G.n) self).n = o0;
                    o1 = api.G.n.t;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Filtering log events saving has been scheduled. TaskID: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o1).debug(o0);
                    return;
            }
        }
    }

    /** kc(Le7/n;)LB1/g; */
    public static Object kc(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.n) arg1).d();
                    i1 = (o0 instanceof api.X3.b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.X3.b.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.G.n) self).i;
                    o0 = ((api.X3.c) o1).c(o0);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = "";
                case 6:
                    o1 = api.B1.g.$allocate();
                    ((api.B1.g) o1).$init(o0);
                    arg1 = ((api.e7.n) arg1).c();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    l2 = ((api.java.lang.Number) arg1).longValue();
                    ((api.B1.g) o1).c(l2);
                    return o1;
            }
        }
    }

    /** lc(Ljava/util/List;)Ljava/util/List; */
    public static Object lc(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l1 = 0L, l3 = 0L, l6 = 0L, l8 = 0L, l10 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = ((api.java.util.List) arg1).isEmpty();
                        if (i0 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = api.G.n$B.$allocate();
                        ((api.G.n$B) o0).$init();
                        o0 = api.f7.q.S0(arg1, o0);
                        o1 = api.f7.q.w0(o0);
                        o1 = bridge.Runtime.cast(o1, api.e7.n.class);
                        o1 = ((api.e7.n) o1).c();
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                        l1 = ((api.java.lang.Number) o1).longValue();
                        l3 = 100000L;
                        i1 = Long.compare(l1, l3);
                        if (i1 >= 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        arg1 = api.f7.q.K0(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.java.util.Collection) o0).iterator();
                        i2 = 0;
                        o2 = null;
                        i3 = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        i4 = ((api.java.util.Iterator) o1).hasNext();
                        i5 = 0;
                        o5 = null;
                        if (i4 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o4 = ((api.java.util.Iterator) o1).next();
                        i6 = ((api.java.util.Collection) o0).size();
                        i6 = i6 + -1;
                        if (i3 != i6) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        i5 = i3 + 1;
                        o5 = api.f7.q.f0(o0, i5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        o5 = bridge.Runtime.cast(o5, api.e7.n.class);
                        o6 = o4;
                        o6 = bridge.Runtime.cast(o6, api.e7.n.class);
                        if (o5 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    try {
                        o6 = ((api.e7.n) o6).c();
                        o6 = bridge.Runtime.cast(o6, api.java.lang.Number.class);
                        l6 = ((api.java.lang.Number) o6).longValue();
                        o5 = ((api.e7.n) o5).c();
                        o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                        l8 = ((api.java.lang.Number) o5).longValue();
                        l10 = 1L;
                        l8 = l8 - l10;
                        i5 = Long.compare(l6, l8);
                        if (i5 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        o5 = o4;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    try {
                        i3 = i3 + 1;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 14:
                    try {
                        o5 = bridge.Runtime.cast(o5, api.e7.n.class);
                        if (o5 != null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 15:
                    try {
                        arg1 = api.f7.q.K0(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 16:
                    try {
                        i1 = ((api.java.util.List) o0).indexOf(o5);
                        i1 = i1 + 1;
                        o2 = ((api.java.util.List) o0).subList(i2, i1);
                        i3 = ((api.java.util.List) o0).size();
                        o0 = ((api.java.util.List) o0).subList(i1, i3);
                        o0 = api.f7.q.H0(o0, o2);
                        arg1 = api.f7.q.K0(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 17:
                    return arg1;
                case 18:
                    o1 = api.G.n.t;
                    o2 = "Failed to sort events with ID";
                    ((api.C3.n) o1).warn(o2, o0);
                    return arg1;
            }
        }
    }

    /** mc()V */
    public static void mc(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G.n.t;
                    o1 = "Request \'update persistent filtering log\' received";
                    ((api.C3.n) o0).info(o1);
                case 1:
                    try {
                        o0 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o0).$init();
                        o1 = ((api.G.n) self).Ub();
                        o2 = api.java.util.ArrayList.$allocate();
                        i3 = 10;
                        i4 = api.f7.q.x(o1, i3);
                        ((api.java.util.ArrayList) o2).$init(i4);
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i4 = ((api.java.util.Iterator) o1).hasNext();
                        if (i4 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o4 = ((api.java.util.Iterator) o1).next();
                        o4 = bridge.Runtime.cast(o4, api.e7.n.class);
                        o4 = ((api.e7.n) o4).c();
                        o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                        l4 = ((api.java.lang.Number) o4).longValue();
                        o4 = api.java.lang.Long.valueOf(l4);
                        ((api.java.util.Collection) o2).add(o4);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = api.f7.q.d1(o2);
                        o2 = api.G.n$C.$allocate();
                        ((api.G.n$C) o2).$init(o1, self, o0);
                        i1 = 1;
                        i4 = 0;
                        o4 = null;
                        api.G.n.bc(self, o4, o2, i1, o4);
                        o1 = ((api.G.n) self).c;
                        ((api.A1.c) o1).V2(o0);
                        o0 = ((api.G.n) self).c;
                        o1 = ((api.G.n) self).Ub();
                        o2 = api.java.util.ArrayList.$allocate();
                        i3 = api.f7.q.x(o1, i3);
                        ((api.java.util.ArrayList) o2).$init(i3);
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        i3 = ((api.java.util.Iterator) o1).hasNext();
                        if (i3 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o3 = ((api.java.util.Iterator) o1).next();
                        o3 = bridge.Runtime.cast(o3, api.e7.n.class);
                        api.kotlin.jvm.internal.p.d(o3);
                        o3 = ((api.G.n) self).kc(o3);
                        ((api.java.util.Collection) o2).add(o3);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        ((api.A1.c) o0).Y2(o2);
                        ((api.G.n) self).n = o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    o1 = api.G.n.t;
                    o2 = "Can\'t update persistent filtering log";
                    ((api.C3.n) o1).error(o2, o0);
                case 11:
                    return;
            }
        }
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.W.a.class);
        ((api.G.n) self).Mb(arg1);
        return;
    }

    /** o7(Ljava/util/Set;)V */
    public static void o7(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.G.n) self).c;
        ((api.A1.c) o0).a3(arg1);
        return;
    }

    /** s6(Ljava/util/Set;)V */
    public static void s6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.G.n) self).c;
        ((api.A1.c) o0).Z2(arg1);
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.n) self).Ob();
        return o0;
    }

    /** z()Z */
    public static int z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.n) self).c;
                    o0 = ((api.A1.c) o0).z();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.G.n) self).m;
                    i0 = ((api.G.n$b) o0).g();
                case 3:
                    return i0;
            }
        }
    }
}
