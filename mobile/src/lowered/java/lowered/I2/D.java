package lowered.I2;

/** I2.D */
public final class D {
    /** LI2/D$d; */
    public static Object k;
    /** Landroid/content/Context; */
    public Object b;
    /** LH/x; */
    public Object c;
    /** Lh/d; */
    public Object d;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object e;
    /** LQ0/a; */
    public Object f;
    /** LD1/h; */
    public Object g;
    /** Landroidx/lifecycle/MutableLiveData; */
    public Object h;
    /** LC5/b; */
    public Object i;
    /** Lm3/L; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.D$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.D$d) o0).$init(o1);
        api.I2.D.k = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LH/x;Lh/d;Lcom/adguard/android/management/filtering/a;LQ0/a;LD1/h;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "processManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        ((api.M5.a) self).$init(arg7);
        ((api.I2.D) self).b = arg1;
        ((api.I2.D) self).c = arg2;
        ((api.I2.D) self).d = arg3;
        ((api.I2.D) self).e = arg4;
        ((api.I2.D) self).f = arg5;
        ((api.I2.D) self).g = arg6;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.D) self).h = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.I2.D) self).i = arg1;
        arg1 = "firewall_notifications_view_model";
        arg1 = ((api.m3.N) arg8).b(arg1);
        ((api.I2.D) self).j = arg1;
        return;
    }

    /** c(LI2/D;)LH/x; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.D) arg1).c;
        return arg1;
    }

    /** d(LI2/D;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.I2.D) arg1).m();
        return;
    }

    /** e(LI2/D;IZ)V */
    public static void e(Object arg1, int arg2, int arg3) throws Throwable {
        ((api.I2.D) arg1).n(arg2, arg3);
        return;
    }

