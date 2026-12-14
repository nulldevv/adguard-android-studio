package lowered.I2;

/** I2.W */
public final class W {
    /** LI2/W$d; */
    public static Object n;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object b;
    /** LH/x; */
    public Object c;
    /** Lh/d; */
    public Object d;
    /** LQ0/a; */
    public Object e;
    /** Lm3/e; */
    public Object f;
    /** LD1/h; */
    public Object g;
    /** Lg5/l; */
    public Object h;
    /** LC5/b; */
    public Object i;
    /** LC5/b; */
    public Object j;
    /** LI2/W$b; */
    public Object k;
    /** Lm3/L; */
    public Object l;
    /** Ljava/util/ArrayList; */
    public Object m;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.W$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.W$d) o0).$init(o1);
        api.I2.W.n = o0;
        return;
    }

    /** <init>(Lcom/adguard/android/management/filtering/a;LH/x;Lh/d;LQ0/a;Lm3/e;LD1/h;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0, iA8 = 0;
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "processManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        ((api.M5.a) self).$init(arg7);
        ((api.I2.W) self).b = arg1;
        ((api.I2.W) self).c = arg2;
        ((api.I2.W) self).d = arg3;
        ((api.I2.W) self).e = arg4;
        ((api.I2.W) self).f = arg5;
        ((api.I2.W) self).g = arg6;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.W) self).h = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.I2.W) self).i = arg1;
        arg1 = api.C5.b.$allocate();
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.I2.W) self).j = arg1;
        arg1 = api.I2.W$b.All;
        ((api.I2.W) self).k = arg1;
        arg1 = "quick_actions_view_model";
        arg1 = ((api.m3.N) arg8).b(arg1);
        ((api.I2.W) self).l = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.I2.W) self).m = arg1;
        arg7 = api.I2.W$a.$allocate();
        ((api.I2.W$a) arg7).$init(self);
        arg2 = api.H.x$c.class;
        arg3 = api.kotlin.jvm.internal.H.b(arg2);
        iA4 = 0;
        arg4 = null;
        iA6 = 0;
        arg6 = null;
        iA8 = 1;
        arg2 = arg5;
        iA5 = iA6;
        iA6 = iA8;
        arg2 = ((api.m3.e) arg2).b(arg3, iA4, iA5, iA6, arg7);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }

    /** c(LI2/W;Ljava/util/Map;)Ljava/util/List; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.I2.W) arg1).s(arg2);
        return arg1;
    }

    /** d(LI2/W;Ljava/util/List;LI2/W$b;)Ljava/util/List; */
    public static Object d(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.I2.W) arg1).u(arg2, arg3);
        return arg1;
    }

    /** e(LI2/W;)LI2/W$b; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.W) arg1).k;
        return arg1;
    }

    /** f(LI2/W;)LC5/b; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I2.W) arg1).j;
        return arg1;
    }

    /** g(LI2/W;)LH/x; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.W) arg1).c;
        return arg1;
    }

    /** h(LI2/W;)LD1/h; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.I2.W) arg1).g;
        return arg1;
    }

    /** i(LI2/W;)Ljava/util/HashMap; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.I2.W) arg1).w();
        return arg1;
    }

    /** j(LI2/W;)LQ0/a; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.I2.W) arg1).e;
        return arg1;
    }

    /** k(LI2/W;)LC5/b; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.I2.W) arg1).i;
        return arg1;
    }

    /** l(LI2/W;LH/x$c;)V */
    public static void l(Object arg1, Object arg2) throws Throwable {
        ((api.I2.W) arg1).y(arg2);
        return;
    }

    /** m(LI2/W;Ljava/util/Map;Z)V */
    public static void m(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.I2.W) arg1).A(arg2, arg3);
        return;
    }

    /** n(LI2/W;Z)V */
    public static void n(Object arg1, int arg2) throws Throwable {
        ((api.I2.W) arg1).C(arg2);
        return;
    }

    /** o(LI2/W;LI2/W$b;)V */
    public static void o(Object arg1, Object arg2) throws Throwable {
        ((api.I2.W) arg1).k = arg2;
        return;
    }

    /** x(Ljava/util/Map;I)Z */
    public static int x(Object self, Object arg1, int arg2) throws Throwable {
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

    /** A(Ljava/util/Map;Z)V */
    public static void A(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o17 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o9 = ((api.I2.W) self).s(arg1);
                    i1 = 0;
                    o1 = null;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    i13 = i1;
                    block = 4; continue;
                case 2:
                    o2 = ((api.I2.W) o0).i;
                    o2 = ((api.C5.b) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.I2.W$e.class);
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    i2 = ((api.I2.W$e) o2).e();
                    i13 = i2;
                case 4:
                    o2 = ((api.I2.W) o0).e;
                    i15 = ((api.Q0.a) o2).b();
                    o2 = ((api.I2.W) o0).c;
                    i14 = ((api.H.x) o2).G2();
                    o2 = ((api.I2.W) o0).c;
                    i16 = ((api.H.x) o2).Y2();
                    if (i15 == 0) { block = 8; continue; }
                case 5:
                    if (i14 == 0) { block = 8; continue; }
                case 6:
                    if (i16 == 0) { block = 8; continue; }
                case 7:
                    i1 = 1;
                case 8:
                    o11 = api.X4.b.j(i1);
                    o1 = ((api.I2.W) o0).g;
                    o2 = "quick_actions_view_model";
                    o17 = ((api.D1.h) o1).m(o2);
                    ((api.I2.W) o0).C(i15);
                    o10 = ((api.I2.W) o0).i;
                    o12 = api.I2.W$e.$allocate();
                    o1 = o12;
                    o2 = o11;
                    o3 = o9;
                    i4 = i13;
                    i5 = i14;
                    i6 = i16;
                    i7 = i15;
                    o8 = o17;
                    ((api.I2.W$e) o1).$init(o2, o3, i4, i5, i6, i7, o8);
                    ((api.C5.b) o10).e(o12);
                    o1 = ((api.I2.W) o0).j;
                    o2 = api.I2.W$e.$allocate();
                    o3 = ((api.I2.W) o0).k;
                    o12 = ((api.I2.W) o0).u(o9, o3);
                    o10 = o2;
                    i3 = i15;
                    i15 = i16;
                    i16 = i3;
                    ((api.I2.W$e) o10).$init(o11, o12, i13, i14, i15, i16, o17);
                    ((api.C5.b) o1).e(o2);
                    o1 = ((api.I2.W) o0).h;
                    o2 = ((api.I2.W) o0).j;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
            }
        }
    }

    /** B()V */
    public static void B(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.W) self).l;
        o1 = api.I2.W$o.$allocate();
        ((api.I2.W$o) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** C(Z)V */
    public static void C(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.W) self).h;
                    o0 = ((api.androidx.lifecycle.LiveData) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.C5.b.class);
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.C5.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.W$e.class);
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    i0 = ((api.I2.W$e) o0).g();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    oA1 = api.z.d.FirewallActivated;
                    o0 = api.z.e.QuickActionsFirewallScreen;
                    ((api.M5.a) self).a(oA1, o0);
                case 5:
                    return;
            }
        }
    }

    /** D()V */
    public static void D(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.W) self).l;
        o1 = api.I2.W$p.$allocate();
        ((api.I2.W$p) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** E()V */
    public static void E(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.W) self).l;
        o1 = api.I2.W$q.$allocate();
        ((api.I2.W$q) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** F(IZ)V */
    public static void F(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.W) self).l;
        o1 = api.I2.W$r.$allocate();
        ((api.I2.W$r) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.I2.W) self).f;
        o1 = ((api.I2.W) self).m;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        ((api.M5.c) self).$parent$onCleared();
        return;
    }

    /** p(ILjava/lang/String;)V */
    public static void p(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "packageName";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.I2.W) self).l;
        o1 = api.I2.W$h.$allocate();
        ((api.I2.W$h) o1).$init(self, arg2, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** q(ILI2/W$c;)V */
    public static void q(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "currentState";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.I2.W) self).l;
        o1 = api.I2.W$i.$allocate();
        ((api.I2.W$i) o1).$init(arg2, self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.I2.W) self).c;
        ((api.H.x) o0).L5();
        o0 = ((api.I2.W) self).c;
        o0 = ((api.H.x) o0).F8();
        i1 = 1;
        ((api.I2.W) self).A(o0, i1);
        return;
    }

    /** s(Ljava/util/Map;)Ljava/util/List; */
    public static Object s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o16 = null, o17 = null, o18 = null, o19 = null, o22 = null, o23 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0, i16 = 0, i20 = 0, i21 = 0;
        long l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.I2.W) o0).d;
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.h.d) o1).a(i2);
                    o3 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o3).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.h.d$d.class);
                    i5 = ((api.h.d$d) o4).c();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    o6 = ((api.java.util.Map) o3).get(o5);
                    if (o6 != null) { block = 4; continue; }
                case 3:
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    ((api.java.util.Map) o3).put(o5, o6);
                case 4:
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    o5 = ((api.h.d$d) o4).b();
                    o4 = ((api.h.d$d) o4).a();
                    o4 = api.e7.t.a(o5, o4);
                    ((api.java.util.List) o6).add(o4);
                    block = 1; continue;
                case 5:
                    o1 = ((api.I2.W) o0).b;
                    o1 = ((api.com.adguard.android.management.filtering.a) o1).C1();
                    o4 = ((api.I2.W) o0).c;
                    o4 = ((api.H.x) o4).z8();
                    o11 = api.H.B.$allocate();
                    o5 = ((api.I2.W) o0).c;
                    i6 = ((api.H.x) o5).lb();
                    o5 = ((api.I2.W) o0).c;
                    i7 = ((api.H.x) o5).D9();
                    o5 = ((api.I2.W) o0).c;
                    i8 = ((api.H.x) o5).R5();
                    o5 = ((api.I2.W) o0).c;
                    i9 = ((api.H.x) o5).z4();
                    o5 = ((api.I2.W) o0).c;
                    i10 = ((api.H.x) o5).u5();
                    o5 = o11;
                    ((api.H.B) o5).$init(i6, i7, i8, i9, i10);
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o6 = ((api.java.util.Map) arg1).entrySet();
                    o6 = ((api.java.util.Set) o6).iterator();
                case 6:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 69; continue; }
                case 7:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.java.util.Map$Entry.class);
                    o8 = ((api.java.util.Map$Entry) o7).getKey();
                    o13 = o8;
                    o13 = bridge.Runtime.cast(o13, api.H.C.class);
                    o7 = ((api.java.util.Map$Entry) o7).getValue();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Number.class);
                    l14 = ((api.java.lang.Number) o7).longValue();
                    i7 = ((api.H.C) o13).b();
                    o7 = api.java.lang.Integer.valueOf(i7);
                    o7 = ((api.java.util.HashMap) o3).get(o7);
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    if (o7 == null) { block = 11; continue; }
                case 8:
                    o7 = api.x3.g.b(o7);
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    if (o7 != null) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    api.kotlin.jvm.internal.p.d(o7);
                    i9 = ((api.H.C) o13).b();
                    i9 = ((api.I2.W) o0).x(o1, i9);
                    if (i9 != 0) { block = 13; continue; }
                case 11:
                    o22 = o1;
                    o23 = o3;
                case 12:
                    i8 = 0;
                    o8 = null;
                    block = 66; continue;
                case 13:
                    i9 = ((api.H.C) o13).b();
                    o9 = api.java.lang.Integer.valueOf(i9);
                    o9 = ((api.java.util.Map) o4).get(o9);
                    o9 = bridge.Runtime.cast(o9, api.H.u.class);
                    o10 = ((api.I2.W) o0).c;
                    o10 = ((api.H.x) o10).H6();
                    o12 = ((api.I2.W) o0).c;
                    i2 = ((api.H.C) o13).b();
                    i21 = ((api.H.x) o12).m7(i2);
                    o2 = ((api.I2.W) o0).c;
                    i2 = ((api.H.x) o2).Y2();
                    o12 = ((api.I2.W) o0).c;
                    i12 = ((api.H.x) o12).O1();
                    o8 = ((api.I2.W) o0).e;
                    i8 = ((api.Q0.a) o8).b();
                    o22 = o1;
                    o1 = ((api.I2.W) o0).c;
                    i1 = ((api.H.x) o1).G2();
                    o16 = ((api.H.C) o13).a();
                    o17 = api.I2.W$g.a;
                    i16 = ((api.java.lang.Enum) o16).ordinal();
                    i0 = ((int[]) o17)[i16];
                    o23 = o3;
                    i3 = 1;
                    if (i0 == i3) { block = 12; continue; }
                case 14:
                    i3 = 2;
                    if (i0 == i3) { block = 12; continue; }
                case 15:
                    i3 = 3;
                    if (i0 == i3) { block = 36; continue; }
                case 16:
                    i3 = 4;
                    if (i0 != i3) { block = 35; continue; }
                case 17:
                    if (i21 == 0) { block = 20; continue; }
                case 18:
                    o0 = api.I2.W$c.HasAccessToCellularDueToTemporarilyUnblock;
                case 19:
                    o18 = o0;
                    block = 53; continue;
                case 20:
                    if (i2 == 0) { block = 24; continue; }
                case 21:
                    if (o9 == null) { block = 24; continue; }
                case 22:
                    o0 = ((api.z1.l) o9).c();
                    o3 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o3);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    o0 = api.I2.W$c.HasAccessToCellularDueToCustomRule;
                    block = 19; continue;
                case 24:
                    if (i2 == 0) { block = 28; continue; }
                case 25:
                    if (o9 == null) { block = 28; continue; }
                case 26:
                    o0 = ((api.z1.l) o9).c();
                    o3 = api.java.lang.Boolean.FALSE;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o3);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    o0 = api.I2.W$c.HasNoAccessToCellularDueToCustomRule;
                    block = 19; continue;
                case 28:
                    if (i12 == 0) { block = 31; continue; }
                case 29:
                    i0 = ((api.H.B) o11).a();
                    if (i0 == 0) { block = 31; continue; }
                case 30:
                    o0 = api.I2.W$c.HasAccessToCellularDueToGlobalRule;
                    block = 19; continue;
                case 31:
                    if (i12 == 0) { block = 34; continue; }
                case 32:
                    i0 = ((api.H.B) o11).a();
                    if (i0 != 0) { block = 34; continue; }
                case 33:
                    o0 = api.I2.W$c.HasNoAccessToCellularDueToGlobalRule;
                    block = 19; continue;
                case 34:
                    o0 = api.I2.W$c.HasAccessToCellularDueToGlobalRule;
                    block = 19; continue;
                case 35:
                    o0 = api.e7.l.$allocate();
                    ((api.e7.l) o0).$init();
                    throw (Throwable) o0;
                case 36:
                    if (i21 == 0) { block = 38; continue; }
                case 37:
                    o0 = api.I2.W$c.HasAccessToWiFiDueToTemporarilyUnblock;
                    block = 19; continue;
                case 38:
                    if (i2 == 0) { block = 42; continue; }
                case 39:
                    if (o9 == null) { block = 42; continue; }
                case 40:
                    o0 = ((api.z1.l) o9).e();
                    o3 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o3);
                    if (i0 == 0) { block = 42; continue; }
                case 41:
                    o0 = api.I2.W$c.HasAccessToWiFiDueToCustomRule;
                    block = 19; continue;
                case 42:
                    if (i2 == 0) { block = 46; continue; }
                case 43:
                    if (o9 == null) { block = 46; continue; }
                case 44:
                    o0 = ((api.z1.l) o9).e();
                    o3 = api.java.lang.Boolean.FALSE;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o3);
                    if (i0 == 0) { block = 46; continue; }
                case 45:
                    o0 = api.I2.W$c.HasNoAccessToWiFiDueToCustomRule;
                    block = 19; continue;
                case 46:
                    if (i12 == 0) { block = 49; continue; }
                case 47:
                    i0 = ((api.H.B) o11).c();
                    if (i0 == 0) { block = 49; continue; }
                case 48:
                    o0 = api.I2.W$c.HasAccessToWiFiDueToGlobalRule;
                    block = 19; continue;
                case 49:
                    if (i12 == 0) { block = 52; continue; }
                case 50:
                    i0 = ((api.H.B) o11).c();
                    if (i0 != 0) { block = 52; continue; }
                case 51:
                    o0 = api.I2.W$c.HasNoAccessToWiFiDueToGlobalRule;
                    block = 19; continue;
                case 52:
                    o0 = api.I2.W$c.HasAccessToWiFiDueToGlobalRule;
                    block = 19; continue;
                case 53:
                    o0 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o7, i3);
                    ((api.java.util.ArrayList) o0).$init(i3);
                    o3 = ((api.java.lang.Iterable) o7).iterator();
                case 54:
                    i9 = ((api.java.util.Iterator) o3).hasNext();
                    if (i9 == 0) { block = 56; continue; }
                case 55:
                    o9 = ((api.java.util.Iterator) o3).next();
                    o9 = bridge.Runtime.cast(o9, api.e7.n.class);
                    o9 = ((api.e7.n) o9).d();
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    ((api.java.util.Collection) o0).add(o9);
                    block = 54; continue;
                case 56:
                    o3 = api.f7.q.l0(o7);
                    o3 = bridge.Runtime.cast(o3, api.e7.n.class);
                    o3 = ((api.e7.n) o3).c();
                    o17 = o3;
                    o17 = bridge.Runtime.cast(o17, api.java.lang.String.class);
                    if (i8 == 0) { block = 60; continue; }
                case 57:
                    if (i1 == 0) { block = 60; continue; }
                case 58:
                    if (i2 == 0) { block = 60; continue; }
                case 59:
                    i1 = 1;
                    block = 61; continue;
                case 60:
                    i1 = 0;
                    o1 = null;
                case 61:
                    o19 = api.X4.b.j(i1);
                    o1 = api.I2.W$k.$allocate();
                    ((api.I2.W$k) o1).$init(o13);
                    o1 = api.x3.o.a(o10, o1);
                    if (o1 == null) { block = 64; continue; }
                case 62:
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.H.z.class);
                    if (o1 == null) { block = 64; continue; }
                case 63:
                    i1 = ((api.z1.k) o1).c();
                    i20 = i1;
                    block = 65; continue;
                case 64:
                    i20 = 1;
                case 65:
                    o8 = api.I2.W$f.$allocate();
                    o12 = o8;
                    o16 = o0;
                    ((api.I2.W$f) o12).$init(o13, l14, o16, o17, o18, o19, i20, i21);
                case 66:
                    if (o8 == null) { block = 68; continue; }
                case 67:
                    ((api.java.util.Collection) o5).add(o8);
                case 68:
                    o0 = self;
                    o1 = o22;
                    o3 = o23;
                    i2 = 0;
                    o2 = null;
                    block = 6; continue;
                case 69:
                    o0 = api.I2.W$j.$allocate();
                    ((api.I2.W$j) o0).$init();
                    o0 = api.f7.q.S0(o5, o0);
                    return o0;
            }
        }
    }

    /** t(LI2/W$b;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.W) self).l;
        o1 = api.I2.W$l.$allocate();
        ((api.I2.W$l) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** u(Ljava/util/List;LI2/W$b;)Ljava/util/List; */
    public static Object u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I2.W$f.class);
                    o3 = api.I2.W$g.b;
                    i4 = ((api.java.lang.Enum) arg2).ordinal();
                    i3 = ((int[]) o3)[i4];
                    i4 = 1;
                    if (i3 == i4) { block = 9; continue; }
                case 3:
                    i4 = 2;
                    if (i3 == i4) { block = 8; continue; }
                case 4:
                    i4 = 3;
                    if (i3 != i4) { block = 7; continue; }
                case 5:
                    o2 = ((api.I2.W$f) o2).d();
                    i2 = ((api.I2.W$c) o2).getHasAccess();
                    if (i2 == 0) { block = 1; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 8:
                    o2 = ((api.I2.W$f) o2).d();
                    i2 = ((api.I2.W$c) o2).getHasAccess();
                    if (i2 != 0) { block = 1; continue; }
                case 9:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 10:
                    return o0;
            }
        }
    }

    /** v()Lg5/l; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.W) self).h;
        return o0;
    }

    /** w()Ljava/util/HashMap; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.W) self).i;
                    o0 = ((api.C5.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.W$e.class);
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.I2.W$e) o0).a();
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.I2.W$f.class);
                    o3 = ((api.I2.W$f) o2).a();
                    l4 = ((api.I2.W$f) o2).g();
                    o2 = api.java.lang.Long.valueOf(l4);
                    ((api.java.util.Map) o1).put(o3, o2);
                    block = 3; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    return o1;
            }
        }
    }

    /** y(LH/x$c;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.I2.W) self).l;
        o0 = api.I2.W$m.$allocate();
        ((api.I2.W$m) o0).$init(self);
        ((api.m3.P) arg1).d(o0);
        return;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.W) self).l;
        o1 = api.I2.W$n.$allocate();
        ((api.I2.W$n) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
