package lowered.com.adguard.android.management.filtering;

/** com.adguard.android.management.filtering.b */
public final class b {
    /** Lcom/adguard/android/management/filtering/b$d; */
    public static Object t;
    /** LC3/n; */
    public static Object u;
    /** Landroid/content/Context; */
    public Object g;
    /** LE1/r; */
    public Object h;
    /** LE1/t; */
    public Object i;
    /** LF/b; */
    public Object j;
    /** Lh/d; */
    public Object k;
    /** LF5/f; */
    public Object l;
    /** Lm3/e; */
    public Object m;
    /** LE/d; */
    public Object n;
    /** LE/f; */
    public Object o;
    /** LQ3/a; */
    public Object p;
    /** Lm3/N; */
    public Object q;
    /** Le7/g; */
    public Object r;
    /** Lm3/L; */
    public Object s;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.management.filtering.b$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.management.filtering.b$d) o0).$init(o1);
        api.com.adguard.android.management.filtering.b.t = o0;
        o0 = api.C3.q.a;
        o1 = api.com.adguard.android.management.filtering.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.com.adguard.android.management.filtering.b.u = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LE1/r;LE1/t;LF/b;Lh/d;LF5/f;Lm3/e;LE/d;LE/f;LQ3/a;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11) throws Throwable {
        Object o0 = null;
        int iA4 = 0, iA5 = 0, iA6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "filteringSettingsStorage";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "filtersStorage";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "permissionsProvider";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "flmCrud";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "flmUpdate";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.p.g(arg10, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg11, o0);
        o0 = "safebrowsing";
        ((api.M3.a) self).$init(o0, arg11);
        ((api.com.adguard.android.management.filtering.b) self).g = arg1;
        ((api.com.adguard.android.management.filtering.b) self).h = arg2;
        ((api.com.adguard.android.management.filtering.b) self).i = arg3;
        ((api.com.adguard.android.management.filtering.b) self).j = arg4;
        ((api.com.adguard.android.management.filtering.b) self).k = arg5;
        ((api.com.adguard.android.management.filtering.b) self).l = arg6;
        ((api.com.adguard.android.management.filtering.b) self).m = arg7;
        ((api.com.adguard.android.management.filtering.b) self).n = arg8;
        ((api.com.adguard.android.management.filtering.b) self).o = arg9;
        ((api.com.adguard.android.management.filtering.b) self).p = arg10;
        ((api.com.adguard.android.management.filtering.b) self).q = arg11;
        arg1 = api.com.adguard.android.management.filtering.b$l.$allocate();
        ((api.com.adguard.android.management.filtering.b$l) arg1).$init(self);
        arg1 = api.e7.h.b(arg1);
        ((api.com.adguard.android.management.filtering.b) self).r = arg1;
        arg1 = "filtering-manager-permissions";
        arg1 = ((api.m3.N) arg11).b(arg1);
        ((api.com.adguard.android.management.filtering.b) self).s = arg1;
        arg1 = api.com.adguard.android.management.filtering.b$a.$allocate();
        ((api.com.adguard.android.management.filtering.b$a) arg1).$init(self);
        arg2 = api.h.d$e.class;
        arg3 = api.kotlin.jvm.internal.H.b(arg2);
        iA4 = 0;
        arg4 = null;
        iA5 = 0;
        arg5 = null;
        iA6 = 1;
        arg2 = arg7;
        arg7 = arg1;
        ((api.m3.e) arg2).b(arg3, iA4, iA5, iA6, arg7);
        arg1 = api.com.adguard.android.management.filtering.b.u;
        arg2 = "Filtering manager is initialized";
        ((api.C3.n) arg1).info(arg2);
        return;
    }

    /** A5()Lcom/adguard/android/management/filtering/b$d; */
    public static Object A5() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.management.filtering.b.t;
        return o0;
    }

    /** C7(Lcom/adguard/android/management/filtering/b;)LQ3/a; */
    public static Object C7(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).p;
        return arg1;
    }

    /** N6(Lcom/adguard/android/management/filtering/b;)LE/d; */
    public static Object N6(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).n;
        return arg1;
    }

    /** O2(Lcom/adguard/android/management/filtering/b;)Lh/d; */
    public static Object O2(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).k;
        return arg1;
    }

    /** S2(Lcom/adguard/android/management/filtering/b;)Lm3/e; */
    public static Object S2(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).m;
        return arg1;
    }

    /** T9(Lcom/adguard/android/management/filtering/b;)LF5/f; */
    public static Object T9(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).l;
        return arg1;
    }

    /** U0()LC3/n; */
    public static Object U0() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.management.filtering.b.u;
        return o0;
    }

    /** e2(Lcom/adguard/android/management/filtering/b;Ljava/util/Map;Lcom/adguard/android/management/filtering/b$e;Lkotlin/jvm/functions/Function2;)V */
    public static void e2(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.management.filtering.b) arg1).Cb(arg2, arg3, arg4);
        return;
    }

    /** fa(Lcom/adguard/android/management/filtering/b;Lcom/adguard/android/management/filtering/a$e;)Ljava/lang/String; */
    public static Object fa(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).sc(arg2);
        return arg1;
    }

    /** o7(Lcom/adguard/android/management/filtering/b;)LE/f; */
    public static Object o7(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).o;
        return arg1;
    }

    /** s6(Lcom/adguard/android/management/filtering/b;)Landroid/content/Context; */
    public static Object s6(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).g;
        return arg1;
    }

    /** wb(Lcom/adguard/android/management/filtering/b;)LF/b; */
    public static Object wb(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).j;
        return arg1;
    }

    /** xb(Lcom/adguard/android/management/filtering/b;)V */
    public static void xb(Object arg1) throws Throwable {
        ((api.com.adguard.android.management.filtering.b) arg1).Cc();
        return;
    }

    /** yb(Lcom/adguard/android/management/filtering/b;Lh/d$e;)V */
    public static void yb(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.management.filtering.b) arg1).Dc(arg2);
        return;
    }

    /** zb(Lcom/adguard/android/management/filtering/b;Lcom/adguard/corelibs/CoreLibs$UpdateResult;Ljava/lang/Exception;)Lcom/adguard/android/management/filtering/a$e; */
    public static Object zb(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.b) arg1).Lc(arg2, arg3);
        return arg1;
    }

    /** A()Z */
    public static int A(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).A();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).u();
                case 3:
                    return i0;
            }
        }
    }

    /** A3()Z */
    public static int A3(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).A3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).J();
                case 3:
                    return i0;
            }
        }
    }

    /** A4(Z)V */
    public static void A4(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).P3(oA1);
        return;
    }

    /** A6(Lp1/d;Z)V */
    public static void A6(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterWithMeta";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.p1.d) arg1).c();
                    i0 = ((api.p1.b) o0).c();
                    if (i0 != arg2) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).n;
                    i1 = ((api.p1.d) arg1).b();
                    arg1 = ((api.p1.d) arg1).a();
                    arg1 = ((api.p1.a) arg1).h();
                    ((api.E.d) o0).v(i1, arg1, arg2);
                    ((api.com.adguard.android.management.filtering.b) self).Cc();
                    return;
            }
        }
    }

    /** Ab(LV/c;)V */
    public static void Ab(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V.c) arg1).d();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.management.filtering.b) self).D8();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.android.management.filtering.b) self).v9(o0);
                case 3:
                    o0 = ((api.V.c) arg1).f();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).j();
                    if (i1 == i0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.android.management.filtering.b) self).G5(i0);
                case 6:
                    arg1 = ((api.V.c) arg1).v();
                    if (arg1 == null) { block = 9; continue; }
                case 7:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).x3();
                    i0 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    ((api.com.adguard.android.management.filtering.b) self).R1(arg1);
                case 9:
                    return;
            }
        }
    }

    /** Ac(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int Ac(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.management.filtering.b$h.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 9; continue; }
                case 1:
                    i1 = 2;
                    if (iA1 == i1) { block = 9; continue; }
                case 2:
                    i1 = 3;
                    if (iA1 == i1) { block = 9; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 8; continue; }
                case 4:
                    arg1 = ((api.com.adguard.android.management.filtering.b) self).L3(i1);
                    if (arg1 == null) { block = 7; continue; }
                case 5:
                    arg1 = ((api.p1.d) arg1).c();
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    i0 = ((api.p1.b) arg1).a();
                    block = 9; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                    block = 9; continue;
                case 8:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 9:
                    return i0;
            }
        }
    }

    /** B2()Z */
    public static int B2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).B2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).S();
                case 3:
                    return i0;
            }
        }
    }

    /** B5()V */
    public static void B5(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i0 = ((api.com.adguard.android.management.filtering.b$c) o0).a0();
        ((api.com.adguard.android.management.filtering.b) self).P8(i0);
        return;
    }

    /** B7(Z)V */
    public static void B7(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).n4(oA1);
        return;
    }

    /** Bb(LV/c;)V */
    public static void Bb(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.V.c) arg1).m();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    i0 = ((api.com.adguard.android.management.filtering.b) self).j3();
                    if (i0 == iA1) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.android.management.filtering.b) self).i5(iA1);
                case 3:
                    return;
            }
        }
    }

    /** Bc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int Bc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.management.filtering.b$h.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (iA1 == i1) { block = 9; continue; }
                case 1:
                    i2 = 2;
                    if (iA1 == i2) { block = 8; continue; }
                case 2:
                    i2 = 3;
                    if (iA1 == i2) { block = 8; continue; }
                case 3:
                    i1 = 4;
                    if (iA1 != i1) { block = 7; continue; }
                case 4:
                    iA1 = 17;
                    arg1 = ((api.com.adguard.android.management.filtering.b) self).L3(iA1);
                    if (arg1 == null) { block = 9; continue; }
                case 5:
                    arg1 = ((api.p1.d) arg1).c();
                    if (arg1 == null) { block = 9; continue; }
                case 6:
                    i0 = ((api.p1.b) arg1).a();
                    block = 9; continue;
                case 7:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 8:
                    i0 = i1;
                case 9:
                    return i0;
            }
        }
    }

    /** C()Z */
    public static int C(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).C();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).U();
                case 3:
                    return i0;
            }
        }
    }

    /** C0()Z */
    public static int C0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.adguard.android.management.filtering.b) self).c();
                        i0 = ((api.java.util.List) o0).size();
                        o1 = ((api.com.adguard.android.management.filtering.b) self).a();
                        i1 = ((api.java.util.List) o1).size();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    try {
                        o0 = ((api.com.adguard.android.management.filtering.b) self).a();
                        ((api.com.adguard.android.management.filtering.b) self).Jc(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    i0 = 1;
                    return i0;
                case 6:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** C1()Ljava/util/Map; */
    public static Object C1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).s;
        o1 = api.com.adguard.android.management.filtering.b$t.$allocate();
        ((api.com.adguard.android.management.filtering.b$t) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        o0 = ((api.m3.s) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** Cb(Ljava/util/Map;Lcom/adguard/android/management/filtering/b$e;Lkotlin/jvm/functions/Function2;)V */
    public static void Cb(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = api.f7.L.w(arg1);
        o0 = ((api.com.adguard.android.management.filtering.b) self).j;
        o1 = api.com.adguard.android.management.filtering.b$i.$allocate();
        ((api.com.adguard.android.management.filtering.b$i) o1).$init(self, arg1, arg2, arg3);
        ((api.F.b) o0).y(o1);
        arg1 = ((api.com.adguard.android.management.filtering.b) self).j;
        ((api.F.b) arg1).w();
        return;
    }

    /** Cc()V */
    public static void Cc(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).m;
        o1 = api.e4.b.$allocate();
        o2 = api.z1.p.FiltersMeta;
        ((api.e4.b) o1).$init(o2);
        o2 = api.e4.b.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        ((api.m3.e) o0).a(o2, o1);
        return;
    }

    /** D0()Z */
    public static int D0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.adguard.android.management.filtering.b) self).a();
                        i0 = ((api.java.util.List) o0).isEmpty();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    try {
                        o0 = api.f7.q.m();
                        ((api.com.adguard.android.management.filtering.b) self).Fc(o0);
                        o0 = api.f7.q.m();
                        ((api.com.adguard.android.management.filtering.b) self).Jc(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    i0 = 1;
                    return i0;
                case 6:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** D8()Ljava/lang/String; */
    public static Object D8(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).i;
                    o0 = ((api.E1.t) o0).C3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    o0 = ((api.com.adguard.android.management.filtering.b$c) o0).p();
                case 2:
                    return o0;
            }
        }
    }

    /** Da(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V */
    public static void Da(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    arg1 = ((api.com.adguard.android.management.filtering.b$c) arg1).z();
                case 2:
                    ((api.E1.r) o0).b4(arg1);
                    return;
            }
        }
    }

    /** Db(LV/c;)V */
    public static void Db(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).s;
        o1 = api.com.adguard.android.management.filtering.b$j.$allocate();
        ((api.com.adguard.android.management.filtering.b$j) o1).$init(arg1, self);
        arg1 = api.m3.Q.a(o0, o1);
        ((api.m3.s) arg1).c();
        return;
    }

    /** Dc(Lh/d$e;)V */
    public static void Dc(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).s;
        o1 = api.com.adguard.android.management.filtering.b$r.$allocate();
        ((api.com.adguard.android.management.filtering.b$r) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** E1(Ljava/lang/String;)V */
    public static void E1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.p.g(arg1, o0);
                        o0 = ((api.com.adguard.android.management.filtering.b) self).c();
                        i0 = ((api.java.util.List) o0).contains(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        o0 = ((api.com.adguard.android.management.filtering.b) self).c();
                        arg1 = api.f7.q.E0(o0, arg1);
                        ((api.com.adguard.android.management.filtering.b) self).Jc(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** E6(Z)V */
    public static void E6(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).o4(oA1);
        return;
    }

    /** Eb(LV/c;)V */
    public static void Eb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i13 = 0, i14 = 0, i16 = 0;
        long l11 = 0L, l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.V.c) arg1).x();
                    i2 = 0;
                    o2 = null;
                    i3 = 10;
                    i4 = 1;
                    if (o1 == null) { block = 54; continue; }
                case 1:
                    o5 = ((api.com.adguard.android.management.filtering.b) self).Jb();
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 2:
                    i7 = ((api.java.util.Iterator) o5).hasNext();
                    if (i7 == 0) { block = 5; continue; }
                case 3:
                    o7 = ((api.java.util.Iterator) o5).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.p1.d.class);
                    o8 = ((api.p1.d) o8).a();
                    o8 = ((api.p1.a) o8).c();
                    o9 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (o8 != o9) { block = 2; continue; }
                case 4:
                    ((api.java.util.Collection) o6).add(o7);
                    block = 2; continue;
                case 5:
                    o5 = api.java.util.ArrayList.$allocate();
                    i7 = api.f7.q.x(o6, i3);
                    ((api.java.util.ArrayList) o5).$init(i7);
                    o6 = ((api.java.lang.Iterable) o6).iterator();
                case 6:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 8; continue; }
                case 7:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.p1.d.class);
                    i7 = ((api.p1.d) o7).b();
                    o7 = api.java.lang.Integer.valueOf(i7);
                    ((api.java.util.Collection) o5).add(o7);
                    block = 6; continue;
                case 8:
                    o5 = api.x3.g.b(o5);
                    o5 = bridge.Runtime.cast(o5, api.java.util.List.class);
                    if (o5 == null) { block = 10; continue; }
                case 9:
                    o6 = ((api.com.adguard.android.management.filtering.b) o0).n;
                    ((api.E.d) o6).a(o5);
                case 10:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o6 = ((api.java.lang.Iterable) o1).iterator();
                case 11:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 14; continue; }
                case 12:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.e7.n.class);
                    o8 = ((api.e7.n) o8).c();
                    o8 = bridge.Runtime.cast(o8, api.p1.d.class);
                    o8 = ((api.p1.d) o8).a();
                    o8 = ((api.p1.a) o8).c();
                    o9 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (o8 != o9) { block = 11; continue; }
                case 13:
                    ((api.java.util.Collection) o5).add(o7);
                    block = 11; continue;
                case 14:
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 15:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 32; continue; }
                case 16:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.e7.n.class);
                    o7 = ((api.e7.n) o6).a();
                    o7 = bridge.Runtime.cast(o7, api.p1.d.class);
                    o6 = ((api.e7.n) o6).b();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o8 = ((api.com.adguard.android.management.filtering.b) o0).n;
                    o9 = ((api.p1.d) o7).a();
                    o9 = ((api.p1.a) o9).k();
                    if (o9 != null) { block = 18; continue; }
                case 17:
                    o9 = "";
                case 18:
                    i10 = 0;
                    o10 = null;
                    if (o6 == null) { block = 20; continue; }
                case 19:
                    o11 = api.java.io.File.$allocate();
                    ((api.java.io.File) o11).$init(o6);
                    block = 21; continue;
                case 20:
                    o11 = o10;
                case 21:
                    o6 = ((api.p1.d) o7).a();
                    o6 = ((api.p1.a) o6).g();
                    if (o6 == null) { block = 23; continue; }
                case 22:
                    l12 = ((api.java.util.Date) o6).getTime();
                    i6 = 1000;
                    l14 = (long) i6;
                    l12 = l12 / l14;
                    block = 24; continue;
                case 23:
                    l12 = 0L;
                case 24:
                    o6 = ((api.p1.d) o7).c();
                    i6 = ((api.p1.b) o6).a();
                    o14 = ((api.p1.d) o7).c();
                    i14 = ((api.p1.b) o14).c();
                    o15 = ((api.p1.d) o7).a();
                    o15 = ((api.p1.a) o15).h();
                    i16 = ((api.java.lang.CharSequence) o15).length();
                    if (i16 <= 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    o15 = o10;
                case 27:
                    o7 = ((api.p1.d) o7).a();
                    o7 = ((api.p1.a) o7).a();
                    if (o7 == null) { block = 30; continue; }
                case 28:
                    i16 = ((api.java.lang.CharSequence) o7).length();
                    if (i16 <= 0) { block = 30; continue; }
                case 29:
                    o16 = o7;
                    block = 31; continue;
                case 30:
                    o16 = o10;
                case 31:
                    o10 = o11;
                    l11 = l12;
                    i13 = i6;
                    ((api.E.d) o8).o(o9, o10, l11, i13, i14, o15, o16);
                    block = 15; continue;
                case 32:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 33:
                    i6 = ((api.java.util.Iterator) o1).hasNext();
                    if (i6 == 0) { block = 36; continue; }
                case 34:
                    o6 = ((api.java.util.Iterator) o1).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.e7.n.class);
                    o7 = ((api.e7.n) o7).c();
                    o7 = bridge.Runtime.cast(o7, api.p1.d.class);
                    o7 = ((api.p1.d) o7).a();
                    o7 = ((api.p1.a) o7).c();
                    o8 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (o7 == o8) { block = 33; continue; }
                case 35:
                    ((api.java.util.Collection) o5).add(o6);
                    block = 33; continue;
                case 36:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o6 = ((api.java.lang.Iterable) o5).iterator();
                case 37:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 40; continue; }
                case 38:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.e7.n.class);
                    o8 = ((api.e7.n) o8).c();
                    o8 = bridge.Runtime.cast(o8, api.p1.d.class);
                    o8 = ((api.p1.d) o8).c();
                    i8 = ((api.p1.b) o8).a();
                    if (i8 == 0) { block = 37; continue; }
                case 39:
                    ((api.java.util.Collection) o1).add(o7);
                    block = 37; continue;
                case 40:
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o6).$init(i7);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 41:
                    i7 = ((api.java.util.Iterator) o1).hasNext();
                    if (i7 == 0) { block = 43; continue; }
                case 42:
                    o7 = ((api.java.util.Iterator) o1).next();
                    o7 = bridge.Runtime.cast(o7, api.e7.n.class);
                    o7 = ((api.e7.n) o7).c();
                    o7 = bridge.Runtime.cast(o7, api.p1.d.class);
                    i7 = ((api.p1.d) o7).b();
                    o7 = api.java.lang.Integer.valueOf(i7);
                    ((api.java.util.Collection) o6).add(o7);
                    block = 41; continue;
                case 43:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 44:
                    i7 = ((api.java.util.Iterator) o5).hasNext();
                    if (i7 == 0) { block = 47; continue; }
                case 45:
                    o7 = ((api.java.util.Iterator) o5).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.e7.n.class);
                    o8 = ((api.e7.n) o8).c();
                    o8 = bridge.Runtime.cast(o8, api.p1.d.class);
                    o8 = ((api.p1.d) o8).c();
                    i8 = ((api.p1.b) o8).a();
                    i8 = i8 ^ i4;
                    if (i8 == 0) { block = 44; continue; }
                case 46:
                    ((api.java.util.Collection) o1).add(o7);
                    block = 44; continue;
                case 47:
                    o5 = api.java.util.ArrayList.$allocate();
                    i7 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o5).$init(i7);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 48:
                    i7 = ((api.java.util.Iterator) o1).hasNext();
                    if (i7 == 0) { block = 50; continue; }
                case 49:
                    o7 = ((api.java.util.Iterator) o1).next();
                    o7 = bridge.Runtime.cast(o7, api.e7.n.class);
                    o7 = ((api.e7.n) o7).c();
                    o7 = bridge.Runtime.cast(o7, api.p1.d.class);
                    i7 = ((api.p1.d) o7).b();
                    o7 = api.java.lang.Integer.valueOf(i7);
                    ((api.java.util.Collection) o5).add(o7);
                    block = 48; continue;
                case 50:
                    i1 = ((api.java.util.Collection) o6).isEmpty();
                    i1 = i1 ^ i4;
                    if (i1 == 0) { block = 52; continue; }
                case 51:
                    o1 = ((api.com.adguard.android.management.filtering.b) o0).n;
                    ((api.E.d) o1).d(o6, i4);
                case 52:
                    i1 = ((api.java.util.Collection) o5).isEmpty();
                    i1 = i1 ^ i4;
                    if (i1 == 0) { block = 54; continue; }
                case 53:
                    o1 = ((api.com.adguard.android.management.filtering.b) o0).n;
                    ((api.E.d) o1).d(o5, i2);
                case 54:
                    o1 = ((api.V.c) arg1).x();
                    if (o1 == null) { block = 56; continue; }
                case 55:
                    return;
                case 56:
                    o1 = ((api.V.c) arg1).g();
                    if (o1 == null) { block = 75; continue; }
                case 57:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o6 = ((api.java.lang.Iterable) o1).iterator();
                case 58:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 61; continue; }
                case 59:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.p1.d.class);
                    o8 = ((api.p1.d) o8).c();
                    i8 = ((api.p1.b) o8).a();
                    if (i8 == 0) { block = 58; continue; }
                case 60:
                    ((api.java.util.Collection) o5).add(o7);
                    block = 58; continue;
                case 61:
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = api.f7.q.x(o5, i3);
                    ((api.java.util.ArrayList) o6).$init(i7);
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 62:
                    i7 = ((api.java.util.Iterator) o5).hasNext();
                    if (i7 == 0) { block = 64; continue; }
                case 63:
                    o7 = ((api.java.util.Iterator) o5).next();
                    o7 = bridge.Runtime.cast(o7, api.p1.d.class);
                    i7 = ((api.p1.d) o7).b();
                    o7 = api.java.lang.Integer.valueOf(i7);
                    ((api.java.util.Collection) o6).add(o7);
                    block = 62; continue;
                case 64:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 65:
                    i7 = ((api.java.util.Iterator) o1).hasNext();
                    if (i7 == 0) { block = 68; continue; }
                case 66:
                    o7 = ((api.java.util.Iterator) o1).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.p1.d.class);
                    o8 = ((api.p1.d) o8).c();
                    i8 = ((api.p1.b) o8).a();
                    i8 = i8 ^ i4;
                    if (i8 == 0) { block = 65; continue; }
                case 67:
                    ((api.java.util.Collection) o5).add(o7);
                    block = 65; continue;
                case 68:
                    o1 = api.java.util.ArrayList.$allocate();
                    i3 = api.f7.q.x(o5, i3);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o3 = ((api.java.lang.Iterable) o5).iterator();
                case 69:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 71; continue; }
                case 70:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.p1.d.class);
                    i5 = ((api.p1.d) o5).b();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    ((api.java.util.Collection) o1).add(o5);
                    block = 69; continue;
                case 71:
                    i3 = ((api.java.util.Collection) o6).isEmpty();
                    i3 = i3 ^ i4;
                    if (i3 == 0) { block = 73; continue; }
                case 72:
                    o3 = ((api.com.adguard.android.management.filtering.b) o0).n;
                    ((api.E.d) o3).d(o6, i4);
                case 73:
                    i3 = ((api.java.util.Collection) o1).isEmpty();
                    i3 = i3 ^ i4;
                    if (i3 == 0) { block = 75; continue; }
                case 74:
                    o3 = ((api.com.adguard.android.management.filtering.b) o0).n;
                    ((api.E.d) o3).d(o1, i2);
                case 75:
                    return;
            }
        }
    }

    /** Ec(Lcom/adguard/android/management/filtering/a$c;)V */
    public static void Ec(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.a$c) arg1).d();
        o0 = ((api.com.adguard.android.management.filtering.a$d) o0).a();
        o0 = api.f7.q.Z0(o0);
        o0 = ((api.com.adguard.android.management.filtering.b) self).Tb(o0);
        ((api.com.adguard.android.management.filtering.a$c) arg1).g(o0);
        return;
    }

    /** F5(Z)V */
    public static void F5(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).n;
        i1 = 10;
        o1 = api.java.lang.Integer.valueOf(i1);
        o1 = api.f7.q.e(o1);
        ((api.E.d) o0).d(o1, arg1);
        return;
    }

    /** Fa(LD/h;)V */
    public static void Fa(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filteringSettings";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.D.h) arg1).w();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).I2();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.android.management.filtering.b) self).ub(i0);
                case 3:
                    o0 = ((api.D.h) arg1).t();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).O0();
                    if (i1 == i0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.android.management.filtering.b) self).E6(i0);
                case 6:
                    o0 = ((api.D.h) arg1).m();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).X0();
                    if (i1 == i0) { block = 9; continue; }
                case 8:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.b) self).b7(o0);
                case 9:
                    o0 = ((api.D.h) arg1).u();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).C();
                    if (i1 == i0) { block = 12; continue; }
                case 11:
                    ((api.com.adguard.android.management.filtering.b) self).A4(i0);
                case 12:
                    o0 = ((api.D.h) arg1).y();
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).H();
                    if (i1 == i0) { block = 15; continue; }
                case 14:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.b) self).c5(o0);
                case 15:
                    o0 = ((api.D.h) arg1).q();
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).V2();
                    if (i1 == i0) { block = 18; continue; }
                case 17:
                    ((api.com.adguard.android.management.filtering.b) self).ba(i0);
                case 18:
                    o0 = ((api.D.h) arg1).i();
                    if (o0 == null) { block = 21; continue; }
                case 19:
                    o1 = ((api.com.adguard.android.management.filtering.b) self).t3();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 21; continue; }
                case 20:
                    ((api.com.adguard.android.management.filtering.b) self).b4(o0);
                case 21:
                    o0 = ((api.D.h) arg1).n();
                    if (o0 == null) { block = 24; continue; }
                case 22:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).h();
                    if (i1 == i0) { block = 24; continue; }
                case 23:
                    ((api.com.adguard.android.management.filtering.b) self).w9(i0);
                case 24:
                    o0 = ((api.D.h) arg1).g();
                    if (o0 == null) { block = 27; continue; }
                case 25:
                    o1 = ((api.com.adguard.android.management.filtering.b) self).t2();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 27; continue; }
                case 26:
                    ((api.com.adguard.android.management.filtering.b) self).x5(o0);
                case 27:
                    o0 = ((api.D.h) arg1).o();
                    if (o0 == null) { block = 30; continue; }
                case 28:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).A3();
                    if (i1 == i0) { block = 30; continue; }
                case 29:
                    ((api.com.adguard.android.management.filtering.b) self).j7(i0);
                case 30:
                    o0 = ((api.D.h) arg1).h();
                    if (o0 == null) { block = 33; continue; }
                case 31:
                    o1 = ((api.com.adguard.android.management.filtering.b) self).k0();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 33; continue; }
                case 32:
                    ((api.com.adguard.android.management.filtering.b) self).Ic(o0);
                case 33:
                    o0 = ((api.D.h) arg1).a();
                    if (o0 == null) { block = 36; continue; }
                case 34:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).y1();
                    if (i1 == i0) { block = 36; continue; }
                case 35:
                    ((api.com.adguard.android.management.filtering.b) self).B7(i0);
                case 36:
                    o0 = ((api.D.h) arg1).b();
                    if (o0 == null) { block = 39; continue; }
                case 37:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).m2();
                    if (i1 == i0) { block = 39; continue; }
                case 38:
                    ((api.com.adguard.android.management.filtering.b) self).W5(i0);
                case 39:
                    o0 = ((api.D.h) arg1).d();
                    if (o0 == null) { block = 42; continue; }
                case 40:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).A();
                    if (i1 == i0) { block = 42; continue; }
                case 41:
                    ((api.com.adguard.android.management.filtering.b) self).Q3(i0);
                case 42:
                    o0 = ((api.D.h) arg1).k();
                    if (o0 == null) { block = 45; continue; }
                case 43:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).i0();
                    if (i1 == i0) { block = 45; continue; }
                case 44:
                    ((api.com.adguard.android.management.filtering.b) self).s5(i0);
                case 45:
                    o0 = ((api.D.h) arg1).j();
                    if (o0 == null) { block = 48; continue; }
                case 46:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).G3();
                    if (i1 == i0) { block = 48; continue; }
                case 47:
                    ((api.com.adguard.android.management.filtering.b) self).l6(i0);
                case 48:
                    o0 = ((api.D.h) arg1).s();
                    if (o0 == null) { block = 51; continue; }
                case 49:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).B2();
                    if (i1 == i0) { block = 51; continue; }
                case 50:
                    ((api.com.adguard.android.management.filtering.b) self).N8(i0);
                case 51:
                    o0 = ((api.D.h) arg1).r();
                    if (o0 == null) { block = 54; continue; }
                case 52:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).g1();
                    if (i1 == i0) { block = 54; continue; }
                case 53:
                    ((api.com.adguard.android.management.filtering.b) self).c9(i0);
                case 54:
                    o0 = ((api.D.h) arg1).v();
                    if (o0 == null) { block = 57; continue; }
                case 55:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).H1();
                    if (i1 == i0) { block = 57; continue; }
                case 56:
                    ((api.com.adguard.android.management.filtering.b) self).l9(i0);
                case 57:
                    o0 = ((api.D.h) arg1).p();
                    if (o0 == null) { block = 60; continue; }
                case 58:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).o();
                    if (i1 == i0) { block = 60; continue; }
                case 59:
                    ((api.com.adguard.android.management.filtering.b) self).r4(i0);
                case 60:
                    o0 = ((api.D.h) arg1).e();
                    if (o0 == null) { block = 63; continue; }
                case 61:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).j3();
                    if (i1 == i0) { block = 63; continue; }
                case 62:
                    ((api.com.adguard.android.management.filtering.b) self).i5(i0);
                case 63:
                    o0 = ((api.D.h) arg1).c();
                    if (o0 == null) { block = 66; continue; }
                case 64:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = 3;
                    o1 = ((api.com.adguard.android.management.filtering.b) self).L3(i1);
                    if (o1 == null) { block = 66; continue; }
                case 65:
                    ((api.com.adguard.android.management.filtering.b) self).Y9(o1, i0);
                case 66:
                    o0 = ((api.D.h) arg1).x();
                    if (o0 == null) { block = 69; continue; }
                case 67:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = 17;
                    o1 = ((api.com.adguard.android.management.filtering.b) self).L3(i1);
                    if (o1 == null) { block = 69; continue; }
                case 68:
                    ((api.com.adguard.android.management.filtering.b) self).Y9(o1, i0);
                case 69:
                    o0 = ((api.D.h) arg1).l();
                    i1 = 1;
                    if (o0 == null) { block = 73; continue; }
                case 70:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 71:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 73; continue; }
                case 72:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.p1.d.class);
                    ((api.com.adguard.android.management.filtering.b) self).Y9(o2, i1);
                    block = 71; continue;
                case 73:
                    arg1 = ((api.D.h) arg1).f();
                    if (arg1 == null) { block = 84; continue; }
                case 74:
                    o0 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    o0 = ((api.com.adguard.android.management.filtering.b) self).X5(o0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 75:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 84; continue; }
                case 76:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.D.a.class);
                    o3 = ((api.java.lang.Iterable) o0).iterator();
                case 77:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 80; continue; }
                case 78:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.p1.d.class);
                    o5 = ((api.p1.d) o5).a();
                    o5 = ((api.p1.a) o5).k();
                    o6 = ((api.D.a) o2).d();
                    i5 = api.kotlin.jvm.internal.p.b(o5, o6);
                    if (i5 == 0) { block = 77; continue; }
                case 79:
                    block = 81; continue;
                case 80:
                    i4 = 0;
                    o4 = null;
                case 81:
                    o4 = bridge.Runtime.cast(o4, api.p1.d.class);
                    if (o4 == null) { block = 83; continue; }
                case 82:
                    ((api.com.adguard.android.management.filtering.b) self).Y9(o4, i1);
                    block = 75; continue;
                case 83:
                    i3 = 0;
                    o3 = null;
                    ((api.com.adguard.android.management.filtering.b) self).r5(o2, i3);
                    block = 75; continue;
                case 84:
                    return;
            }
        }
    }

    /** Fb(LV/c;)V */
    public static void Fb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.V.c) arg1).c();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).p0();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.android.management.filtering.b) self).c6(i0);
                case 3:
                    o0 = ((api.V.c) arg1).H();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).T0();
                    if (i1 == i0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.android.management.filtering.b) self).e9(i0);
                case 6:
                    o0 = ((api.V.c) arg1).h();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).u();
                    if (i1 == i0) { block = 9; continue; }
                case 8:
                    ((api.com.adguard.android.management.filtering.b) self).H7(i0);
                case 9:
                    o0 = ((api.V.c) arg1).S();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).k1();
                    if (i1 == i0) { block = 12; continue; }
                case 11:
                    ((api.com.adguard.android.management.filtering.b) self).P8(i0);
                case 12:
                    ((api.com.adguard.android.management.filtering.b) self).Bb(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).Hb(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).Ib(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).Ab(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).Db(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).Eb(arg1);
                    return;
            }
        }
    }

    /** Fc(Ljava/util/List;)V */
    public static void Fc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).i;
        ((api.E1.t) o0).f(arg1);
        return;
    }

    /** G0()Lcom/adguard/android/storage/FilteringQuality; */
    public static Object G0(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).G0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.storage.FilteringQuality.Full;
                case 2:
                    return o0;
            }
        }
    }

    /** G3()Z */
    public static int G3(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).G3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).C();
                case 3:
                    return i0;
            }
        }
    }

    /** G5(Z)V */
    public static void G5(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).i;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.t) o0).y3(oA1);
        return;
    }

    /** G6()Ljava/util/List; */
    public static Object G6(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).fc();
                    o1 = ((api.com.adguard.android.management.filtering.b) self).Jb();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.p1.d.class);
                    o5 = ((api.p1.d) o4).c();
                    i5 = ((api.p1.b) o5).a();
                    if (i5 == 0) { block = 1; continue; }
                case 3:
                    o5 = ((api.p1.d) o4).a();
                    o5 = ((api.p1.a) o5).c();
                    if (o5 == null) { block = 1; continue; }
                case 4:
                    o4 = ((api.p1.d) o4).a();
                    o4 = ((api.p1.a) o4).c();
                    i4 = api.f7.q.b0(o0, o4);
                    if (i4 != 0) { block = 1; continue; }
                case 5:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 6:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(o2, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = ((api.java.lang.Iterable) o2).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.p1.d.class);
                    i2 = ((api.p1.d) o2).b();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 7; continue;
                case 9:
                    return o0;
            }
        }
    }

    /** Gb(Lcom/adguard/android/management/filtering/StealthModeLevel;)V */
    public static void Gb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.b) self).vc(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).E6(i0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).jc(arg1);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.b) self).b7(o0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).wc(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).A4(i0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).zc(arg1);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.b) self).c5(o0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).nc(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).ba(i0);
                    o0 = ((api.com.adguard.android.management.filtering.b) self).cc(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).b4(o0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).kc(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).w9(i0);
                    o0 = ((api.com.adguard.android.management.filtering.b) self).ac(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).x5(o0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).lc(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).j7(i0);
                    o0 = ((api.com.adguard.android.management.filtering.b) self).bc(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).Ic(o0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).Ub(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).B7(i0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).Vb(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).W5(i0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).Wb(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).Q3(i0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).ec(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).s5(i0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).dc(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).l6(i0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).uc(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).N8(i0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).tc(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).c9(i0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).Xb(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).sa(i0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).Yb(arg1);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.b) self).i8(o0);
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Zb(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).Da(o0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).yc(arg1);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.b) self).Qa(o0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).pc(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).Q5(i0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).qc(arg1);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.b) self).qa(o0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).oc(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).h6(i0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).rc(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).f9(i0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).xc(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).l9(i0);
                    i0 = ((api.com.adguard.android.management.filtering.b) self).mc(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).r4(i0);
                    i0 = 17;
                    o0 = ((api.com.adguard.android.management.filtering.b) self).L3(i0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.com.adguard.android.management.filtering.b) self).Bc(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).Y9(o0, i1);
                case 2:
                    i0 = 3;
                    o0 = ((api.com.adguard.android.management.filtering.b) self).L3(i0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.com.adguard.android.management.filtering.b) self).Ac(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).Y9(o0, iA1);
                case 4:
                    return;
            }
        }
    }

    /** Gc(Ljava/util/Set;)V */
    public static void Gc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.management.filtering.b) self).i;
        ((api.E1.t) o0).B3(arg1);
        return;
    }

    /** H()I */
    public static int H(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).H();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).Y();
                case 3:
                    return i0;
            }
        }
    }

    /** H1()Z */
    public static int H1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).H1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).V();
                case 3:
                    return i0;
            }
        }
    }

    /** H2()Z */
    public static int H2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).H2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).P();
                case 3:
                    return i0;
            }
        }
    }

    /** H7(Z)V */
    public static void H7(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).c4(oA1);
        return;
    }

    /** Hb(LV/c;)V */
    public static void Hb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V.c) arg1).O();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).I2();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.android.management.filtering.b) self).ub(i0);
                case 3:
                    o0 = ((api.V.c) arg1).K();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).O0();
                    if (i1 == i0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.android.management.filtering.b) self).E6(i0);
                case 6:
                    o0 = ((api.V.c) arg1).y();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).X0();
                    if (i1 == i0) { block = 9; continue; }
                case 8:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.b) self).b7(o0);
                case 9:
                    o0 = ((api.V.c) arg1).L();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).C();
                    if (i1 == i0) { block = 12; continue; }
                case 11:
                    ((api.com.adguard.android.management.filtering.b) self).A4(i0);
                case 12:
                    o0 = ((api.V.c) arg1).P();
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).H();
                    if (i1 == i0) { block = 15; continue; }
                case 14:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.b) self).c5(o0);
                case 15:
                    o0 = ((api.V.c) arg1).C();
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).V2();
                    if (i1 == i0) { block = 18; continue; }
                case 17:
                    ((api.com.adguard.android.management.filtering.b) self).ba(i0);
                case 18:
                    o0 = ((api.V.c) arg1).s();
                    if (o0 == null) { block = 21; continue; }
                case 19:
                    o1 = ((api.com.adguard.android.management.filtering.b) self).t3();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 21; continue; }
                case 20:
                    ((api.com.adguard.android.management.filtering.b) self).b4(o0);
                case 21:
                    o0 = ((api.V.c) arg1).z();
                    if (o0 == null) { block = 24; continue; }
                case 22:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).h();
                    if (i1 == i0) { block = 24; continue; }
                case 23:
                    ((api.com.adguard.android.management.filtering.b) self).w9(i0);
                case 24:
                    o0 = ((api.V.c) arg1).q();
                    if (o0 == null) { block = 27; continue; }
                case 25:
                    o1 = ((api.com.adguard.android.management.filtering.b) self).t2();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 27; continue; }
                case 26:
                    ((api.com.adguard.android.management.filtering.b) self).x5(o0);
                case 27:
                    o0 = ((api.V.c) arg1).A();
                    if (o0 == null) { block = 30; continue; }
                case 28:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).A3();
                    if (i1 == i0) { block = 30; continue; }
                case 29:
                    ((api.com.adguard.android.management.filtering.b) self).j7(i0);
                case 30:
                    o0 = ((api.V.c) arg1).r();
                    if (o0 == null) { block = 33; continue; }
                case 31:
                    o1 = ((api.com.adguard.android.management.filtering.b) self).k0();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 33; continue; }
                case 32:
                    ((api.com.adguard.android.management.filtering.b) self).Ic(o0);
                case 33:
                    o0 = ((api.V.c) arg1).j();
                    if (o0 == null) { block = 36; continue; }
                case 34:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).y1();
                    if (i1 == i0) { block = 36; continue; }
                case 35:
                    ((api.com.adguard.android.management.filtering.b) self).B7(i0);
                case 36:
                    o0 = ((api.V.c) arg1).k();
                    if (o0 == null) { block = 39; continue; }
                case 37:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).m2();
                    if (i1 == i0) { block = 39; continue; }
                case 38:
                    ((api.com.adguard.android.management.filtering.b) self).W5(i0);
                case 39:
                    o0 = ((api.V.c) arg1).l();
                    if (o0 == null) { block = 42; continue; }
                case 40:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).A();
                    if (i1 == i0) { block = 42; continue; }
                case 41:
                    ((api.com.adguard.android.management.filtering.b) self).Q3(i0);
                case 42:
                    o0 = ((api.V.c) arg1).u();
                    if (o0 == null) { block = 45; continue; }
                case 43:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).i0();
                    if (i1 == i0) { block = 45; continue; }
                case 44:
                    ((api.com.adguard.android.management.filtering.b) self).s5(i0);
                case 45:
                    o0 = ((api.V.c) arg1).t();
                    if (o0 == null) { block = 48; continue; }
                case 46:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).G3();
                    if (i1 == i0) { block = 48; continue; }
                case 47:
                    ((api.com.adguard.android.management.filtering.b) self).l6(i0);
                case 48:
                    o0 = ((api.V.c) arg1).J();
                    if (o0 == null) { block = 51; continue; }
                case 49:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).B2();
                    if (i1 == i0) { block = 51; continue; }
                case 50:
                    ((api.com.adguard.android.management.filtering.b) self).N8(i0);
                case 51:
                    o0 = ((api.V.c) arg1).I();
                    if (o0 == null) { block = 54; continue; }
                case 52:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).g1();
                    if (i1 == i0) { block = 54; continue; }
                case 53:
                    ((api.com.adguard.android.management.filtering.b) self).c9(i0);
                case 54:
                    o0 = ((api.V.c) arg1).M();
                    if (o0 == null) { block = 57; continue; }
                case 55:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).H1();
                    if (i1 == i0) { block = 57; continue; }
                case 56:
                    ((api.com.adguard.android.management.filtering.b) self).l9(i0);
                case 57:
                    o0 = ((api.V.c) arg1).B();
                    if (o0 == null) { block = 60; continue; }
                case 58:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).o();
                    if (i1 == i0) { block = 60; continue; }
                case 59:
                    ((api.com.adguard.android.management.filtering.b) self).r4(i0);
                case 60:
                    o0 = ((api.V.c) arg1).n();
                    if (o0 == null) { block = 63; continue; }
                case 61:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).b0();
                    if (i1 == i0) { block = 63; continue; }
                case 62:
                    ((api.com.adguard.android.management.filtering.b) self).sa(i0);
                case 63:
                    o0 = ((api.V.c) arg1).o();
                    if (o0 == null) { block = 66; continue; }
                case 64:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).p1();
                    if (i1 == i0) { block = 66; continue; }
                case 65:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.b) self).i8(o0);
                case 66:
                    o0 = ((api.V.c) arg1).p();
                    if (o0 == null) { block = 69; continue; }
                case 67:
                    o1 = ((api.com.adguard.android.management.filtering.b) self).m1();
                    if (o1 == o0) { block = 69; continue; }
                case 68:
                    ((api.com.adguard.android.management.filtering.b) self).Da(o0);
                case 69:
                    o0 = ((api.V.c) arg1).N();
                    if (o0 == null) { block = 72; continue; }
                case 70:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).n1();
                    if (i1 == i0) { block = 72; continue; }
                case 71:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.b) self).Qa(o0);
                case 72:
                    o0 = ((api.V.c) arg1).E();
                    if (o0 == null) { block = 75; continue; }
                case 73:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).S0();
                    if (i1 == i0) { block = 75; continue; }
                case 74:
                    ((api.com.adguard.android.management.filtering.b) self).Q5(i0);
                case 75:
                    o0 = ((api.V.c) arg1).F();
                    if (o0 == null) { block = 78; continue; }
                case 76:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).Q0();
                    if (i1 == i0) { block = 78; continue; }
                case 77:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.b) self).qa(o0);
                case 78:
                    o0 = ((api.V.c) arg1).D();
                    if (o0 == null) { block = 81; continue; }
                case 79:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).x0();
                    if (i1 == i0) { block = 81; continue; }
                case 80:
                    ((api.com.adguard.android.management.filtering.b) self).h6(i0);
                case 81:
                    arg1 = ((api.V.c) arg1).G();
                    if (arg1 == null) { block = 84; continue; }
                case 82:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    i0 = ((api.com.adguard.android.management.filtering.b) self).H2();
                    if (i0 == iA1) { block = 84; continue; }
                case 83:
                    ((api.com.adguard.android.management.filtering.b) self).f9(iA1);
                case 84:
                    return;
            }
        }
    }

    /** Hc(J)V */
    public static void Hc(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Long.valueOf(arg1);
        ((api.E1.r) o0).I3(oA1);
        return;
    }

    /** I2()Z */
    public static int I2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).I2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).X();
                case 3:
                    return i0;
            }
        }
    }

    /** I8(Lcom/adguard/android/model/filter/FilterGroup;)Le7/n; */
    public static Object I8(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "group";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.com.adguard.android.management.filtering.b) self).X5(arg1);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.p1.d.class);
                    o3 = ((api.p1.d) o3).c();
                    i3 = ((api.p1.b) o3).a();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 1; continue;
                case 4:
                    i0 = ((api.java.util.List) o0).size();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    iA1 = ((api.java.util.List) arg1).size();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    o1 = api.e7.n.$allocate();
                    ((api.e7.n) o1).$init(o0, arg1);
                    return o1;
            }
        }
    }

    /** Ib(LV/c;)V */
    public static void Ib(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V.c) arg1).R();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).d();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.android.management.filtering.b) self).j2(i0);
                case 3:
                    o0 = ((api.V.c) arg1).e();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.com.adguard.android.management.filtering.b) self).a();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.android.management.filtering.b) self).Fc(o0);
                case 6:
                    arg1 = ((api.V.c) arg1).w();
                    if (arg1 == null) { block = 9; continue; }
                case 7:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).c();
                    i0 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    ((api.com.adguard.android.management.filtering.b) self).Jc(arg1);
                case 9:
                    return;
            }
        }
    }

    /** Ic(Ljava/lang/String;)V */
    public static void Ic(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    arg1 = ((api.com.adguard.android.management.filtering.b$c) arg1).A();
                case 2:
                    ((api.E1.r) o0).a3(arg1);
                    return;
            }
        }
    }

    /** J5()Lcom/adguard/android/management/filtering/StealthModeLevel; */
    public static Object J5(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Kb();
        return o0;
    }

    /** Jb()Ljava/util/List; */
    public static Object Jb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).n;
                    o0 = ((api.E.d) o0).m();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.flm.protobuf.StoredFilterMetadata.class);
                    i3 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o3).getId();
                    i4 = -2147483648;
                    if (i3 == i4) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.E.e.n(o1);
                    return o0;
            }
        }
    }

    /** Jc(Ljava/util/List;)V */
    public static void Jc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).i;
        ((api.E1.t) o0).g(arg1);
        return;
    }

    /** Kb()Lcom/adguard/android/management/filtering/StealthModeLevel; */
    public static Object Kb(Object self) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.management.filtering.StealthModeLevel.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 45; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    i5 = ((api.com.adguard.android.management.filtering.b) self).O0();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).vc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 3:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).X0();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).jc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 4:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).C();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).wc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 5:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).H();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).zc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 6:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).V2();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).nc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 7:
                    o5 = ((api.com.adguard.android.management.filtering.b) self).t3();
                    o6 = ((api.com.adguard.android.management.filtering.b) self).cc(o4);
                    i5 = api.kotlin.jvm.internal.p.b(o5, o6);
                    if (i5 == 0) { block = 44; continue; }
                case 8:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).h();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).kc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 9:
                    o5 = ((api.com.adguard.android.management.filtering.b) self).t2();
                    o6 = ((api.com.adguard.android.management.filtering.b) self).ac(o4);
                    i5 = api.kotlin.jvm.internal.p.b(o5, o6);
                    if (i5 == 0) { block = 44; continue; }
                case 10:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).A3();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).lc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 11:
                    o5 = ((api.com.adguard.android.management.filtering.b) self).k0();
                    o6 = ((api.com.adguard.android.management.filtering.b) self).bc(o4);
                    i5 = api.kotlin.jvm.internal.p.b(o5, o6);
                    if (i5 == 0) { block = 44; continue; }
                case 12:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).y1();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).Ub(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 13:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).m2();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).Vb(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 14:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).A();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).Wb(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 15:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).i0();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).ec(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 16:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).G3();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).dc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 17:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).B2();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).uc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 18:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).g1();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).tc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 19:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).b0();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).Xb(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 20:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).p1();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).Yb(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 21:
                    o5 = ((api.com.adguard.android.management.filtering.b) self).m1();
                    o6 = ((api.com.adguard.android.management.filtering.b) self).Zb(o4);
                    if (o5 != o6) { block = 44; continue; }
                case 22:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).S0();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).pc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 23:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).Q0();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).qc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 24:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).n1();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).yc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 25:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).x0();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).oc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 26:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).H2();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).rc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 27:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).H1();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).xc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 28:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).o();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).mc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 29:
                    i5 = 17;
                    o5 = ((api.com.adguard.android.management.filtering.b) self).L3(i5);
                    i6 = 1;
                    if (o5 == null) { block = 36; continue; }
                case 30:
                    o5 = ((api.p1.d) o5).c();
                    if (o5 == null) { block = 36; continue; }
                case 31:
                    i5 = ((api.p1.b) o5).a();
                    i7 = ((api.com.adguard.android.management.filtering.b) self).Bc(o4);
                    if (i7 != i5) { block = 33; continue; }
                case 32:
                    i5 = i6;
                    block = 34; continue;
                case 33:
                    i5 = i2;
                case 34:
                    if (i5 != 0) { block = 36; continue; }
                case 35:
                    block = 44; continue;
                case 36:
                    i5 = 3;
                    o5 = ((api.com.adguard.android.management.filtering.b) self).L3(i5);
                    if (o5 == null) { block = 43; continue; }
                case 37:
                    o5 = ((api.p1.d) o5).c();
                    if (o5 == null) { block = 43; continue; }
                case 38:
                    i5 = ((api.p1.b) o5).a();
                    i7 = ((api.com.adguard.android.management.filtering.b) self).Ac(o4);
                    if (i7 != i5) { block = 40; continue; }
                case 39:
                    block = 41; continue;
                case 40:
                    i6 = i2;
                case 41:
                    if (i6 != 0) { block = 43; continue; }
                case 42:
                    block = 44; continue;
                case 43:
                    return o4;
                case 44:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 45:
                    o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
                    return o0;
            }
        }
    }

    /** Kc(Ljava/util/List;)Ljava/util/List; */
    public static Object Kc(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        i0 = 3;
        o0 = new api.kotlin.jvm.functions.Function1[i0];
        o1 = api.com.adguard.android.management.filtering.b$C.e;
        i2 = 0;
        o2 = null;
        ((Object[]) o0)[i2] = o1;
        o1 = api.com.adguard.android.management.filtering.b$D.e;
        i2 = 1;
        ((Object[]) o0)[i2] = o1;
        o1 = api.com.adguard.android.management.filtering.b$E.e;
        i2 = 2;
        ((Object[]) o0)[i2] = o1;
        o0 = api.i7.a.b(o0);
        arg1 = api.f7.q.S0(arg1, o0);
        return arg1;
    }

    /** L3(I)Lp1/d; */
    public static Object L3(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Jb();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.p1.d.class);
                    i2 = ((api.p1.d) o2).b();
                    if (i2 != arg1) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.p1.d.class);
                    return o1;
            }
        }
    }

    /** L8(Ljava/lang/String;)LD1/g; */
    public static Object L8(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "packageName";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.management.filtering.b) self).j;
        o1 = api.F.b$e.TrafficFiltering;
        arg1 = ((api.F.b) o0).m(o1, arg1);
        return arg1;
    }

    /** L9(Ljava/util/List;)V */
    public static void L9(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "filterIds";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.management.filtering.b) self).p7();
        o0 = api.f7.q.c1(o0);
        ((api.java.util.Set) o0).addAll(arg1);
        ((api.com.adguard.android.management.filtering.b) self).Gc(o0);
        return;
    }

    /** Lb()Lcom/adguard/android/management/filtering/a$c$a; */
    public static Object Lb(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.b) self).h();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.management.filtering.a$c$a.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).h();
                    o2 = ((api.com.adguard.android.management.filtering.b) self).t2();
                    ((api.com.adguard.android.management.filtering.a$c$a) o0).$init(i1, o2);
                    block = 3; continue;
                case 2:
                    o0 = api.com.adguard.android.management.filtering.a$c$a.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).h();
                    o2 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    o2 = ((api.com.adguard.android.management.filtering.b$c) o2).H();
                    ((api.com.adguard.android.management.filtering.a$c$a) o0).$init(i1, o2);
                case 3:
                    return o0;
            }
        }
    }

    /** Lc(Lcom/adguard/corelibs/CoreLibs$UpdateResult;Ljava/lang/Exception;)Lcom/adguard/android/management/filtering/a$e; */
    public static Object Lc(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.adguard.android.management.filtering.a$e$a.a;
                    block = 11; continue;
                case 2:
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg1 = api.com.adguard.android.management.filtering.a$e$a.a;
                    block = 11; continue;
                case 4:
                    l0 = ((api.com.adguard.corelibs.CoreLibs$UpdateResult) arg1).timeToNextUpdateSeconds;
                    l2 = 0L;
                    iA2 = Long.compare(l0, l2);
                    l4 = 1000L;
                    if (iA2 <= 0) { block = 7; continue; }
                case 5:
                    iA2 = ((api.com.adguard.corelibs.CoreLibs$UpdateResult) arg1).updated;
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.com.adguard.android.management.filtering.a$e$b.$allocate();
                    l0 = l0 * l4;
                    ((api.com.adguard.android.management.filtering.a$e$b) arg1).$init(l0);
                    block = 11; continue;
                case 7:
                    iA2 = Long.compare(l0, l2);
                    if (iA2 <= 0) { block = 10; continue; }
                case 8:
                    iA1 = ((api.com.adguard.corelibs.CoreLibs$UpdateResult) arg1).updated;
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    arg1 = api.com.adguard.android.management.filtering.a$e$c.$allocate();
                    l0 = l0 * l4;
                    ((api.com.adguard.android.management.filtering.a$e$c) arg1).$init(l0);
                    block = 11; continue;
                case 10:
                    arg1 = api.com.adguard.android.management.filtering.a$e$c.$allocate();
                    l0 = 3600000L;
                    ((api.com.adguard.android.management.filtering.a$e$c) arg1).$init(l0);
                case 11:
                    return arg1;
            }
        }
    }

    /** Mb()Lcom/adguard/android/management/filtering/a$c$b; */
    public static Object Mb(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.b) self).A3();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.management.filtering.a$c$b.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).A3();
                    o2 = ((api.com.adguard.android.management.filtering.b) self).k0();
                    ((api.com.adguard.android.management.filtering.a$c$b) o0).$init(i1, o2);
                    block = 3; continue;
                case 2:
                    o0 = api.com.adguard.android.management.filtering.a$c$b.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).A3();
                    o2 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    o2 = ((api.com.adguard.android.management.filtering.b$c) o2).A();
                    ((api.com.adguard.android.management.filtering.a$c$b) o0).$init(i1, o2);
                case 3:
                    return o0;
            }
        }
    }

    /** N8(Z)V */
    public static void N8(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).a4(oA1);
        return;
    }

    /** Nb()Lcom/adguard/android/management/filtering/a$c$c; */
    public static Object Nb(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.b) self).V2();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.management.filtering.a$c$c.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).V2();
                    o2 = ((api.com.adguard.android.management.filtering.b) self).t3();
                    ((api.com.adguard.android.management.filtering.a$c$c) o0).$init(i1, o2);
                    block = 3; continue;
                case 2:
                    o0 = api.com.adguard.android.management.filtering.a$c$c.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).V2();
                    o2 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    o2 = ((api.com.adguard.android.management.filtering.b$c) o2).B();
                    ((api.com.adguard.android.management.filtering.a$c$c) o0).$init(i1, o2);
                case 3:
                    return o0;
            }
        }
    }

    /** O0()Z */
    public static int O0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).O0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).T();
                case 3:
                    return i0;
            }
        }
    }

    /** O5(IZ)Lm3/s; */
    public static Object O5(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).s;
        o1 = api.com.adguard.android.management.filtering.b$A.$allocate();
        ((api.com.adguard.android.management.filtering.b$A) o1).$init(self, arg1, arg2);
        oA1 = api.m3.Q.a(o0, o1);
        return oA1;
    }

    /** O8()V */
    public static void O8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.adguard.android.management.filtering.b) self).i;
                        i1 = 0;
                        o1 = null;
                        ((api.E1.t) o0).f(o1);
                        o0 = ((api.com.adguard.android.management.filtering.b) self).i;
                        ((api.E1.t) o0).g(o1);
                        o0 = ((api.com.adguard.android.management.filtering.b) self).i;
                        ((api.E1.t) o0).h(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** Ob()Lcom/adguard/android/management/filtering/a$c$d; */
    public static Object Ob(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.b) self).O0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.management.filtering.a$c$d.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).O0();
                    i2 = ((api.com.adguard.android.management.filtering.b) self).X0();
                    ((api.com.adguard.android.management.filtering.a$c$d) o0).$init(i1, i2);
                    block = 3; continue;
                case 2:
                    o0 = api.com.adguard.android.management.filtering.a$c$d.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).O0();
                    o2 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i2 = ((api.com.adguard.android.management.filtering.b$c) o2).G();
                    ((api.com.adguard.android.management.filtering.a$c$d) o0).$init(i1, i2);
                case 3:
                    return o0;
            }
        }
    }

    /** P8(Z)V */
    public static void P8(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).Y3(oA1);
        return;
    }

    /** Pb()LV/c; */
    public static Object Pb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null, o47 = null, o48 = null, o49 = null, o50 = null;
        int i3 = 0, i4 = 0, i13 = 0, i14 = 0, i15 = 0, i38 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.java.io.File.$allocate();
                    o2 = ((api.com.adguard.android.management.filtering.b) o0).g;
                    o2 = ((api.android.content.Context) o2).getFilesDir();
                    o3 = "filters";
                    ((api.java.io.File) o1).$init(o2, o3);
                    ((api.java.io.File) o1).mkdirs();
                    o2 = ((api.com.adguard.android.management.filtering.b) self).C1();
                    i3 = ((api.com.adguard.android.management.filtering.b) self).p0();
                    o5 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).u();
                    o6 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).j3();
                    o7 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).T0();
                    o8 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).I2();
                    o9 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).O0();
                    o10 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).X0();
                    o11 = api.java.lang.Integer.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).C();
                    o12 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).H();
                    o13 = api.java.lang.Integer.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).V2();
                    o14 = api.java.lang.Boolean.valueOf(i3);
                    o15 = ((api.com.adguard.android.management.filtering.b) self).t3();
                    i3 = ((api.com.adguard.android.management.filtering.b) self).h();
                    o16 = api.java.lang.Boolean.valueOf(i3);
                    o17 = ((api.com.adguard.android.management.filtering.b) self).t2();
                    i3 = ((api.com.adguard.android.management.filtering.b) self).A3();
                    o18 = api.java.lang.Boolean.valueOf(i3);
                    o19 = ((api.com.adguard.android.management.filtering.b) self).k0();
                    i3 = ((api.com.adguard.android.management.filtering.b) self).y1();
                    o20 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).m2();
                    o21 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).A();
                    o22 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).i0();
                    o23 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).G3();
                    o24 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).B2();
                    o25 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).g1();
                    o26 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).b0();
                    o27 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).p1();
                    o28 = api.java.lang.Integer.valueOf(i3);
                    o29 = ((api.com.adguard.android.management.filtering.b) self).m1();
                    i3 = ((api.com.adguard.android.management.filtering.b) self).S0();
                    o30 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).Q0();
                    o31 = api.java.lang.Integer.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).n1();
                    o32 = api.java.lang.Integer.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).x0();
                    o33 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).H2();
                    o34 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).H1();
                    o35 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).o();
                    o36 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).k1();
                    o37 = api.java.lang.Boolean.valueOf(i3);
                    o3 = ((api.java.util.Map) o2).values();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 1:
                    i38 = ((api.java.util.Iterator) o3).hasNext();
                    o39 = o15;
                    i15 = 10;
                    if (i38 == 0) { block = 6; continue; }
                case 2:
                    o38 = ((api.java.util.Iterator) o3).next();
                    o38 = bridge.Runtime.cast(o38, api.F.a.class);
                    o40 = o3;
                    o3 = ((api.z1.m) o38).d();
                    o41 = o14;
                    o14 = api.java.util.ArrayList.$allocate();
                    i15 = api.f7.q.x(o3, i15);
                    ((api.java.util.ArrayList) o14).$init(i15);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 3:
                    i15 = ((api.java.util.Iterator) o3).hasNext();
                    if (i15 == 0) { block = 5; continue; }
                case 4:
                    o15 = ((api.java.util.Iterator) o3).next();
                    o15 = bridge.Runtime.cast(o15, api.java.lang.String.class);
                    o42 = o3;
                    o3 = ((api.z1.m) o38).a();
                    o3 = api.e7.t.a(o15, o3);
                    ((api.java.util.Collection) o14).add(o3);
                    o3 = o42;
                    block = 3; continue;
                case 5:
                    api.f7.q.C(o4, o14);
                    o15 = o39;
                    o3 = o40;
                    o14 = o41;
                    block = 1; continue;
                case 6:
                    o41 = o14;
                    o38 = api.f7.L.s(o4);
                    o2 = ((api.java.util.Map) o2).values();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 7:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 12; continue; }
                case 8:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.F.a.class);
                    o14 = ((api.z1.m) o4).d();
                    o40 = o2;
                    o2 = api.java.util.ArrayList.$allocate();
                    o42 = o13;
                    i13 = api.f7.q.x(o14, i15);
                    ((api.java.util.ArrayList) o2).$init(i13);
                    o13 = ((api.java.lang.Iterable) o14).iterator();
                case 9:
                    i14 = ((api.java.util.Iterator) o13).hasNext();
                    if (i14 == 0) { block = 11; continue; }
                case 10:
                    o14 = ((api.java.util.Iterator) o13).next();
                    o14 = bridge.Runtime.cast(o14, api.java.lang.String.class);
                    o15 = ((api.z1.m) o4).c();
                    o14 = api.e7.t.a(o14, o15);
                    ((api.java.util.Collection) o2).add(o14);
                    i15 = 10;
                    block = 9; continue;
                case 11:
                    api.f7.q.C(o3, o2);
                    o2 = o40;
                    o13 = o42;
                    i15 = 10;
                    block = 7; continue;
                case 12:
                    o42 = o13;
                    o2 = api.f7.L.s(o3);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).d();
                    o40 = api.java.lang.Boolean.valueOf(i3);
                    o3 = ((api.com.adguard.android.management.filtering.b) self).a();
                    o44 = ((api.com.adguard.android.management.filtering.b) self).c();
                    i4 = ((api.com.adguard.android.management.filtering.b) self).j();
                    o45 = api.java.lang.Boolean.valueOf(i4);
                    o46 = ((api.com.adguard.android.management.filtering.b) self).D8();
                    o48 = ((api.com.adguard.android.management.filtering.b) self).x3();
                    o4 = ((api.com.adguard.android.management.filtering.b) self).Jb();
                    o15 = api.java.util.ArrayList.$allocate();
                    i13 = 10;
                    i13 = api.f7.q.x(o4, i13);
                    ((api.java.util.ArrayList) o15).$init(i13);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 13:
                    i13 = ((api.java.util.Iterator) o4).hasNext();
                    if (i13 == 0) { block = 15; continue; }
                case 14:
                    o13 = ((api.java.util.Iterator) o4).next();
                    o13 = bridge.Runtime.cast(o13, api.p1.d.class);
                    o14 = api.java.io.File.$allocate();
                    o43 = o4;
                    i4 = ((api.p1.d) o13).b();
                    o49 = o3;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o50 = o2;
                    o2 = "filter_";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(i4);
                    o2 = ".txt";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.io.File) o14).$init(o1, o2);
                    o2 = ((api.java.io.File) o14).getAbsolutePath();
                    o3 = ((api.com.adguard.android.management.filtering.b) o0).n;
                    i4 = ((api.p1.d) o13).b();
                    api.kotlin.jvm.internal.p.d(o2);
                    ((api.E.d) o3).u(i4, o2);
                    o2 = api.e7.t.a(o13, o2);
                    ((api.java.util.Collection) o15).add(o2);
                    o4 = o43;
                    o3 = o49;
                    o2 = o50;
                    block = 13; continue;
                case 15:
                    o50 = o2;
                    o49 = o3;
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Annoyances;
                    o1 = ((api.com.adguard.android.management.filtering.b) o0).X5(o1);
                    o2 = api.com.adguard.android.model.filter.FilterGroup.Social;
                    o2 = ((api.com.adguard.android.management.filtering.b) o0).X5(o2);
                    o47 = api.f7.q.H0(o1, o2);
                    o1 = api.V.c.$allocate();
                    o4 = o1;
                    o13 = o42;
                    o14 = o41;
                    o2 = o15;
                    o15 = o39;
                    o39 = o50;
                    o41 = o49;
                    o42 = o44;
                    o43 = o45;
                    o44 = o46;
                    o45 = o48;
                    o46 = o2;
                    ((api.V.c) o4).$init(o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, o36, o37, o38, o39, o40, o41, o42, o43, o44, o45, o46, o47);
                    return o1;
            }
        }
    }

    /** Q0()I */
    public static int Q0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).Q0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).O();
                case 3:
                    return i0;
            }
        }
    }

    /** Q3(Z)V */
    public static void Q3(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).M3(oA1);
        return;
    }

    /** Q4(Lcom/adguard/android/model/filter/FilterGroup;)V */
    public static void Q4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "group";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.D.f.a;
                    o1 = ((api.com.adguard.android.management.filtering.b) self).g;
                    o0 = ((api.D.f) o0).a(o1);
                    o1 = ((api.com.adguard.android.management.filtering.b) self).Jb();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.p1.d.class);
                    o4 = ((api.p1.d) o4).a();
                    o4 = ((api.p1.a) o4).c();
                    if (o4 != arg1) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 4:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    o1 = ((api.java.lang.Iterable) o2).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.p1.d.class);
                    o5 = ((api.p1.d) o4).a();
                    i5 = ((api.p1.a) o5).j();
                    if (i5 == 0) { block = 5; continue; }
                case 7:
                    o4 = ((api.p1.d) o4).a();
                    i4 = ((api.p1.a) o4).n(o0);
                    if (i4 == 0) { block = 5; continue; }
                case 8:
                    ((api.java.util.Collection) arg1).add(o3);
                    block = 5; continue;
                case 9:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i3 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i3);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 10:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o3 = bridge.Runtime.cast(o3, api.p1.d.class);
                    i3 = ((api.p1.d) o3).b();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o0).add(o3);
                    block = 10; continue;
                case 12:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 13:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    i4 = 1;
                    if (i3 == 0) { block = 16; continue; }
                case 14:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.p1.d.class);
                    o6 = api.f7.q.d1(o0);
                    i5 = ((api.p1.d) o5).b();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    i5 = ((api.java.util.Set) o6).contains(o5);
                    i4 = i4 ^ i5;
                    if (i4 == 0) { block = 13; continue; }
                case 15:
                    ((api.java.util.Collection) arg1).add(o3);
                    block = 13; continue;
                case 16:
                    o2 = api.java.util.ArrayList.$allocate();
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o2).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 17:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.p1.d.class);
                    i1 = ((api.p1.d) o1).b();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.Collection) o2).add(o1);
                    block = 17; continue;
                case 19:
                    iA1 = ((api.java.util.Collection) o0).isEmpty();
                    iA1 = iA1 ^ i4;
                    if (iA1 == 0) { block = 21; continue; }
                case 20:
                    arg1 = ((api.com.adguard.android.management.filtering.b) self).n;
                    ((api.E.d) arg1).d(o0, i4);
                case 21:
                    iA1 = ((api.java.util.Collection) o2).isEmpty();
                    iA1 = iA1 ^ i4;
                    if (iA1 == 0) { block = 23; continue; }
                case 22:
                    arg1 = ((api.com.adguard.android.management.filtering.b) self).n;
                    i0 = 0;
                    o0 = null;
                    ((api.E.d) arg1).d(o2, i0);
                case 23:
                    ((api.com.adguard.android.management.filtering.b) self).Cc();
                    return;
            }
        }
    }

    /** Q5(Z)V */
    public static void Q5(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).N3(oA1);
        return;
    }

    /** Q6(I)Lm3/s; */
    public static Object Q6(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).s;
        o1 = api.com.adguard.android.management.filtering.b$v.$allocate();
        ((api.com.adguard.android.management.filtering.b$v) o1).$init(self, arg1);
        oA1 = api.m3.Q.a(o0, o1);
        return oA1;
    }

    /** Qa(Ljava/lang/Integer;)V */
    public static void Qa(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    iA1 = ((api.com.adguard.android.management.filtering.b$c) arg1).W();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    ((api.E1.r) o0).O3(arg1);
                    return;
            }
        }
    }

    /** Qb()Lcom/adguard/android/management/filtering/a$c$e; */
    public static Object Qb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o9 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.b) self).g1();
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    o0 = api.com.adguard.android.management.filtering.a$c$e.$allocate();
                    i2 = ((api.com.adguard.android.management.filtering.b) self).g1();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).b0();
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.com.adguard.android.management.filtering.b) self).p1();
                    i4 = i1;
                    block = 4; continue;
                case 3:
                    i4 = i3;
                case 4:
                    i1 = ((api.com.adguard.android.management.filtering.b) self).b0();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.com.adguard.android.management.filtering.b) self).m1();
                case 6:
                    o5 = o1;
                    block = 8; continue;
                case 7:
                    o1 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    o1 = ((api.com.adguard.android.management.filtering.b$c) o1).b0();
                    block = 6; continue;
                case 8:
                    i1 = ((api.com.adguard.android.management.filtering.b) self).S0();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    i1 = ((api.com.adguard.android.management.filtering.b) self).Q0();
                    i6 = i1;
                    block = 11; continue;
                case 10:
                    i6 = i3;
                case 11:
                    i7 = ((api.com.adguard.android.management.filtering.b) self).x0();
                    i8 = ((api.com.adguard.android.management.filtering.b) self).H2();
                    o1 = o0;
                    i3 = i4;
                    o4 = o5;
                    i5 = i6;
                    i6 = i7;
                    i7 = i8;
                    ((api.com.adguard.android.management.filtering.a$c$e) o1).$init(i2, i3, o4, i5, i6, i7);
                    block = 13; continue;
                case 12:
                    o0 = api.com.adguard.android.management.filtering.a$c$e.$allocate();
                    i10 = ((api.com.adguard.android.management.filtering.b) self).g1();
                    o1 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i11 = ((api.com.adguard.android.management.filtering.b$c) o1).y();
                    o1 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    o12 = ((api.com.adguard.android.management.filtering.b$c) o1).z();
                    o1 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i13 = ((api.com.adguard.android.management.filtering.b$c) o1).O();
                    o1 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i14 = ((api.com.adguard.android.management.filtering.b$c) o1).M();
                    o1 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i15 = ((api.com.adguard.android.management.filtering.b$c) o1).P();
                    o9 = o0;
                    ((api.com.adguard.android.management.filtering.a$c$e) o9).$init(i10, i11, o12, i13, i14, i15);
                case 13:
                    return o0;
            }
        }
    }

    /** R1(Ljava/lang/String;)V */
    public static void R1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.management.filtering.b) self).i;
        ((api.E1.t) o0).R1(arg1);
        return;
    }

    /** R9()V */
    public static void R9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        i1 = 0;
        o1 = null;
        ((api.E1.r) o0).i4(o1);
        return;
    }

    /** Rb()Lcom/adguard/android/management/filtering/a$c$g; */
    public static Object Rb(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.b) self).C();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.management.filtering.a$c$g.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).C();
                    i2 = ((api.com.adguard.android.management.filtering.b) self).H();
                    ((api.com.adguard.android.management.filtering.a$c$g) o0).$init(i1, i2);
                    block = 3; continue;
                case 2:
                    o0 = api.com.adguard.android.management.filtering.a$c$g.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).C();
                    o2 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i2 = ((api.com.adguard.android.management.filtering.b$c) o2).Y();
                    ((api.com.adguard.android.management.filtering.a$c$g) o0).$init(i1, i2);
                case 3:
                    return o0;
            }
        }
    }

    /** S0()Z */
    public static int S0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).S0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).N();
                case 3:
                    return i0;
            }
        }
    }

    /** Sa(Ljava/lang/String;)LD1/g; */
    public static Object Sa(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "packageName";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.management.filtering.b) self).j;
        o1 = api.F.b$e.AdBlocking;
        arg1 = ((api.F.b) o0).m(o1, arg1);
        return arg1;
    }

    /** Sb()Lcom/adguard/android/management/filtering/b$c; */
    public static Object Sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).r;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.management.filtering.b$c.class);
        return o0;
    }

    /** T0()Z */
    public static int T0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).T0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).Q();
                case 3:
                    return i0;
            }
        }
    }

    /** Tb(Ljava/util/List;)Ljava/util/Map; */
    public static Object Tb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i2 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o2 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.p1.d.class);
                    i3 = ((api.p1.d) o3).b();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o0).add(o3);
                    block = 1; continue;
                case 3:
                    o2 = ((api.com.adguard.android.management.filtering.b) self).n;
                    o0 = ((api.E.d) o2).g(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i4 = i3;
                    block = 6; continue;
                case 5:
                    i4 = i2;
                case 6:
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o0 = api.f7.q.m();
                case 8:
                    i5 = api.f7.q.x(o0, i1);
                    i5 = api.f7.L.d(i5);
                    i6 = 16;
                    i5 = api.z7.l.c(i5, i6);
                    o7 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o7).$init(i5);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 9:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.com.adguard.flm.protobuf.ActiveRulesInfoRaw.class);
                    i8 = ((api.com.adguard.flm.protobuf.ActiveRulesInfoRaw) o5).getFilter_id();
                    o8 = api.java.lang.Integer.valueOf(i8);
                    o5 = ((api.com.adguard.flm.protobuf.ActiveRulesInfoRaw) o5).getRules();
                    o5 = api.e7.t.a(o8, o5);
                    o8 = ((api.e7.n) o5).c();
                    o5 = ((api.e7.n) o5).d();
                    ((api.java.util.Map) o7).put(o8, o5);
                    block = 9; continue;
                case 11:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o5 = api.java.util.LinkedHashMap.$allocate();
                    i1 = api.f7.q.x(arg1, i1);
                    i1 = api.f7.L.d(i1);
                    i1 = api.z7.l.c(i1, i6);
                    ((api.java.util.LinkedHashMap) o5).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 12:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 16; continue; }
                case 13:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o6 = o1;
                    o6 = bridge.Runtime.cast(o6, api.p1.d.class);
                    i6 = ((api.p1.d) o6).b();
                    o6 = api.java.lang.Integer.valueOf(i6);
                    o6 = ((api.java.util.Map) o7).get(o6);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    if (o6 != null) { block = 15; continue; }
                case 14:
                    o6 = "";
                case 15:
                    ((api.java.util.Map) o5).put(o1, o6);
                    block = 12; continue;
                case 16:
                    arg1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) arg1).$init();
                    o1 = ((api.java.util.Map) o5).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 17:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 25; continue; }
                case 18:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o5).getKey();
                    o6 = bridge.Runtime.cast(o6, api.p1.d.class);
                    o7 = ((api.java.util.Map$Entry) o5).getValue();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    i7 = ((api.java.lang.CharSequence) o7).length();
                    if (i7 <= 0) { block = 20; continue; }
                case 19:
                    i7 = i3;
                    block = 21; continue;
                case 20:
                    i7 = i2;
                case 21:
                    if (i7 != 0) { block = 23; continue; }
                case 22:
                    o8 = api.com.adguard.android.management.filtering.b.u;
                    o9 = api.com.adguard.android.management.filtering.b$n.$allocate();
                    ((api.com.adguard.android.management.filtering.b$n) o9).$init(o6);
                    ((api.C3.n) o8).k(o9);
                    i6 = ((api.p1.d) o6).b();
                    o6 = api.java.lang.Integer.valueOf(i6);
                    ((api.java.util.List) o0).add(o6);
                case 23:
                    if (i7 == 0) { block = 17; continue; }
                case 24:
                    o6 = ((api.java.util.Map$Entry) o5).getKey();
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    ((api.java.util.Map) arg1).put(o6, o5);
                    block = 17; continue;
                case 25:
                    i1 = ((api.com.adguard.android.management.filtering.b) self).d();
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    o1 = api.com.adguard.android.management.filtering.b$g.c;
                    o2 = ((api.com.adguard.android.management.filtering.b) self).ic();
                    ((api.java.util.Map) arg1).put(o1, o2);
                case 27:
                    i1 = ((api.com.adguard.android.management.filtering.b) self).j();
                    if (i1 == 0) { block = 29; continue; }
                case 28:
                    o1 = api.com.adguard.android.management.filtering.b$b.c;
                    o2 = ((api.com.adguard.android.management.filtering.b) self).hc();
                    ((api.java.util.Map) arg1).put(o1, o2);
                case 29:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i1 = i1 ^ i3;
                    if (i1 == 0) { block = 31; continue; }
                case 30:
                    o1 = ((api.com.adguard.android.management.filtering.b) self).q;
                    o1 = ((api.m3.N) o1).getBackground();
                    o2 = api.com.adguard.android.management.filtering.b$m.$allocate();
                    ((api.com.adguard.android.management.filtering.b$m) o2).$init(o0, self, i4);
                    ((api.m3.P) o1).d(o2);
                case 31:
                    return arg1;
            }
        }
    }

    /** Ub(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int Ub(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).y1();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).a(arg1, i1);
        return iA1;
    }

    /** V2()Z */
    public static int V2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).V2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).L();
                case 3:
                    return i0;
            }
        }
    }

    /** V3()V */
    public static void V3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Jb();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.p1.d.class);
                    o3 = ((api.p1.d) o3).a();
                    o3 = ((api.p1.a) o3).c();
                    o4 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (o3 != o4) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.p1.d.class);
                    i2 = ((api.p1.d) o2).b();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 5; continue;
                case 7:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.com.adguard.android.management.filtering.b) self).n;
                    ((api.E.d) o1).a(o0);
                case 9:
                    ((api.com.adguard.android.management.filtering.b) self).Cc();
                    return;
            }
        }
    }

    /** Vb(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int Vb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).m2();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).b(arg1, i1);
        return iA1;
    }

    /** W5(Z)V */
    public static void W5(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).H3(oA1);
        return;
    }

    /** Wb(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int Wb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).A();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).c(arg1, i1);
        return iA1;
    }

    /** X0()I */
    public static int X0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).X0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).G();
                case 3:
                    return i0;
            }
        }
    }

    /** X4()Lm3/s; */
    public static Object X4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).s;
        o1 = api.com.adguard.android.management.filtering.b$x.$allocate();
        ((api.com.adguard.android.management.filtering.b$x) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        return o0;
    }

    /** X5(Lcom/adguard/android/model/filter/FilterGroup;)Ljava/util/List; */
    public static Object X5(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "group";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Jb();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.p1.d.class);
                    o3 = ((api.p1.d) o3).a();
                    o3 = ((api.p1.a) o3).c();
                    if (o3 != arg1) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    arg1 = ((api.com.adguard.android.management.filtering.b) self).Kc(o1);
                    return arg1;
            }
        }
    }

    /** Xb(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int Xb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).b0();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).d(arg1, i1);
        return iA1;
    }

    /** Y9(Lp1/d;Z)V */
    public static void Y9(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterWithMeta";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.p1.d) arg1).c();
                    i0 = ((api.p1.b) o0).a();
                    if (i0 != arg2) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).n;
                    iA1 = ((api.p1.d) arg1).b();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    arg1 = api.f7.q.e(arg1);
                    ((api.E.d) o0).d(arg1, arg2);
                    ((api.com.adguard.android.management.filtering.b) self).Cc();
                    return;
            }
        }
    }

    /** Yb(Lcom/adguard/android/management/filtering/StealthModeLevel;)I */
    public static int Yb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).p1();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).e(arg1, i1);
        return iA1;
    }

    /** Z2()J */
    public static long Z2(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).Z2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    l0 = ((api.com.adguard.android.management.filtering.b$c) o0).w();
                case 3:
                    return l0;
            }
        }
    }

    /** Zb(Lcom/adguard/android/management/filtering/StealthModeLevel;)Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy; */
    public static Object Zb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        o1 = ((api.com.adguard.android.management.filtering.b) self).m1();
        arg1 = ((api.com.adguard.android.management.filtering.b$c) o0).f(arg1, o1);
        return arg1;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).i;
                    o0 = ((api.E1.t) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    o0 = ((api.com.adguard.android.management.filtering.b$c) o0).n();
                case 2:
                    return o0;
            }
        }
    }

    /** a3(Ljava/lang/String;)V */
    public static void a3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        ((api.E1.r) o0).a3(arg1);
        return;
    }

    /** a9(Z)Lcom/adguard/android/management/filtering/a$c; */
    public static Object a9(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.adguard.android.management.filtering.b) self).b(arg1);
        ((api.com.adguard.android.management.filtering.b) self).Ec(oA1);
        return oA1;
    }

    /** ac(Lcom/adguard/android/management/filtering/StealthModeLevel;)Ljava/lang/String; */
    public static Object ac(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        o1 = ((api.com.adguard.android.management.filtering.b) self).t2();
        arg1 = ((api.com.adguard.android.management.filtering.b$c) o0).g(arg1, o1);
        return arg1;
    }

    /** b(Z)Lcom/adguard/android/management/filtering/a$c; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o26 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i27 = 0, i28 = 0, i29 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).gc(arg1);
                    o2 = api.f7.q.d1(o0);
                    i3 = ((api.com.adguard.android.management.filtering.b) self).d();
                    o0 = ((api.com.adguard.android.management.filtering.b) self).ic();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).d();
                    i7 = 0;
                    o7 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = o7;
                case 3:
                    o1 = "";
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o4 = o1;
                    block = 6; continue;
                case 5:
                    o4 = o0;
                case 6:
                    i5 = ((api.com.adguard.android.management.filtering.b) self).j();
                    o0 = ((api.com.adguard.android.management.filtering.b) self).hc();
                    i6 = ((api.com.adguard.android.management.filtering.b) self).j();
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = o7;
                case 9:
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    o6 = o1;
                    block = 12; continue;
                case 11:
                    o6 = o0;
                case 12:
                    o13 = api.com.adguard.android.management.filtering.a$d.$allocate();
                    o1 = o13;
                    ((api.com.adguard.android.management.filtering.a$d) o1).$init(o2, i3, o4, i5, o6);
                    o9 = ((api.com.adguard.android.management.filtering.b) self).G0();
                    i0 = ((api.com.adguard.android.management.filtering.b) self).j3();
                    if (i0 == 0) { block = 16; continue; }
                case 13:
                    if (arg1 == 0) { block = 16; continue; }
                case 14:
                    i0 = 1;
                case 15:
                    i10 = i0;
                    block = 17; continue;
                case 16:
                    i0 = 0;
                    o0 = null;
                    block = 15; continue;
                case 17:
                    i11 = ((api.com.adguard.android.management.filtering.b) self).k1();
                    o0 = api.com.adguard.android.management.filtering.a$c$f.$allocate();
                    o15 = ((api.com.adguard.android.management.filtering.b) self).Ob();
                    o16 = ((api.com.adguard.android.management.filtering.b) self).Rb();
                    o17 = ((api.com.adguard.android.management.filtering.b) self).Nb();
                    o18 = ((api.com.adguard.android.management.filtering.b) self).Lb();
                    o19 = ((api.com.adguard.android.management.filtering.b) self).Mb();
                    i20 = ((api.com.adguard.android.management.filtering.b) self).y1();
                    i21 = ((api.com.adguard.android.management.filtering.b) self).m2();
                    i22 = ((api.com.adguard.android.management.filtering.b) self).A();
                    i23 = ((api.com.adguard.android.management.filtering.b) self).i0();
                    i24 = ((api.com.adguard.android.management.filtering.b) self).G3();
                    i25 = ((api.com.adguard.android.management.filtering.b) self).B2();
                    o26 = ((api.com.adguard.android.management.filtering.b) self).Qb();
                    i27 = ((api.com.adguard.android.management.filtering.b) self).n1();
                    i28 = ((api.com.adguard.android.management.filtering.b) self).H1();
                    i29 = ((api.com.adguard.android.management.filtering.b) self).o();
                    o14 = o0;
                    ((api.com.adguard.android.management.filtering.a$c$f) o14).$init(o15, o16, o17, o18, o19, i20, i21, i22, i23, i24, i25, o26, i27, i28, i29);
                    i1 = ((api.com.adguard.android.management.filtering.b) self).I2();
                    if (i1 == 0) { block = 20; continue; }
                case 18:
                    if (arg1 == 0) { block = 20; continue; }
                case 19:
                    o12 = o0;
                    block = 21; continue;
                case 20:
                    o12 = o7;
                case 21:
                    o0 = api.com.adguard.android.management.filtering.a$c.$allocate();
                    o8 = o0;
                    ((api.com.adguard.android.management.filtering.a$c) o8).$init(o9, i10, i11, o12, o13);
                    return o0;
            }
        }
    }

    /** b0()Z */
    public static int b0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).b0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).x();
                case 3:
                    return i0;
            }
        }
    }

    /** b1(Ljava/util/List;Ljava/util/List;)V */
    public static void b1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rules";
                        api.kotlin.jvm.internal.p.g(arg1, o0);
                        o0 = "disabledRules";
                        api.kotlin.jvm.internal.p.g(arg2, o0);
                        ((api.com.adguard.android.management.filtering.b) self).Fc(arg1);
                        ((api.com.adguard.android.management.filtering.b) self).Jc(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b4(Ljava/lang/String;)V */
    public static void b4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    arg1 = ((api.com.adguard.android.management.filtering.b$c) arg1).B();
                case 2:
                    ((api.E1.r) o0).K3(arg1);
                    return;
            }
        }
    }

    /** b7(Ljava/lang/Integer;)V */
    public static void b7(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    iA1 = ((api.com.adguard.android.management.filtering.b$c) arg1).G();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    ((api.E1.r) o0).X3(arg1);
                    return;
            }
        }
    }

    /** ba(Z)V */
    public static void ba(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).W3(oA1);
        return;
    }

    /** bb()Ljava/util/List; */
    public static Object bb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).j;
                    o0 = ((api.F.b) o0).r();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.D1.g.class);
                    o2 = ((api.D1.g) o2).a();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** bc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Ljava/lang/String; */
    public static Object bc(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        o1 = ((api.com.adguard.android.management.filtering.b) self).k0();
        arg1 = ((api.com.adguard.android.management.filtering.b$c) o0).h(arg1, o1);
        return arg1;
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).i;
                    o0 = ((api.E1.t) o0).c();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    o0 = ((api.com.adguard.android.management.filtering.b$c) o0).F();
                case 2:
                    return o0;
            }
        }
    }

    /** c4(Lp1/d;ILjava/lang/String;)Lp1/d; */
    public static Object c4(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA2 = null;
        int i4 = 0, i5 = 0, i6 = 0, i9 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = "filterWithMeta";
                    api.kotlin.jvm.internal.p.g(arg1, oA2);
                    oA2 = "filterBody";
                    api.kotlin.jvm.internal.p.g(arg3, oA2);
                    o0 = ((api.com.adguard.android.management.filtering.b) self).n;
                    oA2 = ((api.p1.d) arg1).a();
                    oA2 = ((api.p1.a) oA2).k();
                    if (oA2 != null) { block = 2; continue; }
                case 1:
                    oA2 = "";
                case 2:
                    o1 = oA2;
                    oA2 = ((api.p1.d) arg1).a();
                    oA2 = ((api.p1.a) oA2).g();
                    if (oA2 == null) { block = 4; continue; }
                case 3:
                    l2 = ((api.java.util.Date) oA2).getTime();
                    arg2 = 1000;
                    l4 = (long) arg2;
                    l2 = l2 / l4;
                    block = 5; continue;
                case 4:
                    l2 = 0L;
                case 5:
                    oA2 = ((api.p1.d) arg1).c();
                    i4 = ((api.p1.b) oA2).a();
                    oA2 = ((api.p1.d) arg1).c();
                    i5 = ((api.p1.b) oA2).c();
                    oA2 = ((api.p1.d) arg1).a();
                    oA2 = ((api.p1.a) oA2).h();
                    i6 = ((api.java.lang.CharSequence) oA2).length();
                    i9 = 0;
                    o9 = null;
                    if (i6 <= 0) { block = 7; continue; }
                case 6:
                    o7 = oA2;
                    block = 8; continue;
                case 7:
                    o7 = o9;
                case 8:
                    arg1 = ((api.p1.d) arg1).a();
                    arg1 = ((api.p1.a) arg1).a();
                    if (arg1 == null) { block = 13; continue; }
                case 9:
                    arg2 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 <= 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg1 = o9;
                case 12:
                    o8 = arg1;
                    block = 14; continue;
                case 13:
                    o8 = o9;
                case 14:
                    o6 = arg3;
                    arg1 = ((api.E.d) o0).p(o1, l2, i4, i5, o6, o7, o8);
                    if (arg1 != null) { block = 16; continue; }
                case 15:
                    return o9;
                case 16:
                    ((api.com.adguard.android.management.filtering.b) self).Cc();
                    arg1 = api.E.e.l(arg1);
                    return arg1;
            }
        }
    }

    /** c5(Ljava/lang/Integer;)V */
    public static void c5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    iA1 = ((api.com.adguard.android.management.filtering.b$c) arg1).Y();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    ((api.E1.r) o0).h4(arg1);
                    return;
            }
        }
    }

    /** c6(Z)V */
    public static void c6(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).L3(oA1);
        return;
    }

    /** c9(Z)V */
    public static void c9(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).S3(oA1);
        return;
    }

    /** cc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Ljava/lang/String; */
    public static Object cc(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        o1 = ((api.com.adguard.android.management.filtering.b) self).t3();
        arg1 = ((api.com.adguard.android.management.filtering.b$c) o0).i(arg1, o1);
        return arg1;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).i;
                    o0 = ((api.E1.t) o0).d();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).Z();
                case 3:
                    return i0;
            }
        }
    }

    /** d7(I)Lm3/s; */
    public static Object d7(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).s;
        o1 = api.com.adguard.android.management.filtering.b$w.$allocate();
        ((api.com.adguard.android.management.filtering.b$w) o1).$init(self, arg1);
        oA1 = api.m3.Q.a(o0, o1);
        return oA1;
    }

    /** dc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int dc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).G3();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).j(arg1, i1);
        return iA1;
    }

    /** e9(Z)V */
    public static void e9(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).T3(oA1);
        return;
    }

    /** ec(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int ec(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).i0();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).k(arg1, i1);
        return iA1;
    }

    /** f5()V */
    public static void f5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        i1 = 0;
        o1 = null;
        ((api.E1.r) o0).V3(o1);
        ((api.E1.r) o0).o4(o1);
        ((api.E1.r) o0).X3(o1);
        ((api.E1.r) o0).P3(o1);
        ((api.E1.r) o0).h4(o1);
        ((api.E1.r) o0).W3(o1);
        ((api.E1.r) o0).K3(o1);
        ((api.E1.r) o0).d4(o1);
        ((api.E1.r) o0).e4(o1);
        ((api.E1.r) o0).k4(o1);
        ((api.E1.r) o0).a3(o1);
        ((api.E1.r) o0).n4(o1);
        ((api.E1.r) o0).H3(o1);
        ((api.E1.r) o0).M3(o1);
        ((api.E1.r) o0).j4(o1);
        ((api.E1.r) o0).l4(o1);
        ((api.E1.r) o0).a4(o1);
        ((api.E1.r) o0).g4(o1);
        ((api.E1.r) o0).U3(o1);
        ((api.E1.r) o0).S3(o1);
        ((api.E1.r) o0).R3(o1);
        ((api.E1.r) o0).J3(o1);
        ((api.E1.r) o0).b4(o1);
        ((api.E1.r) o0).N3(o1);
        ((api.E1.r) o0).Q3(o1);
        ((api.E1.r) o0).O3(o1);
        ((api.E1.r) o0).m4(o1);
        ((api.E1.r) o0).f4(o1);
        return;
    }

    /** f8()Z */
    public static int f8(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Jb();
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.p1.d.class);
                    o1 = ((api.p1.d) o1).c();
                    i1 = ((api.p1.b) o1).a();
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** f9(Z)V */
    public static void f9(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).f4(oA1);
        return;
    }

    /** fc()Ljava/util/HashSet; */
    public static Object fc(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).p0();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o1 = api.com.adguard.android.management.filtering.a.b;
                    o1 = ((api.com.adguard.android.management.filtering.a$b) o1).a();
                    ((api.java.util.AbstractCollection) o0).addAll(o1);
                case 2:
                    i1 = ((api.com.adguard.android.management.filtering.b) self).T0();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Language;
                    ((api.java.util.HashSet) o0).add(o1);
                case 4:
                    i1 = ((api.com.adguard.android.management.filtering.b) self).u();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o1 = api.com.adguard.android.management.filtering.a.b;
                    o1 = ((api.com.adguard.android.management.filtering.a$b) o1).c();
                    ((api.java.util.AbstractCollection) o0).addAll(o1);
                case 6:
                    i1 = ((api.com.adguard.android.management.filtering.b) self).I2();
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Privacy;
                    ((api.java.util.HashSet) o0).add(o1);
                case 8:
                    return o0;
            }
        }
    }

    /** g1()Z */
    public static int g1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).g1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).R();
                case 3:
                    return i0;
            }
        }
    }

    /** g3(Ljava/lang/String;)V */
    public static void g3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.p.g(arg1, o0);
                        o0 = ((api.com.adguard.android.management.filtering.b) self).c();
                        o0 = api.f7.q.E0(o0, arg1);
                        ((api.com.adguard.android.management.filtering.b) self).Jc(o0);
                        o0 = ((api.com.adguard.android.management.filtering.b) self).a();
                        arg1 = api.f7.q.E0(o0, arg1);
                        ((api.com.adguard.android.management.filtering.b) self).Fc(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g7(Ljava/lang/String;)LD/a; */
    public static Object g7(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.com.adguard.android.management.filtering.b.u;
                    o1 = "Request \'provide filter info sync\' received";
                    ((api.C3.n) o0).info(o1);
                    o0 = ((api.com.adguard.android.management.filtering.b) self).n;
                    o0 = ((api.E.d) o0).f(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = api.D.a.$allocate();
                    o3 = ((api.com.adguard.flm.protobuf.FilterListMetadataWithBody) o0).getFilter_body();
                    ((api.D.a) o2).$init(o1, o3, arg1);
                    arg1 = ((api.com.adguard.flm.protobuf.FilterListMetadataWithBody) o0).getMetadata();
                    if (arg1 == null) { block = 11; continue; }
                case 3:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListMetadata) arg1).getTitle();
                    i0 = api.N8.o.y(o0);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListMetadata) arg1).getTitle();
                    ((api.D.a) o2).i(o0);
                case 5:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListMetadata) arg1).getDescription();
                    i0 = api.N8.o.y(o0);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListMetadata) arg1).getDescription();
                    ((api.D.a) o2).g(o0);
                case 7:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListMetadata) arg1).getHomepage();
                    i0 = api.N8.o.y(o0);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListMetadata) arg1).getHomepage();
                    ((api.D.a) o2).h(o0);
                case 9:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListMetadata) arg1).getVersion();
                    i0 = api.N8.o.y(o0);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.adguard.flm.protobuf.FilterListMetadata) arg1).getVersion();
                    ((api.D.a) o2).j(arg1);
                case 11:
                    return o2;
            }
        }
    }

    /** g9()Ljava/util/List; */
    public static Object g9(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).j;
                    o0 = ((api.F.b) o0).l();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.D1.g.class);
                    o2 = ((api.D1.g) o2).a();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** gc(Z)Ljava/util/List; */
    public static Object gc(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Jb();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.p1.d.class);
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    o4 = api.com.adguard.android.management.filtering.a.b;
                    o4 = ((api.com.adguard.android.management.filtering.a$b) o4).f();
                    o5 = ((api.p1.d) o3).a();
                    o5 = ((api.p1.a) o5).c();
                    i4 = api.f7.q.b0(o4, o5);
                    if (i4 != 0) { block = 1; continue; }
                case 4:
                    o4 = ((api.com.adguard.android.management.filtering.b) self).fc();
                    o5 = ((api.p1.d) o3).a();
                    o5 = ((api.p1.a) o5).c();
                    i4 = api.f7.q.b0(o4, o5);
                    if (i4 != 0) { block = 1; continue; }
                case 5:
                    o3 = ((api.p1.d) o3).c();
                    i3 = ((api.p1.b) o3).a();
                    if (i3 == 0) { block = 1; continue; }
                case 6:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).h();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).I();
                case 3:
                    return i0;
            }
        }
    }

    /** h0(Ljava/lang/String;)V */
    public static void h0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.p.g(arg1, o0);
                        o0 = ((api.com.adguard.android.management.filtering.b) self).a();
                        arg1 = api.f7.q.I0(o0, arg1);
                        ((api.com.adguard.android.management.filtering.b) self).Fc(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** h6(Z)V */
    public static void h6(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).m4(oA1);
        return;
    }

    /** hc()Ljava/lang/String; */
    public static Object hc(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).D8();
        o6 = "\n";
        o1 = new api.java.lang.String[] {(api.java.lang.String) o6};
        i4 = 6;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = api.N8.o.D0(o0, o1, i2, i3, i4, o5);
        o7 = ((api.com.adguard.android.management.filtering.b) self).x3();
        o8 = new api.java.lang.String[] {(api.java.lang.String) o6};
        i11 = 6;
        i12 = 0;
        o12 = null;
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        o1 = api.N8.o.D0(o7, o8, i9, i10, i11, o12);
        o1 = api.f7.q.d1(o1);
        o2 = api.f7.q.D0(o0, o1);
        o8 = api.com.adguard.android.management.filtering.b$o.e;
        i9 = 30;
        i10 = 0;
        o10 = null;
        o3 = "\n";
        i4 = 0;
        o4 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o0 = api.f7.q.u0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
        return o0;
    }

    /** i0()Z */
    public static int i0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).i0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).D();
                case 3:
                    return i0;
            }
        }
    }

    /** i5(Z)V */
    public static void i5(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).i4(oA1);
        return;
    }

    /** i8(Ljava/lang/Integer;)V */
    public static void i8(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    iA1 = ((api.com.adguard.android.management.filtering.b$c) arg1).y();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    ((api.E1.r) o0).J3(arg1);
                    return;
            }
        }
    }

    /** ic()Ljava/lang/String; */
    public static Object ic(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).a();
        o1 = ((api.com.adguard.android.management.filtering.b) self).c();
        o1 = api.f7.q.d1(o1);
        o2 = api.f7.q.D0(o0, o1);
        i9 = 62;
        i10 = 0;
        o10 = null;
        o3 = "\n";
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        o0 = api.f7.q.u0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
        return o0;
    }

    /** j()Z */
    public static int j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).i;
                    o0 = ((api.E1.t) o0).j();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).o();
                case 3:
                    return i0;
            }
        }
    }

    /** j1(Ljava/lang/String;)V */
    public static void j1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.p.g(arg1, o0);
                        o0 = ((api.com.adguard.android.management.filtering.b) self).a();
                        i0 = ((api.java.util.List) o0).contains(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        o0 = ((api.com.adguard.android.management.filtering.b) self).c();
                        i0 = ((api.java.util.List) o0).contains(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    try {
                        o0 = ((api.com.adguard.android.management.filtering.b) self).c();
                        arg1 = api.f7.q.I0(o0, arg1);
                        ((api.com.adguard.android.management.filtering.b) self).Jc(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(self);
                    return;
                case 9:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** j2(Z)V */
    public static void j2(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).i;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.t) o0).h(oA1);
        return;
    }

    /** j3()Z */
    public static int j3(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).j3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).v();
                case 3:
                    return i0;
            }
        }
    }

    /** j6(LD/g;)V */
    public static void j6(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filteringSettings";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.D.g) arg1).c();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).j3();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.android.management.filtering.b) self).i5(i0);
                case 3:
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = api.com.adguard.android.model.filter.FilterGroup.Security;
                    ((api.com.adguard.android.management.filtering.b) self).ja(o0);
                case 5:
                    o0 = ((api.D.g) arg1).a();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.com.adguard.android.management.filtering.b) self).v9(o0);
                    o0 = "";
                    ((api.com.adguard.android.management.filtering.b) self).R1(o0);
                case 7:
                    o0 = ((api.D.g) arg1).j();
                    if (o0 == null) { block = 11; continue; }
                case 8:
                    o0 = ((api.C5.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.management.filtering.StealthModeLevel.class);
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    o1 = ((api.com.adguard.android.management.filtering.b) self).J5();
                    if (o1 == o0) { block = 11; continue; }
                case 10:
                    ((api.com.adguard.android.management.filtering.b) self).m6(o0);
                case 11:
                    o0 = ((api.D.g) arg1).i();
                    if (o0 == null) { block = 14; continue; }
                case 12:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.b) self).I2();
                    if (i1 == i0) { block = 14; continue; }
                case 13:
                    ((api.com.adguard.android.management.filtering.b) self).ub(i0);
                case 14:
                    o0 = ((api.D.g) arg1).k();
                    i1 = 1;
                    if (o0 == null) { block = 28; continue; }
                case 15:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = ((api.com.adguard.android.management.filtering.b) self).c();
                    o3 = api.f7.q.b1(o3);
                    o0 = api.f7.q.d1(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 16:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 25; continue; }
                case 17:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = ((api.com.adguard.android.management.filtering.b) self).a();
                    i5 = ((api.java.util.List) o5).contains(o4);
                    if (i5 == 0) { block = 24; continue; }
                case 18:
                    o5 = ((api.D.g) arg1).g();
                    o6 = api.java.lang.Boolean.TRUE;
                    i5 = api.kotlin.jvm.internal.p.b(o5, o6);
                    if (i5 == 0) { block = 20; continue; }
                case 19:
                    block = 24; continue;
                case 20:
                    o5 = ((api.D.g) arg1).g();
                    o6 = api.java.lang.Boolean.FALSE;
                    i5 = api.kotlin.jvm.internal.p.b(o5, o6);
                    if (i5 != 0) { block = 22; continue; }
                case 21:
                    o5 = ((api.D.g) arg1).g();
                    if (o5 != null) { block = 16; continue; }
                case 22:
                    o5 = ((api.com.adguard.android.management.filtering.b) self).c();
                    i5 = ((api.java.util.Collection) o5).isEmpty();
                    i5 = i5 ^ i1;
                    if (i5 == 0) { block = 16; continue; }
                case 23:
                    ((api.java.util.List) o3).remove(o4);
                    block = 16; continue;
                case 24:
                    ((api.java.util.List) o2).add(o4);
                    block = 16; continue;
                case 25:
                    o0 = ((api.D.g) arg1).g();
                    o4 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o4);
                    if (i0 == 0) { block = 27; continue; }
                case 26:
                    o0 = api.f7.q.m();
                    ((api.com.adguard.android.management.filtering.b) self).b1(o2, o0);
                    block = 28; continue;
                case 27:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).a();
                    o0 = api.f7.q.H0(o0, o2);
                    ((api.com.adguard.android.management.filtering.b) self).b1(o0, o3);
                case 28:
                    o0 = ((api.D.g) arg1).b();
                    i2 = 10;
                    if (o0 == null) { block = 33; continue; }
                case 29:
                    o3 = api.java.util.LinkedHashMap.$allocate();
                    i4 = api.f7.q.x(o0, i2);
                    i4 = api.f7.L.d(i4);
                    i5 = 16;
                    i4 = api.z7.l.c(i4, i5);
                    ((api.java.util.LinkedHashMap) o3).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 30:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 32; continue; }
                case 31:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o5 = api.java.lang.Boolean.FALSE;
                    ((api.java.util.Map) o3).put(o4, o5);
                    block = 30; continue;
                case 32:
                    o0 = api.com.adguard.android.management.filtering.b$e.Keep;
                    o4 = api.com.adguard.android.management.filtering.b$k.e;
                    ((api.com.adguard.android.management.filtering.b) self).Cb(o3, o0, o4);
                case 33:
                    o0 = ((api.D.g) arg1).h();
                    i3 = 0;
                    o3 = null;
                    if (o0 == null) { block = 62; continue; }
                case 34:
                    o4 = ((api.D.g) arg1).f();
                    o5 = api.java.lang.Boolean.TRUE;
                    i4 = api.kotlin.jvm.internal.p.b(o4, o5);
                    if (i4 == 0) { block = 44; continue; }
                case 35:
                    o4 = ((api.com.adguard.android.management.filtering.b) self).Jb();
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 36:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 39; continue; }
                case 37:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.p1.d.class);
                    o7 = ((api.p1.d) o7).a();
                    o7 = ((api.p1.a) o7).c();
                    o8 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (o7 == o8) { block = 36; continue; }
                case 38:
                    ((api.java.util.Collection) o5).add(o6);
                    block = 36; continue;
                case 39:
                    o4 = api.java.util.ArrayList.$allocate();
                    i2 = api.f7.q.x(o5, i2);
                    ((api.java.util.ArrayList) o4).$init(i2);
                    o2 = ((api.java.lang.Iterable) o5).iterator();
                case 40:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 42; continue; }
                case 41:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.p1.d.class);
                    i5 = ((api.p1.d) o5).b();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 40; continue;
                case 42:
                    i2 = ((api.java.util.Collection) o4).isEmpty();
                    i2 = i2 ^ i1;
                    if (i2 == 0) { block = 44; continue; }
                case 43:
                    o2 = ((api.com.adguard.android.management.filtering.b) self).n;
                    ((api.E.d) o2).d(o4, i3);
                case 44:
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init();
                    o4 = ((api.java.util.Map) o0).entrySet();
                    o4 = ((api.java.util.Set) o4).iterator();
                case 45:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 48; continue; }
                case 46:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o5).getValue();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Boolean.class);
                    i6 = ((api.java.lang.Boolean) o6).booleanValue();
                    if (i6 == 0) { block = 45; continue; }
                case 47:
                    o6 = ((api.java.util.Map$Entry) o5).getKey();
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    ((api.java.util.Map) o2).put(o6, o5);
                    block = 45; continue;
                case 48:
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = ((api.java.util.Map) o2).size();
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 49:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 51; continue; }
                case 50:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o5).getKey();
                    o5 = bridge.Runtime.cast(o5, api.p1.d.class);
                    i5 = ((api.p1.d) o5).b();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 49; continue;
                case 51:
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 52:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 55; continue; }
                case 53:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o5).getValue();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Boolean.class);
                    i6 = ((api.java.lang.Boolean) o6).booleanValue();
                    i6 = i6 ^ i1;
                    if (i6 == 0) { block = 52; continue; }
                case 54:
                    o6 = ((api.java.util.Map$Entry) o5).getKey();
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    ((api.java.util.Map) o2).put(o6, o5);
                    block = 52; continue;
                case 55:
                    o0 = api.java.util.ArrayList.$allocate();
                    i5 = ((api.java.util.Map) o2).size();
                    ((api.java.util.ArrayList) o0).$init(i5);
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 56:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 58; continue; }
                case 57:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o5).getKey();
                    o5 = bridge.Runtime.cast(o5, api.p1.d.class);
                    i5 = ((api.p1.d) o5).b();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    ((api.java.util.Collection) o0).add(o5);
                    block = 56; continue;
                case 58:
                    i2 = ((api.java.util.Collection) o4).isEmpty();
                    i2 = i2 ^ i1;
                    if (i2 == 0) { block = 60; continue; }
                case 59:
                    o2 = ((api.com.adguard.android.management.filtering.b) self).n;
                    ((api.E.d) o2).d(o4, i1);
                case 60:
                    i2 = ((api.java.util.Collection) o0).isEmpty();
                    i2 = i2 ^ i1;
                    if (i2 == 0) { block = 62; continue; }
                case 61:
                    o2 = ((api.com.adguard.android.management.filtering.b) self).n;
                    ((api.E.d) o2).d(o0, i3);
                case 62:
                    o0 = ((api.D.g) arg1).d();
                    if (o0 == null) { block = 78; continue; }
                case 63:
                    o2 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    o2 = ((api.com.adguard.android.management.filtering.b) self).X5(o2);
                    arg1 = ((api.D.g) arg1).e();
                    o4 = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o4);
                    if (iA1 == 0) { block = 68; continue; }
                case 64:
                    arg1 = ((api.java.lang.Iterable) o2).iterator();
                case 65:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 67; continue; }
                case 66:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.p1.d.class);
                    ((api.com.adguard.android.management.filtering.b) self).qb(o2);
                    block = 65; continue;
                case 67:
                    arg1 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    o2 = ((api.com.adguard.android.management.filtering.b) self).X5(arg1);
                case 68:
                    arg1 = ((api.java.lang.Iterable) o0).iterator();
                case 69:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 78; continue; }
                case 70:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.D.a.class);
                    o4 = ((api.java.lang.Iterable) o2).iterator();
                case 71:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 74; continue; }
                case 72:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.p1.d.class);
                    o6 = ((api.p1.d) o6).a();
                    o6 = ((api.p1.a) o6).k();
                    o7 = ((api.D.a) o0).d();
                    i6 = api.kotlin.jvm.internal.p.b(o6, o7);
                    if (i6 == 0) { block = 71; continue; }
                case 73:
                    block = 75; continue;
                case 74:
                    i5 = 0;
                    o5 = null;
                case 75:
                    o5 = bridge.Runtime.cast(o5, api.p1.d.class);
                    if (o5 == null) { block = 77; continue; }
                case 76:
                    ((api.com.adguard.android.management.filtering.b) self).Y9(o5, i1);
                    block = 69; continue;
                case 77:
                    ((api.com.adguard.android.management.filtering.b) self).r5(o0, i3);
                    block = 69; continue;
                case 78:
                    return;
            }
        }
    }

    /** j7(Z)V */
    public static void j7(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).k4(oA1);
        return;
    }

    /** ja(Lcom/adguard/android/model/filter/FilterGroup;)V */
    public static void ja(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "group";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Jb();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.p1.d.class);
                    o3 = ((api.p1.d) o3).a();
                    o3 = ((api.p1.a) o3).c();
                    if (o3 != arg1) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    arg1 = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    i0 = api.f7.q.x(o1, i0);
                    ((api.java.util.ArrayList) arg1).$init(i0);
                    o0 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.p1.d.class);
                    i1 = ((api.p1.d) o1).b();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.Collection) arg1).add(o1);
                    block = 5; continue;
                case 7:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).n;
                    i1 = 0;
                    o1 = null;
                    ((api.E.d) o0).d(arg1, i1);
                case 9:
                    ((api.com.adguard.android.management.filtering.b) self).Cc();
                    return;
            }
        }
    }

    /** jc(Lcom/adguard/android/management/filtering/StealthModeLevel;)I */
    public static int jc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).X0();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).l(arg1, i1);
        return iA1;
    }

    /** k0()Ljava/lang/String; */
    public static Object k0(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).k0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    o0 = ((api.com.adguard.android.management.filtering.b$c) o0).A();
                case 2:
                    return o0;
            }
        }
    }

    /** k1()Z */
    public static int k1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).k1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).a0();
                case 3:
                    return i0;
            }
        }
    }

    /** k4(Ljava/util/List;Z)V */
    public static void k4(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterWithMeta";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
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
                    o1 = bridge.Runtime.cast(o1, api.p1.d.class);
                    i1 = ((api.p1.d) o1).b();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    iA1 = ((api.java.util.Collection) o0).isEmpty();
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.adguard.android.management.filtering.b) self).n;
                    ((api.E.d) arg1).d(o0, arg2);
                case 5:
                    ((api.com.adguard.android.management.filtering.b) self).Cc();
                    return;
            }
        }
    }

    /** kc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int kc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).h();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).d0(arg1, i1);
        return iA1;
    }

    /** l6(Z)V */
    public static void l6(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).l4(oA1);
        return;
    }

    /** l9(Z)V */
    public static void l9(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).g4(oA1);
        return;
    }

    /** lc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int lc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).A3();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).e0(arg1, i1);
        return iA1;
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.adguard.android.management.filtering.b) self).c();
                        i0 = ((api.java.util.List) o0).isEmpty();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    try {
                        o0 = api.f7.q.m();
                        ((api.com.adguard.android.management.filtering.b) self).Jc(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    i0 = 1;
                    return i0;
                case 6:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** m1()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy; */
    public static Object m1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).Z3();
                    i1 = (o0 instanceof api.e4.a$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.e4.a$b.class);
                    o0 = ((api.e4.a$b) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.class);
                    block = 6; continue;
                case 2:
                    i1 = (o0 instanceof api.e4.a$c ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    o0 = ((api.com.adguard.android.management.filtering.b$c) o0).c0();
                    block = 6; continue;
                case 4:
                    o1 = api.e4.a$a.a;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    o0 = ((api.com.adguard.android.management.filtering.b$c) o0).z();
                case 6:
                    return o0;
                case 7:
                    o0 = api.e7.l.$allocate();
                    ((api.e7.l) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** m2()Z */
    public static int m2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).m2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).t();
                case 3:
                    return i0;
            }
        }
    }

    /** m6(Lcom/adguard/android/management/filtering/StealthModeLevel;)V */
    public static void m6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.com.adguard.android.management.filtering.b) self).Gb(arg1);
        return;
    }

    /** mc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int mc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).o();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).f0(arg1, i1);
        return iA1;
    }

    /** n1()I */
    public static int n1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).n1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).W();
                case 3:
                    return i0;
            }
        }
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.V.c.class);
        ((api.com.adguard.android.management.filtering.b) self).Fb(arg1);
        return;
    }

    /** nc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int nc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).V2();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).g0(arg1, i1);
        return iA1;
    }

    /** o()Z */
    public static int o(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).o();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).K();
                case 3:
                    return i0;
            }
        }
    }

    /** o3(Ljava/lang/String;)V */
    public static void o3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.management.filtering.b) self).q;
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.com.adguard.android.management.filtering.b$s.$allocate();
        ((api.com.adguard.android.management.filtering.b$s) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** oc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int oc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).x0();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).h0(arg1, i1);
        return iA1;
    }

    /** p0()Z */
    public static int p0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).p0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).m();
                case 3:
                    return i0;
            }
        }
    }

    /** p1()I */
    public static int p1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).p1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).y();
                case 3:
                    return i0;
            }
        }
    }

    /** p5(Ljava/util/List;Z)Lm3/s; */
    public static Object p5(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "uids";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.management.filtering.b) self).s;
        o1 = api.com.adguard.android.management.filtering.b$z.$allocate();
        ((api.com.adguard.android.management.filtering.b$z) o1).$init(self, arg1, arg2);
        arg1 = api.m3.Q.a(o0, o1);
        return arg1;
    }

    /** p7()Ljava/util/Set; */
    public static Object p7(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).i;
                    o0 = ((api.E1.t) o0).A3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    o0 = ((api.com.adguard.android.management.filtering.b$c) o0).q();
                case 2:
                    return o0;
            }
        }
    }

    /** pb()V */
    public static void pb(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        i1 = 0;
        o1 = null;
        ((api.E1.r) o0).c4(o1);
        return;
    }

    /** pc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int pc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).S0();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).i0(arg1, i1);
        return iA1;
    }

    /** q5()V */
    public static void q5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.adguard.android.management.filtering.b) self).i;
                        i1 = 0;
                        o1 = null;
                        ((api.E1.t) o0).z3(o1);
                        o0 = ((api.com.adguard.android.management.filtering.b) self).i;
                        ((api.E1.t) o0).R1(o1);
                        o0 = ((api.com.adguard.android.management.filtering.b) self).i;
                        ((api.E1.t) o0).y3(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** qa(Ljava/lang/Integer;)V */
    public static void qa(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    iA1 = ((api.com.adguard.android.management.filtering.b$c) arg1).O();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    ((api.E1.r) o0).Q3(arg1);
                    return;
            }
        }
    }

    /** qb(Lp1/d;)LD/c; */
    public static Object qb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterWithMeta";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Jb();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.p1.d.class);
                    o3 = ((api.p1.d) o3).a();
                    o3 = ((api.p1.a) o3).c();
                    o4 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (o3 != o4) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = ((api.java.util.List) o1).iterator();
                    i1 = 0;
                    o1 = null;
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.p1.d.class);
                    i2 = ((api.p1.d) o2).b();
                    i3 = ((api.p1.d) arg1).b();
                    if (i2 != i3) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    i1 = i1 + 1;
                    block = 5; continue;
                case 9:
                    i1 = -1;
                case 10:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).n;
                    i2 = ((api.p1.d) arg1).b();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o2 = api.f7.q.e(o2);
                    o0 = ((api.E.d) o0).k(o2);
                    o0 = api.f7.q.n0(o0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.flm.protobuf.FilterListRulesRaw.class);
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListRulesRaw) o0).getRules();
                    if (o0 != null) { block = 13; continue; }
                case 12:
                    o0 = "";
                case 13:
                    o2 = ((api.com.adguard.android.management.filtering.b) self).n;
                    iA1 = ((api.p1.d) arg1).b();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    arg1 = api.f7.q.e(arg1);
                    ((api.E.d) o2).a(arg1);
                    ((api.com.adguard.android.management.filtering.b) self).Cc();
                    arg1 = api.D.c.$allocate();
                    ((api.D.c) arg1).$init(i1, o0);
                    return arg1;
            }
        }
    }

    /** qc(Lcom/adguard/android/management/filtering/StealthModeLevel;)I */
    public static int qc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).Q0();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).j0(arg1, i1);
        return iA1;
    }

    /** r4(Z)V */
    public static void r4(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).U3(oA1);
        return;
    }

    /** r5(LD/a;Z)Lp1/d; */
    public static Object r5(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i7 = 0, i8 = 0;
        long l0 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterInfo";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.D.a) arg1).e();
                    o1 = ((api.D.a) arg1).a();
                    i1 = ((api.java.lang.CharSequence) o1).length();
                    i2 = 0;
                    o2 = null;
                    if (i1 <= 0) { block = 10; continue; }
                case 1:
                    o3 = ((api.com.adguard.android.management.filtering.b) self).n;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = "";
                case 3:
                    o4 = o0;
                    l0 = api.java.lang.System.currentTimeMillis();
                    i5 = 1000;
                    l5 = (long) i5;
                    l5 = l0 / l5;
                    o9 = ((api.D.a) arg1).a();
                    o0 = ((api.D.a) arg1).c();
                    i1 = ((api.java.lang.CharSequence) o0).length();
                    if (i1 <= 0) { block = 5; continue; }
                case 4:
                    o10 = o0;
                    block = 6; continue;
                case 5:
                    o10 = o2;
                case 6:
                    arg1 = ((api.D.a) arg1).b();
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 <= 0) { block = 8; continue; }
                case 7:
                    o11 = arg1;
                    block = 9; continue;
                case 8:
                    o11 = o2;
                case 9:
                    i7 = 1;
                    i8 = arg2;
                    arg1 = ((api.E.d) o3).p(o4, l5, i7, i8, o9, o10, o11);
                    block = 13; continue;
                case 10:
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = ((api.com.adguard.android.management.filtering.b) self).n;
                    o3 = ((api.D.a) arg1).c();
                    arg1 = ((api.D.a) arg1).b();
                    arg1 = ((api.E.d) o1).n(o0, arg2, o3, arg1);
                    block = 13; continue;
                case 12:
                    arg1 = o2;
                case 13:
                    if (arg1 == null) { block = 15; continue; }
                case 14:
                    ((api.com.adguard.android.management.filtering.b) self).Cc();
                    block = 16; continue;
                case 15:
                    arg1 = o2;
                case 16:
                    if (arg1 == null) { block = 18; continue; }
                case 17:
                    o2 = api.E.e.l(arg1);
                case 18:
                    return o2;
            }
        }
    }

    /** rb()V */
    public static void rb(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        i1 = 0;
        o1 = null;
        ((api.E1.r) o0).L3(o1);
        return;
    }

    /** rc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int rc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).H2();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).k0(arg1, i1);
        return iA1;
    }

    /** s5(Z)V */
    public static void s5(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).j4(oA1);
        return;
    }

    /** s9()Lm3/s; */
    public static Object s9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).s;
        o1 = api.com.adguard.android.management.filtering.b$u.$allocate();
        ((api.com.adguard.android.management.filtering.b$u) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        return o0;
    }

    /** sa(Z)V */
    public static void sa(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).R3(oA1);
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Pb();
        return o0;
    }

    /** sc(Lcom/adguard/android/management/filtering/a$e;)Ljava/lang/String; */
    public static Object sc(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.adguard.android.management.filtering.a$e$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "Safebrowsing DB update failed";
                    block = 6; continue;
                case 2:
                    i0 = (arg1 instanceof api.com.adguard.android.management.filtering.a$e$c ? 1 : 0);
                    o1 = " milliseconds later";
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.management.filtering.a$e$c.class);
                    l2 = ((api.com.adguard.android.management.filtering.a$e$c) arg1).a();
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Safebrowsing DB is up to date and should be updated next time ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(l2);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    block = 6; continue;
                case 4:
                    i0 = (arg1 instanceof api.com.adguard.android.management.filtering.a$e$b ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.management.filtering.a$e$b.class);
                    l2 = ((api.com.adguard.android.management.filtering.a$e$b) arg1).a();
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Safebrowsing DB has been updated and should be updated next time ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(l2);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                case 6:
                    return arg1;
                case 7:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** t0(I)Ljava/lang/Integer; */
    public static Object t0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).n;
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = api.f7.q.e(oA1);
                    oA1 = ((api.E.d) o0).l(oA1);
                    oA1 = api.f7.q.n0(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.com.adguard.flm.protobuf.RulesCountByFilter.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.flm.protobuf.RulesCountByFilter) oA1).getRules_count();
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return oA1;
            }
        }
    }

    /** t2()Ljava/lang/String; */
    public static Object t2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).t2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    o0 = ((api.com.adguard.android.management.filtering.b$c) o0).H();
                case 2:
                    return o0;
            }
        }
    }

    /** t3()Ljava/lang/String; */
    public static Object t3(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).t3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    o0 = ((api.com.adguard.android.management.filtering.b$c) o0).B();
                case 2:
                    return o0;
            }
        }
    }

    /** t6(IZ)Lm3/s; */
    public static Object t6(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).s;
        o1 = api.com.adguard.android.management.filtering.b$y.$allocate();
        ((api.com.adguard.android.management.filtering.b$y) o1).$init(self, arg1, arg2);
        oA1 = api.m3.Q.a(o0, o1);
        return oA1;
    }

    /** tc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int tc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).g1();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).l0(arg1, i1);
        return iA1;
    }

    /** u()Z */
    public static int u(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).u();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).r();
                case 3:
                    return i0;
            }
        }
    }

    /** u9()V */
    public static void u9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        i1 = 0;
        o1 = null;
        ((api.E1.r) o0).T3(o1);
        return;
    }

    /** ub(Z)V */
    public static void ub(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).V3(oA1);
        return;
    }

    /** uc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int uc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).B2();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).m0(arg1, i1);
        return iA1;
    }

    /** v9(Ljava/lang/String;)V */
    public static void v9(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.management.filtering.b) self).i;
        ((api.E1.t) o0).z3(arg1);
        return;
    }

    /** va(Z)Ljava/util/Set; */
    public static Object va(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.adguard.android.management.filtering.b) self).gc(arg1);
        oA1 = api.f7.q.d1(oA1);
        return oA1;
    }

    /** vc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int vc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).O0();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).n0(arg1, i1);
        return iA1;
    }

    /** w7(Ljava/util/List;Z)Lm3/s; */
    public static Object w7(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "uids";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.management.filtering.b) self).s;
        o1 = api.com.adguard.android.management.filtering.b$B.$allocate();
        ((api.com.adguard.android.management.filtering.b$B) o1).$init(self, arg1, arg2);
        arg1 = api.m3.Q.a(o0, o1);
        return arg1;
    }

    /** w9(Z)V */
    public static void w9(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.b) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.r) o0).d4(oA1);
        return;
    }

    /** wc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int wc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).C();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).o0(arg1, i1);
        return iA1;
    }

    /** x0()Z */
    public static int x0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).x0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).M();
                case 3:
                    return i0;
            }
        }
    }

    /** x3()Ljava/lang/String; */
    public static Object x3(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).i;
                    o0 = ((api.E1.t) o0).x3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    o0 = ((api.com.adguard.android.management.filtering.b$c) o0).E();
                case 2:
                    return o0;
            }
        }
    }

    /** x5(Ljava/lang/String;)V */
    public static void x5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    arg1 = ((api.com.adguard.android.management.filtering.b$c) arg1).H();
                case 2:
                    ((api.E1.r) o0).e4(arg1);
                    return;
            }
        }
    }

    /** xc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int xc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).H1();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).p0(arg1, i1);
        return iA1;
    }

    /** y1()Z */
    public static int y1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).h;
                    o0 = ((api.E1.r) o0).y1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
                    i0 = ((api.com.adguard.android.management.filtering.b$c) o0).s();
                case 3:
                    return i0;
            }
        }
    }

    /** yc(Lcom/adguard/android/management/filtering/StealthModeLevel;)I */
    public static int yc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).n1();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).q0(arg1, i1);
        return iA1;
    }

    /** z()Ljava/util/List; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.com.adguard.android.management.filtering.b$q.$allocate();
        ((api.com.adguard.android.management.filtering.b$q) o0).$init(self);
        i1 = 2;
        o1 = new api.t7.a[i1];
        o2 = api.com.adguard.android.management.filtering.b$p.e;
        i3 = 0;
        o3 = null;
        ((Object[]) o1)[i3] = o2;
        i2 = 1;
        ((Object[]) o1)[i2] = o0;
        o0 = api.f7.q.p(o1);
        return o0;
    }

    /** zc(Lcom/adguard/android/management/filtering/StealthModeLevel;)I */
    public static int zc(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.b) self).Sb();
        i1 = ((api.com.adguard.android.management.filtering.b) self).H();
        iA1 = ((api.com.adguard.android.management.filtering.b$c) o0).r0(arg1, i1);
        return iA1;
    }
}
