package lowered.I2;

/** I2.C */
public final class C {
    /** LI2/C$a; */
    public static Object h;
    /** LH/x; */
    public Object b;
    /** LQ0/a; */
    public Object c;
    /** LD1/h; */
    public Object d;
    /** Landroidx/lifecycle/MutableLiveData; */
    public Object e;
    /** LC5/b; */
    public Object f;
    /** Lm3/L; */
    public Object g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.C$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.C$a) o0).$init(o1);
        api.I2.C.h = o0;
        return;
    }

    /** <init>(LH/x;LQ0/a;LD1/h;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "firewallManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "processManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        ((api.M5.a) self).$init(arg4);
        ((api.I2.C) self).b = arg1;
        ((api.I2.C) self).c = arg2;
        ((api.I2.C) self).d = arg3;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.C) self).e = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.I2.C) self).f = arg1;
        arg1 = "global_firewall_rules_view_model";
        arg1 = ((api.m3.N) arg5).b(arg1);
        ((api.I2.C) self).g = arg1;
        return;
    }

    /** c(LI2/C;)LH/x; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.C) arg1).b;
        return arg1;
    }

    /** d(LI2/C;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.I2.C) arg1).h();
        return;
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.I2.C) o0).c;
                    i3 = ((api.Q0.a) o1).b();
                    o1 = ((api.I2.C) o0).b;
                    i11 = ((api.H.x) o1).G2();
                    o1 = ((api.I2.C) o0).b;
                    i5 = ((api.H.x) o1).O1();
                    o1 = ((api.I2.C) o0).b;
                    i6 = ((api.H.x) o1).R5();
                    o1 = ((api.I2.C) o0).b;
                    i7 = ((api.H.x) o1).z4();
                    o1 = ((api.I2.C) o0).b;
                    i8 = ((api.H.x) o1).lb();
                    o1 = ((api.I2.C) o0).b;
                    i9 = ((api.H.x) o1).D9();
                    o1 = ((api.I2.C) o0).b;
                    i10 = ((api.H.x) o1).u5();
                    o1 = ((api.I2.C) o0).e;
                    o1 = ((api.androidx.lifecycle.LiveData) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.C5.b.class);
                    if (o1 == null) { block = 5; continue; }
                case 1:
                    o1 = ((api.C5.b) o1).a();
                    o1 = bridge.Runtime.cast(o1, api.I2.C$b.class);
                    if (o1 == null) { block = 5; continue; }
                case 2:
                    i1 = ((api.I2.C$b) o1).n();
                    if (i1 != 0) { block = 5; continue; }
                case 3:
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o1 = api.z.d.FirewallActivated;
                    o2 = api.z.e.GlobalFirewallRulesScreen;
                    ((api.M5.a) o0).a(o1, o2);
                case 5:
                    o1 = ((api.I2.C) o0).f;
                    i2 = 0;
                    o2 = null;
                    i4 = 1;
                    if (i11 == 0) { block = 8; continue; }
                case 6:
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    i12 = i4;
                    block = 9; continue;
                case 8:
                    i12 = i2;
                case 9:
                    o13 = ((api.I2.C) o0).d;
                    o14 = "global_firewall_rules_view_model";
                    o19 = ((api.D1.h) o13).m(o14);
                    if (i3 == 0) { block = 13; continue; }
                case 10:
                    if (i11 == 0) { block = 13; continue; }
                case 11:
                    if (i5 == 0) { block = 13; continue; }
                case 12:
                    i2 = i4;
                case 13:
                    o13 = api.X4.b.j(i2);
                    o14 = ((api.I2.C) o0).e(i3, i11, i5, i6);
                    o16 = ((api.I2.C) o0).e(i3, i11, i5, i7);
                    o15 = ((api.I2.C) o0).e(i3, i11, i5, i8);
                    o17 = ((api.I2.C) o0).e(i3, i11, i5, i9);
                    o18 = ((api.I2.C) o0).e(i3, i11, i5, i10);
                    o4 = api.I2.C$b.$allocate();
                    o2 = o4;
                    o0 = o4;
                    i4 = i12;
                    o12 = o19;
                    ((api.I2.C$b) o2).$init(i3, i4, i5, i6, i7, i8, i9, i10, i11, o12, o13, o14, o15, o16, o17, o18);
                    ((api.C5.b) o1).e(o0);
                    o0 = self;
                    o1 = ((api.I2.C) o0).e;
                    o2 = ((api.I2.C) o0).f;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
            }
        }
    }

    /** e(ZZZZ)Li2/j; */
    public static Object e(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 5; continue; }
                case 1:
                    if (arg2 == 0) { block = 5; continue; }
                case 2:
                    if (arg3 == 0) { block = 5; continue; }
                case 3:
                    if (arg4 == 0) { block = 5; continue; }
                case 4:
                    oA1 = api.i2.j.On;
                    block = 21; continue;
                case 5:
                    if (arg1 == 0) { block = 10; continue; }
                case 6:
                    if (arg2 == 0) { block = 10; continue; }
                case 7:
                    if (arg3 == 0) { block = 10; continue; }
                case 8:
                    if (arg4 != 0) { block = 10; continue; }
                case 9:
                    oA1 = api.i2.j.Off;
                    block = 21; continue;
                case 10:
                    if (arg1 == 0) { block = 13; continue; }
                case 11:
                    if (arg2 == 0) { block = 13; continue; }
                case 12:
                    if (arg3 != 0) { block = 15; continue; }
                case 13:
                    if (arg4 == 0) { block = 15; continue; }
                case 14:
                    oA1 = api.i2.j.OnNeutral;
                    block = 21; continue;
                case 15:
                    if (arg1 == 0) { block = 18; continue; }
                case 16:
                    if (arg2 == 0) { block = 18; continue; }
                case 17:
                    if (arg3 != 0) { block = 20; continue; }
                case 18:
                    if (arg4 != 0) { block = 20; continue; }
                case 19:
                    oA1 = api.i2.j.OffNeutral;
                    block = 21; continue;
                case 20:
                    oA1 = api.i2.j.On;
                case 21:
                    return oA1;
            }
        }
    }

    /** f()Landroidx/lifecycle/MutableLiveData; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.C) self).e;
        return o0;
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.C) self).g;
        o1 = api.I2.C$c.$allocate();
        ((api.I2.C$c) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** i(Z)V */
    public static void i(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.C) self).g;
        o1 = api.I2.C$d.$allocate();
        ((api.I2.C$d) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** j(Z)V */
    public static void j(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.C) self).g;
        o1 = api.I2.C$e.$allocate();
        ((api.I2.C$e) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.C) self).g;
        o1 = api.I2.C$f.$allocate();
        ((api.I2.C$f) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** l(Z)V */
    public static void l(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.C) self).g;
        o1 = api.I2.C$g.$allocate();
        ((api.I2.C$g) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** m(Z)V */
    public static void m(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.C) self).g;
        o1 = api.I2.C$h.$allocate();
        ((api.I2.C$h) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** n(Z)V */
    public static void n(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.C) self).g;
        o1 = api.I2.C$i.$allocate();
        ((api.I2.C$i) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** o(Z)V */
    public static void o(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.C) self).g;
        o1 = api.I2.C$j.$allocate();
        ((api.I2.C$j) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
