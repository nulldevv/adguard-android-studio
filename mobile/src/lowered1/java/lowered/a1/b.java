package lowered.a1;

/** a1.b */
public final class b {
    /** LE1/x; */
    public Object c;
    /** Lx/a; */
    public Object d;
    /** LF5/f; */
    public Object e;
    /** LE3/a; */
    public Object f;
    /** Lx5/c; */
    public Object g;
    /** LX3/c; */
    public Object h;
    /** Le7/g; */
    public Object i;
    /** Le7/g; */
    public Object j;

    /** <init>(LE1/x;LD1/a;Lx/a;LF5/f;LE3/a;Lx5/c;LX3/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "distributionManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "resolveApplicationId";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "buildAuthenticity";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        ((api.java.lang.Object) self).$init();
        ((api.a1.b) self).c = arg1;
        ((api.a1.b) self).d = arg3;
        ((api.a1.b) self).e = arg4;
        ((api.a1.b) self).f = arg5;
        ((api.a1.b) self).g = arg6;
        ((api.a1.b) self).h = arg7;
        arg1 = api.a1.b$d.$allocate();
        ((api.a1.b$d) arg1).$init(arg2);
        arg1 = api.e7.h.b(arg1);
        ((api.a1.b) self).i = arg1;
        arg1 = api.a1.b$e.$allocate();
        ((api.a1.b$e) arg1).$init(self);
        arg1 = api.e7.h.b(arg1);
        ((api.a1.b) self).j = arg1;
        return;
    }

    /** D(La1/b;)Lx5/c; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.a1.b) arg1).g;
        return arg1;
    }

    /** R0(La1/b;)LX3/c; */
    public static Object R0(Object arg1) throws Throwable {
        arg1 = ((api.a1.b) arg1).h;
        return arg1;
    }

    /** U0(La1/b;)LE1/x; */
    public static Object U0(Object arg1) throws Throwable {
        arg1 = ((api.a1.b) arg1).c;
        return arg1;
    }

