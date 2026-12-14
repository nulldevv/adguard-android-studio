package lowered.o2;

/** o2.d0 */
public final class d0 {
    /** Lj1/c; */
    public Object e;
    /** LJ3/t; */
    public Object i;
    /** Lh/a; */
    public Object j;
    /** LD1/h; */
    public Object k;
    /** Lm3/N; */
    public Object l;

    /** <init>(Lj1/c;LJ3/t;Lh/a;LD1/h;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "applicationExitManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.d0) self).e = arg1;
        ((api.o2.d0) self).i = arg2;
        ((api.o2.d0) self).j = arg3;
        ((api.o2.d0) self).k = arg4;
        ((api.o2.d0) self).l = arg5;
        return;
    }

    /** c(Lo2/d0;)Lh/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.o2.d0) arg1).j;
        return arg1;
    }

    /** d(Lo2/d0;)LJ3/t; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.o2.d0) arg1).i;
        return arg1;
    }

    /** e(Lo2/d0;)Lm3/N; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.o2.d0) arg1).l;
        return arg1;
    }

    /** f(Lo2/d0;)Lj1/c; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.o2.d0) arg1).e;
        return arg1;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o46 = null;
        int i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i18 = 0, i19 = 0, i24 = 0, i26 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i37 = 0, i39 = 0, i41 = 0, i42 = 0, i43 = 0, i44 = 0, i45 = 0, i46 = 0;
        o0 = self;
        o1 = ((api.o2.d0) o0).k;
        o2 = api.z.e.SettingsScreen;
        o2 = ((api.z.e) o2).getTitle();
        o1 = ((api.D1.h) o1).q(o2);
        o15 = api.o2.y0.$allocate();
        o3 = api.o2.A0$d.$allocate();
        o2 = api.o2.K0.RootGeneralSettings;
        ((api.o2.A0$d) o3).$init(o2);
        o16 = api.o2.u0.a;
        o4 = ((api.o2.u0) o16).s();
        o5 = api.o2.F0$g.$allocate();
        i2 = api.e.l.As;
        i14 = 0;
        o14 = null;
        i13 = 2;
        ((api.o2.F0$g) o5).$init(i2, o14, i13, o14);
        o6 = api.o2.F0$g.$allocate();
        i2 = api.e.l.Wr;
        ((api.o2.F0$g) o6).$init(i2, o14, i13, o14);
        i2 = api.e.e.Q1;
        o8 = api.java.lang.Integer.valueOf(i2);
        o10 = api.o2.t0$d.$allocate();
        o17 = api.o2.C0.a;
        o2 = ((api.o2.C0) o17).g();
        ((api.o2.t0$d) o10).$init(o2);
        i18 = 848;
        i19 = 0;
        o19 = null;
        i7 = 0;
        o7 = null;
        i9 = 0;
        o9 = null;
        i11 = 0;
        o11 = null;
        i12 = 0;
        o12 = null;
        o2 = o15;
        i13 = i18;
        o18 = o15;
        o15 = o14;
        o14 = o19;
        ((api.o2.y0) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, o11, i12, i13, o14);
        o3 = api.o2.y0.$allocate();
        o2 = api.o2.A0$d.$allocate();
        o4 = api.o2.K0.RootFilteringSettings;
        ((api.o2.A0$d) o2).$init(o4);
        o23 = ((api.o2.u0) o16).s();
        o4 = api.o2.F0$g.$allocate();
        i5 = api.e.l.zs;
        i6 = 2;
        ((api.o2.F0$g) o4).$init(i5, o15, i6, o15);
        o5 = api.o2.F0$g.$allocate();
        i7 = api.e.l.Vr;
        ((api.o2.F0$g) o5).$init(i7, o15, i6, o15);
        i7 = api.e.e.k1;
        o27 = api.java.lang.Integer.valueOf(i7);
        o7 = api.o2.t0$d.$allocate();
        o8 = ((api.o2.C0) o17).e();
        ((api.o2.t0$d) o7).$init(o8);
        i32 = 848;
        i33 = 0;
        o33 = null;
        i26 = 0;
        o26 = null;
        i28 = 0;
        o28 = null;
        i30 = 0;
        o30 = null;
        i31 = 0;
        o31 = null;
        o21 = o3;
        o22 = o2;
        o24 = o4;
        o25 = o5;
        o29 = o7;
        ((api.o2.y0) o21).$init(o22, o23, o24, o25, o26, o27, o28, o29, o30, i31, i32, o33);
        o4 = api.o2.y0.$allocate();
        o2 = api.o2.A0$d.$allocate();
        o5 = api.o2.K0.RootManageLicense;
        ((api.o2.A0$d) o2).$init(o5);
        o36 = ((api.o2.u0) o16).s();
        o5 = api.o2.F0$g.$allocate();
        i7 = api.e.l.Bs;
        ((api.o2.F0$g) o5).$init(i7, o15, i6, o15);
        o7 = api.o2.F0$g.$allocate();
        i8 = api.e.l.Xr;
        ((api.o2.F0$g) o7).$init(i8, o15, i6, o15);
        i8 = api.e.e.d3;
        o40 = api.java.lang.Integer.valueOf(i8);
        o8 = api.o2.t0$d.$allocate();
        o9 = ((api.o2.C0) o17).j();
        ((api.o2.t0$d) o8).$init(o9);
        i45 = 848;
        i46 = 0;
        o46 = null;
        i39 = 0;
        o39 = null;
        i41 = 0;
        o41 = null;
        i43 = 0;
        o43 = null;
        i44 = 0;
        o44 = null;
        o34 = o4;
        o35 = o2;
        o37 = o5;
        o38 = o7;
        o42 = o8;
        ((api.o2.y0) o34).$init(o35, o36, o37, o38, o39, o40, o41, o42, o43, i44, i45, o46);
        o5 = api.o2.y0.$allocate();
        o2 = api.o2.A0$d.$allocate();
        o7 = api.o2.K0.RootSupport;
        ((api.o2.A0$d) o2).$init(o7);
        o21 = ((api.o2.u0) o16).s();
        o7 = api.o2.F0$g.$allocate();
        i8 = api.e.l.Cs;
        ((api.o2.F0$g) o7).$init(i8, o15, i6, o15);
        o8 = api.o2.F0$g.$allocate();
        i9 = api.e.l.Yr;
        ((api.o2.F0$g) o8).$init(i9, o15, i6, o15);
        i9 = api.e.e.P1;
        o25 = api.java.lang.Integer.valueOf(i9);
        o9 = api.o2.t0$d.$allocate();
        o10 = ((api.o2.C0) o17).n();
        ((api.o2.t0$d) o9).$init(o10);
        i30 = 848;
        i31 = 0;
        o31 = null;
        i24 = 0;
        o24 = null;
        i29 = 0;
        o29 = null;
        o19 = o5;
        o20 = o2;
        o22 = o7;
        o23 = o8;
        o27 = o9;
        ((api.o2.y0) o19).$init(o20, o21, o22, o23, o24, o25, o26, o27, o28, i29, i30, o31);
        o7 = api.o2.y0.$allocate();
        o2 = api.o2.A0$d.$allocate();
        o8 = api.o2.K0.RootAboutApp;
        ((api.o2.A0$d) o2).$init(o8);
        o34 = ((api.o2.u0) o16).s();
        o8 = api.o2.F0$g.$allocate();
        i9 = api.e.l.ws;
        ((api.o2.F0$g) o8).$init(i9, o15, i6, o15);
        o9 = api.o2.F0$g.$allocate();
        i10 = api.e.l.Sr;
        ((api.o2.F0$g) o9).$init(i10, o15, i6, o15);
        i10 = api.e.e.x1;
        o38 = api.java.lang.Integer.valueOf(i10);
        o10 = api.o2.t0$d.$allocate();
        o11 = ((api.o2.C0) o17).a();
        ((api.o2.t0$d) o10).$init(o11);
        i43 = 848;
        i44 = 0;
        o44 = null;
        i37 = 0;
        o37 = null;
        i42 = 0;
        o42 = null;
        o32 = o7;
        o33 = o2;
        o35 = o8;
        o36 = o9;
        o40 = o10;
        ((api.o2.y0) o32).$init(o33, o34, o35, o36, o37, o38, o39, o40, o41, i42, i43, o44);
        o8 = api.o2.y0.$allocate();
        o2 = api.o2.A0$d.$allocate();
        o9 = api.o2.K0.RootAdguardProducts;
        ((api.o2.A0$d) o2).$init(o9);
        o21 = ((api.o2.u0) o16).s();
        o9 = api.o2.F0$g.$allocate();
        i10 = api.e.l.xs;
        ((api.o2.F0$g) o9).$init(i10, o15, i6, o15);
        o10 = api.o2.F0$g.$allocate();
        i11 = api.e.l.Tr;
        ((api.o2.F0$g) o10).$init(i11, o15, i6, o15);
        i11 = api.e.e.G;
        o25 = api.java.lang.Integer.valueOf(i11);
        o11 = api.o2.t0$a.$allocate();
        o12 = api.o2.t0$c.$allocate();
        o13 = api.o2.d0$a.$allocate();
        ((api.o2.d0$a) o13).$init(o0, o1);
        ((api.o2.t0$c) o12).$init(o13);
        ((api.o2.t0$a) o11).$init(o12);
        o19 = o8;
        o20 = o2;
        o22 = o9;
        o23 = o10;
        o27 = o11;
        ((api.o2.y0) o19).$init(o20, o21, o22, o23, o24, o25, o26, o27, o28, i29, i30, o31);
        o1 = api.o2.y0.$allocate();
        o2 = api.o2.A0$d.$allocate();
        o9 = api.o2.K0.RootExit;
        ((api.o2.A0$d) o2).$init(o9);
        o34 = ((api.o2.u0) o16).s();
        o9 = api.o2.F0$g.$allocate();
        i10 = api.e.l.ys;
        ((api.o2.F0$g) o9).$init(i10, o15, i6, o15);
        o10 = api.o2.F0$g.$allocate();
        i11 = api.e.l.Ur;
        ((api.o2.F0$g) o10).$init(i11, o15, i6, o15);
        i6 = api.e.e.f1;
        o38 = api.java.lang.Integer.valueOf(i6);
        o6 = api.o2.t0$a.$allocate();
        o11 = api.o2.t0$c.$allocate();
        o12 = api.o2.d0$b.$allocate();
        ((api.o2.d0$b) o12).$init(o0);
        ((api.o2.t0$c) o11).$init(o12);
        ((api.o2.t0$a) o6).$init(o11);
        o32 = o1;
        o33 = o2;
        o35 = o9;
        o36 = o10;
        o40 = o6;
        ((api.o2.y0) o32).$init(o33, o34, o35, o36, o37, o38, o39, o40, o41, i42, i43, o44);
        o2 = o18;
        o6 = o7;
        o7 = o8;
        o8 = o1;
        o1 = new api.o2.y0[] {(api.o2.y0) o2, (api.o2.y0) o3, (api.o2.y0) o4, (api.o2.y0) o5, (api.o2.y0) o6, (api.o2.y0) o7, (api.o2.y0) o8};
        o1 = api.f7.q.p(o1);
        return o1;
    }

    /** b(Lo2/l;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = api.o2.G0$a.a(self, arg1);
        return arg1;
    }
}
