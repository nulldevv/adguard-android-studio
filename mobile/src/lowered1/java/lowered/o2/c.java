package lowered.o2;

/** o2.c */
public final class c {
    /** Lm/b; */
    public Object e;
    /** La1/a; */
    public Object i;
    /** Lo/a; */
    public Object j;
    /** Lh/g; */
    public Object k;
    /** Lm3/N; */
    public Object l;

    /** <init>(Lm/b;La1/a;Lo/a;Lh/g;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "automationManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "androidPermissionManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "logLevelManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.c) self).e = arg1;
        ((api.o2.c) self).i = arg2;
        ((api.o2.c) self).j = arg3;
        ((api.o2.c) self).k = arg4;
        ((api.o2.c) self).l = arg5;
        return;
    }

    /** c(Lo2/c;)Lo/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.o2.c) arg1).j;
        return arg1;
    }

    /** d(Lo2/c;)Lm/b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.o2.c) arg1).e;
        return arg1;
    }

    /** e(Lo2/c;)Lh/g; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.o2.c) arg1).k;
        return arg1;
    }

    /** f(Lo2/c;)La1/a; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.o2.c) arg1).i;
        return arg1;
    }

    /** g(Lo2/c;)Lm3/N; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.o2.c) arg1).l;
        return arg1;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null, o47 = null, o48 = null, o49 = null, o50 = null, o51 = null, o53 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i24 = 0, i25 = 0, i26 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0, i36 = 0, i37 = 0, i38 = 0, i39 = 0, i40 = 0, i41 = 0, i45 = 0, i46 = 0, i47 = 0, i48 = 0, i50 = 0, i51 = 0, i52 = 0, i53 = 0;
        o0 = self;
        o2 = api.o2.A0$d.$allocate();
        o1 = api.o2.K0.AdvancedAutomation;
        ((api.o2.A0$d) o2).$init(o1);
        o14 = api.o2.u0.a;
        o3 = ((api.o2.u0) o14).b();
        o4 = api.o2.F0$g.$allocate();
        i1 = api.e.l.fh;
        i15 = 0;
        o15 = null;
        i13 = 2;
        ((api.o2.F0$g) o4).$init(i1, o15, i13, o15);
        o5 = api.o2.F0$g.$allocate();
        i1 = api.e.l.eh;
        ((api.o2.F0$g) o5).$init(i1, o15, i13, o15);
        o10 = api.o2.p0.$allocate();
        o1 = api.o2.A0$d.$allocate();
        o6 = api.o2.K0.AutomationEnabled;
        ((api.o2.A0$d) o1).$init(o6);
        o22 = api.f7.V.c(o1);
        o1 = api.z1.p.AutomationEnabled;
        o23 = api.f7.V.c(o1);
        i25 = 159;
        i26 = 0;
        o26 = null;
        i17 = 0;
        o17 = null;
        i18 = 0;
        o18 = null;
        i19 = 0;
        o19 = null;
        i20 = 0;
        o20 = null;
        i21 = 0;
        o21 = null;
        i24 = 0;
        o24 = null;
        o16 = o10;
        ((api.o2.p0) o16).$init(o17, o18, o19, o20, o21, o22, o23, o24, i25, o26);
        o16 = api.o2.C0.a;
        o1 = ((api.o2.C0) o16).c();
        o6 = api.o2.c$a.$allocate();
        ((api.o2.c$a) o6).$init(o0);
        o7 = api.o2.c$b.$allocate();
        ((api.o2.c$b) o7).$init(o0);
        o9 = api.o2.M0.a(o1, o6, o7);
        o12 = api.o2.y0.$allocate();
        i17 = 624;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i11 = 0;
        o11 = null;
        o1 = o12;
        o27 = o12;
        i12 = i17;
        i0 = i13;
        o13 = o18;
        ((api.o2.y0) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10, i11, i12, o13);
        o1 = api.o2.A0$d.$allocate();
        o2 = api.o2.K0.AdvancedWatchdog;
        ((api.o2.A0$d) o1).$init(o2);
        o30 = ((api.o2.u0) o14).b();
        o2 = api.o2.F0$g.$allocate();
        i3 = api.e.l.zh;
        ((api.o2.F0$g) o2).$init(i3, o15, i0, o15);
        o3 = api.o2.F0$g.$allocate();
        i4 = api.e.l.yh;
        ((api.o2.F0$g) o3).$init(i4, o15, i0, o15);
        o4 = api.o2.p0.$allocate();
        o5 = api.o2.c$c.$allocate();
        o6 = self;
        ((api.o2.c$c) o5).$init(o6);
        o7 = api.z1.p.WatchdogEnabled;
        o38 = api.f7.V.c(o7);
        i40 = 189;
        i41 = 0;
        o41 = null;
        i32 = 0;
        o32 = null;
        i34 = 0;
        o34 = null;
        i35 = 0;
        o35 = null;
        i36 = 0;
        o36 = null;
        i37 = 0;
        o37 = null;
        i39 = 0;
        o39 = null;
        o31 = o4;
        o33 = o5;
        ((api.o2.p0) o31).$init(o32, o33, o34, o35, o36, o37, o38, o39, i40, o41);
        o5 = api.o2.t0$e.$allocate();
        o7 = ((api.o2.C0) o16).p();
        o8 = api.o2.t0$f.$allocate();
        o9 = api.o2.c$d.$allocate();
        ((api.o2.c$d) o9).$init(o6);
        o10 = api.o2.c$e.$allocate();
        ((api.o2.c$e) o10).$init(o6);
        ((api.o2.t0$f) o8).$init(o9, o10);
        ((api.o2.t0$e) o5).$init(o7, o8);
        o7 = api.o2.y0.$allocate();
        i39 = 624;
        i40 = 0;
        o40 = null;
        i33 = 0;
        o33 = null;
        i38 = 0;
        o38 = null;
        o28 = o7;
        o29 = o1;
        o31 = o2;
        o32 = o3;
        o36 = o5;
        o37 = o4;
        ((api.o2.y0) o28).$init(o29, o30, o31, o32, o33, o34, o35, o36, o37, i38, i39, o40);
        o1 = api.o2.A0$d.$allocate();
        o2 = api.o2.K0.AdvancedLoggingLevel;
        ((api.o2.A0$d) o1).$init(o2);
        o43 = ((api.o2.u0) o14).b();
        o2 = api.o2.F0$g.$allocate();
        i3 = api.e.l.th;
        ((api.o2.F0$g) o2).$init(i3, o15, i0, o15);
        o50 = api.o2.p0.$allocate();
        o3 = api.o2.c$f.$allocate();
        ((api.o2.c$f) o3).$init(o6);
        o4 = api.z1.p.LogLevel;
        o35 = api.f7.V.c(o4);
        i37 = 190;
        i38 = 0;
        o38 = null;
        i30 = 0;
        o30 = null;
        i31 = 0;
        o31 = null;
        i32 = 0;
        o32 = null;
        i36 = 0;
        o36 = null;
        o28 = o50;
        o29 = o3;
        ((api.o2.p0) o28).$init(o29, o30, o31, o32, o33, o34, o35, o36, i37, o38);
        o3 = api.o2.t0$a.$allocate();
        o4 = api.o2.t0$c.$allocate();
        o5 = api.o2.c$g.$allocate();
        ((api.o2.c$g) o5).$init(o6);
        ((api.o2.t0$c) o4).$init(o5);
        ((api.o2.t0$a) o3).$init(o4);
        o4 = api.o2.y0.$allocate();
        i52 = 632;
        i53 = 0;
        o53 = null;
        i45 = 0;
        o45 = null;
        i46 = 0;
        o46 = null;
        i47 = 0;
        o47 = null;
        i48 = 0;
        o48 = null;
        i51 = 0;
        o51 = null;
        o41 = o4;
        o42 = o1;
        o44 = o2;
        o49 = o3;
        ((api.o2.y0) o41).$init(o42, o43, o44, o45, o46, o47, o48, o49, o50, i51, i52, o53);
        o1 = api.o2.y0.$allocate();
        o2 = api.o2.A0$d.$allocate();
        o3 = api.o2.K0.AdvancedExportLogs;
        ((api.o2.A0$d) o2).$init(o3);
        o30 = ((api.o2.u0) o14).b();
        o3 = api.o2.F0$g.$allocate();
        i5 = api.e.l.mh;
        ((api.o2.F0$g) o3).$init(i5, o15, i0, o15);
        o5 = api.o2.t0$a.$allocate();
        o8 = api.o2.t0$c.$allocate();
        o9 = api.o2.c$h.e;
        ((api.o2.t0$c) o8).$init(o9);
        ((api.o2.t0$a) o5).$init(o8);
        i39 = 888;
        i35 = 0;
        o35 = null;
        i37 = 0;
        o37 = null;
        i38 = 0;
        o38 = null;
        o28 = o1;
        o29 = o2;
        o31 = o3;
        o36 = o5;
        ((api.o2.y0) o28).$init(o29, o30, o31, o32, o33, o34, o35, o36, o37, i38, i39, o40);
        o2 = api.o2.y0.$allocate();
        o3 = api.o2.A0$d.$allocate();
        o5 = api.o2.K0.AdvancedLowLevel;
        ((api.o2.A0$d) o3).$init(o5);
        o43 = ((api.o2.u0) o14).b();
        o5 = api.o2.F0$g.$allocate();
        i8 = api.e.l.vh;
        ((api.o2.F0$g) o5).$init(i8, o15, i0, o15);
        o8 = api.o2.F0$g.$allocate();
        i9 = api.e.l.uh;
        ((api.o2.F0$g) o8).$init(i9, o15, i0, o15);
        o0 = api.o2.t0$d.$allocate();
        o9 = ((api.o2.C0) o16).k();
        ((api.o2.t0$d) o0).$init(o9);
        i52 = 880;
        i50 = 0;
        o50 = null;
        o41 = o2;
        o42 = o3;
        o44 = o5;
        o45 = o8;
        o49 = o0;
        ((api.o2.y0) o41).$init(o42, o43, o44, o45, o46, o47, o48, o49, o50, i51, i52, o53);
        o0 = o27;
        o0 = new api.o2.y0[] {(api.o2.y0) o0, (api.o2.y0) o7, (api.o2.y0) o4, (api.o2.y0) o1, (api.o2.y0) o2};
        o0 = api.f7.q.p(o0);
        return o0;
    }

    /** b(Lo2/l;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = api.o2.G0$a.a(self, arg1);
        return arg1;
    }
}
