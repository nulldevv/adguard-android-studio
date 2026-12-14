package lowered.I2;

/** I2.U */
public final class U {
    /** LI2/U$a; */
    public static Object q;
    /** LK0/a; */
    public Object b;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object c;
    /** Ly/c; */
    public Object d;
    /** LH/x; */
    public Object e;
    /** LQ0/a; */
    public Object f;
    /** Ln0/b; */
    public Object g;
    /** La1/a; */
    public Object h;
    /** Lx/a; */
    public Object i;
    /** LK3/b; */
    public Object j;
    /** LB/b; */
    public Object k;
    /** LD1/h; */
    public Object l;
    /** LY2/c; */
    public Object m;
    /** Lm3/L; */
    public Object n;
    /** Lg5/l; */
    public Object o;
    /** Lg5/l; */
    public Object p;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.U$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.U$a) o0).$init(o1);
        api.I2.U.q = o0;
        return;
    }

    /** <init>(LK0/a;Lcom/adguard/android/management/filtering/a;Ly/c;LH/x;LQ0/a;Ln0/b;La1/a;Lx/a;LK3/b;LB/b;LD1/h;LY2/c;Lm3/L;LJ3/t;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14) throws Throwable {
        Object o0 = null;
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "processManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "integrationManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "distributionManager";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "experimentManager";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        o0 = "protectionExperiment";
        api.kotlin.jvm.internal.p.g(arg10, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg11, o0);
        o0 = "appStoreDetector";
        api.kotlin.jvm.internal.p.g(arg12, o0);
        o0 = "asyncExecutor";
        api.kotlin.jvm.internal.p.g(arg13, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg14, o0);
        ((api.M5.a) self).$init(arg14);
        ((api.I2.U) self).b = arg1;
        ((api.I2.U) self).c = arg2;
        ((api.I2.U) self).d = arg3;
        ((api.I2.U) self).e = arg4;
        ((api.I2.U) self).f = arg5;
        ((api.I2.U) self).g = arg6;
        ((api.I2.U) self).h = arg7;
        ((api.I2.U) self).i = arg8;
        ((api.I2.U) self).j = arg9;
        ((api.I2.U) self).k = arg10;
        ((api.I2.U) self).l = arg11;
        ((api.I2.U) self).m = arg12;
        ((api.I2.U) self).n = arg13;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.U) self).o = arg1;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.U) self).p = arg1;
        return;
    }

    /** c(LI2/U;)Lx/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.U) arg1).i;
        return arg1;
    }

    /** d(LI2/U;)Lcom/adguard/android/management/filtering/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.U) arg1).c;
        return arg1;
    }

    /** e(LI2/U;)Ln0/b; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.U) arg1).g;
        return arg1;
    }

    /** f(LI2/U;)LD1/h; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I2.U) arg1).l;
        return arg1;
    }

    /** g(LI2/U;)LK0/a; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.U) arg1).b;
        return arg1;
    }

    /** h(LI2/U;)LQ0/a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.I2.U) arg1).f;
        return arg1;
    }

    /** i(LI2/U;)La1/a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.I2.U) arg1).h;
        return arg1;
    }

    /** j(LI2/U;)Z */
    public static int j(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.U) arg1).w();
        return iA0;
    }

    /** k(Ljava/lang/String;)Ljava/lang/String; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = ((api.I2.U) self).l;
        o1 = ((api.I2.U) self).m;
        i1 = ((api.Y2.c) o1).a();
        o1 = api.java.lang.String.valueOf$3(i1);
        o2 = "protection_view_model";
        arg1 = ((api.D1.h) o0).b0(o2, arg1, o1);
        return arg1;
    }

    /** A(Z)V */
    public static void A(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.U) self).c;
        ((api.com.adguard.android.management.filtering.a) o0).i5(arg1);
        return;
    }

    /** B(Z)V */
    public static void B(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.U) self).d;
        ((api.y.c) o0).L6(arg1);
        return;
    }

    /** C(Z)V */
    public static void C(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.U) self).e;
        ((api.H.x) o0).setEnabled(arg1);
        return;
    }

    /** D(Z)V */
    public static void D(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.U) self).c;
        ((api.com.adguard.android.management.filtering.a) o0).ub(arg1);
        return;
    }

    /** l()LI2/U$c; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.U) self).h;
                    o0 = ((api.a1.a) o0).k2();
                    o1 = api.I2.U$d.a;
                    i2 = ((api.java.lang.Enum) o0).ordinal();
                    i1 = ((int[]) o1)[i2];
                    i2 = 1;
                    if (i1 == i2) { block = 5; continue; }
                case 1:
                    i2 = 2;
                    if (i1 == i2) { block = 5; continue; }
                case 2:
                    i2 = 3;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    o1 = api.I2.U$c$b.$allocate();
                    o0 = ((api.com.adguard.android.storage.UpdateChannel) o0).getChannelName();
                    o0 = ((api.I2.U) self).k(o0);
                    ((api.I2.U$c$b) o1).$init(o0);
                    block = 6; continue;
                case 4:
                    o0 = api.e7.l.$allocate();
                    ((api.e7.l) o0).$init();
                    throw (Throwable) o0;
                case 5:
                    o1 = api.I2.U$c$a.$allocate();
                    o8 = api.g5.d$a.$allocate();
                    o0 = ((api.com.adguard.android.storage.UpdateChannel) o0).getChannelName();
                    o3 = ((api.I2.U) self).k(o0);
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = o8;
                    ((api.g5.d$a) o2).$init(o3, o4, i5, i6, o7);
                    o0 = "com.adguard.vpn";
                    ((api.I2.U$c$a) o1).$init(o0, o8);
                case 6:
                    return o1;
            }
        }
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.U) self).c;
        i0 = ((api.com.adguard.android.management.filtering.a) o0).p0();
        return i0;
    }

    /** n()Z */
    public static int n(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.U) self).c;
        i0 = ((api.com.adguard.android.management.filtering.a) o0).u();
        return i0;
    }

    /** o()Z */
    public static int o(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.U) self).c;
        i0 = ((api.com.adguard.android.management.filtering.a) o0).j3();
        return i0;
    }

    /** p()Lg5/l; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.U) self).o;
        return o0;
    }

    /** q()Z */
    public static int q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.U) self).d;
        i0 = ((api.y.c) o0).d2();
        return i0;
    }

    /** r()Z */
    public static int r(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.U) self).e;
        i0 = ((api.H.x) o0).G2();
        return i0;
    }

    /** s()Z */
    public static int s(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.U) self).c;
        i0 = ((api.com.adguard.android.management.filtering.a) o0).I2();
        return i0;
    }

    /** t()Lg5/l; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.U) self).p;
        return o0;
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.z.d.InstallVpnClick;
        o1 = api.z.e.DoubleUpProtectionVpnDialog;
        ((api.M5.a) self).a(o0, o1);
        o0 = ((api.I2.U) self).p;
        o1 = ((api.I2.U) self).l();
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }

    /** v(Lz/e;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "currentPage";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.U) self).n;
        o1 = api.I2.U$e.$allocate();
        ((api.I2.U$e) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** w()Z */
    public static int w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.U) self).j;
                    o1 = ((api.I2.U) self).k;
                    o1 = ((api.B.b) o1).d();
                    o0 = ((api.K3.b) o0).e(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.I2.U) self).k;
                    o0 = ((api.B.b) o0).a();
                case 2:
                    o1 = api.B.b.d;
                    o1 = ((api.B.b$a) o1).a();
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    return i0;
            }
        }
    }

    /** x(Z)V */
    public static void x(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.U) self).c;
        ((api.com.adguard.android.management.filtering.a) o0).c6(arg1);
        return;
    }

    /** y(Z)V */
    public static void y(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.U) self).c;
        ((api.com.adguard.android.management.filtering.a) o0).H7(arg1);
        return;
    }

    /** z(Ljava/util/List;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterIds";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.U) self).n;
        o1 = api.I2.U$f.$allocate();
        ((api.I2.U$f) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
