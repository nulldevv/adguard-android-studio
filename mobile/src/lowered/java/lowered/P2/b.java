package lowered.P2;

/** P2.b */
public final class b {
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
    /** Ljava/util/ArrayList; */
    public Object h;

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
        ((api.P2.b) self).a = arg1;
        ((api.P2.b) self).b = arg2;
        ((api.P2.b) self).c = arg3;
        ((api.P2.b) self).d = arg4;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.P2.b) self).e = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.P2.b) self).f = arg1;
        arg1 = "low-level-settings-bootstrap-upstreams";
        arg1 = ((api.m3.N) arg5).b(arg1);
        ((api.P2.b) self).g = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.P2.b) self).h = arg1;
        o5 = api.P2.b$a.$allocate();
        ((api.P2.b$a) o5).$init(self);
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

    /** a(LP2/b;)Ly/c; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.P2.b) arg1).a;
        return arg1;
    }

    /** b(LP2/b;Lw3/e;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.P2.b) arg1).f(arg2);
        return;
    }

    /** c(LP2/b;Lw3/c;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.P2.b) arg1).h(arg2);
        return;
    }

    /** f(Lw3/e;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.P2.b) self).g;
        o1 = api.P2.b$d.$allocate();
        ((api.P2.b$d) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** i(LP2/b;Lw3/c;ILjava/lang/Object;)V */
    public static void i(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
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
                    ((api.P2.b) arg1).h(arg2);
                    return;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.P2.b) self).g;
        o1 = api.P2.b$c.$allocate();
        ((api.P2.b$c) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** e()Lg5/l; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P2.b) self).e;
        return o0;
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.P2.b) self).g;
        o1 = api.P2.b$e.$allocate();
        ((api.P2.b$e) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** h(Lw3/c;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o10 = null;
        int i0 = 0, i2 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P2.b) self).c;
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
                    o0 = ((api.P2.b) self).a;
                    i7 = ((api.y.c) o0).d2();
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.P2.b) self).b;
                    i0 = 0;
                    o0 = null;
                    arg1 = api.w3.f$a.a(arg1, i2, i3, o0);
                case 5:
                    i0 = (arg1 instanceof api.w3.c$c ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    i9 = i2;
                    block = 9; continue;
                case 7:
                    iA1 = (arg1 instanceof api.w3.c$b ? 1 : 0);
                    if (iA1 == 0) { block = 14; continue; }
                case 8:
                    i9 = i3;
                case 9:
                    arg1 = api.P2.b$b.$allocate();
                    o0 = ((api.P2.b) self).a;
                    o5 = ((api.y.c) o0).A0();
                    o0 = ((api.P2.b) self).a;
                    o6 = ((api.y.c) o0).L();
                    if (i7 == 0) { block = 13; continue; }
                case 10:
                    if (i9 != 0) { block = 13; continue; }
                case 11:
                    if (i8 != 0) { block = 13; continue; }
                case 12:
                    i2 = i3;
                case 13:
                    o10 = api.X4.b.j(i2);
                    o4 = arg1;
                    ((api.P2.b$b) o4).$init(o5, o6, i7, i8, i9, o10);
                    o0 = ((api.P2.b) self).f;
                    ((api.C5.b) o0).e(arg1);
                    arg1 = ((api.P2.b) self).e;
                    o0 = ((api.P2.b) self).f;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                    return;
                case 14:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** j(Ljava/lang/String;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.P2.b) self).g;
        o1 = api.P2.b$f.$allocate();
        ((api.P2.b$f) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** k(Ljava/util/List;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "upstreams";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.P2.b) self).g;
        o1 = api.P2.b$g.$allocate();
        ((api.P2.b$g) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** l(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "dnsBootstrapUpstreamsType";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.P2.b) self).g;
        o1 = api.P2.b$h.$allocate();
        ((api.P2.b$h) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.P2.b) self).d;
        o1 = ((api.P2.b) self).h;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        return;
    }
}
