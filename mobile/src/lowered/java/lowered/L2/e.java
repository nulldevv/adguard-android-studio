package lowered.L2;

/** L2.e */
public final class e {
    /** Ly/c; */
    public Object a;
    /** LH3/d; */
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
    /** Ljava/util/List; */
    public Object k;
    /** Ljava/util/ArrayList; */
    public Object l;

    /** <init>(Ly/c;LH3/d;LY0/c;Lw3/f;LI0/d;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "dnsServersManager";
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
        ((api.L2.e) self).a = arg1;
        ((api.L2.e) self).b = arg2;
        ((api.L2.e) self).c = arg3;
        ((api.L2.e) self).d = arg4;
        ((api.L2.e) self).e = arg5;
        ((api.L2.e) self).f = arg6;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.L2.e) self).g = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.L2.e) self).h = arg1;
        arg1 = "dns-provider-details-view-model";
        arg1 = ((api.m3.N) arg7).b(arg1);
        ((api.L2.e) self).i = arg1;
        iA1 = 10001;
        arg1 = api.java.lang.Integer.valueOf(iA1);
        iA2 = 10005;
        arg2 = api.java.lang.Integer.valueOf(iA2);
        iA3 = 10028;
        arg3 = api.java.lang.Integer.valueOf(iA3);
        arg1 = new api.java.lang.Integer[] {(api.java.lang.Integer) arg1, (api.java.lang.Integer) arg2, (api.java.lang.Integer) arg3};
        arg1 = api.f7.q.p(arg1);
        ((api.L2.e) self).k = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.L2.e) self).l = arg1;
        arg7 = api.L2.e$a.$allocate();
        ((api.L2.e$a) arg7).$init(self);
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

    /** a(LL2/e;)Ly/c; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.L2.e) arg1).a;
        return arg1;
    }

    /** b(LL2/e;)LI0/d; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.L2.e) arg1).e;
        return arg1;
    }

    /** c(LL2/e;)Ljava/lang/Integer; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.L2.e) arg1).j;
        return arg1;
    }

    /** d(LL2/e;Lw3/e;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.L2.e) arg1).j(arg2);
        return;
    }

    /** e(LL2/e;ILw3/c;)V */
    public static void e(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.L2.e) arg1).l(arg2, arg3);
        return;
    }

    /** f(LL2/e;Ljava/lang/Integer;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.L2.e) arg1).j = arg2;
        return;
    }

    /** j(Lw3/e;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.e) self).i;
        o1 = api.L2.e$d.$allocate();
        ((api.L2.e$d) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.e) self).h;
        ((api.C5.b) o0).d();
        o0 = ((api.L2.e) self).g;
        o1 = ((api.L2.e) self).h;
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }

    /** l(ILw3/c;)V */
    public static void l(Object self, int arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o11 = null, o12 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.L2.e) self).d;
                    i2 = 0;
                    o2 = null;
                    arg2 = api.w3.f$a.a(arg2, i1, i0, o2);
                case 2:
                    i2 = (arg2 instanceof api.w3.c$c ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i9 = i1;
                    block = 6; continue;
                case 4:
                    iA2 = (arg2 instanceof api.w3.c$b ? 1 : 0);
                    if (iA2 == 0) { block = 35; continue; }
                case 5:
                    i9 = i0;
                case 6:
                    arg2 = ((api.L2.e) self).a;
                    o3 = ((api.y.c) arg2).q4(arg1);
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    ((api.L2.e) self).k();
                    return;
                case 8:
                    oA1 = ((api.L2.e) self).b;
                    arg2 = ((api.H3.d) oA1).j();
                    o4 = ((api.H3.d) oA1).l(o3, arg2);
                    if (o4 != null) { block = 10; continue; }
                case 9:
                    ((api.L2.e) self).k();
                    return;
                case 10:
                    oA1 = ((api.L2.e) self).a;
                    iA2 = ((api.I3.b) o4).a();
                    o5 = ((api.y.c) oA1).P5(iA2);
                    oA1 = ((api.L2.e) self).e;
                    o11 = ((api.I0.d) oA1).h5();
                    if (o11 == null) { block = 15; continue; }
                case 11:
                    oA1 = ((api.I0.c) o11).h();
                    if (oA1 == null) { block = 15; continue; }
                case 12:
                    arg1 = ((api.I0.c$a) oA1).e();
                    if (arg1 != i0) { block = 15; continue; }
                case 13:
                    oA1 = ((api.L2.e) self).e;
                    arg1 = ((api.I0.d) oA1).f0();
                    if (arg1 == 0) { block = 15; continue; }
                case 14:
                    i10 = i0;
                    block = 16; continue;
                case 15:
                    i10 = i1;
                case 16:
                    oA1 = ((api.L2.e) self).c;
                    oA1 = ((api.Y0.c) oA1).w3();
                    arg2 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (oA1 != arg2) { block = 18; continue; }
                case 17:
                    i8 = i0;
                    block = 19; continue;
                case 18:
                    i8 = i1;
                case 19:
                    oA1 = ((api.L2.e) self).a;
                    i7 = ((api.y.c) oA1).d2();
                    oA1 = ((api.L2.e) self).a;
                    oA1 = ((api.y.c) oA1).D7();
                    if (oA1 == null) { block = 27; continue; }
                case 20:
                    arg2 = ((api.I3.a) o3).g();
                    i2 = (arg2 instanceof api.java.util.Collection ? 1 : 0);
                    if (i2 == 0) { block = 23; continue; }
                case 21:
                    i2 = ((api.java.util.Collection) arg2).isEmpty();
                    if (i2 == 0) { block = 23; continue; }
                case 22:
                    block = 27; continue;
                case 23:
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 24:
                    i2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i2 == 0) { block = 27; continue; }
                case 25:
                    o2 = ((api.java.util.Iterator) arg2).next();
                    o2 = bridge.Runtime.cast(o2, api.I3.e.class);
                    i2 = ((api.I3.b) o2).a();
                    i6 = ((api.I3.b) oA1).a();
                    if (i2 != i6) { block = 24; continue; }
                case 26:
                    i6 = i0;
                    block = 28; continue;
                case 27:
                    i6 = i1;
                case 28:
                    if (i10 != 0) { block = 33; continue; }
                case 29:
                    if (i8 != 0) { block = 33; continue; }
                case 30:
                    if (i9 != 0) { block = 33; continue; }
                case 31:
                    if (i7 == 0) { block = 33; continue; }
                case 32:
                    block = 34; continue;
                case 33:
                    i0 = i1;
                case 34:
                    o12 = api.X4.b.j(i0);
                    oA1 = api.L2.e$b.$allocate();
                    o2 = oA1;
                    ((api.L2.e$b) o2).$init(o3, o4, o5, i6, i7, i8, i9, i10, o11, o12);
                    arg2 = ((api.L2.e) self).h;
                    ((api.C5.b) arg2).e(oA1);
                    oA1 = ((api.L2.e) self).g;
                    arg2 = ((api.L2.e) self).h;
                    ((api.androidx.lifecycle.MutableLiveData) oA1).postValue(arg2);
                    return;
                case 35:
                    oA1 = api.e7.l.$allocate();
                    ((api.e7.l) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** m(LL2/e;ILw3/c;ILjava/lang/Object;)V */
    public static void m(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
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
                    ((api.L2.e) arg1).l(arg2, arg3);
                    return;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.e) self).i;
        o1 = api.L2.e$c.$allocate();
        ((api.L2.e$c) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** h()Lg5/l; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L2.e) self).g;
        return o0;
    }

    /** i(I)Z */
    public static int i(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.L2.e) self).k;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        arg1 = ((api.java.util.List) o0).contains(oA1);
        return arg1;
    }

    /** n(LI3/b;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "dnsServer";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.L2.e) self).i;
        o1 = api.L2.e$e.$allocate();
        ((api.L2.e$e) o1).$init(self, arg1);
        arg1 = api.m3.Q.a(o0, o1);
        ((api.m3.s) arg1).c();
        return;
    }

    /** o(I)V */
    public static void o(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.e) self).i;
        o1 = api.L2.e$f.$allocate();
        ((api.L2.e$f) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.L2.e) self).f;
        o1 = ((api.L2.e) self).l;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** p(ILI3/b;Z)V */
    public static void p(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = "dnsServer";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.L2.e) self).i;
        o1 = api.L2.e$g.$allocate();
        ((api.L2.e$g) o1).$init(self, arg1, arg2, arg3);
        oA1 = api.m3.Q.a(o0, o1);
        ((api.m3.s) oA1).c();
        return;
    }

    /** q(I)V */
    public static void q(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.e) self).i;
        o1 = api.L2.e$h.$allocate();
        ((api.L2.e$h) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
