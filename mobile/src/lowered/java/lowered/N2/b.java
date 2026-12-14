package lowered.N2;

/** N2.b */
public final class b {
    /** LN2/b$a; */
    public static Object s;
    /** LC3/n; */
    public static Object t;
    /** LL/q; */
    public Object e;
    /** LJ/i; */
    public Object f;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object g;
    /** LH/x; */
    public Object h;
    /** LQ0/a; */
    public Object i;
    /** LZ0/a; */
    public Object j;
    /** La1/a; */
    public Object k;
    /** LC2/a; */
    public Object l;
    /** Lo/a; */
    public Object m;
    /** LD1/h; */
    public Object n;
    /** Lm3/e; */
    public Object o;
    /** Ljava/util/concurrent/atomic/AtomicInteger; */
    public Object p;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object q;
    /** Lm3/L; */
    public Object r;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.N2.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.N2.b$a) o0).$init(o1);
        api.N2.b.s = o0;
        o0 = api.C3.q.a;
        o1 = api.N2.b.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.N2.b.t = o0;
        return;
    }

    /** <init>(LL/q;LJ/i;Lcom/adguard/android/management/filtering/a;LH/x;LQ0/a;LZ0/a;La1/a;LC2/a;Lo/a;LD1/h;Lm3/e;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "storageImpExManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "processManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "samsungPayManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "languageHandover";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "androidPermissionManager";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg10, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg11, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg12, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg13, o0);
        o0 = "import-dialog";
        ((api.M5.b) self).$init(arg12, o0, arg13);
        ((api.N2.b) self).e = arg1;
        ((api.N2.b) self).f = arg2;
        ((api.N2.b) self).g = arg3;
        ((api.N2.b) self).h = arg4;
        ((api.N2.b) self).i = arg5;
        ((api.N2.b) self).j = arg6;
        ((api.N2.b) self).k = arg7;
        ((api.N2.b) self).l = arg8;
        ((api.N2.b) self).m = arg9;
        ((api.N2.b) self).n = arg10;
        ((api.N2.b) self).o = arg11;
        arg1 = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
        ((api.java.util.concurrent.atomic.AtomicInteger) arg1).$init();
        ((api.N2.b) self).p = arg1;
        arg1 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        iA2 = 0;
        arg2 = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).$init(iA2);
        ((api.N2.b) self).q = arg1;
        arg1 = "import-execute";
        arg1 = ((api.m3.N) arg13).b(arg1);
        ((api.N2.b) self).r = arg1;
        return;
    }

    /** A(LN2/b;LO2/c;Ljava/util/Set;ILjava/lang/Object;)LO2/k; */
    public static Object A(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.f7.V.d();
                case 2:
                    arg1 = ((api.N2.b) arg1).z(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** l(LN2/b;LO2/j;)Z */
    public static int l(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.N2.b) arg1).v(arg2);
        return iA0;
    }

    /** m()LC3/n; */
    public static Object m() throws Throwable {
        Object o0 = null;
        o0 = api.N2.b.t;
        return o0;
    }

    /** n(LN2/b;)LC2/a; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.N2.b) arg1).l;
        return arg1;
    }

    /** o(LN2/b;)Lf5/a; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.M5.b) arg1).g();
        return arg1;
    }

    /** p(LN2/b;)LL/q; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.N2.b) arg1).e;
        return arg1;
    }

    /** q(LN2/b;LO2/j;)LO2/j; */
    public static Object q(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.N2.b) arg1).P(arg2);
        return arg1;
    }

    /** r(LN2/b;LO2/j;)LO2/j; */
    public static Object r(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.N2.b) arg1).Q(arg2);
        return arg1;
    }

    /** s(LN2/b;LO2/j;)LO2/j; */
    public static Object s(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.N2.b) arg1).R(arg2);
        return arg1;
    }

    /** t(LN2/b;LO2/j;)LO2/j; */
    public static Object t(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.N2.b) arg1).S(arg2);
        return arg1;
    }

    /** u(LN2/b;LO2/i;LO2/j;)LO2/j; */
    public static Object u(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.N2.b) arg1).g0(arg2, arg3);
        return arg1;
    }

    /** w(LL/d;Ljava/util/List;)Ljava/util/List; */
    public static Object w(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.L.a.AdBlocking;
                    o1 = api.L.a.Annoyances;
                    o2 = api.L.a.Dns;
                    o3 = api.L.a.Tracking;
                    o0 = new api.L.a[] {(api.L.a) o0, (api.L.a) o1, (api.L.a) o2, (api.L.a) o3};
                    o0 = api.f7.q.p(o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(arg2, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 19; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.L.a.class);
                    o3 = api.L.a.Extensions;
                    i4 = 0;
                    o4 = null;
                    if (o5 != o3) { block = 5; continue; }
                case 3:
                    o3 = ((api.L.d) arg1).d();
                    o3 = ((api.U.c) o3).b();
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    i3 = ((api.java.util.List) o3).size();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o8 = o3;
                    block = 6; continue;
                case 5:
                    o8 = o4;
                case 6:
                    o3 = api.L.a.Firewall;
                    i6 = 1;
                    i7 = 0;
                    o7 = null;
                    if (o5 != o3) { block = 13; continue; }
                case 7:
                    o3 = ((api.L.d) arg1).g();
                    o4 = ((api.X.a) o3).f();
                    if (o4 == null) { block = 9; continue; }
                case 8:
                    i4 = i6;
                    block = 10; continue;
                case 9:
                    i4 = i7;
                case 10:
                    o3 = ((api.X.a) o3).b();
                    if (o3 == null) { block = 12; continue; }
                case 11:
                    i3 = ((api.java.util.List) o3).size();
                    i4 = i4 + i3;
                case 12:
                    o3 = api.e7.E.a;
                    o3 = api.java.lang.Integer.valueOf(i4);
                    o9 = o3;
                    block = 14; continue;
                case 13:
                    o9 = o4;
                case 14:
                    i3 = ((api.java.util.List) o0).contains(o5);
                    if (i3 == 0) { block = 17; continue; }
                case 15:
                    o3 = api.L.a.Filters;
                    i3 = ((api.java.util.List) arg2).contains(o3);
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    i10 = i6;
                    block = 18; continue;
                case 17:
                    i10 = i7;
                case 18:
                    o3 = api.O2.a.$allocate();
                    i6 = 1;
                    i7 = 1;
                    o4 = o3;
                    ((api.O2.a) o4).$init(o5, i6, i7, o8, o9, i10);
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 19:
                    return o1;
            }
        }
    }

    /** B(LO2/c;Ljava/util/Set;)LO2/k; */
    public static Object B(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.c) arg1).d();
                    o1 = api.L.a.NetworkSettings;
                    i0 = ((api.java.util.List) o0).contains(o1);
                    o1 = ((api.O2.c) arg1).c();
                    o1 = ((api.j0.e) o1).b();
                    o1 = ((api.L.d) o1).h();
                    o1 = ((api.Y.a) o1).r();
                    o2 = api.java.lang.Boolean.TRUE;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    o2 = ((api.N2.b) self).f;
                    o2 = ((api.J.i) o2).B4();
                    i2 = ((api.J.l) o2).d();
                    i2 = i2 ^ 1;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.O2.k$c.a;
                    return arg1;
                case 4:
                    arg1 = ((api.N2.b) self).C(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** C(LO2/c;Ljava/util/Set;)LO2/k; */
    public static Object C(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.N2.b) self).o0(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.N2.b) self).i;
                    iA1 = ((api.Q0.a) arg1).b();
                    arg2 = ((api.N2.b) self).m;
                    iA2 = ((api.o.a) arg2).a();
                    o0 = api.O2.k$j.$allocate();
                    ((api.O2.k$j) o0).$init(iA1, iA2);
                    return o0;
                case 2:
                    i0 = ((api.N2.b) self).n0(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.O2.k$m.a;
                    return arg1;
                case 4:
                    arg1 = ((api.N2.b) self).E(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** D(LO2/c;Ljava/util/Set;)LO2/k; */
    public static Object D(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.N2.b) self).n0(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.O2.k$m.a;
                    return arg1;
                case 2:
                    arg1 = ((api.N2.b) self).E(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** E(LO2/c;Ljava/util/Set;)LO2/k; */
    public static Object E(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.N2.b) self).p0(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.O2.k$o.a;
                    return arg1;
                case 2:
                    arg1 = ((api.N2.b) self).y(arg2);
                    return arg1;
            }
        }
    }

    /** F(LO2/c;Ljava/util/List;)V */
    public static void F(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.j0.e.$allocate();
        o1 = ((api.O2.c) arg1).c();
        o1 = ((api.j0.e) o1).c();
        o2 = ((api.O2.c) arg1).c();
        o2 = ((api.j0.e) o2).b();
        o3 = api.f7.q.b1(arg2);
        ((api.j0.e) o0).$init(o1, o2, o3);
        o1 = ((api.N2.b) self).r;
        o2 = api.N2.b$d.$allocate();
        ((api.N2.b$d) o2).$init(self, o0, arg1, arg2);
        ((api.m3.P) o1).d(o2);
        return;
    }

    /** G(LO2/m;LO2/j;)V */
    public static void G(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N2.b$b.a;
                    i1 = ((api.java.lang.Enum) arg1).ordinal();
                    i1 = ((int[]) o0)[i1];
                    i2 = 4;
                    i3 = 3;
                    i4 = 2;
                    i5 = 1;
                    if (i1 == i5) { block = 11; continue; }
                case 1:
                    if (i1 == i4) { block = 9; continue; }
                case 2:
                    if (i1 == i3) { block = 7; continue; }
                case 3:
                    if (i1 != i2) { block = 6; continue; }
                case 4:
                    o1 = ((api.N2.b) self).m;
                    i1 = ((api.o.a) o1).a();
                    if (i1 != 0) { block = 21; continue; }
                case 5:
                    block = 12; continue;
                case 6:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 7:
                    o1 = ((api.N2.b) self).i;
                    i1 = ((api.Q0.a) o1).b();
                    if (i1 != 0) { block = 21; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    o1 = ((api.N2.b) self).m;
                    i1 = ((api.o.a) o1).a();
                    if (i1 != 0) { block = 21; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o1 = ((api.N2.b) self).i;
                    i1 = ((api.Q0.a) o1).b();
                    if (i1 != 0) { block = 21; continue; }
                case 12:
                    o1 = ((api.O2.j) arg2).d();
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    if (iA1 == i5) { block = 19; continue; }
                case 13:
                    if (iA1 == i4) { block = 19; continue; }
                case 14:
                    if (iA1 == i3) { block = 18; continue; }
                case 15:
                    if (iA1 != i2) { block = 17; continue; }
                case 16:
                    arg1 = api.O2.n.Watchdog;
                    block = 20; continue;
                case 17:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 18:
                    arg1 = api.O2.n.Firewall;
                    block = 20; continue;
                case 19:
                    arg1 = api.O2.n.SamsungPay;
                case 20:
                    arg1 = api.f7.V.m(o1, arg1);
                    ((api.O2.j) arg2).i(arg1);
                case 21:
                    iA1 = 0;
                    arg1 = null;
                    ((api.O2.j) arg2).h(arg1);
                    arg1 = ((api.O2.j) arg2).d();
                    arg1 = ((api.N2.b) self).y(arg1);
                    ((api.O2.j) arg2).j(arg1);
                    return;
            }
        }
    }

    /** H()Ljava/util/List; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N2.b) self).g;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).p7();
                    o1 = ((api.N2.b) self).g;
                    o2 = api.com.adguard.android.model.filter.FilterGroup.Annoyances;
                    o1 = ((api.com.adguard.android.management.filtering.a) o1).X5(o2);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.p1.d.class);
                    o4 = ((api.p1.d) o4).c();
                    i4 = ((api.p1.b) o4).a();
                    if (i4 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 4:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.p1.d.class);
                    i4 = ((api.p1.d) o4).b();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    i4 = ((api.java.util.Set) o0).contains(o4);
                    i4 = i4 ^ 1;
                    if (i4 == 0) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 5; continue;
                case 8:
                    return o1;
            }
        }
    }

    /** I()Ljava/lang/String; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N2.b) self).n;
        o0 = ((api.D1.h) o0).i();
        return o0;
    }

    /** J(LO2/k;)Z */
    public static int J(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.O2.k$l ? 1 : 0);
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    i0 = (arg1 instanceof api.O2.k$d ? 1 : 0);
                    if (i0 != 0) { block = 7; continue; }
                case 2:
                    i0 = (arg1 instanceof api.O2.k$k ? 1 : 0);
                    if (i0 != 0) { block = 7; continue; }
                case 3:
                    i0 = (arg1 instanceof api.O2.k$i ? 1 : 0);
                    if (i0 != 0) { block = 7; continue; }
                case 4:
                    iA1 = (arg1 instanceof api.O2.k$f ? 1 : 0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    block = 8; continue;
                case 7:
                    iA1 = 1;
                case 8:
                    return iA1;
            }
        }
    }

    /** K()Ljava/lang/String; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.N2.b) self).n;
        o1 = "import";
        o0 = ((api.D1.h) o0).m(o1);
        return o0;
    }

    /** L()LO2/j; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M5.b) self).f();
                    o0 = ((api.Y4.a) o0).b();
                    o0 = ((api.m3.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.O2.j.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.N2.b) self).k();
                case 2:
                    return o0;
            }
        }
    }

    /** M(LO2/i$a;LO2/j;)LO2/j; */
    public static Object M(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.j) arg2).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    o1 = ((api.O2.j) arg2).e();
                    i2 = (o1 instanceof api.O2.k$b ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.O2.k$b.class);
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    return arg2;
                case 7:
                    o2 = ((api.N2.b) self).g;
                    i3 = ((api.O2.i$a) arg1).a();
                    ((api.com.adguard.android.management.filtering.a) o2).H7(i3);
                    iA1 = ((api.O2.i$a) arg1).a();
                    if (iA1 == 0) { block = 12; continue; }
                case 8:
                    arg1 = ((api.N2.b) self).g;
                    o1 = ((api.O2.k$b) o1).a();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 9:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.p1.d.class);
                    i3 = ((api.p1.d) o3).b();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 9; continue;
                case 11:
                    ((api.com.adguard.android.management.filtering.a) arg1).L9(o2);
                    block = 13; continue;
                case 12:
                    arg1 = ((api.O2.j) arg2).d();
                    o1 = api.O2.n.Annoyances;
                    arg1 = api.f7.V.m(arg1, o1);
                    ((api.O2.j) arg2).i(arg1);
                case 13:
                    arg1 = ((api.O2.j) arg2).d();
                    arg1 = ((api.N2.b) self).B(o0, arg1);
                    ((api.O2.j) arg2).j(arg1);
                    return arg2;
            }
        }
    }

    /** N(LO2/i$b;LO2/j;)LO2/j; */
    public static Object N(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.O2.i$b) arg1).a();
                    if (iA1 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.N2.b) self).o;
                    o0 = api.J.d.a;
                    o1 = api.J.d.class;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    ((api.m3.e) arg1).a(o1, o0);
                    arg1 = ((api.N2.b) self).f;
                    arg1 = ((api.J.i) arg1).B4();
                    iA1 = ((api.J.l) arg1).d();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.O2.k$g.a;
                    block = 5; continue;
                case 3:
                    arg1 = api.O2.k$h.a;
                    block = 5; continue;
                case 4:
                    arg1 = api.O2.k$h.a;
                case 5:
                    ((api.O2.j) arg2).j(arg1);
                    return arg2;
            }
        }
    }

    /** O(LO2/j;)LO2/j; */
    public static Object O(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.O2.j) arg1).g(i0);
                    i1 = 0;
                    o1 = null;
                    ((api.O2.j) arg1).h(o1);
                    o2 = ((api.O2.j) arg1).a();
                    if (o2 == null) { block = 3; continue; }
                case 1:
                    o2 = ((api.O2.c) o2).c();
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    o3 = ((api.N2.b) self).e;
                    ((api.L.q) o3).f(o2);
                case 3:
                    ((api.O2.j) arg1).f(o1);
                    o1 = ((api.O2.j) arg1).e();
                    i1 = (o1 instanceof api.O2.k$b ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.N2.b) self).g;
                    ((api.com.adguard.android.management.filtering.a) o1).H7(i0);
                case 5:
                    o0 = api.O2.k$d.a;
                    ((api.O2.j) arg1).j(o0);
                    return arg1;
            }
        }
    }

    /** P(LO2/j;)LO2/j; */
    public static Object P(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.j) arg1).c();
                    o1 = api.O2.m.SamsungPayAlarms;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.O2.j) arg1).a();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o1 = ((api.N2.b) self).m;
                    i1 = ((api.o.a) o1).a();
                    i2 = 0;
                    o2 = null;
                    ((api.O2.j) arg1).h(o2);
                    i2 = 0;
                    o2 = null;
                    ((api.O2.j) arg1).g(i2);
                    o2 = ((api.N2.b) self).i;
                    i2 = ((api.Q0.a) o2).b();
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    o0 = api.O2.k$n.a;
                    block = 9; continue;
                case 6:
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    o0 = api.O2.k$a.a;
                    block = 9; continue;
                case 8:
                    o1 = ((api.O2.j) arg1).d();
                    o0 = ((api.N2.b) self).D(o0, o1);
                case 9:
                    ((api.O2.j) arg1).j(o0);
                    return arg1;
            }
        }
    }

    /** Q(LO2/j;)LO2/j; */
    public static Object Q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.j) arg1).c();
                    o1 = api.O2.m.SamsungPayUsageAccess;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.O2.j) arg1).a();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o1 = ((api.N2.b) self).i;
                    i1 = ((api.Q0.a) o1).b();
                    i2 = 0;
                    o2 = null;
                    ((api.O2.j) arg1).h(o2);
                    i2 = 0;
                    o2 = null;
                    ((api.O2.j) arg1).g(i2);
                    o2 = ((api.N2.b) self).m;
                    i2 = ((api.o.a) o2).a();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o0 = api.O2.k$n.a;
                    block = 9; continue;
                case 6:
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    o0 = api.O2.k$a.a;
                    block = 9; continue;
                case 8:
                    o1 = ((api.O2.j) arg1).d();
                    o0 = ((api.N2.b) self).D(o0, o1);
                case 9:
                    ((api.O2.j) arg1).j(o0);
                    return arg1;
            }
        }
    }

    /** R(LO2/j;)LO2/j; */
    public static Object R(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.j) arg1).c();
                    o1 = api.O2.m.SamsungPayUsageAccess;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.N2.b) self).Q(arg1);
                    return arg1;
                case 2:
                    o0 = ((api.O2.j) arg1).c();
                    o1 = api.O2.m.FirewallUsageAccess;
                    if (o0 == o1) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o0 = ((api.O2.j) arg1).a();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return arg1;
                case 6:
                    o1 = ((api.N2.b) self).i;
                    i1 = ((api.Q0.a) o1).b();
                    i2 = 0;
                    o2 = null;
                    ((api.O2.j) arg1).h(o2);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.O2.j) arg1).d();
                    o0 = ((api.N2.b) self).E(o0, o1);
                    block = 9; continue;
                case 8:
                    o0 = api.O2.k$m.a;
                case 9:
                    ((api.O2.j) arg1).j(o0);
                    return arg1;
            }
        }
    }

    /** S(LO2/j;)LO2/j; */
    public static Object S(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.j) arg1).c();
                    o1 = api.O2.m.WatchdogAlarms;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.N2.b) self).m;
                    i0 = ((api.o.a) o0).a();
                    i1 = 0;
                    o1 = null;
                    ((api.O2.j) arg1).h(o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.O2.j) arg1).d();
                    o0 = ((api.N2.b) self).y(o0);
                    block = 5; continue;
                case 4:
                    o0 = api.O2.k$o.a;
                case 5:
                    ((api.O2.j) arg1).j(o0);
                    return arg1;
            }
        }
    }

    /** T(LO2/j;)LO2/j; */
    public static Object T(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.j) arg1).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o1 = ((api.O2.j) arg1).d();
                    o0 = ((api.N2.b) self).C(o0, o1);
                    ((api.O2.j) arg1).j(o0);
                    return arg1;
            }
        }
    }

    /** U(LO2/j;)LO2/j; */
    public static Object U(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = ((api.O2.j) arg1).e();
                    i2 = (o1 instanceof api.O2.k$e ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o1 = bridge.Runtime.cast(o1, api.O2.k$e.class);
                    block = 3; continue;
                case 2:
                    o1 = o3;
                case 3:
                    if (o1 == null) { block = 7; continue; }
                case 4:
                    i2 = ((api.O2.k$e) o1).c();
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    o3 = o1;
                case 6:
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    o4 = self;
                    block = 28; continue;
                case 8:
                    o1 = ((api.O2.k$e) o3).d();
                    i2 = (o1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i2 == 0) { block = 11; continue; }
                case 9:
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o4 = self;
                    block = 28; continue;
                case 11:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 12:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 13:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.O2.a.class);
                    i2 = ((api.O2.a) o2).d();
                    if (i2 == 0) { block = 27; continue; }
                case 14:
                    o1 = ((api.O2.j) arg1).a();
                    if (o1 != null) { block = 16; continue; }
                case 15:
                    return o0;
                case 16:
                    o2 = ((api.O2.k$e) o3).d();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 17:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 20; continue; }
                case 18:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.O2.a.class);
                    i6 = ((api.O2.a) o6).d();
                    if (i6 == 0) { block = 17; continue; }
                case 19:
                    ((api.java.util.Collection) o4).add(o5);
                    block = 17; continue;
                case 20:
                    o2 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i6 = api.f7.q.x(o4, i5);
                    ((api.java.util.ArrayList) o2).$init(i6);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 21:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 23; continue; }
                case 22:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.O2.a.class);
                    o6 = ((api.O2.a) o6).c();
                    ((api.java.util.Collection) o2).add(o6);
                    block = 21; continue;
                case 23:
                    o4 = ((api.O2.k$e) o3).d();
                    o6 = api.java.util.ArrayList.$allocate();
                    i5 = api.f7.q.x(o4, i5);
                    ((api.java.util.ArrayList) o6).$init(i5);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 24:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 26; continue; }
                case 25:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o7 = o5;
                    o7 = bridge.Runtime.cast(o7, api.O2.a.class);
                    i14 = 59;
                    i15 = 0;
                    o15 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    o5 = api.O2.a.b(o7, o8, i9, i10, o11, o12, i13, i14, o15);
                    ((api.java.util.Collection) o6).add(o5);
                    block = 24; continue;
                case 26:
                    i4 = 1;
                    o3 = ((api.O2.k$e) o3).a(o6, i4);
                    ((api.O2.j) o0).j(o3);
                    o4 = self;
                    ((api.N2.b) o4).F(o1, o2);
                    return o0;
                case 27:
                    o4 = self;
                    block = 12; continue;
                case 28:
                    return o0;
            }
        }
    }

    /** V(LO2/j;)LO2/j; */
    public static Object V(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.j) arg1).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o1 = ((api.N2.b) self).i;
                    i1 = ((api.Q0.a) o1).b();
                    o2 = ((api.N2.b) self).m;
                    i2 = ((api.o.a) o2).a();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o0 = api.O2.k$n.a;
                    block = 7; continue;
                case 4:
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    o0 = api.O2.k$a.a;
                    block = 7; continue;
                case 6:
                    o1 = ((api.O2.j) arg1).d();
                    o0 = ((api.N2.b) self).D(o0, o1);
                case 7:
                    ((api.O2.j) arg1).j(o0);
                    return arg1;
            }
        }
    }

    /** W(LO2/i$j;LO2/j;)LO2/j; */
    public static Object W(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.O2.i$j) arg1).a();
                    o0 = ((api.O2.l) arg1).c();
                    ((api.O2.j) arg2).i(o0);
                    o0 = ((api.O2.l) arg1).a();
                    ((api.O2.j) arg2).h(o0);
                    o0 = ((api.N2.b) self).m0(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.O2.l) arg1).a();
                    ((api.N2.b) self).G(arg1, arg2);
                    return arg2;
                case 2:
                    ((api.O2.j) arg2).f(o0);
                    arg1 = ((api.O2.l) arg1).a();
                    o0 = api.N2.b$b.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 10; continue; }
                case 3:
                    i0 = 2;
                    if (iA1 == i0) { block = 9; continue; }
                case 4:
                    i0 = 3;
                    if (iA1 == i0) { block = 8; continue; }
                case 5:
                    i0 = 4;
                    if (iA1 != i0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.N2.b) self).S(arg2);
                    block = 11; continue;
                case 7:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 8:
                    arg1 = ((api.N2.b) self).R(arg2);
                    block = 11; continue;
                case 9:
                    arg1 = ((api.N2.b) self).P(arg2);
                    block = 11; continue;
                case 10:
                    arg1 = ((api.N2.b) self).Q(arg2);
                case 11:
                    return arg1;
            }
        }
    }

    /** X(LO2/j;)LO2/j; */
    public static Object X(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.O2.m.SamsungPayAlarms;
        arg1 = api.N2.c.a(arg1, o0);
        return arg1;
    }

    /** Y(LO2/j;)LO2/j; */
    public static Object Y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.O2.m.SamsungPayUsageAccess;
        arg1 = api.N2.c.a(arg1, o0);
        return arg1;
    }

    /** Z(LO2/j;)LO2/j; */
    public static Object Z(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.O2.m.FirewallUsageAccess;
        arg1 = api.N2.c.a(arg1, o0);
        return arg1;
    }

    /** a0(LO2/j;)LO2/j; */
    public static Object a0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.O2.m.WatchdogAlarms;
        arg1 = api.N2.c.a(arg1, o0);
        return arg1;
    }

    /** b0(LO2/j;)LO2/j; */
    public static Object b0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.j) arg1).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o1 = ((api.O2.j) arg1).d();
                    o2 = api.O2.n.HttpsFiltering;
                    o1 = api.f7.V.m(o1, o2);
                    ((api.O2.j) arg1).i(o1);
                    o1 = ((api.O2.j) arg1).d();
                    o0 = ((api.N2.b) self).C(o0, o1);
                    ((api.O2.j) arg1).j(o0);
                    return arg1;
            }
        }
    }

    /** c0(LO2/j;)LO2/j; */
    public static Object c0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.j) arg1).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o1 = ((api.O2.j) arg1).d();
                    o2 = api.O2.n.SamsungPay;
                    o1 = api.f7.V.m(o1, o2);
                    ((api.O2.j) arg1).i(o1);
                    o1 = ((api.O2.j) arg1).d();
                    o0 = ((api.N2.b) self).D(o0, o1);
                    ((api.O2.j) arg1).j(o0);
                    return arg1;
            }
        }
    }

    /** d()LM5/b$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N2.b) self).k();
        return o0;
    }

    /** d0(LO2/j;)LO2/j; */
    public static Object d0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.j) arg1).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o1 = ((api.O2.j) arg1).d();
                    o2 = api.O2.n.Firewall;
                    o1 = api.f7.V.m(o1, o2);
                    ((api.O2.j) arg1).i(o1);
                    o1 = ((api.O2.j) arg1).d();
                    o0 = ((api.N2.b) self).E(o0, o1);
                    ((api.O2.j) arg1).j(o0);
                    return arg1;
            }
        }
    }

    /** e0(LO2/j;)LO2/j; */
    public static Object e0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.O2.j) arg1).d();
        o1 = api.O2.n.Watchdog;
        o0 = api.f7.V.m(o0, o1);
        ((api.O2.j) arg1).i(o0);
        o0 = ((api.O2.j) arg1).d();
        o0 = ((api.N2.b) self).y(o0);
        ((api.O2.j) arg1).j(o0);
        return arg1;
    }

    /** f0(LO2/i$u;LO2/j;)LO2/j; */
    public static Object f0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.j) arg2).a();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.O2.c) o0).f();
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = ((api.O2.i$u) arg1).a();
                    i0 = api.kotlin.jvm.internal.p.b(o0, o2);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.O2.j) arg2).e();
                    i0 = ((api.N2.b) self).J(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    return arg2;
                case 6:
                    o0 = api.f7.V.d();
                    ((api.O2.j) arg2).i(o0);
                    ((api.O2.j) arg2).h(o1);
                    i0 = 0;
                    o0 = null;
                    ((api.O2.j) arg2).g(i0);
                    o2 = ((api.N2.b) self).q0();
                    o3 = ((api.N2.b) self).e;
                    o4 = ((api.O2.i$u) arg1).a();
                    o3 = ((api.L.q) o3).d(o4);
                    i4 = (o3 instanceof api.j0.b$b ? 1 : 0);
                    if (i4 == 0) { block = 10; continue; }
                case 7:
                    o3 = bridge.Runtime.cast(o3, api.j0.b$b.class);
                    o3 = ((api.j0.b$b) o3).b();
                    o4 = ((api.j0.e) o3).a();
                    i4 = ((api.java.util.List) o4).isEmpty();
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    ((api.O2.j) arg2).f(o1);
                    arg1 = api.O2.k$f$a.a;
                    ((api.O2.j) arg2).j(arg1);
                    block = 17; continue;
                case 9:
                    o1 = ((api.j0.e) o3).b();
                    o4 = ((api.j0.e) o3).a();
                    o1 = ((api.N2.b) self).w(o1, o4);
                    o4 = api.O2.c.$allocate();
                    arg1 = ((api.O2.i$u) arg1).a();
                    o5 = api.f7.q.m();
                    ((api.O2.c) o4).$init(arg1, o3, o2, o5);
                    ((api.O2.j) arg2).f(o4);
                    arg1 = api.O2.k$e.$allocate();
                    ((api.O2.k$e) arg1).$init(o1, i0);
                    ((api.O2.j) arg2).j(arg1);
                    block = 17; continue;
                case 10:
                    iA1 = (o3 instanceof api.j0.b$e ? 1 : 0);
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    iA1 = (o3 instanceof api.j0.b$a ? 1 : 0);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    ((api.O2.j) arg2).f(o1);
                    arg1 = api.O2.k$f$d.a;
                    ((api.O2.j) arg2).j(arg1);
                    block = 17; continue;
                case 14:
                    iA1 = (o3 instanceof api.j0.b$d ? 1 : 0);
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    ((api.O2.j) arg2).f(o1);
                    arg1 = api.O2.k$f$c.a;
                    ((api.O2.j) arg2).j(arg1);
                    block = 17; continue;
                case 16:
                    ((api.O2.j) arg2).f(o1);
                    arg1 = api.O2.k$f$b.a;
                    ((api.O2.j) arg2).j(arg1);
                case 17:
                    return arg2;
            }
        }
    }

    /** g0(LO2/i;LO2/j;)LO2/j; */
    public static Object g0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.O2.i$u ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.O2.i$u.class);
                    arg2 = ((api.N2.b) self).f0(arg1, arg2);
                    block = 44; continue;
                case 2:
                    i0 = (arg1 instanceof api.O2.i$v ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.O2.i$v.class);
                    arg2 = ((api.N2.b) self).h0(arg1, arg2);
                    block = 44; continue;
                case 4:
                    i0 = (arg1 instanceof api.O2.i$a ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.O2.i$a.class);
                    arg2 = ((api.N2.b) self).M(arg1, arg2);
                    block = 44; continue;
                case 6:
                    o0 = api.O2.i$h.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg2 = ((api.N2.b) self).T(arg2);
                    block = 44; continue;
                case 8:
                    o0 = api.O2.i$q.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg2 = ((api.N2.b) self).b0(arg2);
                    block = 44; continue;
                case 10:
                    i0 = (arg1 instanceof api.O2.i$b ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = bridge.Runtime.cast(arg1, api.O2.i$b.class);
                    arg2 = ((api.N2.b) self).N(arg1, arg2);
                    block = 44; continue;
                case 12:
                    o0 = api.O2.i$i.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg2 = ((api.N2.b) self).V(arg2);
                    block = 44; continue;
                case 14:
                    o0 = api.O2.i$r.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    arg2 = ((api.N2.b) self).c0(arg2);
                    block = 44; continue;
                case 16:
                    o0 = api.O2.i$m.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    arg2 = ((api.N2.b) self).Y(arg2);
                    block = 44; continue;
                case 18:
                    o0 = api.O2.i$k.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    arg2 = ((api.N2.b) self).X(arg2);
                    block = 44; continue;
                case 20:
                    o0 = api.O2.i$d.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    arg2 = ((api.N2.b) self).P(arg2);
                    block = 44; continue;
                case 22:
                    o0 = api.O2.i$l.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    arg2 = ((api.N2.b) self).Z(arg2);
                    block = 44; continue;
                case 24:
                    o0 = api.O2.i$e.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    arg2 = ((api.N2.b) self).R(arg2);
                    block = 44; continue;
                case 26:
                    o0 = api.O2.i$s.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    arg2 = ((api.N2.b) self).d0(arg2);
                    block = 44; continue;
                case 28:
                    o0 = api.O2.i$n.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    arg2 = ((api.N2.b) self).a0(arg2);
                    block = 44; continue;
                case 30:
                    o0 = api.O2.i$t.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    arg2 = ((api.N2.b) self).e0(arg2);
                    block = 44; continue;
                case 32:
                    o0 = api.O2.i$f.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 34; continue; }
                case 33:
                    arg2 = ((api.N2.b) self).S(arg2);
                    block = 44; continue;
                case 34:
                    o0 = api.O2.i$g.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 36; continue; }
                case 35:
                    arg2 = ((api.N2.b) self).U(arg2);
                    block = 44; continue;
                case 36:
                    o0 = api.O2.i$c.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    arg2 = ((api.N2.b) self).O(arg2);
                    block = 44; continue;
                case 38:
                    o0 = api.O2.i$p.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 40; continue; }
                case 39:
                    block = 44; continue;
                case 40:
                    o0 = api.O2.i$o.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 42; continue; }
                case 41:
                    block = 44; continue;
                case 42:
                    i0 = (arg1 instanceof api.O2.i$j ? 1 : 0);
                    if (i0 == 0) { block = 45; continue; }
                case 43:
                    arg1 = bridge.Runtime.cast(arg1, api.O2.i$j.class);
                    arg2 = ((api.N2.b) self).W(arg1, arg2);
                case 44:
                    return arg2;
                case 45:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** h0(LO2/i$v;LO2/j;)LO2/j; */
    public static Object h0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null;
        int i2 = 0, i3 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    o1 = ((api.O2.j) arg2).e();
                    i2 = (o1 instanceof api.O2.k$e ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o1 = bridge.Runtime.cast(o1, api.O2.k$e.class);
                    block = 3; continue;
                case 2:
                    o1 = o3;
                case 3:
                    if (o1 == null) { block = 15; continue; }
                case 4:
                    i2 = ((api.O2.k$e) o1).c();
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = o3;
                case 7:
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    block = 15; continue;
                case 9:
                    o2 = ((api.O2.k$e) o1).d();
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(o2, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 10:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 14; continue; }
                case 11:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.O2.a.class);
                    o5 = ((api.O2.a) o6).c();
                    o7 = ((api.O2.i$v) arg1).a();
                    if (o5 != o7) { block = 13; continue; }
                case 12:
                    i8 = ((api.O2.i$v) arg1).b();
                    i13 = 61;
                    i14 = 0;
                    o14 = null;
                    i7 = 0;
                    o7 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    o6 = api.O2.a.b(o6, o7, i8, i9, o10, o11, i12, i13, o14);
                case 13:
                    ((api.java.util.Collection) o4).add(o6);
                    block = 10; continue;
                case 14:
                    i2 = 0;
                    o2 = null;
                    i5 = 2;
                    o1 = api.O2.k$e.b(o1, o4, i2, i5, o3);
                    ((api.O2.j) o0).j(o1);
                case 15:
                    return o0;
            }
        }
    }

    /** i0(I)Z */
    public static int i0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N2.b) self).p;
                    i0 = ((api.java.util.concurrent.atomic.AtomicInteger) o0).get();
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** j0()Z */
    public static int j0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.N2.b) self).q;
        i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
        return i0;
    }

    /** k()LO2/j; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o8 = api.O2.j.$allocate();
        o2 = api.O2.k$l.a;
        i6 = 28;
        i7 = 0;
        o7 = null;
        i1 = 0;
        o1 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o0 = o8;
        ((api.O2.j) o0).$init(o1, o2, o3, o4, i5, i6, o7);
        return o8;
    }

    /** k0(LO2/i;)V */
    public static void k0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "action";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.M5.b) self).h();
        o1 = api.N2.b$e.$allocate();
        ((api.N2.b$e) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** l0()I */
    public static int l0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.N2.b) self).q;
        i1 = 1;
        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
        o0 = ((api.N2.b) self).p;
        i0 = ((api.java.util.concurrent.atomic.AtomicInteger) o0).incrementAndGet();
        o1 = api.N2.b.t;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "The dialog instance #";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(i0);
        o3 = " is registered";
        ((api.java.lang.StringBuilder) o2).append(o3);
        o2 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.C3.n) o1).info(o2);
        return i0;
    }

    /** m0(LO2/l;)LO2/c; */
    public static Object m0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N2.b) self).e;
                    o1 = ((api.O2.l) arg1).d();
                    o0 = ((api.L.q) o0).d(o1);
                    i1 = (o0 instanceof api.j0.b$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.O2.c.$allocate();
                    o2 = ((api.O2.l) arg1).d();
                    o0 = bridge.Runtime.cast(o0, api.j0.b$b.class);
                    o0 = ((api.j0.b$b) o0).b();
                    o3 = ((api.N2.b) self).q0();
                    arg1 = ((api.O2.l) arg1).b();
                    ((api.O2.c) o1).$init(o2, o0, o3, arg1);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return o1;
            }
        }
    }

    /** n0(LO2/c;)Z */
    public static int n0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.c) arg1).d();
                    o1 = api.L.a.Firewall;
                    i0 = ((api.java.util.List) o0).contains(o1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.O2.c) arg1).c();
                    arg1 = ((api.j0.e) arg1).b();
                    arg1 = ((api.L.d) arg1).g();
                    arg1 = ((api.X.a) arg1).d();
                    o0 = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.N2.b) self).i;
                    iA1 = ((api.Q0.a) arg1).b();
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** o0(LO2/c;)Z */
    public static int o0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.a.a;
                    i0 = ((api.k3.a) o0).h();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.O2.c) arg1).d();
                    o2 = api.L.a.AdvancedSettings;
                    i0 = ((api.java.util.List) o0).contains(o2);
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    arg1 = ((api.O2.c) arg1).c();
                    arg1 = ((api.j0.e) arg1).b();
                    arg1 = ((api.L.d) arg1).o();
                    arg1 = ((api.f0.a) arg1).b();
                    o0 = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 7; continue; }
                case 4:
                    arg1 = ((api.N2.b) self).i;
                    iA1 = ((api.Q0.a) arg1).b();
                    o0 = ((api.N2.b) self).m;
                    i0 = ((api.o.a) o0).a();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    i1 = 1;
                case 7:
                    return i1;
            }
        }
    }

    /** p0(LO2/c;)Z */
    public static int p0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.a.a;
                    i0 = ((api.k3.a) o0).h();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.O2.c) arg1).d();
                    o2 = api.L.a.GeneralSettings;
                    i0 = ((api.java.util.List) o0).contains(o2);
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    arg1 = ((api.O2.c) arg1).c();
                    arg1 = ((api.j0.e) arg1).b();
                    arg1 = ((api.L.d) arg1).p();
                    arg1 = ((api.g0.a) arg1).v();
                    o0 = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 6; continue; }
                case 4:
                    arg1 = ((api.N2.b) self).m;
                    iA1 = ((api.o.a) arg1).a();
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    i1 = 1;
                case 6:
                    return i1;
            }
        }
    }

    /** q0()LO2/o; */
    public static Object q0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        o0 = api.O2.o.$allocate();
        o1 = ((api.N2.b) self).k;
        o1 = ((api.a1.a) o1).e();
        o2 = ((api.N2.b) self).k;
        i2 = ((api.a1.a) o2).J3();
        o3 = ((api.N2.b) self).k;
        o3 = ((api.a1.a) o3).C2();
        ((api.O2.o) o0).$init(o1, i2, o3);
        return o0;
    }

    /** r0(I)V */
    public static void r0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.N2.b) self).i0(arg1);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.N2.b) self).q;
                    i0 = 0;
                    o0 = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) oA1).set(i0);
                case 2:
                    return;
            }
        }
    }

    /** v(LO2/j;)Z */
    public static int v(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.O2.j) arg1).a();
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.O2.c) arg1).e();
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.N2.b) self).q0();
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    iA1 = iA1 ^ 1;
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** x()V */
    public static void x(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.b) self).h();
        o1 = api.N2.b$c.$allocate();
        ((api.N2.b$c) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** y(Ljava/util/Set;)LO2/k; */
    public static Object y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.O2.k$i.$allocate();
                    ((api.O2.k$i) o0).$init(arg1);
                    block = 3; continue;
                case 2:
                    o0 = api.O2.k$k.a;
                case 3:
                    return o0;
            }
        }
    }

    /** z(LO2/c;Ljava/util/Set;)LO2/k; */
    public static Object z(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.c) arg1).d();
                    o1 = api.L.a.Annoyances;
                    i0 = ((api.java.util.List) o0).contains(o1);
                    o1 = ((api.O2.c) arg1).c();
                    o1 = ((api.j0.e) o1).b();
                    o1 = ((api.L.d) o1).f();
                    o1 = ((api.V.c) o1).h();
                    o2 = api.java.lang.Boolean.TRUE;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    o3 = ((api.N2.b) self).H();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.java.util.Collection) o3).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.O2.k$b.$allocate();
                    arg2 = ((api.N2.b) self).I();
                    ((api.O2.k$b) arg1).$init(o3, arg2);
                    return arg1;
                case 4:
                    o0 = ((api.O2.c) arg1).d();
                    o1 = api.L.a.NetworkSettings;
                    i0 = ((api.java.util.List) o0).contains(o1);
                    o1 = ((api.O2.c) arg1).c();
                    o1 = ((api.j0.e) o1).b();
                    o1 = ((api.L.d) o1).h();
                    o1 = ((api.Y.a) o1).r();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    o2 = ((api.N2.b) self).f;
                    o2 = ((api.J.i) o2).B4();
                    i2 = ((api.J.l) o2).d();
                    i2 = i2 ^ 1;
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.O2.k$c.a;
                    return arg1;
                case 8:
                    arg1 = ((api.N2.b) self).C(arg1, arg2);
                    return arg1;
            }
        }
    }
}
