package lowered.o2;

/** o2.a0 */
public final class a0 {
    /** Ly/c; */
    public Object e;
    /** LY0/c; */
    public Object i;
    /** Ll1/a; */
    public Object j;
    /** Lw3/f; */
    public Object k;
    /** LZ0/a; */
    public Object l;
    /** LQ0/a; */
    public Object m;
    /** Lo/a; */
    public Object n;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object o;
    /** LJ/i; */
    public Object p;
    /** LI0/d; */
    public Object q;
    /** Lj1/c; */
    public Object r;
    /** Lx/a; */
    public Object s;
    /** LD1/h; */
    public Object t;
    /** Lm3/N; */
    public Object u;
    /** Ljava/util/Set; */
    public Object v;

    /** <init>(Ly/c;LY0/c;Ll1/a;Lw3/f;LZ0/a;LQ0/a;Lo/a;Lcom/adguard/android/management/filtering/a;LJ/i;LI0/d;Lj1/c;Lx/a;LD1/h;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14) throws Throwable {
        Object o0 = null;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "vpnSettingsManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "samsungPayManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "processManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "androidPermissionManager";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.p.g(arg10, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.p.g(arg11, o0);
        o0 = "distributionManager";
        api.kotlin.jvm.internal.p.g(arg12, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg13, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg14, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.a0) self).e = arg1;
        ((api.o2.a0) self).i = arg2;
        ((api.o2.a0) self).j = arg3;
        ((api.o2.a0) self).k = arg4;
        ((api.o2.a0) self).l = arg5;
        ((api.o2.a0) self).m = arg6;
        ((api.o2.a0) self).n = arg7;
        ((api.o2.a0) self).o = arg8;
        ((api.o2.a0) self).p = arg9;
        ((api.o2.a0) self).q = arg10;
        ((api.o2.a0) self).r = arg11;
        ((api.o2.a0) self).s = arg12;
        ((api.o2.a0) self).t = arg13;
        ((api.o2.a0) self).u = arg14;
        arg1 = api.z1.p.DnsEnabled;
        arg2 = api.z1.p.RoutingMode;
        arg1 = new api.z1.p[] {(api.z1.p) arg1, (api.z1.p) arg2};
        arg1 = api.f7.V.i(arg1);
        ((api.o2.a0) self).v = arg1;
        return;
    }

    /** A(Lo2/a0;Lo2/z0;Landroid/content/Context;LY0/c;)Lo2/O$a; */
    public static Object A(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.o2.a0) arg1).a0(arg2, arg3, arg4);
        return arg1;
    }

    /** B(Lo2/a0;Lcom/adguard/android/storage/RoutingMode;)Lo2/F0; */
    public static Object B(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o2.a0) arg1).b0(arg2);
        return arg1;
    }

    /** O(Lo2/a0;Lo2/K0;Lo2/v0;Lo2/O$b;Lt7/o;Lt7/a;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;ILjava/lang/Object;)Lo2/y0; */
    public static Object O(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, int arg11, Object arg12) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg11;
                    i1 = i0 & 32;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o9 = o2;
                    block = 3; continue;
                case 2:
                    o9 = arg7;
                case 3:
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o10 = o2;
                    block = 6; continue;
                case 5:
                    o10 = arg8;
                case 6:
                    i1 = i0 & 128;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = api.f7.V.d();
                    o11 = o1;
                    block = 9; continue;
                case 8:
                    o11 = arg9;
                case 9:
                    i0 = i0 & 256;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = api.f7.V.d();
                    o12 = o0;
                    block = 12; continue;
                case 11:
                    o12 = arg10;
                case 12:
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    o8 = arg6;
                    o0 = ((api.o2.a0) o3).N(o4, o5, o6, o7, o8, o9, o10, o11, o12);
                    return o0;
            }
        }
    }

    /** Q(Lo2/a0;Lo2/K0;Lo2/v0;Lo2/t0;Lo2/p0;Ljava/lang/Integer;ILjava/lang/Object;)Lo2/y0; */
    public static Object Q(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, iA4 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg7 & 8;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    o5 = o0;
                    block = 3; continue;
                case 2:
                    o5 = arg5;
                case 3:
                    iA4 = arg7 & 16;
                    if (iA4 == 0) { block = 5; continue; }
                case 4:
                    o6 = o0;
                    block = 6; continue;
                case 5:
                    o6 = arg6;
                case 6:
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    arg1 = ((api.o2.a0) o1).P(o2, o3, o4, o5, o6);
                    return arg1;
            }
        }
    }

    /** S(Lo2/a0;Lo2/K0;Lo2/v0;Lo2/t0$g;Lo2/p0;Ljava/lang/Integer;ILjava/lang/Object;)Lo2/y0; */
    public static Object S(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, iA4 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg7 & 8;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    o5 = o0;
                    block = 3; continue;
                case 2:
                    o5 = arg5;
                case 3:
                    iA4 = arg7 & 16;
                    if (iA4 == 0) { block = 5; continue; }
                case 4:
                    o6 = o0;
                    block = 6; continue;
                case 5:
                    o6 = arg6;
                case 6:
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    arg1 = ((api.o2.a0) o1).R(o2, o3, o4, o5, o6);
                    return arg1;
            }
        }
    }

    /** U(Lo2/a0;Lo2/K0;Lo2/v0;Lo2/t0;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Ljava/util/Set;Ljava/util/Set;ILjava/lang/Object;)Lo2/y0; */
    public static Object U(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, int arg10, Object arg11) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg10;
                    i1 = i0 & 16;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o8 = o2;
                    block = 3; continue;
                case 2:
                    o8 = arg6;
                case 3:
                    i1 = i0 & 32;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o9 = o2;
                    block = 6; continue;
                case 5:
                    o9 = arg7;
                case 6:
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = api.f7.V.d();
                    o10 = o1;
                    block = 9; continue;
                case 8:
                    o10 = arg8;
                case 9:
                    i0 = i0 & 128;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = api.f7.V.d();
                    o11 = o0;
                    block = 12; continue;
                case 11:
                    o11 = arg9;
                case 12:
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    o0 = ((api.o2.a0) o3).T(o4, o5, o6, o7, o8, o9, o10, o11);
                    return o0;
            }
        }
    }

    /** c(Lo2/a0;Ljava/lang/String;)Lo2/F0; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o2.a0) arg1).C(arg2);
        return arg1;
    }

    /** d(Lo2/a0;Lcom/adguard/android/storage/RoutingMode;)Lo2/F0; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o2.a0) arg1).D(arg2);
        return arg1;
    }

    /** e(Lo2/a0;Landroid/content/Context;Ly/c;LY0/c;Lw3/f;Lt7/a;)Lo2/O$a; */
    public static Object e(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = ((api.o2.a0) arg1).F(arg2, arg3, arg4, arg5, arg6);
        return arg1;
    }

    /** f(Lo2/a0;ZLcom/adguard/android/storage/RoutingMode;Z)Lo2/F0; */
    public static Object f(Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        arg1 = ((api.o2.a0) arg1).G(arg2, arg3, arg4);
        return arg1;
    }

    /** g(Lo2/a0;Ljava/util/List;)Ljava/util/List; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o2.a0) arg1).H(arg2);
        return arg1;
    }

    /** h(Lo2/a0;)Lx/a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).s;
        return arg1;
    }

    /** i(Lo2/a0;)Ly/c; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).e;
        return arg1;
    }

    /** j(Lo2/a0;)Lcom/adguard/android/management/filtering/a; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).o;
        return arg1;
    }

    /** k(Lo2/a0;)LJ/i; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).p;
        return arg1;
    }

    /** l(Lo2/a0;)LI0/d; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).q;
        return arg1;
    }

    /** m(Lo2/a0;)Lw3/f; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).k;
        return arg1;
    }

    /** n(Lo2/a0;)LY0/c; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).i;
        return arg1;
    }

    /** o(Lo2/a0;)Lm3/N; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).u;
        return arg1;
    }

    /** p(Lo2/a0;)Lj1/c; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).r;
        return arg1;
    }

    /** q(Lo2/a0;)Ll1/a; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).j;
        return arg1;
    }

    /** r(Lo2/a0;ZZ)Lo2/F0; */
    public static Object r(Object arg1, int arg2, int arg3) throws Throwable {
        arg1 = ((api.o2.a0) arg1).I(arg2, arg3);
        return arg1;
    }

    /** s(Lo2/a0;Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;Ljava/util/List;)Lo2/F0; */
    public static Object s(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.o2.a0) arg1).J(arg2, arg3);
        return arg1;
    }

    /** t(Lo2/a0;Lcom/adguard/android/storage/DnsFallbackUpstreamsType;Ljava/util/List;)Lo2/F0; */
    public static Object t(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.o2.a0) arg1).K(arg2, arg3);
        return arg1;
    }

    /** u(Lo2/a0;Lcom/adguard/android/storage/FilterSecureDnsType;)Lo2/F0; */
    public static Object u(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o2.a0) arg1).L(arg2);
        return arg1;
    }

    /** v(Lo2/a0;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)Lo2/F0; */
    public static Object v(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o2.a0) arg1).M(arg2);
        return arg1;
    }

    /** w(Lo2/a0;Landroid/content/Context;LY0/c;)Lo2/O$a; */
    public static Object w(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.o2.a0) arg1).V(arg2, arg3);
        return arg1;
    }

    /** x(Lo2/a0;Lcom/adguard/android/storage/RoutingMode;)Lo2/F0; */
    public static Object x(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o2.a0) arg1).W(arg2);
        return arg1;
    }

    /** y(Lo2/a0;ZLcom/adguard/android/storage/RoutingMode;Z)Lo2/F0; */
    public static Object y(Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        arg1 = ((api.o2.a0) arg1).Y(arg2, arg3, arg4);
        return arg1;
    }

    /** z(Lo2/a0;ILo2/F0;)Lo2/F0; */
    public static Object z(Object arg1, int arg2, Object arg3) throws Throwable {
        arg1 = ((api.o2.a0) arg1).Z(arg2, arg3);
        return arg1;
    }

    /** C(Ljava/lang/String;)Lo2/F0; */
    public static Object C(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.o2.F0$f.$allocate();
        ((api.o2.F0$f) o0).$init(arg1, arg1);
        return o0;
    }

    /** D(Lcom/adguard/android/storage/RoutingMode;)Lo2/F0; */
    public static Object D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o2.a0$a.e;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (iA1 == i0) { block = 7; continue; }
                case 1:
                    if (iA1 == i1) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.o2.F0$g.$allocate();
                    i0 = api.e.l.Vp;
                    ((api.o2.F0$g) arg1).$init(i0, o2, i1, o2);
                case 6:
                    o2 = arg1;
                    block = 8; continue;
                case 7:
                    arg1 = api.o2.F0$g.$allocate();
                    i0 = api.e.l.Vp;
                    ((api.o2.F0$g) arg1).$init(i0, o2, i1, o2);
                    block = 6; continue;
                case 8:
                    return o2;
            }
        }
    }

    /** E()Ljava/util/List; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null, o47 = null, o48 = null, o49 = null, o50 = null, o51 = null, o52 = null, o53 = null, o54 = null, o55 = null, o56 = null, o57 = null, o58 = null, o59 = null, o60 = null, o61 = null, o62 = null, o63 = null, o64 = null, o65 = null, o66 = null, o67 = null, o68 = null, o69 = null, o70 = null, o71 = null, o72 = null, o73 = null, o74 = null, o75 = null, o76 = null, o77 = null, o78 = null, o79 = null, o80 = null, o81 = null, o82 = null, o83 = null, o84 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i14 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o12 = self;
                    o13 = api.o2.u0.a;
                    o14 = ((api.o2.u0) o13).j();
                    o15 = ((api.o2.u0) o13).p();
                    o16 = ((api.o2.u0) o13).m();
                    o17 = ((api.o2.u0) o13).n();
                    o11 = api.o2.a0$e.$allocate();
                    ((api.o2.a0$e) o11).$init(o12);
                    o2 = api.o2.a0$l.$allocate();
                    ((api.o2.a0$l) o2).$init(o12);
                    o10 = api.o2.a0$h.$allocate();
                    ((api.o2.a0$h) o10).$init(o12);
                    o9 = api.o2.a0$g.$allocate();
                    ((api.o2.a0$g) o9).$init(o12);
                    o3 = api.o2.a0$k.$allocate();
                    ((api.o2.a0$k) o3).$init(o12);
                    o8 = api.o2.a0$d.$allocate();
                    ((api.o2.a0$d) o8).$init(o12);
                    o7 = api.o2.a0$b.$allocate();
                    ((api.o2.a0$b) o7).$init(o12);
                    o6 = api.o2.a0$j.$allocate();
                    ((api.o2.a0$j) o6).$init(o12);
                    o5 = api.o2.a0$c.$allocate();
                    ((api.o2.a0$c) o5).$init(o12);
                    o4 = api.o2.a0$q1.$allocate();
                    ((api.o2.a0$q1) o4).$init(o12);
                    o0 = api.o2.A0$d.$allocate();
                    o1 = api.o2.K0.NetworkRoutingMode;
                    ((api.o2.A0$d) o0).$init(o1);
                    o29 = api.f7.V.c(o0);
                    o0 = api.o2.A0$d.$allocate();
                    o1 = api.o2.K0.HttpsFilteringEnabled;
                    ((api.o2.A0$d) o0).$init(o1);
                    o1 = api.o2.A0$d.$allocate();
                    o18 = o4;
                    o4 = api.o2.K0.NetworkHttpsFiltering;
                    ((api.o2.A0$d) o1).$init(o4);
                    o0 = new api.o2.A0$d[] {(api.o2.A0$d) o0, (api.o2.A0$d) o1};
                    o30 = api.f7.V.i(o0);
                    o4 = api.o2.a0$f.$allocate();
                    ((api.o2.a0$f) o4).$init(o12);
                    o1 = api.o2.a0$i.$allocate();
                    ((api.o2.a0$i) o1).$init(o12);
                    o19 = api.o2.K0.LowLevelDnsUseSystemDnsResolver;
                    o0 = api.o2.a0$F.$allocate();
                    ((api.o2.a0$F) o0).$init(o12);
                    o20 = o1;
                    o1 = api.o2.a0$Q.$allocate();
                    ((api.o2.a0$Q) o1).$init(o12);
                    o21 = api.o2.M0.b(o0, o1);
                    o22 = api.o2.p0.$allocate();
                    o0 = ((api.o2.a0) o12).v;
                    o1 = api.z1.p.DnsUseSystemDnsResolverForAutomaticDns;
                    o23 = api.f7.V.m(o0, o1);
                    i24 = 153;
                    i25 = 0;
                    o25 = null;
                    i1 = 0;
                    o1 = null;
                    i26 = 0;
                    o26 = null;
                    i27 = 0;
                    o27 = null;
                    i28 = 0;
                    o28 = null;
                    o0 = o22;
                    o31 = o20;
                    o32 = o18;
                    o18 = o4;
                    o4 = o26;
                    o33 = o5;
                    o5 = o27;
                    o34 = o6;
                    o6 = o29;
                    o35 = o7;
                    o7 = o23;
                    o20 = o8;
                    o8 = o28;
                    o36 = o9;
                    i9 = i24;
                    o37 = o10;
                    o10 = o25;
                    ((api.o2.p0) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o1 = o19;
                    o2 = o14;
                    o3 = o21;
                    o4 = o22;
                    o38 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelDnsFallbackUpstreams;
                    o3 = api.o2.t0$d.$allocate();
                    o0 = api.o2.B0.$allocate();
                    i2 = api.e.f.a5;
                    i10 = 0;
                    o10 = null;
                    i9 = 2;
                    ((api.o2.B0) o0).$init(i2, o10, i9, o10);
                    ((api.o2.t0$d) o3).$init(o0);
                    o4 = api.o2.a0$b0.$allocate();
                    ((api.o2.a0$b0) o4).$init(o12);
                    o0 = ((api.o2.a0) o12).v;
                    o2 = api.z1.p.DnsFallbackUpstreamsType;
                    o0 = api.f7.V.m(o0, o2);
                    o2 = api.z1.p.DnsFallbackUpstreams;
                    o8 = api.f7.V.m(o0, o2);
                    i19 = 16;
                    i21 = 0;
                    o21 = null;
                    o0 = self;
                    o2 = o14;
                    o6 = o11;
                    o7 = o29;
                    i9 = i19;
                    o69 = o15;
                    o15 = o10;
                    o10 = o21;
                    o39 = api.o2.a0.U(o0, o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    o1 = api.o2.K0.LowLevelDnsFallbackDomains;
                    o10 = api.o2.O.a;
                    i0 = api.e.l.bn;
                    i2 = api.e.l.QE;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = api.o2.a0$m0.$allocate();
                    ((api.o2.a0$m0) o3).$init(o12);
                    o3 = ((api.o2.O) o10).h(i0, o2, o3);
                    o9 = ((api.o2.a0) o12).v;
                    o4 = api.o2.a0$x0.$allocate();
                    ((api.o2.a0$x0) o4).$init(o12);
                    o5 = api.o2.a0$I0.$allocate();
                    ((api.o2.a0$I0) o5).$init(o12);
                    i19 = 32;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    o2 = o14;
                    o7 = o11;
                    o8 = o29;
                    o83 = o10;
                    i10 = i19;
                    o19 = o11;
                    o11 = o21;
                    o40 = api.o2.a0.O(o0, o1, o2, o3, o4, o5, o6, o7, o8, o9, i10, o11);
                    o11 = api.o2.K0.LowLevelDnsDetectSearchDomains;
                    o0 = api.o2.a0$T0.$allocate();
                    ((api.o2.a0$T0) o0).$init(o12);
                    o1 = api.o2.a0$e1.$allocate();
                    ((api.o2.a0$e1) o1).$init(o12);
                    o21 = api.o2.M0.b(o0, o1);
                    o22 = api.o2.p0.$allocate();
                    o0 = ((api.o2.a0) o12).v;
                    o1 = api.z1.p.DnsDetectSearchDomains;
                    o7 = api.f7.V.m(o0, o1);
                    i9 = 153;
                    i10 = 0;
                    o10 = null;
                    i1 = 0;
                    o1 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = o22;
                    o2 = o19;
                    o3 = o20;
                    o6 = o29;
                    ((api.o2.p0) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    o1 = o11;
                    o2 = o14;
                    o3 = o21;
                    o4 = o22;
                    o41 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelDnsBootstrapUpstreams;
                    o3 = api.o2.t0$d.$allocate();
                    o0 = api.o2.B0.$allocate();
                    i2 = api.e.f.Z4;
                    i11 = 2;
                    ((api.o2.B0) o0).$init(i2, o15, i11, o15);
                    ((api.o2.t0$d) o3).$init(o0);
                    o4 = api.o2.a0$p1.$allocate();
                    ((api.o2.a0$p1) o4).$init(o12);
                    o0 = ((api.o2.a0) o12).v;
                    o2 = api.z1.p.DnsBootstrapUpstreamsType;
                    o0 = api.f7.V.m(o0, o2);
                    o2 = api.z1.p.DnsBootstrapUpstreams;
                    o8 = api.f7.V.m(o0, o2);
                    i9 = 16;
                    o0 = self;
                    o2 = o14;
                    o6 = o19;
                    o7 = o29;
                    o42 = api.o2.a0.U(o0, o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    o1 = api.o2.K0.LowLevelDnsAdBlockRulesBlockingMode;
                    o3 = api.o2.t0$d.$allocate();
                    o0 = api.o2.B0.$allocate();
                    i2 = api.e.f.Y4;
                    o4 = api.o2.a0$v.e;
                    ((api.o2.B0) o0).$init(i2, o4);
                    ((api.o2.t0$d) o3).$init(o0);
                    o4 = api.o2.a0$w.$allocate();
                    ((api.o2.a0$w) o4).$init(o12);
                    o0 = ((api.o2.a0) o12).v;
                    o2 = api.z1.p.DnsAdBlockingRulesBlockingType;
                    o8 = api.f7.V.m(o0, o2);
                    o0 = self;
                    o2 = o14;
                    o43 = api.o2.a0.U(o0, o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    o1 = api.o2.K0.LowLevelDnsHostsRulesBlockingMode;
                    o3 = api.o2.t0$d.$allocate();
                    o0 = api.o2.B0.$allocate();
                    i2 = api.e.f.Y4;
                    o4 = api.o2.a0$x.e;
                    ((api.o2.B0) o0).$init(i2, o4);
                    ((api.o2.t0$d) o3).$init(o0);
                    o4 = api.o2.a0$y.$allocate();
                    ((api.o2.a0$y) o4).$init(o12);
                    o0 = ((api.o2.a0) o12).v;
                    o2 = api.z1.p.DnsHostsRulesBlockingType;
                    o8 = api.f7.V.m(o0, o2);
                    o0 = self;
                    o2 = o14;
                    o44 = api.o2.a0.U(o0, o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    o1 = api.o2.K0.LowLevelDnsRequestTimeout;
                    i0 = api.e.l.nn;
                    i2 = api.e.l.jo;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = api.o2.a0$z.$allocate();
                    ((api.o2.a0$z) o3).$init(o12);
                    o10 = o83;
                    o3 = ((api.o2.O) o10).i(i0, o2, o3);
                    o0 = ((api.o2.a0) o12).v;
                    o2 = api.z1.p.DnsRequestTimeout;
                    o9 = api.f7.V.m(o0, o2);
                    o4 = api.o2.a0$A.$allocate();
                    ((api.o2.a0$A) o4).$init(o12);
                    o5 = api.o2.a0$B.$allocate();
                    ((api.o2.a0$B) o5).$init(o12);
                    o6 = api.o2.a0$C.$allocate();
                    ((api.o2.a0$C) o6).$init(o12);
                    o0 = self;
                    o2 = o14;
                    o7 = o19;
                    o8 = o29;
                    o45 = ((api.o2.a0) o0).N(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    o1 = api.o2.K0.LowLevelDnsBlockedResponseTtl;
                    i3 = api.e.l.pn;
                    o5 = api.o2.a0$D.$allocate();
                    ((api.o2.a0$D) o5).$init(o12);
                    i6 = 2;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = o10;
                    o3 = api.o2.O.j(o2, i3, o4, o5, i6, o7);
                    o0 = ((api.o2.a0) o12).v;
                    o2 = api.z1.p.DnsBlockedResponseTtlSecs;
                    o9 = api.f7.V.m(o0, o2);
                    o4 = api.o2.a0$E.$allocate();
                    ((api.o2.a0$E) o4).$init(o12);
                    o5 = api.o2.a0$G.$allocate();
                    ((api.o2.a0$G) o5).$init(o12);
                    o6 = api.o2.a0$H.$allocate();
                    ((api.o2.a0$H) o6).$init(o12);
                    o0 = self;
                    o2 = o14;
                    o7 = o19;
                    o46 = ((api.o2.a0) o0).N(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    o1 = api.o2.K0.LowLevelDnsCacheSize;
                    i3 = api.e.l.Ym;
                    o5 = api.o2.a0$I.$allocate();
                    ((api.o2.a0$I) o5).$init(o12);
                    i6 = 2;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = o10;
                    o3 = api.o2.O.j(o2, i3, o4, o5, i6, o7);
                    o0 = ((api.o2.a0) o12).v;
                    o2 = api.z1.p.DnsCacheSize;
                    o9 = api.f7.V.m(o0, o2);
                    o4 = api.o2.a0$J.$allocate();
                    ((api.o2.a0$J) o4).$init(o12);
                    o5 = api.o2.a0$K.$allocate();
                    ((api.o2.a0$K) o5).$init(o12);
                    o6 = api.o2.a0$L.$allocate();
                    ((api.o2.a0$L) o6).$init(o12);
                    o0 = self;
                    o2 = o14;
                    o7 = o19;
                    o47 = ((api.o2.a0) o0).N(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    o21 = api.o2.K0.LowLevelDnsBlockEch;
                    o0 = api.o2.a0$M.$allocate();
                    ((api.o2.a0$M) o0).$init(o12);
                    o1 = api.o2.a0$N.$allocate();
                    ((api.o2.a0$N) o1).$init(o12);
                    o22 = api.o2.M0.b(o0, o1);
                    o23 = api.o2.p0.$allocate();
                    o0 = ((api.o2.a0) o12).v;
                    o1 = api.z1.p.DnsBlockEch;
                    o7 = api.f7.V.m(o0, o1);
                    i9 = 145;
                    i24 = 0;
                    o24 = null;
                    i1 = 0;
                    o1 = null;
                    i5 = 0;
                    o5 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = o23;
                    o2 = o19;
                    o3 = o20;
                    o4 = o18;
                    o6 = o29;
                    o84 = o10;
                    o10 = o24;
                    ((api.o2.p0) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    o1 = o21;
                    o2 = o14;
                    o3 = o22;
                    o4 = o23;
                    o48 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o21 = api.o2.K0.LowLevelDnsTryHttp3ForDoH;
                    o0 = api.o2.a0$O.$allocate();
                    ((api.o2.a0$O) o0).$init(o12);
                    o1 = api.o2.a0$P.$allocate();
                    ((api.o2.a0$P) o1).$init(o12);
                    o22 = api.o2.M0.b(o0, o1);
                    o23 = api.o2.p0.$allocate();
                    o0 = ((api.o2.a0) o12).v;
                    o1 = api.z1.p.TryHttp3ForDoH;
                    o7 = api.f7.V.m(o0, o1);
                    i10 = 0;
                    o10 = null;
                    i1 = 0;
                    o1 = null;
                    o0 = o23;
                    o2 = o19;
                    o3 = o20;
                    o4 = o18;
                    o6 = o29;
                    ((api.o2.p0) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    o1 = o21;
                    o2 = o14;
                    o3 = o22;
                    o4 = o23;
                    o49 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o21 = api.o2.K0.LowLevelDnsServfailOnUpstreamsFailure;
                    o0 = api.o2.a0$R.$allocate();
                    ((api.o2.a0$R) o0).$init(o12);
                    o1 = api.o2.a0$S.$allocate();
                    ((api.o2.a0$S) o1).$init(o12);
                    o22 = api.o2.M0.b(o0, o1);
                    o23 = api.o2.p0.$allocate();
                    o0 = ((api.o2.a0) o12).v;
                    o1 = api.z1.p.EnableServfailOnUpstreamsFailure;
                    o7 = api.f7.V.m(o0, o1);
                    i1 = 0;
                    o1 = null;
                    o0 = o23;
                    o2 = o19;
                    o3 = o20;
                    o4 = o18;
                    o6 = o29;
                    ((api.o2.p0) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    o1 = o21;
                    o2 = o14;
                    o3 = o22;
                    o4 = o23;
                    o50 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o21 = api.o2.K0.LowLevelDnsFallbackForNonFallbackDomains;
                    o0 = api.o2.a0$T.$allocate();
                    ((api.o2.a0$T) o0).$init(o12);
                    o1 = api.o2.a0$U.$allocate();
                    ((api.o2.a0$U) o1).$init(o12);
                    o22 = api.o2.M0.b(o0, o1);
                    o23 = api.o2.p0.$allocate();
                    o0 = ((api.o2.a0) o12).v;
                    o1 = api.z1.p.EnableFallbackForNonFallbackDomains;
                    o7 = api.f7.V.m(o0, o1);
                    i1 = 0;
                    o1 = null;
                    o0 = o23;
                    o2 = o19;
                    o3 = o20;
                    o4 = o18;
                    o6 = o29;
                    ((api.o2.p0) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    o1 = o21;
                    o2 = o14;
                    o3 = o22;
                    o4 = o23;
                    o51 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o21 = api.o2.K0.LowLevelDnsUpstreamsValidation;
                    o0 = api.o2.a0$V.$allocate();
                    ((api.o2.a0$V) o0).$init(o12);
                    o1 = api.o2.a0$W.$allocate();
                    ((api.o2.a0$W) o1).$init(o12);
                    o22 = api.o2.M0.b(o0, o1);
                    o23 = api.o2.p0.$allocate();
                    o0 = ((api.o2.a0) o12).v;
                    o1 = api.z1.p.EnableUpstreamsValidation;
                    o7 = api.f7.V.m(o0, o1);
                    i1 = 0;
                    o1 = null;
                    o0 = o23;
                    o2 = o19;
                    o3 = o20;
                    o4 = o18;
                    o6 = o29;
                    ((api.o2.p0) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    o1 = o21;
                    o2 = o14;
                    o3 = o22;
                    o4 = o23;
                    o52 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelDnsFilterSecureDns;
                    o0 = api.o2.B0.$allocate();
                    i2 = api.e.f.d5;
                    ((api.o2.B0) o0).$init(i2, o15, i11, o15);
                    o2 = api.o2.a0$X.$allocate();
                    ((api.o2.a0$X) o2).$init(o12);
                    o3 = api.o2.a0$Y.$allocate();
                    ((api.o2.a0$Y) o3).$init(o12);
                    o3 = api.o2.M0.a(o0, o2, o3);
                    o4 = api.o2.a0$Z.$allocate();
                    ((api.o2.a0$Z) o4).$init(o12);
                    o0 = ((api.o2.a0) o12).v;
                    o2 = api.z1.p.FilterSecureDnsEnabled;
                    o0 = api.f7.V.m(o0, o2);
                    o2 = api.z1.p.FilterSecureDnsType;
                    o8 = api.f7.V.m(o0, o2);
                    o0 = self;
                    o2 = o14;
                    o5 = o20;
                    o6 = o19;
                    o7 = o29;
                    o53 = ((api.o2.a0) o0).T(o1, o2, o3, o4, o5, o6, o7, o8);
                    o21 = api.o2.K0.LowLevelDnsPostQuantumCryptography;
                    o0 = api.o2.a0$a0.$allocate();
                    ((api.o2.a0$a0) o0).$init(o12);
                    o1 = api.o2.a0$c0.$allocate();
                    ((api.o2.a0$c0) o1).$init(o12);
                    o22 = api.o2.M0.b(o0, o1);
                    o23 = api.o2.p0.$allocate();
                    o0 = ((api.o2.a0) o12).v;
                    o1 = api.z1.p.PostQuantumCryptographyEnabled;
                    o7 = api.f7.V.m(o0, o1);
                    i1 = 0;
                    o1 = null;
                    i5 = 0;
                    o5 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = o23;
                    o2 = o19;
                    o3 = o20;
                    o4 = o18;
                    o6 = o29;
                    ((api.o2.p0) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    o1 = o21;
                    o2 = o14;
                    o3 = o22;
                    o4 = o23;
                    o54 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelFilteringHarCapture;
                    o2 = ((api.o2.u0) o13).k();
                    o0 = api.o2.a0$d0.$allocate();
                    ((api.o2.a0$d0) o0).$init(o12);
                    o3 = api.o2.a0$e0.$allocate();
                    ((api.o2.a0$e0) o3).$init(o12);
                    o3 = api.o2.M0.b(o0, o3);
                    o4 = api.o2.p0.$allocate();
                    o0 = api.z1.p.WriteHAR;
                    o25 = api.f7.V.c(o0);
                    i27 = 191;
                    i19 = 0;
                    o19 = null;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    i22 = 0;
                    o22 = null;
                    i23 = 0;
                    o23 = null;
                    o18 = o4;
                    ((api.o2.p0) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    i0 = api.e.l.jp;
                    o5 = api.java.lang.Integer.valueOf(i0);
                    o0 = self;
                    o55 = ((api.o2.a0) o0).R(o1, o2, o3, o4, o5);
                    o1 = api.o2.K0.LowLevelHttpsEnableEch;
                    o2 = ((api.o2.u0) o13).l();
                    o0 = api.o2.a0$f0.$allocate();
                    ((api.o2.a0$f0) o0).$init(o12);
                    o3 = api.o2.a0$g0.$allocate();
                    ((api.o2.a0$g0) o3).$init(o12);
                    o3 = api.o2.M0.b(o0, o3);
                    o4 = api.o2.p0.$allocate();
                    o8 = api.z1.p.HttpsFilteringEnabled;
                    o0 = api.z1.p.EnableECH;
                    o0 = new api.z1.p[] {(api.z1.p) o8, (api.z1.p) o0};
                    o25 = api.f7.V.i(o0);
                    i27 = 145;
                    o18 = o4;
                    o20 = o37;
                    o21 = o36;
                    o22 = o31;
                    o24 = o30;
                    ((api.o2.p0) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o56 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelHttpsOcspCheck;
                    o2 = ((api.o2.u0) o13).l();
                    o0 = api.o2.a0$h0.$allocate();
                    ((api.o2.a0$h0) o0).$init(o12);
                    o3 = api.o2.a0$i0.$allocate();
                    ((api.o2.a0$i0) o3).$init(o12);
                    o3 = api.o2.M0.b(o0, o3);
                    o4 = api.o2.p0.$allocate();
                    o0 = api.z1.p.EnableOSCP;
                    o0 = new api.z1.p[] {(api.z1.p) o8, (api.z1.p) o0};
                    o25 = api.f7.V.i(o0);
                    o18 = o4;
                    ((api.o2.p0) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    o0 = self;
                    o57 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelHttpsHttp3Filtering;
                    o2 = ((api.o2.u0) o13).l();
                    o0 = api.o2.a0$j0.$allocate();
                    ((api.o2.a0$j0) o0).$init(o12);
                    o3 = api.o2.a0$k0.$allocate();
                    ((api.o2.a0$k0) o3).$init(o12);
                    o3 = api.o2.M0.b(o0, o3);
                    o4 = api.o2.p0.$allocate();
                    o0 = api.z1.p.Http3FilteringEnabled;
                    o0 = new api.z1.p[] {(api.z1.p) o8, (api.z1.p) o0};
                    o25 = api.f7.V.i(o0);
                    o18 = o4;
                    ((api.o2.p0) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    o0 = self;
                    o58 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelProxyFilterDnsRequests;
                    o2 = ((api.o2.u0) o13).o();
                    o0 = api.o2.a0$l0.$allocate();
                    ((api.o2.a0$l0) o0).$init(o12);
                    o3 = api.o2.a0$n0.$allocate();
                    ((api.o2.a0$n0) o3).$init(o12);
                    o3 = api.o2.M0.b(o0, o3);
                    o4 = api.o2.p0.$allocate();
                    o0 = api.z1.p.OutboundProxyAllowToFilterDnsRequests;
                    o25 = api.f7.V.c(o0);
                    i27 = 191;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    i22 = 0;
                    o22 = null;
                    i24 = 0;
                    o24 = null;
                    o18 = o4;
                    ((api.o2.p0) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    o0 = self;
                    o59 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelProtectionPortRanges;
                    o0 = ((api.o2.a0) o12).i;
                    o13 = o84;
                    o3 = ((api.o2.O) o13).k(o0);
                    o4 = api.o2.a0$o0.e;
                    o5 = api.o2.a0$p0.$allocate();
                    ((api.o2.a0$p0) o5).$init(o12);
                    i10 = 480;
                    i14 = 0;
                    o14 = null;
                    i6 = 0;
                    o6 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o0 = self;
                    o2 = o69;
                    o11 = o14;
                    o60 = api.o2.a0.O(o0, o1, o2, o3, o4, o5, o6, o7, o8, o9, i10, o11);
                    o1 = api.o2.K0.LowLevelProtectionRemovedHtmlLog;
                    o0 = api.o2.a0$q0.$allocate();
                    ((api.o2.a0$q0) o0).$init(o12);
                    o2 = api.o2.a0$r0.$allocate();
                    ((api.o2.a0$r0) o2).$init(o12);
                    o3 = api.o2.M0.b(o0, o2);
                    o4 = api.o2.p0.$allocate();
                    o0 = api.z1.p.RemovedHtmlLogEnabled;
                    o25 = api.f7.V.c(o0);
                    o18 = o4;
                    ((api.o2.p0) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    i6 = 16;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o2 = o69;
                    o61 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelProtectionScriptletsDebugging;
                    o0 = api.o2.a0$s0.$allocate();
                    ((api.o2.a0$s0) o0).$init(o12);
                    o2 = api.o2.a0$t0.$allocate();
                    ((api.o2.a0$t0) o2).$init(o12);
                    o3 = api.o2.M0.b(o0, o2);
                    o4 = api.o2.p0.$allocate();
                    o0 = api.z1.p.ScriptletsDebuggingEnabled;
                    o25 = api.f7.V.c(o0);
                    o18 = o4;
                    ((api.o2.p0) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    o0 = self;
                    o2 = o69;
                    o62 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelProtectionExcludedApps;
                    i0 = api.e.l.Zm;
                    i2 = api.e.l.an;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = api.o2.a0$u0.$allocate();
                    ((api.o2.a0$u0) o3).$init(o12);
                    o3 = ((api.o2.O) o13).h(i0, o2, o3);
                    o14 = api.z1.p.RoutingMode;
                    o9 = api.f7.V.c(o14);
                    o4 = api.o2.a0$v0.$allocate();
                    ((api.o2.a0$v0) o4).$init(o12);
                    o5 = api.o2.a0$w0.$allocate();
                    ((api.o2.a0$w0) o5).$init(o12);
                    i10 = 32;
                    i11 = 0;
                    o11 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    o2 = o69;
                    o7 = o34;
                    o8 = o29;
                    o63 = api.o2.a0.O(o0, o1, o2, o3, o4, o5, o6, o7, o8, o9, i10, o11);
                    o1 = api.o2.K0.LowLevelProtectionBypassQuicPackages;
                    i0 = api.e.l.ln;
                    i2 = api.e.l.mn;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = api.o2.a0$y0.$allocate();
                    ((api.o2.a0$y0) o3).$init(o12);
                    o3 = ((api.o2.O) o13).h(i0, o2, o3);
                    o4 = api.o2.a0$z0.e;
                    o5 = api.o2.a0$A0.$allocate();
                    ((api.o2.a0$A0) o5).$init(o12);
                    i10 = 480;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o0 = self;
                    o2 = o69;
                    o64 = api.o2.a0.O(o0, o1, o2, o3, o4, o5, o6, o7, o8, o9, i10, o11);
                    o1 = api.o2.K0.LowLevelProtectionReconfigureAutoProxy;
                    o0 = api.o2.a0$B0.$allocate();
                    ((api.o2.a0$B0) o0).$init(o12);
                    o2 = api.o2.a0$C0.$allocate();
                    ((api.o2.a0$C0) o2).$init(o12);
                    o3 = api.o2.M0.b(o0, o2);
                    o4 = api.o2.p0.$allocate();
                    o0 = api.z1.p.ReconfigureAutoProxyOnNetworkChange;
                    o0 = new api.z1.p[] {(api.z1.p) o14, (api.z1.p) o0};
                    o25 = api.f7.V.i(o0);
                    i27 = 153;
                    o18 = o4;
                    o20 = o33;
                    o21 = o35;
                    o24 = o29;
                    ((api.o2.p0) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    i6 = 16;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o2 = o69;
                    o65 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelProtectionIpv6Filtering;
                    o0 = api.o2.a0$D0.$allocate();
                    ((api.o2.a0$D0) o0).$init(o12);
                    o2 = api.o2.a0$E0.$allocate();
                    ((api.o2.a0$E0) o2).$init(o12);
                    o3 = api.o2.M0.b(o0, o2);
                    o4 = api.o2.p0.$allocate();
                    o0 = api.z1.p.IPv6FilteringEnabled;
                    o25 = api.f7.V.c(o0);
                    i27 = 191;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    i24 = 0;
                    o24 = null;
                    o18 = o4;
                    ((api.o2.p0) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    o0 = self;
                    o2 = o69;
                    o66 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelProtectionExcludedIpv4Routes;
                    i0 = api.e.l.dn;
                    i2 = api.e.l.fn;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = api.o2.a0$F0.$allocate();
                    ((api.o2.a0$F0) o3).$init(o12);
                    o3 = ((api.o2.O) o13).h(i0, o2, o3);
                    o9 = api.f7.V.c(o14);
                    o4 = api.o2.a0$G0.$allocate();
                    ((api.o2.a0$G0) o4).$init(o12);
                    o5 = api.o2.a0$H0.$allocate();
                    ((api.o2.a0$H0) o5).$init(o12);
                    i10 = 32;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    o2 = o69;
                    o7 = o34;
                    o8 = o29;
                    o67 = api.o2.a0.O(o0, o1, o2, o3, o4, o5, o6, o7, o8, o9, i10, o11);
                    o1 = api.o2.K0.LowLevelProtectionExcludedIpv6Routes;
                    i0 = api.e.l.dn;
                    i2 = api.e.l.hn;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = api.o2.a0$J0.$allocate();
                    ((api.o2.a0$J0) o3).$init(o12);
                    o3 = ((api.o2.O) o13).h(i0, o2, o3);
                    o9 = api.f7.V.c(o14);
                    o4 = api.o2.a0$K0.$allocate();
                    ((api.o2.a0$K0) o4).$init(o12);
                    o5 = api.o2.a0$L0.$allocate();
                    ((api.o2.a0$L0) o5).$init(o12);
                    o0 = self;
                    o2 = o69;
                    o68 = api.o2.a0.O(o0, o1, o2, o3, o4, o5, o6, o7, o8, o9, i10, o11);
                    o1 = api.o2.K0.LowLevelProtectionTcpKeepAlive;
                    o0 = api.o2.B0.$allocate();
                    i2 = api.e.f.b5;
                    i3 = 2;
                    ((api.o2.B0) o0).$init(i2, o15, i3, o15);
                    o2 = api.o2.a0$M0.$allocate();
                    ((api.o2.a0$M0) o2).$init(o12);
                    o3 = api.o2.a0$N0.$allocate();
                    ((api.o2.a0$N0) o3).$init(o12);
                    o3 = api.o2.M0.a(o0, o2, o3);
                    o4 = api.o2.p0.$allocate();
                    o0 = api.o2.a0$O0.$allocate();
                    ((api.o2.a0$O0) o0).$init(o12);
                    o2 = api.z1.p.TcpKeepAliveProbes;
                    o5 = api.z1.p.TcpKeepAliveIdleTimeSeconds;
                    o6 = api.z1.p.TcpKeepAliveTimeoutSeconds;
                    o2 = new api.z1.p[] {(api.z1.p) o2, (api.z1.p) o5, (api.z1.p) o6};
                    o25 = api.f7.V.i(o2);
                    i27 = 190;
                    o18 = o4;
                    o19 = o0;
                    ((api.o2.p0) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o2 = o69;
                    o69 = api.o2.a0.Q(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelVpnRevocationRecoveryDelay;
                    i3 = api.e.l.Xm;
                    o5 = api.o2.a0$P0.$allocate();
                    ((api.o2.a0$P0) o5).$init(o12);
                    i6 = 2;
                    i4 = 0;
                    o4 = null;
                    o2 = o13;
                    o3 = api.o2.O.j(o2, i3, o4, o5, i6, o7);
                    o0 = api.z1.p.VpnRevocationRecoveryDelay;
                    o0 = new api.z1.p[] {(api.z1.p) o14, (api.z1.p) o0};
                    o9 = api.f7.V.i(o0);
                    o4 = api.o2.a0$Q0.$allocate();
                    ((api.o2.a0$Q0) o4).$init(o12);
                    o5 = api.o2.a0$R0.$allocate();
                    ((api.o2.a0$R0) o5).$init(o12);
                    o6 = api.o2.a0$S0.$allocate();
                    ((api.o2.a0$S0) o6).$init(o12);
                    o0 = self;
                    o2 = o16;
                    o7 = o32;
                    o70 = ((api.o2.a0) o0).N(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    o1 = api.o2.K0.LowLevelVpnRevocationRecoveryRescheduleDelay;
                    i3 = api.e.l.Xm;
                    o5 = api.o2.a0$U0.$allocate();
                    ((api.o2.a0$U0) o5).$init(o12);
                    i6 = 2;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = o13;
                    o3 = api.o2.O.j(o2, i3, o4, o5, i6, o7);
                    o0 = api.z1.p.VpnRevocationRecoveryRescheduleDelay;
                    o0 = new api.z1.p[] {(api.z1.p) o14, (api.z1.p) o0};
                    o9 = api.f7.V.i(o0);
                    o4 = api.o2.a0$V0.$allocate();
                    ((api.o2.a0$V0) o4).$init(o12);
                    o5 = api.o2.a0$W0.$allocate();
                    ((api.o2.a0$W0) o5).$init(o12);
                    o6 = api.o2.a0$X0.$allocate();
                    ((api.o2.a0$X0) o6).$init(o12);
                    o0 = self;
                    o2 = o16;
                    o7 = o32;
                    o71 = ((api.o2.a0) o0).N(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    o1 = api.o2.K0.LowLevelVpnMtu;
                    i0 = api.e.l.in;
                    i2 = api.e.l.lq;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = api.o2.a0$Y0.$allocate();
                    ((api.o2.a0$Y0) o3).$init(o12);
                    o3 = ((api.o2.O) o13).g(i0, o2, o3);
                    o0 = api.z1.p.Mtu;
                    o0 = new api.z1.p[] {(api.z1.p) o14, (api.z1.p) o0};
                    o9 = api.f7.V.i(o0);
                    o4 = api.o2.a0$Z0.$allocate();
                    ((api.o2.a0$Z0) o4).$init(o12);
                    o5 = api.o2.a0$a1.$allocate();
                    ((api.o2.a0$a1) o5).$init(o12);
                    o6 = api.o2.a0$b1.$allocate();
                    ((api.o2.a0$b1) o6).$init(o12);
                    o0 = self;
                    o2 = o16;
                    o72 = ((api.o2.a0) o0).N(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    o1 = api.o2.K0.LowLevelVpnWritePcap;
                    o0 = api.o2.a0$c1.$allocate();
                    ((api.o2.a0$c1) o0).$init(o12);
                    o2 = api.o2.a0$d1.$allocate();
                    ((api.o2.a0$d1) o2).$init(o12);
                    o3 = api.o2.M0.b(o0, o2);
                    o4 = api.o2.p0.$allocate();
                    o0 = api.z1.p.WritePcap;
                    o0 = new api.z1.p[] {(api.z1.p) o14, (api.z1.p) o0};
                    o25 = api.f7.V.i(o0);
                    i27 = 157;
                    i19 = 0;
                    o19 = null;
                    o18 = o4;
                    o20 = o32;
                    o24 = o29;
                    ((api.o2.p0) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o2 = o16;
                    o73 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelVpnIncludeGateway;
                    o0 = api.o2.a0$f1.$allocate();
                    ((api.o2.a0$f1) o0).$init(o12);
                    o2 = api.o2.a0$g1.$allocate();
                    ((api.o2.a0$g1) o2).$init(o12);
                    o3 = api.o2.M0.b(o0, o2);
                    o4 = api.o2.p0.$allocate();
                    o0 = api.z1.p.IncludeGateway;
                    o0 = new api.z1.p[] {(api.z1.p) o14, (api.z1.p) o0};
                    o25 = api.f7.V.i(o0);
                    o18 = o4;
                    ((api.o2.p0) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    o0 = self;
                    o2 = o16;
                    o74 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelVpnIpv4Address;
                    i0 = api.e.l.en;
                    o2 = api.o2.a0$h1.$allocate();
                    ((api.o2.a0$h1) o2).$init(o12);
                    o3 = ((api.o2.O) o13).d(i0, o2);
                    o0 = api.z1.p.IPv4Address;
                    o0 = new api.z1.p[] {(api.z1.p) o14, (api.z1.p) o0};
                    o9 = api.f7.V.i(o0);
                    o4 = api.o2.a0$i1.$allocate();
                    ((api.o2.a0$i1) o4).$init(o12);
                    o5 = api.o2.a0$j1.$allocate();
                    ((api.o2.a0$j1) o5).$init(o12);
                    o6 = api.o2.a0$k1.$allocate();
                    ((api.o2.a0$k1) o6).$init(o12);
                    o0 = self;
                    o2 = o16;
                    o7 = o32;
                    o75 = ((api.o2.a0) o0).N(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    o1 = api.o2.K0.LowLevelVpnForceIpv4DefaultRoute;
                    o0 = api.o2.a0$l1.$allocate();
                    ((api.o2.a0$l1) o0).$init(o12);
                    o2 = api.o2.a0$m1.$allocate();
                    ((api.o2.a0$m1) o2).$init(o12);
                    o3 = api.o2.M0.b(o0, o2);
                    o4 = api.o2.p0.$allocate();
                    o0 = api.z1.p.ForceIPv4DefaultRoute;
                    o0 = new api.z1.p[] {(api.z1.p) o14, (api.z1.p) o0};
                    o25 = api.f7.V.i(o0);
                    o18 = o4;
                    ((api.o2.p0) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o2 = o16;
                    o76 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelVpnForceIpv4ComplexRoute;
                    o0 = api.o2.a0$n1.$allocate();
                    ((api.o2.a0$n1) o0).$init(o12);
                    o2 = api.o2.a0$o1.$allocate();
                    ((api.o2.a0$o1) o2).$init(o12);
                    o3 = api.o2.M0.b(o0, o2);
                    o4 = api.o2.p0.$allocate();
                    o0 = api.z1.p.ForceIPv4ComplexRoute;
                    o0 = new api.z1.p[] {(api.z1.p) o14, (api.z1.p) o0};
                    o25 = api.f7.V.i(o0);
                    o18 = o4;
                    ((api.o2.p0) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    o0 = self;
                    o2 = o16;
                    o77 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelVpnIpv6Address;
                    i0 = api.e.l.gn;
                    o2 = api.o2.a0$m.$allocate();
                    ((api.o2.a0$m) o2).$init(o12);
                    o3 = ((api.o2.O) o13).d(i0, o2);
                    o0 = api.z1.p.IPv6Address;
                    o0 = new api.z1.p[] {(api.z1.p) o14, (api.z1.p) o0};
                    o9 = api.f7.V.i(o0);
                    o4 = api.o2.a0$n.$allocate();
                    ((api.o2.a0$n) o4).$init(o12);
                    o5 = api.o2.a0$o.$allocate();
                    ((api.o2.a0$o) o5).$init(o12);
                    o6 = api.o2.a0$p.$allocate();
                    ((api.o2.a0$p) o6).$init(o12);
                    o0 = self;
                    o2 = o16;
                    o7 = o32;
                    o78 = ((api.o2.a0) o0).N(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    o1 = api.o2.K0.LowLevelMiscDeveloperTools;
                    o0 = api.o2.a0$q.$allocate();
                    ((api.o2.a0$q) o0).$init(o12);
                    o2 = api.o2.a0$r.$allocate();
                    ((api.o2.a0$r) o2).$init(o12);
                    o3 = api.o2.M0.b(o0, o2);
                    o4 = api.o2.p0.$allocate();
                    o0 = api.z1.p.ShowDeveloperToolsOnHomeScreen;
                    o25 = api.f7.V.c(o0);
                    i27 = 191;
                    i20 = 0;
                    o20 = null;
                    i24 = 0;
                    o24 = null;
                    o18 = o4;
                    ((api.o2.p0) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o2 = o17;
                    o79 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelMiscSimplifiedUiMode;
                    o0 = api.o2.a0$s.$allocate();
                    ((api.o2.a0$s) o0).$init(o12);
                    o2 = api.o2.a0$t.$allocate();
                    ((api.o2.a0$t) o2).$init(o12);
                    o3 = api.o2.M0.b(o0, o2);
                    o4 = api.o2.p0.$allocate();
                    o0 = api.z1.p.SimplifiedUiMode;
                    o25 = api.f7.V.c(o0);
                    o18 = o4;
                    ((api.o2.p0) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    o0 = self;
                    o2 = o17;
                    o80 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelMiscSamsungPayDetection;
                    o0 = ((api.o2.a0) o12).l;
                    o2 = ((api.o2.a0) o12).m;
                    o3 = ((api.o2.a0) o12).n;
                    o4 = ((api.o2.a0) o12).t;
                    o5 = "low_level_preferences";
                    o4 = ((api.D1.h) o4).m(o5);
                    o3 = ((api.o2.a0) o12).X(o0, o2, o3, o4);
                    o4 = api.o2.p0.$allocate();
                    o0 = api.z1.p.EnableSamsungPayDetection;
                    o25 = api.f7.V.c(o0);
                    o18 = o4;
                    ((api.o2.p0) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o2 = o17;
                    o81 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.K0.LowLevelMiscExportDatabase;
                    o3 = api.o2.t0$a.$allocate();
                    o0 = api.o2.t0$c.$allocate();
                    o2 = api.o2.a0$u.e;
                    ((api.o2.t0$c) o0).$init(o2);
                    ((api.o2.t0$a) o3).$init(o0);
                    i6 = 24;
                    i4 = 0;
                    o4 = null;
                    o0 = self;
                    o2 = o17;
                    o82 = api.o2.a0.Q(o0, o1, o2, o3, o4, o5, i6, o7);
                    o0 = new api.o2.y0[] {(api.o2.y0) o38, (api.o2.y0) o39, (api.o2.y0) o40, (api.o2.y0) o41, (api.o2.y0) o42, (api.o2.y0) o43, (api.o2.y0) o44, (api.o2.y0) o45, (api.o2.y0) o46, (api.o2.y0) o47, (api.o2.y0) o48, (api.o2.y0) o49, (api.o2.y0) o50, (api.o2.y0) o51, (api.o2.y0) o52, (api.o2.y0) o53, (api.o2.y0) o54, (api.o2.y0) o55, (api.o2.y0) o56, (api.o2.y0) o57, (api.o2.y0) o58, (api.o2.y0) o59, (api.o2.y0) o60, (api.o2.y0) o61, (api.o2.y0) o62, (api.o2.y0) o63, (api.o2.y0) o64, (api.o2.y0) o65, (api.o2.y0) o66, (api.o2.y0) o67, (api.o2.y0) o68, (api.o2.y0) o69, (api.o2.y0) o70, (api.o2.y0) o71, (api.o2.y0) o72, (api.o2.y0) o73, (api.o2.y0) o74, (api.o2.y0) o75, (api.o2.y0) o76, (api.o2.y0) o77, (api.o2.y0) o78, (api.o2.y0) o79, (api.o2.y0) o80, (api.o2.y0) o81, (api.o2.y0) o82};
                    o0 = api.f7.q.p(o0);
                    o1 = api.k3.a.a;
                    i1 = ((api.k3.a) o1).e();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.o2.y0.class);
                    o3 = ((api.o2.y0) o3).e();
                    o4 = api.o2.A0$d.$allocate();
                    o5 = api.o2.K0.LowLevelDnsUseSystemDnsResolver;
                    ((api.o2.A0$d) o4).$init(o5);
                    i3 = api.kotlin.jvm.internal.p.b(o3, o4);
                    i3 = i3 ^ 1;
                    if (i3 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 6:
                    o0 = o1;
                case 7:
                    return o0;
            }
        }
    }

    /** F(Landroid/content/Context;Ly/c;LY0/c;Lw3/f;Lt7/a;)Lo2/O$a; */
    public static Object F(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y.c) arg2).d2();
                    i1 = 1;
                    i0 = i0 ^ i1;
                    arg3 = ((api.Y0.c) arg3).w3();
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    arg4 = api.w3.f$a.a(arg4, i2, i1, o3);
                    i4 = (arg4 instanceof api.w3.c$c ? 1 : 0);
                    if (i4 == 0) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    iA4 = (arg4 instanceof api.w3.c$b ? 1 : 0);
                    if (iA4 == 0) { block = 20; continue; }
                case 3:
                    iA4 = api.e.b.E;
                    iA4 = api.y3.c.a(arg1, iA4);
                    arg4 = api.y3.c.c(iA4, i2);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o2 = api.o2.a0$r1.$allocate();
                    ((api.o2.a0$r1) o2).$init(arg1);
                    block = 10; continue;
                case 5:
                    o2 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (arg3 != o2) { block = 7; continue; }
                case 6:
                    o2 = api.o2.a0$s1.$allocate();
                    ((api.o2.a0$s1) o2).$init(arg1);
                    block = 10; continue;
                case 7:
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o2 = api.o2.a0$t1.$allocate();
                    ((api.o2.a0$t1) o2).$init(arg1);
                    block = 10; continue;
                case 9:
                    o2 = o3;
                case 10:
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg3 = api.o2.a0$u1.$allocate();
                    ((api.o2.a0$u1) arg3).$init(arg1, arg4);
                    block = 17; continue;
                case 12:
                    arg4 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (arg3 != arg4) { block = 14; continue; }
                case 13:
                    arg3 = api.o2.a0$v1.$allocate();
                    ((api.o2.a0$v1) arg3).$init(arg1);
                    block = 17; continue;
                case 14:
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    arg3 = api.o2.a0$w1.$allocate();
                    ((api.o2.a0$w1) arg3).$init(arg1);
                    block = 17; continue;
                case 16:
                    arg3 = o3;
                case 17:
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    o3 = api.o2.a0$x1.$allocate();
                    ((api.o2.a0$x1) o3).$init(arg2, self, arg5);
                case 19:
                    arg1 = api.o2.O$a.$allocate();
                    ((api.o2.O$a) arg1).$init(o2, arg3, o3);
                    return arg1;
                case 20:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** G(ZLcom/adguard/android/storage/RoutingMode;Z)Lo2/F0; */
    public static Object G(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != 0) { block = 3; continue; }
                case 1:
                    oA1 = api.o2.F0$g.$allocate();
                    iA2 = api.e.l.go;
                    ((api.o2.F0$g) oA1).$init(iA2, o1, i0, o1);
                case 2:
                    o1 = oA1;
                    block = 7; continue;
                case 3:
                    oA1 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (arg2 != oA1) { block = 5; continue; }
                case 4:
                    oA1 = api.o2.F0$g.$allocate();
                    iA2 = api.e.l.Ip;
                    ((api.o2.F0$g) oA1).$init(iA2, o1, i0, o1);
                    block = 2; continue;
                case 5:
                    if (arg3 == 0) { block = 7; continue; }
                case 6:
                    oA1 = api.o2.F0$g.$allocate();
                    iA2 = api.e.l.Qp;
                    ((api.o2.F0$g) oA1).$init(iA2, o1, i0, o1);
                    block = 2; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** H(Ljava/util/List;)Ljava/util/List; */
    public static Object H(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.z1.o.class);
                    i2 = ((api.z1.o) o1).b();
                    i1 = ((api.z1.o) o1).c();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = "..";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(i1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** I(ZZ)Lo2/F0; */
    public static Object I(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != 0) { block = 3; continue; }
                case 1:
                    oA1 = api.o2.F0$g.$allocate();
                    arg2 = api.e.l.hp;
                    ((api.o2.F0$g) oA1).$init(arg2, o1, i0, o1);
                case 2:
                    o1 = oA1;
                    block = 5; continue;
                case 3:
                    if (arg2 != 0) { block = 5; continue; }
                case 4:
                    oA1 = api.o2.F0$g.$allocate();
                    arg2 = api.e.l.gp;
                    ((api.o2.F0$g) oA1).$init(arg2, o1, i0, o1);
                    block = 2; continue;
                case 5:
                    return o1;
            }
        }
    }

    /** J(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;Ljava/util/List;)Lo2/F0; */
    public static Object J(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o2.a0$a.c;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (iA1 == i0) { block = 9; continue; }
                case 1:
                    if (iA1 != i1) { block = 8; continue; }
                case 2:
                    arg1 = api.f7.q.U0(arg2, i1);
                    iA2 = ((api.java.util.Collection) arg1).isEmpty();
                    iA2 = iA2 ^ i0;
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    o3 = arg1;
                    block = 5; continue;
                case 4:
                    o3 = o2;
                case 5:
                    if (o3 == null) { block = 10; continue; }
                case 6:
                    i10 = 62;
                    i11 = 0;
                    o11 = null;
                    o4 = "\n";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    arg1 = api.f7.q.u0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                    if (arg1 == null) { block = 10; continue; }
                case 7:
                    o2 = ((api.o2.a0) self).C(arg1);
                    block = 10; continue;
                case 8:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.o2.F0$g.$allocate();
                    iA2 = api.e.l.Rn;
                    ((api.o2.F0$g) arg1).$init(iA2, o2, i1, o2);
                    o2 = arg1;
                case 10:
                    return o2;
            }
        }
    }

    /** K(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;Ljava/util/List;)Lo2/F0; */
    public static Object K(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o2.a0$a.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (iA1 == i0) { block = 12; continue; }
                case 1:
                    if (iA1 == i1) { block = 10; continue; }
                case 2:
                    i3 = 3;
                    if (iA1 != i3) { block = 9; continue; }
                case 3:
                    arg1 = api.f7.q.U0(arg2, i1);
                    iA2 = ((api.java.util.Collection) arg1).isEmpty();
                    iA2 = iA2 ^ i0;
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    o3 = arg1;
                    block = 6; continue;
                case 5:
                    o3 = o2;
                case 6:
                    if (o3 == null) { block = 13; continue; }
                case 7:
                    i10 = 62;
                    i11 = 0;
                    o11 = null;
                    o4 = "\n";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    arg1 = api.f7.q.u0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                    if (arg1 == null) { block = 13; continue; }
                case 8:
                    o2 = ((api.o2.a0) self).C(arg1);
                    block = 13; continue;
                case 9:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 10:
                    arg1 = api.o2.F0$g.$allocate();
                    iA2 = api.e.l.Wn;
                    ((api.o2.F0$g) arg1).$init(iA2, o2, i1, o2);
                case 11:
                    o2 = arg1;
                    block = 13; continue;
                case 12:
                    arg1 = api.o2.F0$g.$allocate();
                    iA2 = api.e.l.Rn;
                    ((api.o2.F0$g) arg1).$init(iA2, o2, i1, o2);
                    block = 11; continue;
                case 13:
                    return o2;
            }
        }
    }

    /** L(Lcom/adguard/android/storage/FilterSecureDnsType;)Lo2/F0; */
    public static Object L(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o2.a0$a.d;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    if (iA1 != i1) { block = 3; continue; }
                case 2:
                    arg1 = api.o2.F0$g.$allocate();
                    i0 = api.e.l.co;
                    ((api.o2.F0$g) arg1).$init(i0, o2, i1, o2);
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.o2.F0$g.$allocate();
                    i0 = api.e.l.bo;
                    ((api.o2.F0$g) arg1).$init(i0, o2, i1, o2);
                case 5:
                    return arg1;
            }
        }
    }

    /** M(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)Lo2/F0; */
    public static Object M(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o2.a0$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (iA1 == i0) { block = 8; continue; }
                case 1:
                    if (iA1 == i1) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    arg1 = api.o2.F0$g.$allocate();
                    i0 = api.e.l.Jm;
                    ((api.o2.F0$g) arg1).$init(i0, o2, i1, o2);
                    block = 9; continue;
                case 5:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    arg1 = api.o2.F0$g.$allocate();
                    i0 = api.e.l.Mm;
                    ((api.o2.F0$g) arg1).$init(i0, o2, i1, o2);
                    block = 9; continue;
                case 7:
                    arg1 = api.o2.F0$g.$allocate();
                    i0 = api.e.l.Km;
                    ((api.o2.F0$g) arg1).$init(i0, o2, i1, o2);
                    block = 9; continue;
                case 8:
                    arg1 = api.o2.F0$g.$allocate();
                    i0 = api.e.l.Lm;
                    ((api.o2.F0$g) arg1).$init(i0, o2, i1, o2);
                case 9:
                    return arg1;
            }
        }
    }

    /** N(Lo2/K0;Lo2/v0;Lo2/O$b;Lt7/o;Lt7/a;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;)Lo2/y0; */
    public static Object N(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o23 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i16 = 0, i17 = 0, i18 = 0, i21 = 0, i22 = 0, i23 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = arg1;
                    o9 = arg6;
                    o0 = api.o2.N.a;
                    i10 = ((api.o2.N) o0).a(o8);
                    o2 = api.o2.A0$d.$allocate();
                    ((api.o2.A0$d) o2).$init(o8);
                    o11 = api.o2.t0$a.$allocate();
                    o12 = api.o2.t0$c.$allocate();
                    o13 = api.o2.a0$y1.$allocate();
                    o0 = o13;
                    o1 = arg1;
                    o3 = arg4;
                    o4 = arg5;
                    o5 = self;
                    o6 = arg3;
                    i7 = i10;
                    ((api.o2.a0$y1) o0).$init(o1, o2, o3, o4, o5, o6, i7);
                    ((api.o2.t0$c) o12).$init(o13);
                    ((api.o2.t0$a) o11).$init(o12);
                    if (o9 == null) { block = 3; continue; }
                case 1:
                    o0 = api.o2.a0$z1.$allocate();
                    o12 = self;
                    ((api.o2.a0$z1) o0).$init(o12, i10, o9);
                case 2:
                    o14 = o0;
                    block = 4; continue;
                case 3:
                    o12 = self;
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o4 = api.o2.p0.$allocate();
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i21 = 0;
                    o21 = null;
                    i22 = 156;
                    i23 = 0;
                    o23 = null;
                    o13 = o4;
                    o15 = arg7;
                    o19 = arg8;
                    o20 = arg9;
                    ((api.o2.p0) o13).$init(o14, o15, o16, o17, o18, o19, o20, o21, i22, o23);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = o11;
                    o0 = api.o2.a0.Q(o0, o1, o2, o3, o4, o5, i6, o7);
                    return o0;
            }
        }
    }

    /** P(Lo2/K0;Lo2/v0;Lo2/t0;Lo2/p0;Ljava/lang/Integer;)Lo2/y0; */
    public static Object P(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null;
        int i0 = 0, i2 = 0, i4 = 0, i8 = 0, i9 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = api.o2.N.a;
                    o1 = ((api.o2.N) o1).b(o0);
                    o3 = api.o2.A0$d.$allocate();
                    ((api.o2.A0$d) o3).$init(o0);
                    o5 = api.o2.F0$g.$allocate();
                    i0 = ((api.o2.Z) o1).b();
                    i2 = 0;
                    o2 = null;
                    i4 = 2;
                    ((api.o2.F0$g) o5).$init(i0, o2, i4, o2);
                    o0 = ((api.o2.Z) o1).a();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = api.o2.F0$g.$allocate();
                    ((api.o2.F0$g) o1).$init(i0, o2, i4, o2);
                    o6 = o1;
                    block = 3; continue;
                case 2:
                    o6 = o2;
                case 3:
                    if (arg5 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.lang.Number) arg5).intValue();
                    o1 = api.o2.F0$g.$allocate();
                    ((api.o2.F0$g) o1).$init(i0, o2, i4, o2);
                    o7 = o1;
                    block = 6; continue;
                case 5:
                    o7 = o2;
                case 6:
                    o0 = api.o2.y0.$allocate();
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 608;
                    i14 = 0;
                    o14 = null;
                    o2 = o0;
                    o4 = arg2;
                    o10 = arg3;
                    o11 = arg4;
                    ((api.o2.y0) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, o11, i12, i13, o14);
                    return o0;
            }
        }
    }

    /** R(Lo2/K0;Lo2/v0;Lo2/t0$g;Lo2/p0;Ljava/lang/Integer;)Lo2/y0; */
    public static Object R(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.o2.a0) self).P(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** T(Lo2/K0;Lo2/v0;Lo2/t0;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Ljava/util/Set;Ljava/util/Set;)Lo2/y0; */
    public static Object T(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i12 = 0, i13 = 0;
        o0 = api.o2.N.a;
        o2 = arg1;
        i0 = ((api.o2.N) o0).a(o2);
        o14 = api.o2.p0.$allocate();
        o4 = api.o2.a0$A1.$allocate();
        o15 = self;
        o1 = arg4;
        ((api.o2.a0$A1) o4).$init(o15, i0, o1);
        i12 = 152;
        i13 = 0;
        o13 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i11 = 0;
        o11 = null;
        o3 = o14;
        o5 = arg6;
        o6 = arg5;
        o9 = arg7;
        o10 = arg8;
        ((api.o2.p0) o3).$init(o4, o5, o6, o7, o8, o9, o10, o11, i12, o13);
        i7 = 16;
        i6 = 0;
        o6 = null;
        o1 = self;
        o3 = arg2;
        o4 = arg3;
        o5 = o14;
        o0 = api.o2.a0.Q(o1, o2, o3, o4, o5, o6, i7, o8);
        return o0;
    }

    /** V(Landroid/content/Context;LY0/c;)Lo2/O$a; */
    public static Object V(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.Y0.c) arg2).w3();
                    o0 = api.o2.a0$a.e;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA2 = ((int[]) o0)[iA2];
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (iA2 != i0) { block = 2; continue; }
                case 1:
                    arg2 = api.o2.a0$B1.$allocate();
                    ((api.o2.a0$B1) arg2).$init(arg1);
                    block = 3; continue;
                case 2:
                    arg2 = o1;
                case 3:
                    arg1 = api.o2.O$a.$allocate();
                    ((api.o2.O$a) arg1).$init(arg2, o1, o1);
                    return arg1;
            }
        }
    }

    /** W(Lcom/adguard/android/storage/RoutingMode;)Lo2/F0; */
    public static Object W(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o2.a0$a.e;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (iA1 == i0) { block = 5; continue; }
                case 1:
                    if (iA1 == i1) { block = 6; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.o2.F0$g.$allocate();
                    i0 = api.e.l.Ip;
                    ((api.o2.F0$g) arg1).$init(i0, o2, i1, o2);
                    o2 = arg1;
                case 6:
                    return o2;
            }
        }
    }

    /** X(LZ0/a;LQ0/a;Lo/a;Ljava/lang/String;)Lo2/t0$g; */
    public static Object X(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.o2.t0$g.$allocate();
        o1 = api.o2.t0$f.$allocate();
        o2 = api.o2.a0$C1.$allocate();
        ((api.o2.a0$C1) o2).$init(arg1);
        o3 = api.o2.a0$D1.$allocate();
        ((api.o2.a0$D1) o3).$init(arg2, arg3, arg4, arg1);
        ((api.o2.t0$f) o1).$init(o2, o3);
        ((api.o2.t0$g) o0).$init(o1);
        return o0;
    }

    /** Y(ZLcom/adguard/android/storage/RoutingMode;Z)Lo2/F0; */
    public static Object Y(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    oA1 = api.o2.F0$g.$allocate();
                    iA2 = api.e.l.go;
                    ((api.o2.F0$g) oA1).$init(iA2, o1, i0, o1);
                    block = 7; continue;
                case 2:
                    oA1 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
                    if (arg2 == oA1) { block = 4; continue; }
                case 3:
                    oA1 = api.o2.F0$g.$allocate();
                    iA2 = api.e.l.Hp;
                    ((api.o2.F0$g) oA1).$init(iA2, o1, i0, o1);
                    block = 7; continue;
                case 4:
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    oA1 = api.o2.F0$g.$allocate();
                    iA2 = api.e.l.Qp;
                    ((api.o2.F0$g) oA1).$init(iA2, o1, i0, o1);
                    block = 7; continue;
                case 6:
                    oA1 = api.o2.F0$g.$allocate();
                    iA2 = api.e.l.oo;
                    ((api.o2.F0$g) oA1).$init(iA2, o1, i0, o1);
                case 7:
                    return oA1;
            }
        }
    }

    /** Z(ILo2/F0;)Lo2/F0; */
    public static Object Z(Object self, int arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.o2.F0$g.$allocate();
                    ((api.o2.F0$g) arg2).$init(arg1, o1, i0, o1);
                    block = 3; continue;
                case 2:
                    o2 = api.o2.F0$c.$allocate();
                    o3 = api.o2.F0$g.$allocate();
                    ((api.o2.F0$g) o3).$init(arg1, o1, i0, o1);
                    oA1 = new api.o2.F0[i0];
                    i4 = 0;
                    o4 = null;
                    ((Object[]) oA1)[i4] = o3;
                    i3 = 1;
                    ((Object[]) oA1)[i3] = arg2;
                    oA1 = api.f7.q.p(oA1);
                    ((api.o2.F0$c) o2).$init(oA1, o1, i0, o1);
                    arg2 = o2;
                case 3:
                    return arg2;
            }
        }
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.a0) self).E();
        return o0;
    }

    /** a0(Lo2/z0;Landroid/content/Context;LY0/c;)Lo2/O$a; */
    public static Object a0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.b.E;
                    i0 = api.y3.c.a(arg2, i0);
                    i1 = 0;
                    o1 = null;
                    o0 = api.y3.c.c(i0, i1);
                    o1 = ((api.Y0.c) arg3).w3();
                    o2 = api.o2.a0$a.e;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    i3 = 0;
                    o3 = null;
                    i4 = 3;
                    i5 = 1;
                    if (i1 == i5) { block = 3; continue; }
                case 1:
                    if (i1 == i4) { block = 3; continue; }
                case 2:
                    o1 = o3;
                    block = 4; continue;
                case 3:
                    o1 = api.o2.a0$E1.$allocate();
                    ((api.o2.a0$E1) o1).$init(arg2);
                case 4:
                    o6 = ((api.Y0.c) arg3).w3();
                    i6 = ((api.java.lang.Enum) o6).ordinal();
                    i6 = ((int[]) o2)[i6];
                    if (i6 == i5) { block = 7; continue; }
                case 5:
                    if (i6 == i4) { block = 7; continue; }
                case 6:
                    o6 = o3;
                    block = 8; continue;
                case 7:
                    o6 = api.o2.a0$F1.$allocate();
                    ((api.o2.a0$F1) o6).$init(arg2, o0);
                case 8:
                    arg2 = ((api.Y0.c) arg3).w3();
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA2 = ((int[]) o2)[iA2];
                    if (iA2 == i5) { block = 11; continue; }
                case 9:
                    if (iA2 == i4) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o3 = api.o2.a0$G1.$allocate();
                    ((api.o2.a0$G1) o3).$init(arg1);
                case 12:
                    arg1 = api.o2.O$a.$allocate();
                    ((api.o2.O$a) arg1).$init(o1, o6, o3);
                    return arg1;
            }
        }
    }

    /** b(Lo2/l;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = api.o2.G0$a.a(self, arg1);
        return arg1;
    }

    /** b0(Lcom/adguard/android/storage/RoutingMode;)Lo2/F0; */
    public static Object b0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o2.a0$a.e;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (iA1 == i0) { block = 5; continue; }
                case 1:
                    if (iA1 == i1) { block = 6; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.o2.F0$g.$allocate();
                    i0 = api.e.l.Hp;
                    ((api.o2.F0$g) arg1).$init(i0, o2, i1, o2);
                    o2 = arg1;
                case 6:
                    return o2;
            }
        }
    }
}
