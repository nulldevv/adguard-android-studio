package lowered.L2;

/** L2.f */
public final class f {
    /** LL2/f$d; */
    public static Object n;
    /** LC3/n; */
    public static Object o;
    /** Ly/c; */
    public Object b;
    /** LH3/d; */
    public Object c;
    /** Lw3/f; */
    public Object d;
    /** LY0/c; */
    public Object e;
    /** Ln0/b; */
    public Object f;
    /** LI0/d; */
    public Object g;
    /** Lm3/e; */
    public Object h;
    /** Lg5/l; */
    public Object i;
    /** LC5/b; */
    public Object j;
    /** Lm3/L; */
    public Object k;
    /** Ljava/util/List; */
    public Object l;
    /** Ljava/util/ArrayList; */
    public Object m;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.L2.f$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.L2.f$d) o0).$init(o1);
        api.L2.f.n = o0;
        o0 = api.C3.q.a;
        o1 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.L2.f.o = o0;
        return;
    }

    /** <init>(Ly/c;LH3/d;Lw3/f;LY0/c;Ln0/b;LI0/d;Lm3/e;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0, iA3 = 0, iA5 = 0, iA6 = 0, iA7 = 0;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "dnsServersManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "integrationManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        ((api.M5.a) self).$init(arg8);
        ((api.L2.f) self).b = arg1;
        ((api.L2.f) self).c = arg2;
        ((api.L2.f) self).d = arg3;
        ((api.L2.f) self).e = arg4;
        ((api.L2.f) self).f = arg5;
        ((api.L2.f) self).g = arg6;
        ((api.L2.f) self).h = arg7;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.L2.f) self).i = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.L2.f) self).j = arg1;
        arg1 = "dns-servers-view-model";
        arg1 = ((api.m3.N) arg9).b(arg1);
        ((api.L2.f) self).k = arg1;
        iA1 = 10001;
        arg1 = api.java.lang.Integer.valueOf(iA1);
        iA2 = 10005;
        arg2 = api.java.lang.Integer.valueOf(iA2);
        iA3 = 10028;
        arg3 = api.java.lang.Integer.valueOf(iA3);
        arg1 = new api.java.lang.Integer[] {(api.java.lang.Integer) arg1, (api.java.lang.Integer) arg2, (api.java.lang.Integer) arg3};
        arg1 = api.f7.q.p(arg1);
        ((api.L2.f) self).l = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.L2.f) self).m = arg1;
        o5 = api.L2.f$a.$allocate();
        ((api.L2.f$a) o5).$init(self);
        arg2 = api.w3.e.class;
        o1 = api.kotlin.jvm.internal.H.b(arg2);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = arg7;
        arg2 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        o5 = api.L2.f$b.$allocate();
        ((api.L2.f$b) o5).$init(self);
        arg2 = api.T0.i.class;
        o1 = api.kotlin.jvm.internal.H.b(arg2);
        arg2 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        arg8 = api.L2.f$c.$allocate();
        ((api.L2.f$c) arg8).$init(self);
        arg2 = api.n0.b$c.class;
        arg4 = api.kotlin.jvm.internal.H.b(arg2);
        iA5 = 0;
        arg5 = null;
        iA6 = 0;
        arg6 = null;
        iA2 = 1;
        arg3 = arg7;
        iA7 = iA2;
        arg2 = ((api.m3.e) arg3).b(arg4, iA5, iA6, iA7, arg8);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }

    /** A(Lw3/c;)V */
    public static void A(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o14 = null, o16 = null, o17 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.L2.f) o0).b;
                    o1 = ((api.y.c) o1).u3();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    i4 = 1;
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.I3.a.class);
                    o5 = ((api.I3.a) o5).g();
                    i5 = ((api.java.util.Collection) o5).isEmpty();
                    i4 = i4 ^ i5;
                    if (i4 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                    i3 = 0;
                    o3 = null;
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    o5 = ((api.L2.f) o0).d;
                    o5 = api.w3.f$a.a(o5, i3, i4, o1);
                    block = 7; continue;
                case 6:
                    o5 = arg1;
                case 7:
                    i6 = (o5 instanceof api.w3.c$c ? 1 : 0);
                    if (i6 == 0) { block = 9; continue; }
                case 8:
                    i12 = i3;
                    block = 11; continue;
                case 9:
                    i5 = (o5 instanceof api.w3.c$b ? 1 : 0);
                    if (i5 == 0) { block = 62; continue; }
                case 10:
                    i12 = i4;
                case 11:
                    o5 = ((api.L2.f) o0).b;
                    o5 = ((api.y.c) o5).D7();
                    if (o5 == null) { block = 18; continue; }
                case 12:
                    o6 = ((api.L2.f) o0).b;
                    i6 = ((api.y.c) o6).ob(o5);
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o6 = api.L2.f$g$c.$allocate();
                    i5 = ((api.I3.b) o5).a();
                    ((api.L2.f$g$c) o6).$init(i5);
                    block = 17; continue;
                case 14:
                    o6 = ((api.L2.f) o0).l;
                    o7 = ((api.L2.f) o0).b;
                    o7 = ((api.y.c) o7).u3();
                    i6 = api.y.e.a(o5, o6, o7);
                    if (i6 == 0) { block = 16; continue; }
                case 15:
                    o6 = api.L2.f$g$a.$allocate();
                    i5 = ((api.I3.b) o5).a();
                    ((api.L2.f$g$a) o6).$init(i5);
                    block = 17; continue;
                case 16:
                    o6 = api.L2.f$g$d.$allocate();
                    i5 = ((api.I3.b) o5).a();
                    ((api.L2.f$g$d) o6).$init(i5);
                case 17:
                    o10 = o6;
                    block = 19; continue;
                case 18:
                    o5 = api.L2.f$g$b.a;
                    o10 = o5;
                case 19:
                    o5 = ((api.L2.f) o0).g;
                    o16 = ((api.I0.d) o5).h5();
                    if (o16 == null) { block = 24; continue; }
                case 20:
                    o5 = ((api.I0.c) o16).h();
                    if (o5 == null) { block = 24; continue; }
                case 21:
                    i5 = ((api.I0.c$a) o5).e();
                    if (i5 != i4) { block = 24; continue; }
                case 22:
                    o5 = ((api.L2.f) o0).g;
                    i5 = ((api.I0.d) o5).f0();
                    if (i5 == 0) { block = 24; continue; }
                case 23:
                    i15 = i4;
                    block = 25; continue;
                case 24:
                    i15 = i3;
                case 25:
                    o5 = ((api.L2.f) o0).e;
                    o5 = ((api.Y0.c) o5).w3();
                    o6 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (o5 != o6) { block = 27; continue; }
                case 26:
                    i13 = i4;
                    block = 28; continue;
                case 27:
                    i13 = i3;
                case 28:
                    o5 = ((api.L2.f) o0).b;
                    i11 = ((api.y.c) o5).d2();
                    o5 = ((api.L2.f) o0).j;
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    o6 = ((api.java.lang.Iterable) o2).iterator();
                case 29:
                    i8 = ((api.java.util.Iterator) o6).hasNext();
                    if (i8 == 0) { block = 32; continue; }
                case 30:
                    o8 = ((api.java.util.Iterator) o6).next();
                    o9 = o8;
                    o9 = bridge.Runtime.cast(o9, api.I3.a.class);
                    o14 = ((api.L2.f) o0).l;
                    i9 = ((api.I3.a) o9).d();
                    o9 = api.java.lang.Integer.valueOf(i9);
                    i9 = ((api.java.util.List) o14).contains(o9);
                    if (i9 == 0) { block = 29; continue; }
                case 31:
                    ((api.java.util.Collection) o7).add(o8);
                    block = 29; continue;
                case 32:
                    o8 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o8).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 33:
                    i6 = ((api.java.util.Iterator) o2).hasNext();
                    if (i6 == 0) { block = 36; continue; }
                case 34:
                    o6 = ((api.java.util.Iterator) o2).next();
                    o9 = o6;
                    o9 = bridge.Runtime.cast(o9, api.I3.a.class);
                    o14 = ((api.L2.f) o0).l;
                    i9 = ((api.I3.a) o9).d();
                    o9 = api.java.lang.Integer.valueOf(i9);
                    i9 = ((api.java.util.List) o14).contains(o9);
                    i9 = i9 ^ i4;
                    if (i9 == 0) { block = 33; continue; }
                case 35:
                    ((api.java.util.Collection) o8).add(o6);
                    block = 33; continue;
                case 36:
                    o2 = ((api.L2.f) o0).b;
                    o9 = ((api.y.c) o2).N1();
                    o2 = ((api.L2.f) o0).g;
                    o2 = ((api.I0.d) o2).h5();
                    if (o2 == null) { block = 48; continue; }
                case 37:
                    o2 = ((api.I0.c) o2).h();
                    if (o2 == null) { block = 48; continue; }
                case 38:
                    o6 = ((api.L2.f) o0).g;
                    i6 = ((api.I0.d) o6).f0();
                    if (i6 == 0) { block = 41; continue; }
                case 39:
                    o6 = ((api.I0.c$a) o2).i();
                    o14 = api.com.adguard.corelibs.network.OutboundProxyMode.SOCKS5;
                    if (o6 != o14) { block = 41; continue; }
                case 40:
                    block = 42; continue;
                case 41:
                    o2 = o1;
                case 42:
                    if (o2 == null) { block = 48; continue; }
                case 43:
                    i1 = ((api.I0.c$a) o2).f();
                    if (i1 == 0) { block = 46; continue; }
                case 44:
                    i1 = ((api.I0.c$a) o2).l();
                    if (i1 == 0) { block = 46; continue; }
                case 45:
                    i1 = i4;
                    block = 47; continue;
                case 46:
                    i1 = i3;
                case 47:
                    i14 = i1;
                    block = 55; continue;
                case 48:
                    o2 = ((api.L2.f) o0).f;
                    o2 = ((api.n0.b) o2).u8();
                    if (o2 == null) { block = 50; continue; }
                case 49:
                    o1 = ((api.n0.d) o2).e();
                case 50:
                    if (o1 != null) { block = 52; continue; }
                case 51:
                    block = 54; continue;
                case 52:
                    o2 = api.L2.f$h.a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    if (i1 != i4) { block = 54; continue; }
                case 53:
                    i14 = i4;
                    block = 55; continue;
                case 54:
                    i14 = i3;
                case 55:
                    if (i15 != 0) { block = 60; continue; }
                case 56:
                    if (i13 != 0) { block = 60; continue; }
                case 57:
                    if (i12 != 0) { block = 60; continue; }
                case 58:
                    if (i11 == 0) { block = 60; continue; }
                case 59:
                    block = 61; continue;
                case 60:
                    i4 = i3;
                case 61:
                    o17 = api.X4.b.j(i4);
                    o1 = api.L2.f$e.$allocate();
                    o6 = o1;
                    ((api.L2.f$e) o6).$init(o7, o8, o9, o10, i11, i12, i13, i14, i15, o16, o17);
                    ((api.C5.b) o5).e(o1);
                    o1 = ((api.L2.f) o0).i;
                    o2 = ((api.L2.f) o0).j;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
                case 62:
                    o1 = api.e7.l.$allocate();
                    ((api.e7.l) o1).$init();
                    throw (Throwable) o1;
            }
        }
    }

    /** B(LL2/f;Lw3/c;ILjava/lang/Object;)V */
    public static void B(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    ((api.L2.f) arg1).A(arg2);
                    return;
            }
        }
    }

    /** c(LL2/f;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.L2.f) arg1).p(arg2, arg3);
        return arg1;
    }

    /** d(LL2/f;Ly/c;Ljava/lang/String;)LL2/f$f; */
    public static Object d(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.L2.f) arg1).s(arg2, arg3);
        return arg1;
    }

    /** e(LL2/f;Ly/c;Ljava/lang/String;)LI3/b; */
    public static Object e(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.L2.f) arg1).t(arg2, arg3);
        return arg1;
    }

    /** f(LL2/f;Ly/c;Ljava/lang/String;)Le7/n; */
    public static Object f(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.L2.f) arg1).u(arg2, arg3);
        return arg1;
    }

    /** g(LL2/f;)Ly/c; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.L2.f) arg1).b;
        return arg1;
    }

    /** h(LL2/f;)LH3/d; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.L2.f) arg1).c;
        return arg1;
    }

    /** i()LC3/n; */
    public static Object i() throws Throwable {
        Object o0 = null;
        o0 = api.L2.f.o;
        return o0;
    }

    /** j(LL2/f;)LI0/d; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.L2.f) arg1).g;
        return arg1;
    }

    /** k(LL2/f;Ln0/b$c;)V */
    public static void k(Object arg1, Object arg2) throws Throwable {
        ((api.L2.f) arg1).w(arg2);
        return;
    }

    /** l(LL2/f;Lw3/e;)V */
    public static void l(Object arg1, Object arg2) throws Throwable {
        ((api.L2.f) arg1).x(arg2);
        return;
    }

    /** m(LL2/f;LT0/i;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        ((api.L2.f) arg1).y(arg2);
        return;
    }

    /** n(LL2/f;Lw3/c;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.L2.f) arg1).A(arg2);
        return;
    }

    /** o(LL2/f;LI3/b;)V */
    public static void o(Object arg1, Object arg2) throws Throwable {
        ((api.L2.f) arg1).G(arg2);
        return;
    }

    /** w(Ln0/b$c;)V */
    public static void w(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.L2.f) self).k;
        o0 = api.L2.f$k.$allocate();
        ((api.L2.f$k) o0).$init(self);
        ((api.m3.P) arg1).d(o0);
        return;
    }

    /** x(Lw3/e;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.f) self).k;
        o1 = api.L2.f$l.$allocate();
        ((api.L2.f$l) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** y(LT0/i;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.L2.f) self).k;
        o0 = api.L2.f$m.$allocate();
        ((api.L2.f$m) o0).$init(self);
        ((api.m3.P) arg1).d(o0);
        return;
    }

    /** C(I)I */
    public static int C(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.L2.f) self).k;
        o1 = api.L2.f$o.$allocate();
        ((api.L2.f$o) o1).$init(self, arg1);
        oA1 = api.m3.Q.a(o0, o1);
        oA1 = ((api.m3.s) oA1).c();
        oA1 = bridge.Runtime.cast(oA1, api.java.lang.Number.class);
        arg1 = ((api.java.lang.Number) oA1).intValue();
        return arg1;
    }

    /** D(LI3/b;I)V */
    public static void D(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "server";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.L2.f) self).k;
        o1 = api.L2.f$p.$allocate();
        ((api.L2.f$p) o1).$init(self, arg1, arg2);
        arg1 = api.m3.Q.a(o0, o1);
        ((api.m3.s) arg1).c();
        return;
    }

    /** E(Ljava/lang/String;)LL2/f$f; */
    public static Object E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "dnsServerAddress";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.L2.f) self).k;
        o1 = api.L2.f$q.$allocate();
        ((api.L2.f$q) o1).$init(arg1, self);
        arg1 = api.m3.Q.a(o0, o1);
        arg1 = ((api.m3.s) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.L2.f$f.class);
        return arg1;
    }

    /** F(LI3/a;)V */
    public static void F(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "provider";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.L2.f) self).k;
        o1 = api.L2.f$r.$allocate();
        ((api.L2.f$r) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** G(LI3/b;)V */
    public static void G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L2.f) self).b;
                    o0 = ((api.y.c) o0).P9(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.L2.f) self).b;
                    i0 = ((api.I3.a) o0).d();
                    o2 = ((api.I3.b) arg1).c();
                    ((api.y.c) o1).T8(i0, o2);
                case 2:
                    o0 = ((api.L2.f) self).b;
                    ((api.y.c) o0).Z9(arg1);
                    ((api.L2.f) self).z();
                    return;
            }
        }
    }

    /** H(LI3/b;)V */
    public static void H(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "server";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.L2.f) self).k;
        o1 = api.L2.f$s.$allocate();
        ((api.L2.f$s) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** I()V */
    public static void I(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.f) self).k;
        o1 = api.L2.f$t.$allocate();
        ((api.L2.f$t) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** J()V */
    public static void J(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.f) self).k;
        o1 = api.L2.f$u.$allocate();
        ((api.L2.f$u) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        ((api.m3.s) o0).c();
        return;
    }

    /** K()V */
    public static void K(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.f) self).k;
        o1 = api.L2.f$v.$allocate();
        ((api.L2.f$v) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.M5.c) self).$parent$onCleared();
        o0 = ((api.L2.f) self).h;
        o1 = ((api.L2.f) self).m;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** p(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    if (arg2 == null) { block = 7; continue; }
                case 2:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i0 = api.N8.o.K(arg2, arg1, i2, i0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                case 5:
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    return arg2;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Upstream is empty";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 8:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Proto is empty";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** q(Ljava/lang/String;)Ljava/lang/String; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "stamp";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.L2.f) self).k;
        o1 = api.L2.f$i.$allocate();
        ((api.L2.f$i) o1).$init(arg1, self);
        arg1 = ((api.m3.L) o0).b(o1);
        arg1 = bridge.Runtime.cast(arg1, api.C5.b.class);
        arg1 = ((api.C5.b) arg1).a();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        return arg1;
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.f) self).k;
        o1 = api.L2.f$j.$allocate();
        ((api.L2.f$j) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** s(Ly/c;Ljava/lang/String;)LL2/f$f; */
    public static Object s(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.c) arg1).D7();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.I3.b) o0).d();
                    if (o2 == null) { block = 18; continue; }
                case 3:
                    i2 = ((api.java.util.List) o2).contains(arg2);
                    i3 = 1;
                    if (i2 != i3) { block = 18; continue; }
                case 4:
                    i2 = ((api.y.c) arg1).ob(o0);
                    o3 = " already selected";
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.L2.f.o;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Custom DNS server with address ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) arg1).info(arg2);
                    arg1 = api.L2.f$f$a.$allocate();
                    ((api.L2.f$f$a) arg1).$init(o0);
                    return arg1;
                case 6:
                    arg1 = ((api.y.c) arg1).u3();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 15; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.I3.a.class);
                    o4 = ((api.I3.a) o4).g();
                    i5 = (o4 instanceof api.java.util.Collection ? 1 : 0);
                    if (i5 == 0) { block = 11; continue; }
                case 9:
                    i5 = ((api.java.util.Collection) o4).isEmpty();
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    block = 7; continue;
                case 11:
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 12:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 7; continue; }
                case 13:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.I3.e.class);
                    i5 = ((api.I3.b) o5).a();
                    i6 = ((api.I3.b) o0).a();
                    if (i5 != i6) { block = 12; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    o2 = o1;
                case 16:
                    o2 = bridge.Runtime.cast(o2, api.I3.a.class);
                    if (o2 == null) { block = 18; continue; }
                case 17:
                    arg1 = api.L2.f.o;
                    i0 = ((api.I3.a) o2).d();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o4 = "DNS server with address ";
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = " for provider with id: ";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) arg1).info(arg2);
                    arg1 = api.L2.f$f$b.$allocate();
                    ((api.L2.f$f$b) arg1).$init(o2);
                    return arg1;
                case 18:
                    return o1;
            }
        }
    }

    /** t(Ly/c;Ljava/lang/String;)LI3/b; */
    public static Object t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.y.c) arg1).N1();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.I3.b.class);
                    o1 = ((api.I3.b) o1).d();
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    i1 = ((api.java.util.List) o1).contains(arg2);
                    i2 = 1;
                    if (i1 != i2) { block = 1; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.I3.b.class);
                    return o0;
            }
        }
    }

    /** u(Ly/c;Ljava/lang/String;)Le7/n; */
    public static Object u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.y.c) arg1).u3();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 9; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.I3.a.class);
                    o2 = ((api.I3.a) o0).g();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.I3.e.class);
                    o4 = ((api.I3.b) o4).d();
                    if (o4 == null) { block = 3; continue; }
                case 5:
                    i4 = ((api.java.util.List) o4).contains(arg2);
                    i5 = 1;
                    if (i4 != i5) { block = 3; continue; }
                case 6:
                    o1 = o3;
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.I3.e.class);
                    if (o1 == null) { block = 1; continue; }
                case 8:
                    arg1 = api.e7.t.a(o0, o1);
                    return arg1;
                case 9:
                    return o1;
            }
        }
    }

    /** v()Lg5/l; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L2.f) self).i;
        return o0;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.f) self).k;
        o1 = api.L2.f$n.$allocate();
        ((api.L2.f$n) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
