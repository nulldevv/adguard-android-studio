package lowered.I2;

/** I2.e */
public final class e {
    /** LI2/e$a; */
    public static Object k;
    /** LC3/n; */
    public static Object l;
    /** Ln0/b; */
    public Object b;
    /** Lj1/c; */
    public Object c;
    /** La1/a; */
    public Object d;
    /** LD1/h; */
    public Object e;
    /** LY2/c; */
    public Object f;
    /** Lg5/l; */
    public Object g;
    /** Lg5/l; */
    public Object h;
    /** LC5/b; */
    public Object i;
    /** Lm3/L; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.e$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.e$a) o0).$init(o1);
        api.I2.e.k = o0;
        o0 = api.C3.q.a;
        o1 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.I2.e.l = o0;
        return;
    }

    /** <init>(Ln0/b;Lj1/c;La1/a;LD1/h;LY2/c;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "integrationManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "appStoreDetector";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        ((api.M5.a) self).$init(arg6);
        ((api.I2.e) self).b = arg1;
        ((api.I2.e) self).c = arg2;
        ((api.I2.e) self).d = arg3;
        ((api.I2.e) self).e = arg4;
        ((api.I2.e) self).f = arg5;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.e) self).g = arg1;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.e) self).h = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.I2.e) self).i = arg1;
        arg1 = "adguard-vpn-integration-view-model";
        arg1 = ((api.m3.N) arg7).b(arg1);
        ((api.I2.e) self).j = arg1;
        return;
    }

    /** c(LI2/e;)LC5/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.e) arg1).i;
        return arg1;
    }

    /** d(LI2/e;)Ln0/b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.e) arg1).b;
        return arg1;
    }

    /** e()LC3/n; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.I2.e.l;
        return o0;
    }

    /** f(LI2/e;)La1/a; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I2.e) arg1).d;
        return arg1;
    }

    /** g(LI2/e;)Lj1/c; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.e) arg1).c;
        return arg1;
    }

    /** h(Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = ((api.I2.e) self).e;
        o1 = ((api.I2.e) self).f;
        i1 = ((api.Y2.c) o1).a();
        o1 = api.java.lang.String.valueOf$3(i1);
        o2 = "adguard_vpn_integration_screen";
        arg1 = ((api.D1.h) o0).b0(o2, arg1, o1);
        return arg1;
    }

    /** i()LI2/e$c; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.e) self).d;
                    o0 = ((api.a1.a) o0).k2();
                    o1 = api.I2.e$d.a;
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
                    o1 = api.I2.e$c$b.$allocate();
                    o0 = ((api.com.adguard.android.storage.UpdateChannel) o0).getChannelName();
                    o0 = ((api.I2.e) self).h(o0);
                    ((api.I2.e$c$b) o1).$init(o0);
                    block = 6; continue;
                case 4:
                    o0 = api.e7.l.$allocate();
                    ((api.e7.l) o0).$init();
                    throw (Throwable) o0;
                case 5:
                    o1 = api.I2.e$c$a.$allocate();
                    o8 = api.g5.d$a.$allocate();
                    o0 = ((api.com.adguard.android.storage.UpdateChannel) o0).getChannelName();
                    o3 = ((api.I2.e) self).h(o0);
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
                    ((api.I2.e$c$a) o1).$init(o0, o8);
                case 6:
                    return o1;
            }
        }
    }

    /** j()Lg5/l; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.e) self).g;
        return o0;
    }

    /** k()Lg5/l; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.e) self).h;
        return o0;
    }

    /** l(Lz/e;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "currentPage";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.z.d.InstallVpnClick;
        ((api.M5.a) self).a(o0, arg1);
        arg1 = ((api.I2.e) self).h;
        o0 = ((api.I2.e) self).i();
        ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
        return;
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.e) self).h;
        o1 = ((api.I2.e) self).i();
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.e) self).j;
        o1 = api.I2.e$e.$allocate();
        ((api.I2.e$e) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** o(Z)V */
    public static void o(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.e) self).j;
        o1 = api.I2.e$f.$allocate();
        ((api.I2.e$f) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