    /** j(I)Z */
    public static int j(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.D) self).e;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).C1();
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.F.a.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.F.a) oA1).j();
                    block = 3; continue;
                case 2:
                    arg1 = 1;
                case 3:
                    return arg1;
            }
        }
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i16 = 0, i17 = 0, i18 = 0, i20 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.I2.D) o0).c;
                    i1 = ((api.H.x) o1).G2();
                    o2 = ((api.I2.D) o0).c;
                    i6 = ((api.H.x) o2).D2();
                    o2 = ((api.I2.D) o0).d;
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.h.d) o2).w(i3);
                    o4 = ((api.I2.D) o0).c;
                    o4 = ((api.H.x) o4).H6();
                    o5 = ((api.I2.D) o0).f;
                    i5 = ((api.Q0.a) o5).b();
                    o7 = ((api.I2.D) o0).h;
                    o7 = ((api.androidx.lifecycle.LiveData) o7).getValue();
                    o7 = bridge.Runtime.cast(o7, api.C5.b.class);
                    if (o7 == null) { block = 5; continue; }
                case 1:
                    o7 = ((api.C5.b) o7).a();
                    o7 = bridge.Runtime.cast(o7, api.I2.D$e.class);
                    if (o7 == null) { block = 5; continue; }
                case 2:
                    i7 = ((api.I2.D$e) o7).g();
                    if (i7 != 0) { block = 5; continue; }
                case 3:
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o7 = api.z.d.FirewallActivated;
                    o8 = api.z.e.NotificationsFirewallScreen;
                    ((api.M5.a) o0).a(o7, o8);
                case 5:
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    o8 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o8).$init();
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 6:
                    i9 = ((api.java.util.Iterator) o2).hasNext();
                    i10 = 1;
                    if (i9 == 0) { block = 48; continue; }
                case 7:
                    o9 = ((api.java.util.Iterator) o2).next();
                    o9 = bridge.Runtime.cast(o9, api.java.util.Map$Entry.class);
                    o11 = ((api.java.util.Map$Entry) o9).getKey();
                    o11 = bridge.Runtime.cast(o11, api.java.lang.Number.class);
                    i13 = ((api.java.lang.Number) o11).intValue();
                    o9 = ((api.java.util.Map$Entry) o9).getValue();
                    o15 = o9;
                    o15 = bridge.Runtime.cast(o15, api.java.util.List.class);
                    i9 = ((api.I2.D) o0).j(i13);
                    i11 = ((api.java.util.List) o15).size();
                    if (i11 <= i10) { block = 36; continue; }
                case 8:
                    if (i13 == 0) { block = 12; continue; }
                case 9:
                    i11 = 1000;
                    if (i13 == i11) { block = 12; continue; }
                case 10:
                    o11 = ((api.I2.D) o0).i(o15);
                case 11:
                    o14 = o11;
                    block = 13; continue;
                case 12:
                    o11 = ((api.I2.D) o0).b;
                    o11 = api.g.b.b(i13, o11, o15);
                    block = 11; continue;
                case 13:
                    o11 = api.java.util.ArrayList.$allocate();
                    i12 = 10;
                    i12 = api.f7.q.x(o15, i12);
                    ((api.java.util.ArrayList) o11).$init(i12);
                    o12 = ((api.java.lang.Iterable) o15).iterator();
                case 14:
                    i16 = ((api.java.util.Iterator) o12).hasNext();
                    if (i16 == 0) { block = 22; continue; }
                case 15:
                    o16 = ((api.java.util.Iterator) o12).next();
                    o3 = o16;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o10 = api.I2.D$b.$allocate();
                    o21 = o2;
                    o2 = ((api.I2.D) o0).d;
                    o2 = ((api.h.d) o2).m(o3);
                    if (i5 == 0) { block = 20; continue; }
                case 16:
                    if (i1 == 0) { block = 20; continue; }
                case 17:
                    if (i6 == 0) { block = 20; continue; }
                case 18:
                    if (i9 == 0) { block = 20; continue; }
                case 19:
                    o18 = o12;
                    i17 = 1;
                    block = 21; continue;
                case 20:
                    o18 = o12;
                    i17 = 0;
                    o17 = null;
                case 21:
                    o12 = api.X4.b.j(i17);
                    ((api.I2.D$b) o10).$init(o2, o3, o12);
                    ((api.java.util.Collection) o11).add(o10);
                    o12 = o18;
                    o2 = o21;
                    i3 = 0;
                    o3 = null;
                    i10 = 1;
                    block = 14; continue;
                case 22:
                    o21 = o2;
                    o2 = api.I2.D$k.$allocate();
                    ((api.I2.D$k) o2).$init(i13);
                    o2 = api.x3.o.a(o4, o2);
                    if (o2 == null) { block = 25; continue; }
                case 23:
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.H.z.class);
                    if (o2 == null) { block = 25; continue; }
                case 24:
                    i2 = ((api.z1.k) o2).c();
                    i17 = i2;
                    block = 26; continue;
                case 25:
                    i17 = 1;
                case 26:
                    if (i5 == 0) { block = 31; continue; }
                case 27:
                    if (i1 == 0) { block = 31; continue; }
                case 28:
                    if (i6 == 0) { block = 31; continue; }
                case 29:
                    if (i9 == 0) { block = 31; continue; }
                case 30:
                    i10 = 1;
                    block = 32; continue;
                case 31:
                    i10 = 0;
                    o10 = null;
                case 32:
                    o19 = api.X4.b.j(i10);
                    o2 = ((api.I2.D) o0).g(i13);
                    if (o2 == null) { block = 34; continue; }
                case 33:
                    i2 = ((api.I2.D$a) o2).e();
                    i20 = i2;
                    block = 35; continue;
                case 34:
                    i20 = 0;
                    o20 = null;
                case 35:
                    o2 = api.I2.D$a.$allocate();
                    o12 = o2;
                    o16 = o11;
                    i18 = i9;
                    ((api.I2.D$a) o12).$init(i13, o14, o15, o16, i17, i18, o19, i20);
                    ((api.java.util.List) o8).add(o2);
                    block = 47; continue;
                case 36:
                    o21 = o2;
                    o2 = api.I2.D$c.$allocate();
                    o3 = ((api.I2.D) o0).d;
                    o10 = api.f7.q.l0(o15);
                    o10 = bridge.Runtime.cast(o10, api.java.lang.String.class);
                    o14 = ((api.h.d) o3).m(o10);
                    o3 = api.f7.q.l0(o15);
                    o15 = o3;
                    o15 = bridge.Runtime.cast(o15, api.java.lang.String.class);
                    o3 = api.I2.D$l.$allocate();
                    ((api.I2.D$l) o3).$init(i13);
                    o3 = api.x3.o.a(o4, o3);
                    if (o3 == null) { block = 39; continue; }
                case 37:
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.H.z.class);
                    if (o3 == null) { block = 39; continue; }
                case 38:
                    i3 = ((api.z1.k) o3).c();
                    block = 40; continue;
                case 39:
                    i3 = 1;
                case 40:
                    if (i5 == 0) { block = 45; continue; }
                case 41:
                    if (i1 == 0) { block = 45; continue; }
                case 42:
                    if (i6 == 0) { block = 45; continue; }
                case 43:
                    if (i9 == 0) { block = 45; continue; }
                case 44:
                    i10 = 1;
                    block = 46; continue;
                case 45:
                    i10 = 0;
                    o10 = null;
                case 46:
                    o18 = api.X4.b.j(i10);
                    o12 = o2;
                    i16 = i3;
                    i17 = i9;
                    ((api.I2.D$c) o12).$init(i13, o14, o15, i16, i17, o18);
                    ((api.java.util.List) o7).add(o2);
                case 47:
                    o2 = o21;
                    i3 = 0;
                    o3 = null;
                    block = 6; continue;
                case 48:
                    o2 = ((api.I2.D) o0).i;
                    o11 = api.I2.D$e.$allocate();
                    if (i5 == 0) { block = 51; continue; }
                case 49:
                    if (i1 == 0) { block = 51; continue; }
                case 50:
                    i9 = 1;
                    block = 52; continue;
                case 51:
                    i9 = 0;
                    o9 = null;
                case 52:
                    if (i5 == 0) { block = 56; continue; }
                case 53:
                    if (i1 == 0) { block = 56; continue; }
                case 54:
                    if (i6 == 0) { block = 56; continue; }
                case 55:
                    i3 = 1;
                    block = 57; continue;
                case 56:
                    i3 = 0;
                    o3 = null;
                case 57:
                    o1 = api.X4.b.j(i3);
                    o3 = ((api.I2.D) o0).g;
                    o4 = "firewall_notifications_view_model";
                    o10 = ((api.D1.h) o3).m(o4);
                    o3 = api.I2.D$i.$allocate();
                    ((api.I2.D$i) o3).$init();
                    o12 = api.f7.q.S0(o7, o3);
                    o3 = api.I2.D$j.$allocate();
                    ((api.I2.D$j) o3).$init();
                    o13 = api.f7.q.S0(o8, o3);
                    o3 = o11;
                    i4 = i5;
                    i5 = i9;
                    o7 = o1;
                    o8 = o10;
                    o9 = o12;
                    o10 = o13;
                    ((api.I2.D$e) o3).$init(i4, i5, i6, o7, o8, o9, o10);
                    ((api.C5.b) o2).e(o11);
                    o1 = ((api.I2.D) o0).h;
                    o2 = ((api.I2.D) o0).i;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
            }
        }
    }

    /** n(IZ)V */
    public static void n(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.I2.D) self).g(arg1);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.I2.D$a) oA1).i(arg2);
                case 3:
                    return;
            }
        }
    }

    /** f(I)V */
    public static void f(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.D) self).j;
        o1 = api.I2.D$f.$allocate();
        ((api.I2.D$f) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** g(I)LI2/D$a; */
    public static Object g(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.D) self).i;
                    o0 = ((api.C5.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.D$e.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.I2.D$e) o0).a();
                    if (o0 == null) { block = 7; continue; }
                case 2:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.I2.D$a.class);
                    i3 = ((api.I2.D$a) o3).h();
                    if (i3 != arg1) { block = 3; continue; }
                case 5:
                    o1 = o2;
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.I2.D$a.class);
                case 7:
                    return o1;
            }
        }
    }

    /** h()Landroidx/lifecycle/MutableLiveData; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.D) self).h;
        return o0;
    }

    /** i(Ljava/util/List;)Ljava/lang/String; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.I2.D) self).d;
                    o1 = ((api.h.d) o2).m(o1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    i7 = 62;
                    i8 = 0;
                    o8 = null;
                    o1 = ", ";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    arg1 = api.f7.q.u0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
                    return arg1;
            }
        }
    }

    /** k(I)V */
    public static void k(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.D) self).j;
        o1 = api.I2.D$g.$allocate();
        ((api.I2.D$g) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.D) self).j;
        o1 = api.I2.D$h.$allocate();
        ((api.I2.D$h) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.D) self).j;
        o1 = api.I2.D$m.$allocate();
        ((api.I2.D$m) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** p(IZ)V */
    public static void p(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.D) self).j;
        o1 = api.I2.D$n.$allocate();
        ((api.I2.D$n) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** q(Z)V */
    public static void q(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.D) self).j;
        o1 = api.I2.D$o.$allocate();
        ((api.I2.D$o) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
