package lowered.L2;

/** L2.c */
public final class c {
    /** Ly/c; */
    public Object b;
    /** LY0/c; */
    public Object c;
    /** Lw3/f; */
    public Object d;
    /** LI0/d; */
    public Object e;
    /** Lm3/e; */
    public Object f;
    /** Ll4/c; */
    public Object g;
    /** Lg5/l; */
    public Object h;
    /** LC5/b; */
    public Object i;
    /** Lm3/L; */
    public Object j;
    /** Ljava/util/ArrayList; */
    public Object k;

    /** <init>(Ly/c;LY0/c;Lw3/f;LI0/d;Lm3/e;Ll4/c;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0, iA8 = 0;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        ((api.M5.a) self).$init(arg7);
        ((api.L2.c) self).b = arg1;
        ((api.L2.c) self).c = arg2;
        ((api.L2.c) self).d = arg3;
        ((api.L2.c) self).e = arg4;
        ((api.L2.c) self).f = arg5;
        ((api.L2.c) self).g = arg6;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.L2.c) self).h = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.L2.c) self).i = arg1;
        arg1 = "dns-filters-view-model";
        arg1 = ((api.m3.N) arg8).b(arg1);
        ((api.L2.c) self).j = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.L2.c) self).k = arg1;
        arg7 = api.L2.c$a.$allocate();
        ((api.L2.c$a) arg7).$init(self);
        arg2 = api.w3.e.class;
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

    /** c(LL2/c;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.L2.c) arg1).j(arg2);
        return arg1;
    }

    /** d(LL2/c;)Ly/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.L2.c) arg1).b;
        return arg1;
    }

    /** e(LL2/c;)LI0/d; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.L2.c) arg1).e;
        return arg1;
    }

    /** f(LL2/c;Lw3/e;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.L2.c) arg1).p(arg2);
        return;
    }

    /** g(LL2/c;Lw3/c;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.L2.c) arg1).r(arg2);
        return;
    }

    /** j(Ljava/lang/String;)Ljava/lang/String; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L2.c) self).n();
                    o1 = ((api.L2.c) self).g;
                    o2 = ((api.L2.c) self).n();
                    o1 = ((api.l4.c) o1).k(o2);
                    arg1 = api.android.net.Uri.parse(arg1);
                    o2 = ((api.L2.c) self).g;
                    arg1 = ((api.l4.c) o2).c(arg1);
                    i2 = 0;
                    o2 = null;
                    if (arg1 == null) { block = 12; continue; }
                case 1:
                    try {
                        o3 = api.N8.d.b;
                        o4 = api.java.io.InputStreamReader.$allocate();
                        ((api.java.io.InputStreamReader) o4).$init(arg1, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o3 = api.q7.o.f(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        api.q7.c.a(o4, o2);
                        o4 = ((api.L2.c) self).g;
                        ((api.l4.c) o4).j(o1, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    api.q7.c.a(arg1, o2);
                    block = 12; continue;
                case 5:
                    o0 = caughtError;
                    block = 10; continue;
                case 6:
                    o0 = caughtError;
                case 7:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    o1 = caughtError;
                case 9:
                    try {
                        api.q7.c.a(o4, o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    o1 = caughtError;
                    api.q7.c.a(arg1, o0);
                    throw (Throwable) o1;
                case 12:
                    iA1 = 0;
                    arg1 = null;
                    i1 = 2;
                    o3 = "://";
                    iA1 = api.N8.o.P(o0, o3, iA1, i1, o2);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o1 = "file://";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) arg1).$toString();
                case 15:
                    return o0;
            }
        }
    }

    /** n()Ljava/lang/String; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.c) self).g;
        o0 = ((api.l4.c) o0).b();
        o0 = ((api.l4.e) o0).a();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = "/temp_dns_filter";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        return o0;
    }

    /** p(Lw3/e;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.c) self).j;
        o1 = api.L2.c$g.$allocate();
        ((api.L2.c$g) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** r(Lw3/c;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o6 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.L2.c) self).d;
                    i2 = 0;
                    o2 = null;
                    arg1 = api.w3.f$a.a(arg1, i0, i1, o2);
                case 2:
                    i2 = (arg1 instanceof api.w3.c$c ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i5 = i0;
                    block = 6; continue;
                case 4:
                    iA1 = (arg1 instanceof api.w3.c$b ? 1 : 0);
                    if (iA1 == 0) { block = 22; continue; }
                case 5:
                    i5 = i1;
                case 6:
                    arg1 = ((api.L2.c) self).e;
                    o10 = ((api.I0.d) arg1).h5();
                    if (o10 == null) { block = 11; continue; }
                case 7:
                    arg1 = ((api.I0.c) o10).h();
                    if (arg1 == null) { block = 11; continue; }
                case 8:
                    iA1 = ((api.I0.c$a) arg1).e();
                    if (iA1 != i1) { block = 11; continue; }
                case 9:
                    arg1 = ((api.L2.c) self).e;
                    iA1 = ((api.I0.d) arg1).f0();
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    i9 = i1;
                    block = 12; continue;
                case 11:
                    i9 = i0;
                case 12:
                    arg1 = ((api.L2.c) self).c;
                    arg1 = ((api.Y0.c) arg1).w3();
                    o2 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (arg1 != o2) { block = 14; continue; }
                case 13:
                    i4 = i1;
                    block = 15; continue;
                case 14:
                    i4 = i0;
                case 15:
                    arg1 = ((api.L2.c) self).b;
                    i3 = ((api.y.c) arg1).d2();
                    arg1 = ((api.L2.c) self).b;
                    i7 = ((api.y.c) arg1).i3();
                    arg1 = api.L2.c$b.$allocate();
                    o2 = ((api.L2.c) self).b;
                    o6 = ((api.y.c) o2).V5();
                    o2 = ((api.L2.c) self).b;
                    i8 = ((api.y.c) o2).d();
                    if (i9 != 0) { block = 21; continue; }
                case 16:
                    if (i4 != 0) { block = 21; continue; }
                case 17:
                    if (i5 != 0) { block = 21; continue; }
                case 18:
                    if (i3 == 0) { block = 21; continue; }
                case 19:
                    if (i7 == 0) { block = 21; continue; }
                case 20:
                    i0 = i1;
                case 21:
                    o11 = api.X4.b.j(i0);
                    o2 = arg1;
                    ((api.L2.c$b) o2).$init(i3, i4, i5, o6, i7, i8, i9, o10, o11);
                    o0 = ((api.L2.c) self).i;
                    ((api.C5.b) o0).e(arg1);
                    arg1 = ((api.L2.c) self).h;
                    o0 = ((api.L2.c) self).i;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                    return;
                case 22:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** s(LL2/c;Lw3/c;ILjava/lang/Object;)V */
    public static void s(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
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
                    ((api.L2.c) arg1).r(arg2);
                    return;
            }
        }
    }

    /** h(Ly/b;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "filterInfo";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.L2.c) self).j;
        o1 = api.L2.c$c.$allocate();
        ((api.L2.c$c) o1).$init(self, arg1);
        arg1 = api.m3.Q.a(o0, o1);
        arg1 = ((api.m3.s) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** i(Lo1/b;ILjava/lang/String;)V */
    public static void i(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "filterBody";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = ((api.L2.c) self).j;
        o1 = api.L2.c$d.$allocate();
        ((api.L2.c$d) o1).$init(self, arg1, arg2, arg3);
        arg1 = api.m3.Q.a(o0, o1);
        ((api.m3.s) arg1).c();
        return;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.c) self).j;
        o1 = api.L2.c$e.$allocate();
        ((api.L2.c$e) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** l()Lg5/l; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L2.c) self).h;
        return o0;
    }

    /** m(Lp1/a;)Ljava/lang/String; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "filter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.p1.a) arg1).h();
        return arg1;
    }

    /** o(Lp1/a;)Z */
    public static int o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "filter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.L2.c) self).j;
        o1 = api.L2.c$f.$allocate();
        ((api.L2.c$f) o1).$init(self, arg1);
        arg1 = api.m3.Q.a(o0, o1);
        arg1 = ((api.m3.s) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.M5.c) self).$parent$onCleared();
        o0 = ((api.L2.c) self).f;
        o1 = ((api.L2.c) self).k;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        o0 = ((api.L2.c) self).g;
        o1 = ((api.L2.c) self).n();
        o1 = api.android.net.Uri.parse(o1);
        ((api.l4.c) o0).l(o1);
        return;
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.c) self).j;
        o1 = api.L2.c$h.$allocate();
        ((api.L2.c$h) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** t(Ljava/lang/String;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.L2.c) self).j;
        o1 = api.L2.c$i.$allocate();
        ((api.L2.c$i) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** u(Lo1/b;)LD/c; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.L2.c) self).j;
        o1 = api.L2.c$j.$allocate();
        ((api.L2.c$j) o1).$init(self, arg1);
        arg1 = api.m3.Q.a(o0, o1);
        arg1 = ((api.m3.s) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.D.c.class);
        return arg1;
    }

    /** v(Z)V */
    public static void v(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.c) self).j;
        o1 = api.L2.c$k.$allocate();
        ((api.L2.c$k) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.c) self).j;
        o1 = api.L2.c$l.$allocate();
        ((api.L2.c$l) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** x(Lo1/b;Z)V */
    public static void x(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.L2.c) self).j;
        o1 = api.L2.c$m.$allocate();
        ((api.L2.c$m) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** y(Z)V */
    public static void y(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.c) self).j;
        o1 = api.L2.c$n.$allocate();
        ((api.L2.c$n) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
