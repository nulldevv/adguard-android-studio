package lowered.I2;

/** I2.B */
public final class B {
    /** LI2/B$e; */
    public static Object l;
    /** Lh/d; */
    public Object b;
    /** LH/x; */
    public Object c;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object d;
    /** LQ0/a; */
    public Object e;
    /** Lm3/e; */
    public Object f;
    /** LD1/h; */
    public Object g;
    /** Lg5/l; */
    public Object h;
    /** LC5/a; */
    public Object i;
    /** Lm3/L; */
    public Object j;
    /** Ljava/util/ArrayList; */
    public Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.B$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.B$e) o0).$init(o1);
        api.I2.B.l = o0;
        return;
    }

    /** <init>(Lh/d;LH/x;Lcom/adguard/android/management/filtering/a;LQ0/a;Lm3/e;LD1/h;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o15 = null, o16 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i10 = 0, i13 = 0, i14 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o7 = arg5;
                    o5 = arg6;
                    o6 = arg7;
                    o8 = arg8;
                    o9 = "appsProvider";
                    api.kotlin.jvm.internal.p.g(o1, o9);
                    o9 = "firewallManager";
                    api.kotlin.jvm.internal.p.g(o2, o9);
                    o9 = "filteringManager";
                    api.kotlin.jvm.internal.p.g(o3, o9);
                    o9 = "processManager";
                    api.kotlin.jvm.internal.p.g(o4, o9);
                    o9 = "bus";
                    api.kotlin.jvm.internal.p.g(o7, o9);
                    o9 = "links";
                    api.kotlin.jvm.internal.p.g(o5, o9);
                    o9 = "eventsManager";
                    api.kotlin.jvm.internal.p.g(o6, o9);
                    o9 = "threading";
                    api.kotlin.jvm.internal.p.g(o8, o9);
                    ((api.M5.a) o0).$init(o6);
                    ((api.I2.B) o0).b = o1;
                    ((api.I2.B) o0).c = o2;
                    ((api.I2.B) o0).d = o3;
                    ((api.I2.B) o0).e = o4;
                    ((api.I2.B) o0).f = o7;
                    ((api.I2.B) o0).g = o5;
                    o1 = api.g5.l.$allocate();
                    ((api.g5.l) o1).$init();
                    ((api.I2.B) o0).h = o1;
                    o1 = api.C5.a.$allocate();
                    o3 = api.I2.B$f.$allocate();
                    i10 = ((api.H.x) arg2).Y2();
                    o11 = api.f7.q.m();
                    o12 = api.f7.q.m();
                    i13 = ((api.H.x) arg2).G2();
                    i14 = ((api.Q0.a) arg4).b();
                    i4 = ((api.Q0.a) arg4).b();
                    if (i4 == 0) { block = 4; continue; }
                case 1:
                    i4 = ((api.H.x) arg2).G2();
                    if (i4 == 0) { block = 4; continue; }
                case 2:
                    i2 = ((api.H.x) arg2).Y2();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i2 = 1;
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    o15 = api.X4.b.j(i2);
                    o2 = "firewall_app_rules_view_model";
                    o16 = ((api.D1.h) o5).m(o2);
                    o9 = o3;
                    ((api.I2.B$f) o9).$init(i10, o11, o12, i13, i14, o15, o16);
                    ((api.C5.a) o1).$init(o3);
                    ((api.I2.B) o0).i = o1;
                    o1 = ((api.m3.N) o8).b(o2);
                    ((api.I2.B) o0).j = o1;
                    o8 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o8).$init();
                    ((api.I2.B) o0).k = o8;
                    o6 = api.I2.B$a.$allocate();
                    ((api.I2.B$a) o6).$init(o0);
                    o1 = api.H.x$a.class;
                    o2 = api.kotlin.jvm.internal.H.b(o1);
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    o1 = arg5;
                    o1 = ((api.m3.e) o1).b(o2, i3, i4, i5, o6);
                    ((api.java.util.ArrayList) o8).add(o1);
                    o1 = api.I2.B$b.$allocate();
                    ((api.I2.B$b) o1).$init(o0);
                    o2 = api.u1.f$b.class;
                    o2 = api.kotlin.jvm.internal.H.b(o2);
                    arg1 = arg5;
                    arg2 = o2;
                    iA3 = i3;
                    iA4 = i4;
                    iA5 = i5;
                    arg6 = o1;
                    o1 = ((api.m3.e) arg1).b(arg2, iA3, iA4, iA5, arg6);
                    ((api.java.util.ArrayList) o8).add(o1);
                    return;
            }
        }
    }

    /** c(LI2/B;)LC5/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.B) arg1).i;
        return arg1;
    }

    /** d(LI2/B;)LH/x; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.B) arg1).c;
        return arg1;
    }

    /** e(LI2/B;LH/x$a;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.I2.B) arg1).o(arg2);
        return;
    }

    /** f(LI2/B;Lu1/f$b;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.I2.B) arg1).p(arg2);
        return;
    }

    /** g(LI2/B;Ljava/util/Set;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.I2.B) arg1).s(arg2);
        return;
    }

    /** h(LI2/B;IZ)V */
    public static void h(Object arg1, int arg2, int arg3) throws Throwable {
        ((api.I2.B) arg1).y(arg2, arg3);
        return;
    }

    /** p(Lu1/f$b;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.I2.B) self).j;
        o0 = api.I2.B$j.$allocate();
        ((api.I2.B$j) o0).$init(self);
        ((api.m3.P) arg1).d(o0);
        return;
    }

    /** t(LI2/B;Ljava/util/Set;ILjava/lang/Object;)V */
    public static void t(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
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
                    ((api.I2.B) arg1).s(arg2);
                    return;
            }
        }
    }

    /** A()V */
    public static void A(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.B) self).j;
        o1 = api.I2.B$m.$allocate();
        ((api.I2.B$m) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** i(ILH/u;)Ljava/lang/Object; */
    public static Object i(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.I2.B) self).c;
        oA1 = ((api.H.x) o0).y6(arg1, arg2);
        return oA1;
    }

    /** j(I)V */
    public static void j(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.B) self).j;
        o1 = api.I2.B$h.$allocate();
        ((api.I2.B$h) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** k(I)LI2/B$c; */
    public static Object k(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.B) self).i;
                    o0 = ((api.C5.a) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.B$f.class);
                    o0 = ((api.I2.B$f) o0).c();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I2.B$c.class);
                    i2 = ((api.I2.B$c) o2).d();
                    if (i2 != arg1) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.I2.B$c.class);
                    return o1;
            }
        }
    }

    /** l()Lg5/l; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.B) self).h;
        return o0;
    }

    /** m(Lh/d$d;Ljava/util/Map;)LI2/B$g; */
    public static Object m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.B) self).c;
                    i0 = ((api.H.x) o0).G2();
                    o1 = ((api.I2.B) self).c;
                    i1 = ((api.H.x) o1).Y2();
                    o2 = ((api.I2.B) self).e;
                    i2 = ((api.Q0.a) o2).b();
                    i3 = ((api.h.d$d) arg1).c();
                    i5 = ((api.I2.B) self).n(arg2, i3);
                    if (i2 == 0) { block = 5; continue; }
                case 1:
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    iA2 = 1;
                    block = 6; continue;
                case 5:
                    iA2 = 0;
                    arg2 = null;
                case 6:
                    o0 = api.i2.j.Companion;
                    o1 = ((api.I2.B) self).c;
                    i2 = ((api.h.d$d) arg1).c();
                    i1 = ((api.H.x) o1).J8(i2);
                    o6 = ((api.i2.j$a) o0).a(iA2, i1);
                    o1 = ((api.I2.B) self).c;
                    i2 = ((api.h.d$d) arg1).c();
                    i1 = ((api.H.x) o1).gb(i2);
                    o8 = ((api.i2.j$a) o0).a(iA2, i1);
                    o1 = ((api.I2.B) self).c;
                    i2 = ((api.h.d$d) arg1).c();
                    i1 = ((api.H.x) o1).N4(i2);
                    o7 = ((api.i2.j$a) o0).a(iA2, i1);
                    o1 = ((api.I2.B) self).c;
                    i2 = ((api.h.d$d) arg1).c();
                    i1 = ((api.H.x) o1).R6(i2);
                    o9 = ((api.i2.j$a) o0).a(iA2, i1);
                    o1 = ((api.I2.B) self).c;
                    iA1 = ((api.h.d$d) arg1).c();
                    iA1 = ((api.H.x) o1).Z4(iA1);
                    o10 = ((api.i2.j$a) o0).a(iA2, iA1);
                    arg1 = api.I2.B$g.$allocate();
                    o4 = arg1;
                    ((api.I2.B$g) o4).$init(i5, o6, o7, o8, o9, o10);
                    return arg1;
            }
        }
    }

    /** n(Ljava/util/Map;I)Z */
    public static int n(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = api.java.lang.Integer.valueOf(arg2);
                    arg1 = ((api.java.util.Map) arg1).get(oA2);
                    arg1 = bridge.Runtime.cast(arg1, api.F.a.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.F.a) arg1).j();
                    block = 3; continue;
                case 2:
                    iA1 = 1;
                case 3:
                    return iA1;
            }
        }
    }

    /** o(LH/x$a;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.I2.B) self).j;
        o0 = api.I2.B$i.$allocate();
        ((api.I2.B$i) o0).$init(self);
        ((api.m3.P) arg1).d(o0);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.M5.c) self).$parent$onCleared();
        o0 = ((api.I2.B) self).f;
        o1 = ((api.I2.B) self).k;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** q(I)V */
    public static void q(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.B) self).j;
        o1 = api.I2.B$k.$allocate();
        ((api.I2.B$k) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.B) self).j;
        o1 = api.I2.B$l.$allocate();
        ((api.I2.B$l) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** s(Ljava/util/Set;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o11 = null, o12 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.B) self).b;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.d) o0).a(i1);
                    o2 = ((api.I2.B) self).c;
                    o2 = ((api.H.x) o2).z8();
                    o2 = ((api.java.util.Map) o2).keySet();
                    o2 = api.f7.q.X0(o2);
                    o3 = ((api.I2.B) self).d;
                    o3 = ((api.com.adguard.android.management.filtering.a) o3).C1();
                    o4 = ((api.I2.B) self).e;
                    i10 = ((api.Q0.a) o4).b();
                    o4 = ((api.I2.B) self).c;
                    i9 = ((api.H.x) o4).G2();
                    o4 = ((api.I2.B) self).c;
                    i6 = ((api.H.x) o4).Y2();
                    o4 = ((api.I2.B) self).h;
                    o4 = ((api.androidx.lifecycle.LiveData) o4).getValue();
                    o4 = bridge.Runtime.cast(o4, api.C5.a.class);
                    if (o4 == null) { block = 5; continue; }
                case 1:
                    o4 = ((api.C5.a) o4).a();
                    o4 = bridge.Runtime.cast(o4, api.I2.B$f.class);
                    if (o4 == null) { block = 5; continue; }
                case 2:
                    i4 = ((api.I2.B$f) o4).i();
                    if (i4 != 0) { block = 5; continue; }
                case 3:
                    if (i10 == 0) { block = 5; continue; }
                case 4:
                    o4 = api.z.d.FirewallActivated;
                    o5 = api.z.e.CustomFirewallRulesScreen;
                    ((api.M5.a) self).a(o4, o5);
                case 5:
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    o8 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o8).$init();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 9; continue; }
                case 7:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o11 = o5;
                    o11 = bridge.Runtime.cast(o11, api.h.d$d.class);
                    i11 = ((api.h.d$d) o11).c();
                    o11 = api.java.lang.Integer.valueOf(i11);
                    i11 = ((api.java.util.HashSet) o2).contains(o11);
                    if (i11 == 0) { block = 6; continue; }
                case 8:
                    ((api.java.util.Collection) o4).add(o5);
                    block = 6; continue;
                case 9:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    o2 = ((api.java.lang.Iterable) o4).iterator();
                case 10:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 14; continue; }
                case 11:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.h.d$d.class);
                    i5 = ((api.h.d$d) o5).c();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    o11 = ((api.java.util.Map) o0).get(o5);
                    if (o11 != null) { block = 13; continue; }
                case 12:
                    o11 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o11).$init();
                    ((api.java.util.Map) o0).put(o5, o11);
                case 13:
                    o11 = bridge.Runtime.cast(o11, api.java.util.List.class);
                    ((api.java.util.List) o11).add(o4);
                    block = 10; continue;
                case 14:
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 15:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    i4 = 1;
                    if (i2 == 0) { block = 26; continue; }
                case 16:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o5 = api.f7.q.n0(o2);
                    o5 = bridge.Runtime.cast(o5, api.h.d$d.class);
                    if (o5 != null) { block = 18; continue; }
                case 17:
                    block = 15; continue;
                case 18:
                    i11 = ((api.java.util.List) o2).size();
                    if (i11 <= i4) { block = 25; continue; }
                case 19:
                    i4 = ((api.h.d$d) o5).c();
                    o11 = ((api.I2.B) self).m(o5, o3);
                    i5 = ((api.h.d$d) o5).c();
                    if (arg1 == null) { block = 21; continue; }
                case 20:
                    o5 = api.java.lang.Integer.valueOf(i5);
                    i5 = ((api.java.util.Set) arg1).contains(o5);
                    block = 24; continue;
                case 21:
                    o5 = ((api.I2.B) self).k(i5);
                    if (o5 == null) { block = 23; continue; }
                case 22:
                    i5 = ((api.I2.B$c) o5).c();
                    block = 24; continue;
                case 23:
                    i5 = i1;
                case 24:
                    o12 = api.I2.B$c.$allocate();
                    ((api.I2.B$c) o12).$init(i4, o2, o11, i5);
                    ((api.java.util.ArrayList) o7).add(o12);
                    block = 15; continue;
                case 25:
                    o2 = api.I2.B$d.$allocate();
                    o4 = ((api.I2.B) self).m(o5, o3);
                    ((api.I2.B$d) o2).$init(o5, o4);
                    ((api.java.util.ArrayList) o8).add(o2);
                    block = 15; continue;
                case 26:
                    arg1 = ((api.I2.B) self).i;
                    o0 = api.I2.B$f.$allocate();
                    if (i10 == 0) { block = 30; continue; }
                case 27:
                    if (i9 == 0) { block = 30; continue; }
                case 28:
                    if (i6 == 0) { block = 30; continue; }
                case 29:
                    i1 = i4;
                case 30:
                    o11 = api.X4.b.j(i1);
                    o1 = ((api.I2.B) self).g;
                    o2 = "firewall_app_rules_view_model";
                    o12 = ((api.D1.h) o1).m(o2);
                    o5 = o0;
                    ((api.I2.B$f) o5).$init(i6, o7, o8, i9, i10, o11, o12);
                    ((api.C5.a) arg1).b(o0);
                    arg1 = ((api.I2.B) self).h;
                    o0 = ((api.I2.B) self).i;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                    return;
            }
        }
    }

    /** u()Ljava/util/Map; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.B) self).d;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).C1();
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    i2 = ((api.java.util.Map) o0).size();
                    i2 = api.f7.L.d(i2);
                    ((api.java.util.LinkedHashMap) o1).$init(i2);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.F.a.class);
                    i2 = ((api.F.a) o2).j();
                    o2 = api.java.lang.Boolean.valueOf(i2);
                    ((api.java.util.Map) o1).put(o3, o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** v()Ljava/util/List; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.B) self).c;
                    o0 = ((api.H.x) o0).z8();
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = api.f7.q.X0(o0);
                    o1 = ((api.I2.B) self).b;
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.h.d) o1).a(i2);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.h.d$d.class);
                    i4 = ((api.h.d$d) o4).c();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    i4 = ((api.java.util.HashSet) o0).contains(o4);
                    if (i4 != 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 4:
                    return o2;
            }
        }
    }

    /** w()Z */
    public static int w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i7 = 0, i8 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.B) self).i;
                    o0 = ((api.C5.a) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.B$f.class);
                    o1 = ((api.I2.B$f) o0).c();
                    i1 = ((api.java.util.List) o1).isEmpty();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.I2.B$f) o0).d();
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return i2;
                case 3:
                    o0 = ((api.I2.B) self).e;
                    i8 = ((api.Q0.a) o0).b();
                    o0 = ((api.I2.B) self).c;
                    i7 = ((api.H.x) o0).G2();
                    o0 = ((api.I2.B) self).c;
                    i4 = ((api.H.x) o0).Y2();
                    o0 = ((api.I2.B) self).h;
                    o0 = ((api.androidx.lifecycle.LiveData) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.C5.a.class);
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    o0 = ((api.C5.a) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.B$f.class);
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    i0 = ((api.I2.B$f) o0).i();
                    if (i0 != 0) { block = 8; continue; }
                case 6:
                    if (i8 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.z.d.FirewallActivated;
                    o1 = api.z.e.CustomFirewallRulesScreen;
                    ((api.M5.a) self).a(o0, o1);
                case 8:
                    o0 = ((api.I2.B) self).i;
                    o1 = api.I2.B$f.$allocate();
                    o5 = api.f7.q.m();
                    o6 = api.f7.q.m();
                    i11 = 1;
                    if (i8 == 0) { block = 12; continue; }
                case 9:
                    if (i7 == 0) { block = 12; continue; }
                case 10:
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    i2 = i11;
                case 12:
                    o9 = api.X4.b.j(i2);
                    o2 = ((api.I2.B) self).g;
                    o3 = "firewall_app_rules_view_model";
                    o10 = ((api.D1.h) o2).m(o3);
                    o3 = o1;
                    ((api.I2.B$f) o3).$init(i4, o5, o6, i7, i8, o9, o10);
                    ((api.C5.a) o0).b(o1);
                    o0 = ((api.I2.B) self).h;
                    o1 = ((api.I2.B) self).i;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    o0 = ((api.I2.B) self).c;
                    ((api.H.x) o0).V9();
                    return i11;
            }
        }
    }

    /** x(I)LH/u; */
    public static Object x(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.I2.B) self).c;
        oA1 = ((api.H.x) o0).l5(arg1);
        return oA1;
    }

    /** y(IZ)V */
    public static void y(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.I2.B) self).k(arg1);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.I2.B$c) oA1).e(arg2);
                case 3:
                    return;
            }
        }
    }

    /** z(Z)V */
    public static void z(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.B) self).c;
        ((api.H.x) o0).ua(arg1);
        ((api.I2.B) self).r();
        return;
    }
}
