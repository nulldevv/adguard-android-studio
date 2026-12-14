package lowered.o2;

/** o2.i0 */
public final class i0 {
    /** LI0/d; */
    public Object e;
    /** Ln0/b; */
    public Object i;
    /** Lm3/N; */
    public Object j;
    /** Ljava/util/Set; */
    public Object k;
    /** Ljava/util/Set; */
    public Object l;
    /** Ljava/util/Set; */
    public Object m;

    /** <init>(LI0/d;Ln0/b;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "integrationManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.i0) self).e = arg1;
        ((api.o2.i0) self).i = arg2;
        ((api.o2.i0) self).j = arg3;
        arg1 = api.n0.b$a.class;
        arg1 = api.kotlin.jvm.internal.H.b(arg1);
        arg1 = api.f7.V.c(arg1);
        ((api.o2.i0) self).k = arg1;
        arg1 = api.o2.A0$d.$allocate();
        arg2 = api.o2.K0.ProxyEnabled;
        ((api.o2.A0$d) arg1).$init(arg2);
        arg2 = api.o2.A0$d.$allocate();
        arg3 = api.o2.K0.NetworkProxy;
        ((api.o2.A0$d) arg2).$init(arg3);
        arg1 = new api.o2.A0$d[] {(api.o2.A0$d) arg1, (api.o2.A0$d) arg2};
        arg1 = api.f7.V.i(arg1);
        ((api.o2.i0) self).l = arg1;
        arg1 = api.z1.p.OutboundProxyEnabled;
        arg2 = api.z1.p.IntegrationEnabled;
        arg1 = new api.z1.p[] {(api.z1.p) arg1, (api.z1.p) arg2};
        arg1 = api.f7.V.i(arg1);
        ((api.o2.i0) self).m = arg1;
        return;
    }

    /** c(Lo2/i0;)Ln0/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.o2.i0) arg1).i;
        return arg1;
    }

    /** d(Lo2/i0;)LI0/d; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.o2.i0) arg1).e;
        return arg1;
    }

    /** e(Lo2/i0;)Lm3/N; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.o2.i0) arg1).j;
        return arg1;
    }

    /** f(Lo2/i0;Z)LX4/a; */
    public static Object f(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.o2.i0) arg1).g(arg2);
        return arg1;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null, o47 = null, o48 = null, o49 = null, o50 = null, o51 = null, o53 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i20 = 0, i21 = 0, i25 = 0, i26 = 0, i32 = 0, i33 = 0, i35 = 0, i38 = 0, i39 = 0, i40 = 0, i45 = 0, i46 = 0, i48 = 0, i51 = 0, i52 = 0, i53 = 0;
        o0 = self;
        o2 = api.o2.A0$d.$allocate();
        o1 = api.o2.K0.ProxyEnabled;
        ((api.o2.A0$d) o2).$init(o1);
        o14 = api.o2.u0.a;
        o3 = ((api.o2.u0) o14).r();
        o4 = api.o2.F0$g.$allocate();
        i1 = api.e.l.kr;
        i15 = 0;
        o15 = null;
        i13 = 2;
        ((api.o2.F0$g) o4).$init(i1, o15, i13, o15);
        i1 = api.e.e.l2;
        i5 = api.e.e.m2;
        o6 = ((api.o2.i0) o0).k;
        o7 = api.o2.A0$d.$allocate();
        o8 = api.o2.K0.NetworkProxy;
        ((api.o2.A0$d) o7).$init(o8);
        o22 = api.f7.V.c(o7);
        o7 = ((api.o2.i0) o0).m;
        o10 = api.o2.p0.$allocate();
        o8 = api.o2.i0$a.$allocate();
        ((api.o2.i0$a) o8).$init(o0);
        i25 = 27;
        i26 = 0;
        o26 = null;
        i17 = 0;
        o17 = null;
        i18 = 0;
        o18 = null;
        i20 = 0;
        o20 = null;
        i21 = 0;
        o21 = null;
        o16 = o10;
        o19 = o8;
        o23 = o7;
        o24 = o6;
        ((api.o2.p0) o16).$init(o17, o18, o19, o20, o21, o22, o23, o24, i25, o26);
        o6 = api.o2.i0$b.$allocate();
        ((api.o2.i0$b) o6).$init(o0);
        o7 = api.o2.i0$c.$allocate();
        ((api.o2.i0$c) o7).$init(o0);
        o9 = api.o2.M0.b(o6, o7);
        o12 = api.o2.y0.$allocate();
        o7 = api.java.lang.Integer.valueOf(i1);
        o8 = api.java.lang.Integer.valueOf(i5);
        i16 = 24;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i11 = 0;
        o11 = null;
        o1 = o12;
        o27 = o12;
        i12 = i16;
        i0 = i13;
        o13 = o17;
        ((api.o2.y0) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10, i11, i12, o13);
        o1 = api.o2.A0$d.$allocate();
        o2 = api.o2.K0.ProxyServer;
        ((api.o2.A0$d) o1).$init(o2);
        o30 = ((api.o2.u0) o14).r();
        o2 = api.o2.F0$g.$allocate();
        i3 = api.e.l.ar;
        ((api.o2.F0$g) o2).$init(i3, o15, i0, o15);
        o3 = api.o2.F0$g.$allocate();
        i4 = api.e.l.Zq;
        ((api.o2.F0$g) o3).$init(i4, o15, i0, o15);
        o4 = self;
        o5 = ((api.o2.i0) o4).k;
        o6 = ((api.o2.i0) o4).l;
        o7 = ((api.o2.i0) o4).m;
        o8 = api.z1.p.SelectedProxyId;
        o9 = api.z1.p.Proxies;
        o8 = new api.z1.p[] {(api.z1.p) o8, (api.z1.p) o9};
        o8 = api.f7.V.i(o8);
        o23 = api.f7.V.l(o7, o8);
        o37 = api.o2.p0.$allocate();
        o7 = api.o2.i0$d.$allocate();
        ((api.o2.i0$d) o7).$init(o4);
        o8 = api.o2.i0$e.$allocate();
        ((api.o2.i0$e) o8).$init(o4);
        i25 = 26;
        o16 = o37;
        o17 = o7;
        o19 = o8;
        o22 = o6;
        o24 = o5;
        ((api.o2.p0) o16).$init(o17, o18, o19, o20, o21, o22, o23, o24, i25, o26);
        i5 = api.e.e.k2;
        o6 = api.o2.t0$d.$allocate();
        o7 = api.o2.B0.$allocate();
        i8 = api.e.f.m5;
        ((api.o2.B0) o7).$init(i8, o15, i0, o15);
        ((api.o2.t0$d) o6).$init(o7);
        o7 = api.o2.y0.$allocate();
        o34 = api.java.lang.Integer.valueOf(i5);
        i39 = 592;
        i40 = 0;
        o40 = null;
        i33 = 0;
        o33 = null;
        i35 = 0;
        o35 = null;
        i38 = 0;
        o38 = null;
        o28 = o7;
        o29 = o1;
        o31 = o2;
        o32 = o3;
        o36 = o6;
        ((api.o2.y0) o28).$init(o29, o30, o31, o32, o33, o34, o35, o36, o37, i38, i39, o40);
        o1 = api.o2.A0$d.$allocate();
        o2 = api.o2.K0.ProxyIntegrateWithTor;
        ((api.o2.A0$d) o1).$init(o2);
        o43 = ((api.o2.u0) o14).r();
        o2 = api.o2.F0$g.$allocate();
        i3 = api.e.l.Rq;
        ((api.o2.F0$g) o2).$init(i3, o15, i0, o15);
        o3 = ((api.o2.i0) o4).k;
        o5 = ((api.o2.i0) o4).l;
        o6 = ((api.o2.i0) o4).m;
        o50 = api.o2.p0.$allocate();
        o8 = api.o2.i0$f.$allocate();
        ((api.o2.i0$f) o8).$init(o4);
        i25 = 27;
        i17 = 0;
        o17 = null;
        o16 = o50;
        o19 = o8;
        o22 = o5;
        o23 = o6;
        o24 = o3;
        ((api.o2.p0) o16).$init(o17, o18, o19, o20, o21, o22, o23, o24, i25, o26);
        i3 = api.e.e.V1;
        o5 = api.o2.t0$a.$allocate();
        o6 = api.o2.t0$c.$allocate();
        o8 = api.o2.i0$g.$allocate();
        ((api.o2.i0$g) o8).$init(o4);
        ((api.o2.t0$c) o6).$init(o8);
        ((api.o2.t0$a) o5).$init(o6);
        o6 = api.o2.y0.$allocate();
        o47 = api.java.lang.Integer.valueOf(i3);
        i52 = 600;
        i53 = 0;
        o53 = null;
        i45 = 0;
        o45 = null;
        i46 = 0;
        o46 = null;
        i48 = 0;
        o48 = null;
        i51 = 0;
        o51 = null;
        o41 = o6;
        o42 = o1;
        o44 = o2;
        o49 = o5;
        ((api.o2.y0) o41).$init(o42, o43, o44, o45, o46, o47, o48, o49, o50, i51, i52, o53);
        o1 = api.o2.A0$d.$allocate();
        o2 = api.o2.K0.ProxyApps;
        ((api.o2.A0$d) o1).$init(o2);
        o30 = ((api.o2.u0) o14).r();
        o2 = api.o2.F0$g.$allocate();
        i3 = api.e.l.Dq;
        ((api.o2.F0$g) o2).$init(i3, o15, i0, o15);
        o3 = ((api.o2.i0) o4).k;
        o5 = ((api.o2.i0) o4).l;
        o8 = ((api.o2.i0) o4).m;
        o37 = api.o2.p0.$allocate();
        o9 = api.o2.i0$h.$allocate();
        ((api.o2.i0$h) o9).$init(o4);
        o16 = o37;
        o19 = o9;
        o22 = o5;
        o23 = o8;
        o24 = o3;
        ((api.o2.p0) o16).$init(o17, o18, o19, o20, o21, o22, o23, o24, i25, o26);
        i3 = api.e.e.j2;
        o5 = api.o2.t0$d.$allocate();
        o8 = api.o2.B0.$allocate();
        i9 = api.e.f.n4;
        ((api.o2.B0) o8).$init(i9, o15, i0, o15);
        ((api.o2.t0$d) o5).$init(o8);
        o0 = api.o2.y0.$allocate();
        o34 = api.java.lang.Integer.valueOf(i3);
        i39 = 600;
        i32 = 0;
        o32 = null;
        o28 = o0;
        o29 = o1;
        o31 = o2;
        o36 = o5;
        ((api.o2.y0) o28).$init(o29, o30, o31, o32, o33, o34, o35, o36, o37, i38, i39, o40);
        o1 = o27;
        o0 = new api.o2.y0[] {(api.o2.y0) o1, (api.o2.y0) o7, (api.o2.y0) o6, (api.o2.y0) o0};
        o0 = api.f7.q.p(o0);
        return o0;
    }

    /** b(Lo2/l;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = api.o2.G0$a.a(self, arg1);
        return arg1;
    }

    /** g(Z)LX4/a; */
    public static Object g(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    oA1 = ((api.o2.i0) self).i;
                    arg1 = ((api.n0.b) oA1).A8();
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    oA1 = api.X4.b.j(arg1);
                    return oA1;
            }
        }
    }
}