    /** A5()Z */
    public static int A5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).e;
                    o1 = ((api.a1.b) self).C2();
                    i0 = api.F5.g.d(o0, o1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.a1.b) self).e;
                    o1 = ((api.F5.f) o0).b();
                    o1 = ((api.F5.e) o1).a();
                    i0 = api.F5.g.d(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** B9()V */
    public static void B9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.x) o0).E2(o1);
        return;
    }

    /** C2()Ljava/lang/String; */
    public static Object C2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).C2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.a1.b) self).e2();
                    o0 = ((api.a1.b$a) o0).f();
                case 2:
                    return o0;
            }
        }
    }

    /** C3(Lcom/adguard/android/storage/LogLevel;)V */
    public static void C3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.a1.b) self).c;
        ((api.E1.x) o0).C3(arg1);
        return;
    }

    /** E2(Lcom/adguard/android/storage/AutoUpdatePeriod;)V */
    public static void E2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.a1.b) self).c;
        ((api.E1.x) o0).E2(arg1);
        return;
    }

    /** E9()V */
    public static void E9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.x) o0).C3(o1);
        return;
    }

    /** F0(Lcom/adguard/android/management/protection/PauseDuration;)V */
    public static void F0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.a1.b) self).c;
        ((api.E1.x) o0).F0(arg1);
        return;
    }

    /** H5()V */
    public static void H5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.x) o0).F0(o1);
        return;
    }

    /** I()Ljava/lang/String; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).I();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.a1.b) self).e2();
                    o0 = ((api.a1.b$a) o0).g();
                case 2:
                    return o0;
            }
        }
    }

    /** I0(Ljava/lang/String;)V */
    public static void I0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.b) self).c;
        ((api.E1.x) o0).I0(arg1);
        return;
    }

    /** I1()I */
    public static int I1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).I1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.b) self).e2();
                    i0 = ((api.a1.b$a) o0).v();
                case 3:
                    return i0;
            }
        }
    }

    /** I4()Ljava/lang/String; */
    public static Object I4(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.a1.b) self).f;
        o1 = api.a1.b$b.$allocate();
        ((api.a1.b$b) o1).$init(self);
        o2 = api.a1.b$c.$allocate();
        ((api.a1.b$c) o2).$init(self);
        o0 = ((api.E3.a) o0).a(o1, o2);
        return o0;
    }

    /** J3()Z */
    public static int J3(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).J3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.b) self).e2();
                    i0 = ((api.a1.b$a) o0).e();
                case 3:
                    return i0;
            }
        }
    }

    /** Ja(Z)V */
    public static void Ja(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.b) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.x) o0).R3(oA1);
        return;
    }

    /** K1(Lg0/a;)V */
    public static void K1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.g0.a) arg1).i();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.a1.b) self).l1();
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    ((api.a1.b) self).C3(o0);
                case 3:
                    o0 = ((api.g0.a) arg1).m();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.b) self).h2();
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    ((api.a1.b) self).Y3(i0);
                case 6:
                    o0 = ((api.g0.a) arg1).f();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.b) self).f();
                    if (i0 == i1) { block = 9; continue; }
                case 8:
                    ((api.a1.b) self).h7(i0);
                case 9:
                    o0 = ((api.g0.a) arg1).o();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.b) self).N();
                    if (i0 == i1) { block = 12; continue; }
                case 11:
                    ((api.a1.b) self).p6(i0);
                case 12:
                    o0 = ((api.g0.a) arg1).j();
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.b) self).z3();
                    if (i0 == i1) { block = 15; continue; }
                case 14:
                    ((api.a1.b) self).d8(i0);
                case 15:
                    o0 = ((api.g0.a) arg1).k();
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.b) self).O2();
                    if (i0 == i1) { block = 18; continue; }
                case 17:
                    ((api.a1.b) self).s6(i0);
                case 18:
                    o0 = ((api.g0.a) arg1).n();
                    if (o0 == null) { block = 21; continue; }
                case 19:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.b) self).g2();
                    if (i0 == i1) { block = 21; continue; }
                case 20:
                    ((api.a1.b) self).e6(i0);
                case 21:
                    o0 = ((api.g0.a) arg1).u();
                    if (o0 == null) { block = 24; continue; }
                case 22:
                    o1 = ((api.a1.b) self).P1();
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    ((api.a1.b) self).N6(o0);
                case 24:
                    o0 = ((api.g0.a) arg1).c();
                    if (o0 == null) { block = 27; continue; }
                case 25:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.b) self).e3();
                    if (i0 == i1) { block = 27; continue; }
                case 26:
                    ((api.a1.b) self).Za(i0);
                case 27:
                    o0 = ((api.g0.a) arg1).g();
                    if (o0 == null) { block = 30; continue; }
                case 28:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.b) self).J3();
                    if (i0 == i1) { block = 30; continue; }
                case 29:
                    ((api.a1.b) self).M4(i0);
                case 30:
                    o0 = ((api.g0.a) arg1).p();
                    if (o0 == null) { block = 35; continue; }
                case 31:
                    o1 = ((api.a1.b) self).e();
                    if (o0 == o1) { block = 35; continue; }
                case 32:
                    o1 = api.com.adguard.android.storage.Theme.SystemDynamic;
                    if (o0 != o1) { block = 34; continue; }
                case 33:
                    i1 = api.com.google.android.material.color.DynamicColors.isDynamicColorAvailable();
                    if (i1 == 0) { block = 35; continue; }
                case 34:
                    ((api.a1.b) self).r2(o0);
                case 35:
                    o0 = ((api.g0.a) arg1).w();
                    if (o0 == null) { block = 38; continue; }
                case 36:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.a1.b) self).I1();
                    if (i0 == i1) { block = 38; continue; }
                case 37:
                    ((api.a1.b) self).o7(i0);
                case 38:
                    o0 = ((api.g0.a) arg1).v();
                    if (o0 == null) { block = 41; continue; }
                case 39:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.b) self).P2();
                    if (i0 == i1) { block = 41; continue; }
                case 40:
                    ((api.a1.b) self).M9(i0);
                case 41:
                    o0 = ((api.g0.a) arg1).h();
                    if (o0 == null) { block = 44; continue; }
                case 42:
                    o1 = ((api.a1.b) self).C2();
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 != 0) { block = 44; continue; }
                case 43:
                    ((api.a1.b) self).l3(o0);
                case 44:
                    o0 = ((api.g0.a) arg1).e();
                    if (o0 == null) { block = 47; continue; }
                case 45:
                    o1 = ((api.a1.b) self).q2();
                    if (o0 == o1) { block = 47; continue; }
                case 46:
                    ((api.a1.b) self).E2(o0);
                case 47:
                    o0 = ((api.g0.a) arg1).q();
                    if (o0 == null) { block = 50; continue; }
                case 48:
                    o1 = ((api.a1.b) self).k2();
                    if (o0 == o1) { block = 50; continue; }
                case 49:
                    ((api.a1.b) self).q3(o0);
                case 50:
                    o0 = ((api.g0.a) arg1).d();
                    if (o0 == null) { block = 53; continue; }
                case 51:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.b) self).c1();
                    if (i0 == i1) { block = 53; continue; }
                case 52:
                    ((api.a1.b) self).j5(i0);
                case 53:
                    o0 = ((api.g0.a) arg1).r();
                    if (o0 == null) { block = 56; continue; }
                case 54:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.a1.b) self).K2();
                    if (i0 == i1) { block = 56; continue; }
                case 55:
                    ((api.a1.b) self).v6(i0);
                case 56:
                    o0 = ((api.g0.a) arg1).s();
                    if (o0 == null) { block = 59; continue; }
                case 57:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.a1.b) self).s3();
                    if (i0 == i1) { block = 59; continue; }
                case 58:
                    ((api.a1.b) self).Ja(i0);
                case 59:
                    o0 = ((api.g0.a) arg1).t();
                    if (o0 == null) { block = 62; continue; }
                case 60:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o1 = ((api.a1.b) self).d;
                    i1 = ((api.x.a) o1).b();
                    if (i0 == i1) { block = 62; continue; }
                case 61:
                    o1 = ((api.a1.b) self).d;
                    ((api.x.a) o1).g(i0);
                case 62:
                    arg1 = ((api.g0.a) arg1).l();
                    if (arg1 == null) { block = 65; continue; }
                case 63:
                    o0 = ((api.a1.b) self).T2();
                    if (o0 == arg1) { block = 65; continue; }
                case 64:
                    ((api.a1.b) self).F0(arg1);
                case 65:
                    return;
            }
        }
    }

    /** K2()I */
    public static int K2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).K2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.b) self).e2();
                    i0 = ((api.a1.b$a) o0).r();
                case 3:
                    return i0;
            }
        }
    }

    /** L7()V */
    public static void L7(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.x) o0).g4(o1);
        return;
    }

    /** M4(Z)V */
    public static void M4(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.b) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.x) o0).M3(oA1);
        return;
    }

    /** M9(Z)V */
    public static void M9(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.b) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.x) o0).T3(oA1);
        return;
    }

    /** N()Z */
    public static int N(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).N();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.b) self).e2();
                    i0 = ((api.a1.b$a) o0).n();
                case 3:
                    return i0;
            }
        }
    }

    /** N6(Ljava/lang/String;)V */
    public static void N6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.b) self).c;
        ((api.E1.x) o0).L3(arg1);
        return;
    }

    /** O2()Z */
    public static int O2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).e4();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.b) self).e2();
                    i0 = ((api.a1.b$a) o0).j();
                case 3:
                    return i0;
            }
        }
    }

    /** P1()Ljava/lang/String; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).P1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.a1.b) self).e2();
                    o0 = ((api.a1.b$a) o0).t();
                case 2:
                    return o0;
            }
        }
    }

    /** P2()Z */
    public static int P2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).P2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.b) self).e2();
                    i0 = ((api.a1.b$a) o0).u();
                case 3:
                    return i0;
            }
        }
    }

    /** P3()Z */
    public static int P3(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.a1.b) self).S2();
        i0 = ((api.b1.a) o0).c();
        return i0;
    }

    /** S2()Lb1/a; */
    public static Object S2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.b) self).j;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b1.a.class);
        return o0;
    }

    /** T2()Lcom/adguard/android/management/protection/PauseDuration; */
    public static Object T2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).T2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.a1.b) self).e2();
                    o0 = ((api.a1.b$a) o0).k();
                case 2:
                    return o0;
            }
        }
    }

    /** T5()V */
    public static void T5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.x) o0).K3(o1);
        return;
    }

    /** W3()V */
    public static void W3(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.x) o0).R3(o1);
        return;
    }

    /** Y3(Z)V */
    public static void Y3(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.b) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.x) o0).f4(oA1);
        return;
    }

    /** Y4(Z)V */
    public static void Y4(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.b) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.x) o0).b4(oA1);
        return;
    }

    /** Z1()Ljava/lang/Integer; */
    public static Object Z1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).Z1();
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = api.x5.b.a;
                    o1 = api.z1.s.j;
                    o2 = ((api.a1.b) self).h;
                    o3 = "/install.id";
                    o0 = ((api.x5.b) o0).d(o3);
                    i3 = 0;
                    o3 = null;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = o3;
                    block = 4; continue;
                case 3:
                    o0 = ((api.X3.c) o2).b(o0, o1);
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.z1.s.class);
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o0 = ((api.z1.s) o0).b();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i1 = ((api.java.lang.Number) o0).intValue();
                    o2 = ((api.a1.b) self).c;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.E1.x) o2).h4(o1);
                    block = 8; continue;
                case 7:
                    o0 = o3;
                case 8:
                    return o0;
            }
        }
    }

    /** Za(Z)V */
    public static void Za(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.b) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.x) o0).P3(oA1);
        return;
    }

    /** a0()Z */
    public static int a0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).a0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.b) self).e2();
                    i0 = ((api.a1.b$a) o0).p();
                case 3:
                    return i0;
            }
        }
    }

    /** a2()Ljava/lang/String; */
    public static Object a2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).a2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.J3.y.a;
                    o0 = ((api.J3.y) o0).a();
                    o1 = ((api.a1.b) self).c;
                    ((api.E1.x) o1).U3(o0);
                case 2:
                    return o0;
            }
        }
    }

    /** c1()Z */
    public static int c1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).c1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.b) self).e2();
                    i0 = ((api.a1.b$a) o0).b();
                case 3:
                    return i0;
            }
        }
    }

    /** c2()Lg0/a; */
    public static Object c2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i17 = 0, i18 = 0, i19 = 0;
        o22 = api.g0.a.$allocate();
        o0 = o22;
        o1 = ((api.a1.b) self).l1();
        i2 = ((api.a1.b) self).h2();
        o2 = api.java.lang.Boolean.valueOf(i2);
        i3 = ((api.a1.b) self).f();
        o3 = api.java.lang.Boolean.valueOf(i3);
        i4 = ((api.a1.b) self).N();
        o4 = api.java.lang.Boolean.valueOf(i4);
        i5 = ((api.a1.b) self).z3();
        o5 = api.java.lang.Boolean.valueOf(i5);
        i6 = ((api.a1.b) self).O2();
        o6 = api.java.lang.Boolean.valueOf(i6);
        i7 = ((api.a1.b) self).g2();
        o7 = api.java.lang.Boolean.valueOf(i7);
        o8 = ((api.a1.b) self).P1();
        i9 = ((api.a1.b) self).e3();
        o9 = api.java.lang.Boolean.valueOf(i9);
        i10 = ((api.a1.b) self).J3();
        o10 = api.java.lang.Boolean.valueOf(i10);
        o11 = ((api.a1.b) self).e();
        i12 = ((api.a1.b) self).I1();
        o12 = api.java.lang.Integer.valueOf(i12);
        i13 = ((api.a1.b) self).P2();
        o13 = api.java.lang.Boolean.valueOf(i13);
        o14 = ((api.a1.b) self).C2();
        o15 = ((api.a1.b) self).q2();
        o16 = ((api.a1.b) self).k2();
        i17 = ((api.a1.b) self).c1();
        o17 = api.java.lang.Boolean.valueOf(i17);
        i18 = ((api.a1.b) self).K2();
        o18 = api.java.lang.Integer.valueOf(i18);
        i19 = ((api.a1.b) self).s3();
        o19 = api.java.lang.Boolean.valueOf(i19);
        o23 = o0;
        o24 = o1;
        o0 = self;
        o1 = ((api.a1.b) o0).d;
        i1 = ((api.x.a) o1).b();
        o20 = api.java.lang.Boolean.valueOf(i1);
        o21 = ((api.a1.b) self).T2();
        o0 = o23;
        o1 = o24;
        ((api.g0.a) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21);
        return o22;
    }

    /** c3(Ljava/lang/Integer;)V */
    public static void c3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.a1.b) self).e2();
                    iA1 = ((api.a1.b$a) arg1).v();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    ((api.E1.x) o0).c3(arg1);
                    return;
            }
        }
    }

    /** d8(Z)V */
    public static void d8(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.b) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.x) o0).V3(oA1);
        return;
    }

    /** e()Lcom/adguard/android/storage/Theme; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).e();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.a1.b) self).e2();
                    o0 = ((api.a1.b$a) o0).o();
                case 2:
                    return o0;
            }
        }
    }

    /** e2()La1/b$a; */
    public static Object e2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.b) self).i;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.a1.b$a.class);
        return o0;
    }

    /** e3()Z */
    public static int e3(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).e3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.b) self).e2();
                    i0 = ((api.a1.b$a) o0).a();
                case 3:
                    return i0;
            }
        }
    }

    /** e6(Z)V */
    public static void e6(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.b) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.x) o0).a4(oA1);
        return;
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).f();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.b) self).e2();
                    i0 = ((api.a1.b$a) o0).d();
                case 3:
                    return i0;
            }
        }
    }

    /** g2()Z */
    public static int g2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).g2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.b) self).e2();
                    i0 = ((api.a1.b$a) o0).m();
                case 3:
                    return i0;
            }
        }
    }

    /** h2()Z */
    public static int h2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).h2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.b) self).e2();
                    i0 = ((api.a1.b$a) o0).l();
                case 3:
                    return i0;
            }
        }
    }

    /** h7(Z)V */
    public static void h7(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.b) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.x) o0).g4(oA1);
        return;
    }

    /** j5(Z)V */
    public static void j5(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.b) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.x) o0).K3(oA1);
        return;
    }

    /** jb()Ljava/lang/String; */
    public static Object jb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.b) self).S2();
        o0 = ((api.b1.a) o0).a();
        return o0;
    }

    /** k2()Lcom/adguard/android/storage/UpdateChannel; */
    public static Object k2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).d4();
                    i1 = (o0 instanceof api.e4.a$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.e4.a$b.class);
                    o0 = ((api.e4.a$b) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.UpdateChannel.class);
                    block = 6; continue;
                case 2:
                    i1 = (o0 instanceof api.e4.a$c ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.a1.b) self).e2();
                    o0 = ((api.a1.b$a) o0).w();
                    block = 6; continue;
                case 4:
                    o1 = api.e4.a$a.a;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.a1.b) self).e2();
                    o0 = ((api.a1.b$a) o0).q();
                    o1 = ((api.a1.b) self).c;
                    ((api.E1.x) o1).q3(o0);
                case 6:
                    return o0;
                case 7:
                    o0 = api.e7.l.$allocate();
                    ((api.e7.l) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** k6()V */
    public static void k6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.x) o0).l3(o1);
        return;
    }

    /** kb()Z */
    public static int kb(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).S2();
                    i0 = ((api.b1.a) o0).b();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.a1.b) self).A5();
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.a1.b) self).d;
                    i0 = ((api.x.a) o0).c();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** l1()Lcom/adguard/android/storage/LogLevel; */
    public static Object l1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).l1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.a1.b) self).e2();
                    o0 = ((api.a1.b$a) o0).h();
                case 2:
                    return o0;
            }
        }
    }

    /** l3(Ljava/lang/String;)V */
    public static void l3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.a1.b) self).c;
        ((api.E1.x) o0).l3(arg1);
        return;
    }

    /** l8()V */
    public static void l8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.x) o0).T3(o1);
        return;
    }

    /** la()V */
    public static void la(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.x) o0).c3(o1);
        return;
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.g0.a.class);
        ((api.a1.b) self).K1(arg1);
        return;
    }

    /** o5()V */
    public static void o5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.x) o0).q3(o1);
        return;
    }

    /** o7(I)V */
    public static void o7(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.b) self).c;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.E1.x) o0).c3(oA1);
        return;
    }

    /** o8()V */
    public static void o8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.x) o0).Y3(o1);
        return;
    }

    /** p(Ljava/lang/String;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.b) self).c;
        ((api.E1.x) o0).p(arg1);
        return;
    }

    /** p6(Z)V */
    public static void p6(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.b) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.x) o0).Y3(oA1);
        return;
    }

    /** q2()Lcom/adguard/android/storage/AutoUpdatePeriod; */
    public static Object q2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).q2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.a1.b) self).e2();
                    o0 = ((api.a1.b$a) o0).c();
                case 2:
                    return o0;
            }
        }
    }

    /** q3(Lcom/adguard/android/storage/UpdateChannel;)V */
    public static void q3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.a1.b) self).c;
        ((api.E1.x) o0).q3(arg1);
        return;
    }

    /** r2(Lcom/adguard/android/storage/Theme;)V */
    public static void r2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.a1.b) self).c;
        ((api.E1.x) o0).r2(arg1);
        return;
    }

    /** r7()Z */
    public static int r7(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.a1.b) self).z3();
        return i0;
    }

    /** s3()Z */
    public static int s3(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).s3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.b) self).e2();
                    i0 = ((api.a1.b$a) o0).s();
                case 3:
                    return i0;
            }
        }
    }

    /** s6(Z)V */
    public static void s6(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.b) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.x) o0).Q3(oA1);
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.b) self).c2();
        return o0;
    }

    /** t7()V */
    public static void t7(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.x) o0).r2(o1);
        return;
    }

    /** v6(I)V */
    public static void v6(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a1.b) self).c;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.E1.x) o0).X3(oA1);
        return;
    }

    /** x4()V */
    public static void x4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.x) o0).M3(o1);
        return;
    }

    /** x7()V */
    public static void x7(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.x) o0).P3(o1);
        return;
    }

    /** y2()Ljava/lang/String; */
    public static Object y2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a1.b) self).c;
        o0 = ((api.E1.x) o0).y2();
        return o0;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.a1.b) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.x) o0).L3(o1);
        return;
    }

    /** z3()Z */
    public static int z3(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a1.b) self).c;
                    o0 = ((api.E1.x) o0).z3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.a1.b) self).e2();
                    i0 = ((api.a1.b$a) o0).i();
                case 3:
                    return i0;
            }
        }
    }
}
