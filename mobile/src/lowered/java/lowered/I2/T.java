package lowered.I2;

/** I2.T */
public final class T {
    /** LD1/h; */
    public Object b;
    /** LK0/a; */
    public Object c;
    /** La1/a; */
    public Object d;
    /** Lj1/c; */
    public Object e;
    /** Lm3/e; */
    public Object f;
    /** LR0/c; */
    public Object g;
    /** Lm3/N; */
    public Object h;
    /** Lg5/l; */
    public Object i;
    /** Lg5/l; */
    public Object j;
    /** Lm3/L; */
    public Object k;
    /** Ljava/util/ArrayList; */
    public Object l;
    public boolean m;
    /** LC5/b; */
    public Object n;

    /** <init>(LD1/h;LK0/a;La1/a;Lj1/c;Lm3/e;LR0/c;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA3 = 0, iA4 = 0;
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "promotionManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        ((api.M5.a) self).$init(arg7);
        ((api.I2.T) self).b = arg1;
        ((api.I2.T) self).c = arg2;
        ((api.I2.T) self).d = arg3;
        ((api.I2.T) self).e = arg4;
        ((api.I2.T) self).f = arg5;
        ((api.I2.T) self).g = arg6;
        ((api.I2.T) self).h = arg8;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.T) self).i = arg1;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.T) self).j = arg1;
        arg1 = "promo";
        arg1 = ((api.m3.N) arg8).b(arg1);
        ((api.I2.T) self).k = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.I2.T) self).l = arg1;
        arg2 = api.C5.b.$allocate();
        iA3 = 0;
        arg3 = null;
        iA4 = 1;
        ((api.C5.b) arg2).$init(arg3, iA4, arg3);
        ((api.I2.T) self).n = arg2;
        o5 = api.I2.T$a.$allocate();
        ((api.I2.T$a) o5).$init(self);
        arg2 = api.N0.l.class;
        o1 = api.kotlin.jvm.internal.H.b(arg2);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = arg5;
        arg2 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }

    /** c(LI2/T;)LK0/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.T) arg1).c;
        return arg1;
    }

    /** d(LI2/T;)LC5/b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.T) arg1).n;
        return arg1;
    }

    /** e(LI2/T;)LR0/c; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.T) arg1).g;
        return arg1;
    }

    /** f(LI2/T;)Lm3/L; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I2.T) arg1).k;
        return arg1;
    }

    /** g(LI2/T;)Lj1/c; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.T) arg1).e;
        return arg1;
    }

    /** h(LI2/T;LN0/l;)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        ((api.I2.T) arg1).p(arg2);
        return;
    }

    /** i(LI2/T;)V */
    public static void i(Object arg1) throws Throwable {
        ((api.I2.T) arg1).q();
        return;
    }

    /** j(LI2/T;)V */
    public static void j(Object arg1) throws Throwable {
        ((api.I2.T) arg1).r();
        return;
    }

