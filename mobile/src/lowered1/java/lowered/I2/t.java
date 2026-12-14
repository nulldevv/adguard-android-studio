package lowered.I2;

/** I2.t */
public final class t {
    /** Ly/c; */
    public Object a;
    /** Lp0/a; */
    public Object b;
    /** LY0/c; */
    public Object c;
    /** Lw3/f; */
    public Object d;
    /** LI0/d; */
    public Object e;
    /** Lm3/e; */
    public Object f;
    /** Lg5/l; */
    public Object g;
    /** LC5/b; */
    public Object h;
    /** Lm3/L; */
    public Object i;
    /** Ljava/lang/Integer; */
    public Object j;
    /** Ljava/util/ArrayList; */
    public Object k;

    /** <init>(Ly/c;Lp0/a;LY0/c;Lw3/f;LI0/d;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.I2.t) self).a = arg1;
        ((api.I2.t) self).b = arg2;
        ((api.I2.t) self).c = arg3;
        ((api.I2.t) self).d = arg4;
        ((api.I2.t) self).e = arg5;
        ((api.I2.t) self).f = arg6;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.t) self).g = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.I2.t) self).h = arg1;
        arg1 = "dns-filter-details-view-model";
        arg1 = ((api.m3.N) arg7).b(arg1);
        ((api.I2.t) self).i = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.I2.t) self).k = arg1;
        arg7 = api.I2.t$a.$allocate();
        ((api.I2.t$a) arg7).$init(self);
        arg2 = api.w3.e.class;
        arg3 = api.kotlin.jvm.internal.H.b(arg2);
        iA4 = 0;
        arg4 = null;
        iA5 = 0;
        arg5 = null;
        i0 = 1;
        arg2 = arg6;
        iA6 = i0;
        arg2 = ((api.m3.e) arg2).b(arg3, iA4, iA5, iA6, arg7);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }

    /** a(LI2/t;)Ly/c; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.I2.t) arg1).a;
        return arg1;
    }

    /** b(LI2/t;)Ljava/lang/Integer; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.I2.t) arg1).j;
        return arg1;
    }

    /** c(LI2/t;)LI0/d; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.t) arg1).e;
        return arg1;
    }

    /** d(LI2/t;Lw3/e;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.I2.t) arg1).k(arg2);
        return;
    }

    /** e(LI2/t;ILw3/c;)V */
    public static void e(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.I2.t) arg1).n(arg2, arg3);
        return;
    }

    /** f(LI2/t;Ljava/lang/Integer;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.I2.t) arg1).j = arg2;
        return;
    }

    /** o(LI2/t;ILw3/c;ILjava/lang/Object;)V */
    public static void o(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    ((api.I2.t) arg1).n(arg2, arg3);
                    return;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.t) self).i;
        o1 = api.I2.t$c.$allocate();
        ((api.I2.t$c) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** h()Lg5/l; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.t) self).g;
        return o0;
    }

    /** i(Lp1/a;)Ljava/lang/String; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "filter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.p1.a) arg1).a();
        return arg1;
    }

    /** j(Lp1/a;)Ljava/lang/String; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "filter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.p1.a) arg1).h();
        return arg1;
    }

    /** k(Lw3/e;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.t) self).i;
        o1 = api.I2.t$d.$allocate();
        ((api.I2.t$d) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.t) self).h;
        ((api.C5.b) o0).d();
        o0 = ((api.I2.t) self).g;
        o1 = ((api.I2.t) self).h;
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }

    /** m(I)V */
    public static void m(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.t) self).i;
        o1 = api.I2.t$e.$allocate();
        ((api.I2.t$e) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** n(ILw3/c;)V */
    public static void n(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i11 = 0, i12 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = arg1;
                    o2 = ((api.I2.t) o0).a;
                    o8 = ((api.y.c) o2).L3(i1);
                    if (o8 != null) { block = 2; continue; }
                case 1:
                    ((api.I2.t) self).l();
                    return;
                case 2:
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    o4 = ((api.I2.t) o0).d;
                    i5 = 0;
                    o5 = null;
                    o4 = api.w3.f$a.a(o4, i2, i3, o5);
                    block = 5; continue;
                case 4:
                    o4 = arg2;
                case 5:
                    i5 = (o4 instanceof api.w3.c$c ? 1 : 0);
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    i7 = i2;
                    block = 9; continue;
                case 7:
                    i4 = (o4 instanceof api.w3.c$b ? 1 : 0);
                    if (i4 == 0) { block = 34; continue; }
                case 8:
                    i7 = i3;
                case 9:
                    o4 = ((api.I2.t) o0).e;
                    o13 = ((api.I0.d) o4).h5();
                    if (o13 == null) { block = 14; continue; }
                case 10:
                    o4 = ((api.I0.c) o13).h();
                    if (o4 == null) { block = 14; continue; }
                case 11:
                    i4 = ((api.I0.c$a) o4).e();
                    if (i4 != i3) { block = 14; continue; }
                case 12:
                    o4 = ((api.I2.t) o0).e;
                    i4 = ((api.I0.d) o4).f0();
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    i12 = i3;
                    block = 15; continue;
                case 14:
                    i12 = i2;
                case 15:
                    o4 = ((api.I2.t) o0).c;
                    o4 = ((api.Y0.c) o4).w3();
                    o5 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (o4 != o5) { block = 17; continue; }
                case 16:
                    i6 = i3;
                    block = 18; continue;
                case 17:
                    i6 = i2;
                case 18:
                    o4 = ((api.I2.t) o0).a;
                    i5 = ((api.y.c) o4).d2();
                    o4 = ((api.I2.t) o0).a;
                    i4 = ((api.y.c) o4).i3();
                    o9 = ((api.o1.b) o8).c();
                    i9 = ((api.o1.a) o9).a();
                    o10 = ((api.I2.t) o0).a;
                    o1 = ((api.y.c) o10).t0(i1);
                    o10 = ((api.o1.b) o8).a();
                    o10 = ((api.p1.a) o10).l();
                    o11 = api.f7.L.c();
                    o10 = ((api.java.lang.Iterable) o10).iterator();
                case 19:
                    i14 = ((api.java.util.Iterator) o10).hasNext();
                    if (i14 == 0) { block = 25; continue; }
                case 20:
                    o14 = ((api.java.util.Iterator) o10).next();
                    if (o14 != null) { block = 22; continue; }
                case 21:
                    block = 19; continue;
                case 22:
                    o15 = o14;
                    o15 = bridge.Runtime.cast(o15, api.p1.c.class);
                    o2 = ((api.I2.t) o0).b;
                    i15 = ((api.p1.c) o15).a();
                    o2 = ((api.p0.a) o2).W2(i15);
                    if (o2 != null) { block = 24; continue; }
                case 23:
                    i2 = 0;
                    o2 = null;
                    block = 19; continue;
                case 24:
                    ((api.java.util.Map) o11).put(o14, o2);
                    block = 23; continue;
                case 25:
                    o10 = api.f7.L.b(o11);
                    o2 = ((api.I2.t) o0).a;
                    o11 = ((api.o1.b) o8).a();
                    i11 = ((api.y.c) o2).S7(o11);
                    if (i12 != 0) { block = 32; continue; }
                case 26:
                    if (i6 != 0) { block = 32; continue; }
                case 27:
                    if (i7 != 0) { block = 32; continue; }
                case 28:
                    if (i5 == 0) { block = 32; continue; }
                case 29:
                    if (i4 == 0) { block = 32; continue; }
                case 30:
                    if (i9 == 0) { block = 32; continue; }
                case 31:
                    i2 = i3;
                    block = 33; continue;
                case 32:
                    i2 = 0;
                    o2 = null;
                case 33:
                    o14 = api.X4.b.j(i2);
                    o2 = api.I2.t$b.$allocate();
                    o3 = o2;
                    o9 = o1;
                    ((api.I2.t$b) o3).$init(i4, i5, i6, i7, o8, o9, o10, i11, i12, o13, o14);
                    o1 = ((api.I2.t) o0).h;
                    ((api.C5.b) o1).e(o2);
                    o1 = ((api.I2.t) o0).g;
                    o2 = ((api.I2.t) o0).h;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
                case 34:
                    o1 = api.e7.l.$allocate();
                    ((api.e7.l) o1).$init();
                    throw (Throwable) o1;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.I2.t) self).f;
        o1 = ((api.I2.t) self).k;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** p(Lo1/b;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.t) self).i;
        o1 = api.I2.t$f.$allocate();
        ((api.I2.t$f) o1).$init(self, arg1);
        arg1 = api.m3.Q.a(o0, o1);
        ((api.m3.s) arg1).c();
        return;
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.t) self).i;
        o1 = api.I2.t$g.$allocate();
        ((api.I2.t$g) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.t) self).i;
        o1 = api.I2.t$h.$allocate();
        ((api.I2.t$h) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** s(Lo1/b;Z)V */
    public static void s(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.t) self).i;
        o1 = api.I2.t$i.$allocate();
        ((api.I2.t$i) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
