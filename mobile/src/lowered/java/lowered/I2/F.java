package lowered.I2;

/** I2.F */
public final class F {
    /** LI2/F$a; */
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
        o0 = api.I2.F$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.F$a) o0).$init(o1);
        api.I2.F.h = o0;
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
        ((api.I2.F) self).b = arg1;
        ((api.I2.F) self).c = arg2;
        ((api.I2.F) self).d = arg3;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.F) self).e = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.I2.F) self).f = arg1;
        arg1 = "firewall_view_model";
        arg1 = ((api.m3.N) arg5).b(arg1);
        ((api.I2.F) self).g = arg1;
        return;
    }

    /** c(LI2/F;)LH/x; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.F) arg1).b;
        return arg1;
    }

    /** d(LI2/F;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.I2.F) arg1).h();
        return;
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

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o27 = null, o28 = null, o29 = null, o30 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i16 = 0, i17 = 0, i24 = 0, i25 = 0, i26 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.I2.F) o0).c;
                    i3 = ((api.Q0.a) o1).b();
                    o1 = ((api.I2.F) o0).b;
                    i1 = ((api.H.x) o1).G2();
                    o2 = ((api.I2.F) o0).b;
                    i5 = ((api.H.x) o2).O1();
                    o2 = ((api.I2.F) o0).b;
                    i6 = ((api.H.x) o2).Y2();
                    o2 = ((api.I2.F) o0).b;
                    i2 = ((api.H.x) o2).R5();
                    o4 = ((api.I2.F) o0).b;
                    i4 = ((api.H.x) o4).z4();
                    o7 = ((api.I2.F) o0).b;
                    i7 = ((api.H.x) o7).lb();
                    o8 = ((api.I2.F) o0).b;
                    i8 = ((api.H.x) o8).D9();
                    o9 = ((api.I2.F) o0).b;
                    i9 = ((api.H.x) o9).u5();
                    o10 = ((api.I2.F) o0).b;
                    i10 = ((api.H.x) o10).D2();
                    o11 = ((api.I2.F) o0).e;
                    o11 = ((api.androidx.lifecycle.LiveData) o11).getValue();
                    o11 = bridge.Runtime.cast(o11, api.C5.b.class);
                    if (o11 == null) { block = 5; continue; }
                case 1:
                    o11 = ((api.C5.b) o11).a();
                    o11 = bridge.Runtime.cast(o11, api.I2.F$b.class);
                    if (o11 == null) { block = 5; continue; }
                case 2:
                    i11 = ((api.I2.F$b) o11).r();
                    if (i11 != 0) { block = 5; continue; }
                case 3:
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o11 = api.z.d.FirewallActivated;
                    o12 = api.z.e.FirewallScreen;
                    ((api.M5.a) o0).a(o11, o12);
                case 5:
                    o15 = ((api.I2.F) o0).f;
                    i12 = 1;
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i13 = i12;
                    block = 9; continue;
                case 8:
                    i13 = 0;
                    o13 = null;
                case 9:
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    i14 = i12;
                    block = 13; continue;
                case 12:
                    i14 = 0;
                    o14 = null;
                case 13:
                    if (i4 == 0) { block = 16; continue; }
                case 14:
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    i16 = i12;
                    block = 17; continue;
                case 16:
                    i16 = 0;
                    o16 = null;
                case 17:
                    if (i7 == 0) { block = 20; continue; }
                case 18:
                    if (i3 == 0) { block = 20; continue; }
                case 19:
                    i17 = i12;
                    block = 21; continue;
                case 20:
                    i17 = 0;
                    o17 = null;
                case 21:
                    if (i8 == 0) { block = 24; continue; }
                case 22:
                    if (i3 == 0) { block = 24; continue; }
                case 23:
                    i24 = i12;
                    block = 25; continue;
                case 24:
                    i24 = 0;
                    o24 = null;
                case 25:
                    if (i9 == 0) { block = 28; continue; }
                case 26:
                    if (i3 == 0) { block = 28; continue; }
                case 27:
                    i25 = i12;
                    block = 29; continue;
                case 28:
                    i25 = 0;
                    o25 = null;
                case 29:
                    o11 = ((api.I2.F) o0).b;
                    o11 = ((api.H.x) o11).z8();
                    i11 = ((api.java.util.Map) o11).isEmpty();
                    i26 = i11 ^ 1;
                    o11 = ((api.I2.F) o0).d;
                    o12 = "firewall_view_model";
                    o27 = ((api.D1.h) o11).m(o12);
                    if (i3 == 0) { block = 33; continue; }
                case 30:
                    if (i1 == 0) { block = 33; continue; }
                case 31:
                    if (i5 == 0) { block = 33; continue; }
                case 32:
                    i11 = 1;
                    block = 34; continue;
                case 33:
                    i11 = 0;
                    o11 = null;
                case 34:
                    o28 = api.X4.b.j(i11);
                    if (i3 == 0) { block = 38; continue; }
                case 35:
                    if (i1 == 0) { block = 38; continue; }
                case 36:
                    if (i6 == 0) { block = 38; continue; }
                case 37:
                    i11 = 1;
                    block = 39; continue;
                case 38:
                    i11 = 0;
                    o11 = null;
                case 39:
                    o29 = api.X4.b.j(i11);
                    if (i3 == 0) { block = 42; continue; }
                case 40:
                    if (i1 == 0) { block = 42; continue; }
                case 41:
                    i11 = 1;
                    block = 43; continue;
                case 42:
                    i11 = 0;
                    o11 = null;
                case 43:
                    o30 = api.X4.b.j(i11);
                    if (i3 == 0) { block = 47; continue; }
                case 44:
                    if (i1 == 0) { block = 47; continue; }
                case 45:
                    if (i10 == 0) { block = 47; continue; }
                case 46:
                    i11 = 1;
                    block = 48; continue;
                case 47:
                    i11 = 0;
                    o11 = null;
                case 48:
                    o18 = api.X4.b.j(i11);
                    o19 = ((api.I2.F) o0).e(i3, i1, i5, i2);
                    o21 = ((api.I2.F) o0).e(i3, i1, i5, i4);
                    o20 = ((api.I2.F) o0).e(i3, i1, i5, i7);
                    o22 = ((api.I2.F) o0).e(i3, i1, i5, i8);
                    o23 = ((api.I2.F) o0).e(i3, i1, i5, i9);
                    o1 = api.I2.F$b.$allocate();
                    o2 = o1;
                    i4 = i13;
                    i7 = i10;
                    i8 = i14;
                    i9 = i16;
                    i10 = i17;
                    i11 = i24;
                    i12 = i25;
                    i13 = i26;
                    o14 = o27;
                    o0 = o15;
                    o15 = o28;
                    o16 = o29;
                    o17 = o30;
                    ((api.I2.F$b) o2).$init(i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23);
                    ((api.C5.b) o0).e(o1);
                    o0 = self;
                    o1 = ((api.I2.F) o0).e;
                    o2 = ((api.I2.F) o0).f;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
            }
        }
    }

    /** f()Landroidx/lifecycle/MutableLiveData; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.F) self).e;
        return o0;
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.F) self).g;
        o1 = api.I2.F$c.$allocate();
        ((api.I2.F$c) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** i(Z)V */
    public static void i(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.F) self).g;
        o1 = api.I2.F$d.$allocate();
        ((api.I2.F$d) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** j(Z)V */
    public static void j(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.F) self).g;
        o1 = api.I2.F$e.$allocate();
        ((api.I2.F$e) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** k(Z)V */
    public static void k(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.F) self).g;
        o1 = api.I2.F$f.$allocate();
        ((api.I2.F$f) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** l(Z)V */
    public static void l(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.F) self).g;
        o1 = api.I2.F$g.$allocate();
        ((api.I2.F$g) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