    /** p(LN0/l;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.I2.T) self).k;
        o0 = api.I2.T$h.$allocate();
        ((api.I2.T$h) o0).$init(self);
        ((api.m3.P) arg1).d(o0);
        return;
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.T) self).j;
        o1 = ((api.I2.T) self).n;
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.T) self).c;
                    o1 = api.K0.a$a$b$a.a;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o6 = api.K0.a$b.a(o0, o1, o3, i2, o3);
                    i0 = (o6 instanceof api.N0.k$t ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 9; continue;
                case 2:
                    i0 = (o6 instanceof api.N0.k$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    i0 = (o6 instanceof api.N0.k$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    i0 = (o6 instanceof api.N0.k$a ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = (o6 instanceof api.N0.k$j ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    o0 = api.I2.T$d.FreeTrialUnavailable;
                case 10:
                    o5 = o0;
                    block = 35; continue;
                case 11:
                    i0 = (o6 instanceof api.N0.k$i ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = api.I2.T$d.ExpiredLicenseOrSubscription;
                    block = 10; continue;
                case 13:
                    i0 = (o6 instanceof api.N0.k$k ? 1 : 0);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i1 = (o6 instanceof api.N0.k$d ? 1 : 0);
                    if (i1 == 0) { block = 23; continue; }
                case 16:
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    o3 = o6;
                    o3 = bridge.Runtime.cast(o3, api.N0.k$k.class);
                case 18:
                    if (o3 == null) { block = 22; continue; }
                case 19:
                    o0 = ((api.N0.k$k) o3).a();
                    if (o0 == null) { block = 22; continue; }
                case 20:
                    o0 = ((api.L0.a) o0).a();
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    o0 = api.I2.T$d.FreeTrialAvailable;
                    block = 10; continue;
                case 22:
                    o0 = api.I2.T$d.FreeTrialUnavailable;
                    block = 10; continue;
                case 23:
                    i0 = (o6 instanceof api.N0.k$s ? 1 : 0);
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    i0 = (o6 instanceof api.N0.k$f ? 1 : 0);
                    if (i0 == 0) { block = 27; continue; }
                case 26:
                    o0 = api.I2.T$d.Trial;
                    block = 10; continue;
                case 27:
                    i0 = (o6 instanceof api.N0.k$o ? 1 : 0);
                    if (i0 == 0) { block = 29; continue; }
                case 28:
                    block = 34; continue;
                case 29:
                    i0 = (o6 instanceof api.N0.k$e ? 1 : 0);
                    if (i0 == 0) { block = 31; continue; }
                case 30:
                    block = 34; continue;
                case 31:
                    i0 = (o6 instanceof api.N0.k$p ? 1 : 0);
                    if (i0 == 0) { block = 33; continue; }
                case 32:
                    block = 34; continue;
                case 33:
                    i0 = (o6 instanceof api.N0.k$n ? 1 : 0);
                    if (i0 == 0) { block = 36; continue; }
                case 34:
                    o0 = api.I2.T$d.Paid;
                    block = 10; continue;
                case 35:
                    o0 = api.g.k.a(o6);
                    o1 = ((api.I2.T) self).b;
                    o2 = ((api.I2.T) self).d;
                    o2 = ((api.a1.a) o2).I4();
                    o3 = ((api.I2.T) self).d;
                    i3 = ((api.a1.a) o3).P3();
                    o7 = ((api.D1.h) o1).F(o0, o2, i3);
                    o0 = ((api.I2.T) self).b;
                    o1 = ((api.I2.T) self).d;
                    o1 = ((api.a1.a) o1).I4();
                    o2 = "promo";
                    o8 = ((api.D1.h) o0).r(o1, o2);
                    o0 = ((api.I2.T) self).b;
                    o9 = ((api.D1.h) o0).C();
                    o0 = ((api.I2.T) self).b;
                    o1 = ((api.I2.T) self).d;
                    o1 = ((api.a1.a) o1).I4();
                    o10 = ((api.D1.h) o0).M(o1, o2);
                    o0 = ((api.I2.T) self).b;
                    o11 = ((api.D1.h) o0).f();
                    o0 = api.I2.T$b$a.$allocate();
                    o4 = o0;
                    ((api.I2.T$b$a) o4).$init(o5, o6, o7, o8, o9, o10, o11);
                    o1 = ((api.I2.T) self).i;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o0);
                    return;
                case 36:
                    o0 = api.e7.l.$allocate();
                    ((api.e7.l) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** k(Ljava/lang/String;)LN0/f; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.T) self).k;
        o1 = api.I2.T$e.$allocate();
        ((api.I2.T$e) o1).$init(self, arg1);
        arg1 = ((api.m3.L) o0).b(o1);
        arg1 = bridge.Runtime.cast(arg1, api.N0.f.class);
        return arg1;
    }

    /** l(Lw2/b;)LN0/c; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "strategy";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.T) self).k;
        o1 = api.I2.T$f.$allocate();
        ((api.I2.T$f) o1).$init(self, arg1);
        arg1 = ((api.m3.L) o0).b(o1);
        arg1 = bridge.Runtime.cast(arg1, api.N0.c.class);
        return arg1;
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.T) self).k;
        o1 = api.I2.T$g.$allocate();
        ((api.I2.T$g) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** n()Lg5/l; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.T) self).i;
        return o0;
    }

    /** o()Lg5/l; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.T) self).j;
        return o0;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.M5.c) self).$parent$onCleared();
        o0 = ((api.I2.T) self).f;
        o1 = ((api.I2.T) self).l;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I2.T) self).m;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.I2.T) self).m = i0;
                    o0 = ((api.I2.T) self).i;
                    o1 = api.I2.T$b$b.a;
                    ((api.androidx.lifecycle.MutableLiveData) o0).setValue(o1);
                    return;
                case 2:
                    o0 = ((api.I2.T) self).k;
                    o1 = api.I2.T$i.$allocate();
                    ((api.I2.T$i) o1).$init(self);
                    ((api.m3.P) o0).d(o1);
                    return;
            }
        }
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.T) self).h;
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.I2.T$j.$allocate();
        ((api.I2.T$j) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.I2.T) self).m = i0;
        return;
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.T) self).k;
        o1 = api.I2.T$k.$allocate();
        ((api.I2.T$k) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
