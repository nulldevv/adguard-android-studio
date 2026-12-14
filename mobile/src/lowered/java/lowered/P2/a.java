package lowered.P2;

/** P2.a */
public final class a {
    /** Ly/c; */
    public Object a;
    /** Lw3/f; */
    public Object b;
    /** LY0/c; */
    public Object c;
    /** Lm3/e; */
    public Object d;
    /** Lg5/l; */
    public Object e;
    /** LC5/b; */
    public Object f;
    /** Lm3/L; */
    public Object g;
    /** Lcom/adguard/android/ui/preferences/catalog/BlockingModeType; */
    public Object h;
    /** Ljava/util/ArrayList; */
    public Object i;

    /** <init>(Ly/c;Lw3/f;LY0/c;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA3 = 0;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.P2.a) self).a = arg1;
        ((api.P2.a) self).b = arg2;
        ((api.P2.a) self).c = arg3;
        ((api.P2.a) self).d = arg4;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.P2.a) self).e = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.P2.a) self).f = arg1;
        arg1 = "low-level-settings-blocking-mode";
        arg1 = ((api.m3.N) arg5).b(arg1);
        ((api.P2.a) self).g = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.P2.a) self).i = arg1;
        o5 = api.P2.a$a.$allocate();
        ((api.P2.a$a) o5).$init(self);
        arg2 = api.w3.e.class;
        o1 = api.kotlin.jvm.internal.H.b(arg2);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = arg4;
        arg2 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }

    /** a(LP2/a;)Lcom/adguard/android/ui/preferences/catalog/BlockingModeType; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.P2.a) arg1).h;
        return arg1;
    }

    /** b(LP2/a;)Ly/c; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.P2.a) arg1).a;
        return arg1;
    }

    /** c(LP2/a;Lw3/e;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.P2.a) arg1).h(arg2);
        return;
    }

    /** d(LP2/a;Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;Lw3/c;)V */
    public static void d(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.P2.a) arg1).j(arg2, arg3);
        return;
    }

    /** e(LP2/a;Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.P2.a) arg1).h = arg2;
        return;
    }

    /** h(Lw3/e;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.P2.a) self).g;
        o1 = api.P2.a$e.$allocate();
        ((api.P2.a$e) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** k(LP2/a;Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;Lw3/c;ILjava/lang/Object;)V */
    public static void k(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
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
                    ((api.P2.a) arg1).j(arg2, arg3);
                    return;
            }
        }
    }

    /** f(Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "blockingMode";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.P2.a) self).g;
        o1 = api.P2.a$d.$allocate();
        ((api.P2.a$d) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** g()Lg5/l; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P2.a) self).e;
        return o0;
    }

    /** i(Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "blockingMode";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.P2.a) self).g;
        o1 = api.P2.a$f.$allocate();
        ((api.P2.a$f) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** j(Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;Lw3/c;)V */
    public static void j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i2 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P2.a) self).c;
                    o0 = ((api.Y0.c) o0).w3();
                    o1 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i8 = i3;
                    block = 3; continue;
                case 2:
                    i8 = i2;
                case 3:
                    o0 = ((api.P2.a) self).a;
                    i7 = ((api.y.c) o0).d2();
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg2 = ((api.P2.a) self).b;
                    i0 = 0;
                    o0 = null;
                    arg2 = api.w3.f$a.a(arg2, i2, i3, o0);
                case 5:
                    i0 = (arg2 instanceof api.w3.c$c ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    i9 = i2;
                    block = 9; continue;
                case 7:
                    iA2 = (arg2 instanceof api.w3.c$b ? 1 : 0);
                    if (iA2 == 0) { block = 20; continue; }
                case 8:
                    i9 = i3;
                case 9:
                    arg2 = api.P2.a$c.a;
                    i0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA2 = ((int[]) arg2)[i0];
                    if (iA2 == i3) { block = 14; continue; }
                case 10:
                    i0 = 2;
                    if (iA2 != i0) { block = 13; continue; }
                case 11:
                    arg2 = ((api.P2.a) self).a;
                    arg2 = ((api.y.c) arg2).m3();
                case 12:
                    o6 = arg2;
                    block = 15; continue;
                case 13:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 14:
                    arg2 = ((api.P2.a) self).a;
                    arg2 = ((api.y.c) arg2).J1();
                    block = 12; continue;
                case 15:
                    arg2 = api.P2.a$b.$allocate();
                    o0 = ((api.P2.a) self).a;
                    o10 = ((api.y.c) o0).W();
                    o0 = ((api.P2.a) self).a;
                    o11 = ((api.y.c) o0).B();
                    if (i7 == 0) { block = 19; continue; }
                case 16:
                    if (i9 != 0) { block = 19; continue; }
                case 17:
                    if (i8 != 0) { block = 19; continue; }
                case 18:
                    i2 = i3;
                case 19:
                    o12 = api.X4.b.j(i2);
                    o4 = arg2;
                    o5 = arg1;
                    ((api.P2.a$b) o4).$init(o5, o6, i7, i8, i9, o10, o11, o12);
                    arg1 = ((api.P2.a) self).f;
                    ((api.C5.b) arg1).e(arg2);
                    arg1 = ((api.P2.a) self).e;
                    arg2 = ((api.P2.a) self).f;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(arg2);
                    return;
                case 20:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** l(I)Lcom/adguard/android/ui/preferences/catalog/BlockingModeType; */
    public static Object l(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.preferences.catalog.BlockingModeType.Companion;
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    oA1 = api.x5.e$a.ofOrNull$default(o0, arg1, o1, i2, o1);
                    oA1 = bridge.Runtime.cast(oA1, api.com.adguard.android.ui.preferences.catalog.BlockingModeType.class);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    oA1 = api.com.adguard.android.ui.preferences.catalog.BlockingModeType.AdBlockRules;
                case 2:
                    return oA1;
            }
        }
    }

    /** m(Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "blockingModeType";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "blockingMode";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.P2.a) self).g;
        o1 = api.P2.a$g.$allocate();
        ((api.P2.a$g) o1).$init(arg1, self, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** n(Ljava/lang/String;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "address";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.P2.a) self).g;
        o1 = api.P2.a$h.$allocate();
        ((api.P2.a$h) o1).$init(self, arg1);
        arg1 = api.m3.Q.a(o0, o1);
        ((api.m3.s) arg1).c();
        return;
    }

    /** o(Ljava/lang/String;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "address";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.P2.a) self).g;
        o1 = api.P2.a$i.$allocate();
        ((api.P2.a$i) o1).$init(self, arg1);
        arg1 = api.m3.Q.a(o0, o1);
        ((api.m3.s) arg1).c();
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.P2.a) self).d;
        o1 = ((api.P2.a) self).i;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        return;
    }
}
