package lowered.I2;

/** I2.i */
public final class i {
    /** LI2/i$d; */
    public static Object t;
    /** LC3/n; */
    public static Object u;
    /** Landroid/content/Context; */
    public Object b;
    /** Lr/a; */
    public Object c;
    /** LI0/d; */
    public Object d;
    /** Ln0/b; */
    public Object e;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object f;
    /** LK0/a; */
    public Object g;
    /** LH/x; */
    public Object h;
    /** Lh/d; */
    public Object i;
    /** LJ/i; */
    public Object j;
    /** Lc1/n; */
    public Object k;
    /** Lj1/c; */
    public Object l;
    /** Lm3/e; */
    public Object m;
    /** Lg5/l; */
    public Object n;
    /** Lm3/L; */
    public Object o;
    public String p;
    /** Ljava/lang/Integer; */
    public Object q;
    /** LJ/h; */
    public Object r;
    /** Ljava/util/ArrayList; */
    public Object s;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.i$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.i$d) o0).$init(o1);
        api.I2.i.t = o0;
        o0 = api.C3.q.a;
        o1 = api.I2.i.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.I2.i.u = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lr/a;LI0/d;Ln0/b;Lcom/adguard/android/management/filtering/a;LK0/a;LH/x;Lh/d;LJ/i;Lc1/n;Lj1/c;Lm3/e;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14) throws Throwable {
        Object o0 = null;
        int iA4 = 0, iA5 = 0, iA6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "browsersManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "integrationManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.p.g(arg10, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.p.g(arg11, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg12, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg13, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg14, o0);
        ((api.M5.a) self).$init(arg13);
        ((api.I2.i) self).b = arg1;
        ((api.I2.i) self).c = arg2;
        ((api.I2.i) self).d = arg3;
        ((api.I2.i) self).e = arg4;
        ((api.I2.i) self).f = arg5;
        ((api.I2.i) self).g = arg6;
        ((api.I2.i) self).h = arg7;
        ((api.I2.i) self).i = arg8;
        ((api.I2.i) self).j = arg9;
        ((api.I2.i) self).k = arg10;
        ((api.I2.i) self).l = arg11;
        ((api.I2.i) self).m = arg12;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.i) self).n = arg1;
        arg1 = "app-details";
        arg1 = ((api.m3.N) arg14).b(arg1);
        ((api.I2.i) self).o = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.I2.i) self).s = arg1;
        arg7 = api.I2.i$a.$allocate();
        ((api.I2.i$a) arg7).$init(self);
        arg2 = api.N0.d.class;
        arg3 = api.kotlin.jvm.internal.H.b(arg2);
        iA4 = 0;
        arg4 = null;
        iA5 = 0;
        arg5 = null;
        iA6 = 1;
        arg2 = arg12;
        arg2 = ((api.m3.e) arg2).b(arg3, iA4, iA5, iA6, arg7);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }

    /** c(LI2/i;)LJ/h; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.i) arg1).r;
        return arg1;
    }

    /** d(LI2/i;)Lcom/adguard/android/management/filtering/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.i) arg1).f;
        return arg1;
    }

    /** e(LI2/i;)LH/x; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.i) arg1).h;
        return arg1;
    }

    /** f(LI2/i;)LJ/i; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I2.i) arg1).j;
        return arg1;
    }

    /** g(LI2/i;)LI0/d; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.i) arg1).d;
        return arg1;
    }

    /** h(LI2/i;)Ljava/lang/Integer; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.I2.i) arg1).q;
        return arg1;
    }

    /** i(LI2/i;LN0/d;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.I2.i) arg1).u(arg2);
        return;
    }

    /** j(LI2/i;I)V */
    public static void j(Object arg1, int arg2) throws Throwable {
        ((api.I2.i) arg1).v(arg2);
        return;
    }

    /** k(LI2/i;LJ/h;)V */
    public static void k(Object arg1, Object arg2) throws Throwable {
        ((api.I2.i) arg1).r = arg2;
        return;
    }

    /** l(LI2/i;Ljava/lang/Integer;)V */
    public static void l(Object arg1, Object arg2) throws Throwable {
        ((api.I2.i) arg1).q = arg2;
        return;
    }

    /** s(I)Z */
    public static int s(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.i) self).r;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.J.h) o0).c(arg1, i1, i1);
                    block = 3; continue;
                case 2:
                    oA1 = api.I2.i.u;
                    o0 = "Checker for \'filter HTTPS traffic\' doesn\'t exist\'";
                    ((api.C3.n) oA1).warn(o0);
                case 3:
                    return i1;
            }
        }
    }

    /** u(LN0/d;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.I2.i) self).o;
        o0 = api.I2.i$k.$allocate();
        ((api.I2.i$k) o0).$init(self);
        ((api.m3.P) arg1).d(o0);
        return;
    }

    /** v(I)V */
    public static void v(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o20 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i21 = 0, i22 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = arg1;
                    o2 = ((api.I2.i) o0).i;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    o2 = api.h.l$a.a(o2, i3, i4, o5);
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i7 = ((api.java.util.Iterator) o2).hasNext();
                    if (i7 == 0) { block = 4; continue; }
                case 2:
                    o7 = ((api.java.util.Iterator) o2).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.h.d$d.class);
                    i8 = ((api.h.d$d) o8).c();
                    if (i8 != i1) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o6).add(o7);
                    block = 1; continue;
                case 4:
                    o2 = api.x3.g.b(o6);
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o1 = ((api.I2.i) o0).n;
                    o2 = api.I2.i$e$a.a;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
                case 6:
                    o6 = api.f7.q.l0(o2);
                    o6 = bridge.Runtime.cast(o6, api.h.d$d.class);
                    o8 = ((api.h.d$d) o6).b();
                    ((api.I2.i) o0).p = o8;
                    o6 = ((api.java.lang.Iterable) o2).iterator();
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 != 0) { block = 8; continue; }
                case 7:
                    o20 = o5;
                    block = 13; continue;
                case 8:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.h.d$d.class);
                    o7 = ((api.h.d$d) o7).b();
                case 9:
                    i9 = ((api.java.util.Iterator) o6).hasNext();
                    if (i9 == 0) { block = 12; continue; }
                case 10:
                    o9 = ((api.java.util.Iterator) o6).next();
                    o9 = bridge.Runtime.cast(o9, api.h.d$d.class);
                    o9 = ((api.h.d$d) o9).b();
                    i10 = ((api.java.lang.Comparable) o7).compareTo(o9);
                    if (i10 <= 0) { block = 9; continue; }
                case 11:
                    o7 = o9;
                    block = 9; continue;
                case 12:
                    o20 = o7;
                case 13:
                    o6 = ((api.I2.i) o0).c;
                    i6 = ((api.r.a) o6).a(o8);
                    if (i6 != 0) { block = 17; continue; }
                case 14:
                    o6 = ((api.I2.i) o0).g;
                    i7 = 3;
                    o6 = api.K0.a$b.a(o6, o5, o5, i7, o5);
                    i6 = api.M0.a.a(o6);
                    if (i6 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i14 = i3;
                    block = 18; continue;
                case 17:
                    i14 = i4;
                case 18:
                    o6 = ((api.I2.i) o0).j;
                    o6 = ((api.J.i) o6).B4();
                    o7 = ((api.I2.i) o0).j;
                    o7 = ((api.J.i) o7).B8(o8);
                    o9 = ((api.I2.i) o0).f;
                    o9 = ((api.com.adguard.android.management.filtering.a) o9).L8(o8);
                    o10 = ((api.I2.i) o0).f;
                    o10 = ((api.com.adguard.android.management.filtering.a) o10).Sa(o8);
                    o11 = ((api.I2.i) o0).j;
                    i11 = ((api.J.i) o11).y7(o8);
                    o12 = api.I5.c.a;
                    o12 = ((api.I5.c) o12).f();
                    if (o10 == null) { block = 20; continue; }
                case 19:
                    o13 = api.I2.i$b$a.a;
                    o26 = o13;
                    block = 21; continue;
                case 20:
                    o26 = o5;
                case 21:
                    if (o9 == null) { block = 23; continue; }
                case 22:
                    o13 = api.I2.i$h$a.a;
                    o27 = o13;
                    block = 24; continue;
                case 23:
                    o27 = o5;
                case 24:
                    if (o9 == null) { block = 31; continue; }
                case 25:
                    o10 = ((api.D1.g) o9).b();
                    if (o10 == null) { block = 29; continue; }
                case 26:
                    i10 = api.N8.o.y(o10);
                    if (i10 == 0) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    o10 = api.I2.i$g$a.$allocate();
                    o9 = ((api.D1.g) o9).b();
                    ((api.I2.i$g$a) o10).$init(o9);
                    o24 = o10;
                    block = 38; continue;
                case 29:
                    o9 = api.I2.i$g$b.a;
                case 30:
                    o24 = o9;
                    block = 38; continue;
                case 31:
                    if (o10 == null) { block = 37; continue; }
                case 32:
                    o9 = ((api.D1.g) o10).b();
                    if (o9 == null) { block = 36; continue; }
                case 33:
                    i9 = api.N8.o.y(o9);
                    if (i9 == 0) { block = 35; continue; }
                case 34:
                    block = 36; continue;
                case 35:
                    o9 = api.I2.i$g$a.$allocate();
                    o10 = ((api.D1.g) o10).b();
                    ((api.I2.i$g$a) o9).$init(o10);
                    block = 30; continue;
                case 36:
                    o9 = api.I2.i$g$b.a;
                    block = 30; continue;
                case 37:
                    o24 = o5;
                case 38:
                    i9 = ((api.J.l) o6).f();
                    if (i9 == 0) { block = 55; continue; }
                case 39:
                    i9 = ((api.J.l) o6).d();
                    if (i9 != 0) { block = 41; continue; }
                case 40:
                    block = 55; continue;
                case 41:
                    if (o7 == null) { block = 48; continue; }
                case 42:
                    o5 = ((api.D1.g) o7).b();
                    if (o5 == null) { block = 47; continue; }
                case 43:
                    i5 = api.N8.o.y(o5);
                    if (i5 == 0) { block = 45; continue; }
                case 44:
                    block = 47; continue;
                case 45:
                    o5 = api.I2.i$f$a.$allocate();
                    o6 = ((api.D1.g) o7).b();
                    ((api.I2.i$f$a) o5).$init(o6);
                case 46:
                    o25 = o5;
                    block = 56; continue;
                case 47:
                    o5 = api.I2.i$f$b.a;
                    block = 46; continue;
                case 48:
                    if (i11 == 0) { block = 50; continue; }
                case 49:
                    block = 46; continue;
                case 50:
                    i7 = (o12 instanceof api.I5.b$a ? 1 : 0);
                    if (i7 == 0) { block = 52; continue; }
                case 51:
                    o5 = api.I2.i$f$d.a;
                    block = 46; continue;
                case 52:
                    i6 = ((api.J.l) o6).b();
                    if (i6 == 0) { block = 54; continue; }
                case 53:
                    block = 49; continue;
                case 54:
                    o5 = api.I2.i$f$e.a;
                    block = 46; continue;
                case 55:
                    o5 = api.I2.i$f$c.a;
                    block = 46; continue;
                case 56:
                    o5 = api.I2.i$e$b.$allocate();
                    o6 = ((api.I2.i) o0).b;
                    o9 = api.g.b.a(o2, o6);
                    o2 = ((api.I2.i) o0).d;
                    i10 = ((api.I0.d) o2).S4(i1);
                    i2 = ((api.I2.i) self).r(arg1);
                    if (i2 == 0) { block = 59; continue; }
                case 57:
                    if (i14 == 0) { block = 59; continue; }
                case 58:
                    i11 = i4;
                    block = 60; continue;
                case 59:
                    i11 = i3;
                case 60:
                    i12 = ((api.I2.i) self).t(arg1);
                    i13 = ((api.I2.i) self).s(arg1);
                    o2 = ((api.I2.i) o0).h;
                    i15 = ((api.H.x) o2).J8(i1);
                    o2 = ((api.I2.i) o0).h;
                    i16 = ((api.H.x) o2).N4(i1);
                    o2 = ((api.I2.i) o0).h;
                    i17 = ((api.H.x) o2).gb(i1);
                    o2 = ((api.I2.i) o0).h;
                    i18 = ((api.H.x) o2).R6(i1);
                    o2 = ((api.I2.i) o0).h;
                    i19 = ((api.H.x) o2).Z4(i1);
                    o1 = ((api.I2.i) o0).d;
                    i21 = ((api.I0.d) o1).f0();
                    o1 = ((api.I2.i) o0).e;
                    o1 = ((api.n0.b) o1).d5();
                    o2 = api.e3.d$d.b;
                    i22 = api.kotlin.jvm.internal.p.b(o1, o2);
                    o1 = ((api.I2.i) o0).b;
                    o23 = ((api.I2.i) o0).n(o1, o8);
                    o28 = ((api.I2.i) o0).o(o8);
                    o7 = o5;
                    ((api.I2.i$e$b) o7).$init(o8, o9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, o20, i21, i22, o23, o24, o25, o26, o27, o28);
                    o1 = ((api.I2.i) o0).n;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o5);
                    return;
            }
        }
    }

    /** m(Z)V */
    public static void m(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.i) self).o;
        o1 = api.I2.i$i.$allocate();
        ((api.I2.i$i) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** n(Landroid/content/Context;Ljava/lang/String;)LI2/i$c; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I2.i.u;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getPackageManager();
                        i2 = 0;
                        o2 = null;
                        arg1 = ((api.android.content.pm.PackageManager) arg1).getPackageInfo(arg2, i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to get package info for package name: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o0).error(o2, arg1);
                    arg1 = o1;
                case 4:
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    o0 = ((api.android.content.pm.PackageInfo) arg1).applicationInfo;
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    return o1;
                case 8:
                    o6 = ((api.android.content.pm.PackageInfo) arg1).versionName;
                    if (o6 != null) { block = 10; continue; }
                case 9:
                    return o1;
                case 10:
                    i1 = ((api.android.content.pm.ApplicationInfo) o0).category;
                    i4 = ((api.android.content.pm.ApplicationInfo) o0).targetSdkVersion;
                    i3 = ((api.android.content.pm.ApplicationInfo) o0).uid;
                    l8 = ((api.android.content.pm.PackageInfo) arg1).getLongVersionCode();
                    arg1 = api.I2.i$c.$allocate();
                    o5 = api.java.lang.Integer.valueOf(i1);
                    o2 = arg1;
                    o7 = arg2;
                    ((api.I2.i$c) o2).$init(i3, i4, o5, o6, o7, l8);
                    return arg1;
            }
        }
    }

    /** o(Ljava/lang/String;)Lc1/j; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.i) self).l;
        o0 = ((api.j1.c) o0).F2();
        o1 = ((api.I2.i) self).k;
        o0 = api.g.e.b(o0);
        arg1 = ((api.c1.n) o1).T(o0, arg1);
        arg1 = ((api.c1.d) arg1).a();
        return arg1;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.M5.c) self).$parent$onCleared();
        o0 = ((api.I2.i) self).m;
        o1 = ((api.I2.i) self).s;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** p()Lg5/l; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.i) self).n;
        return o0;
    }

    /** q(I)V */
    public static void q(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.i) self).o;
        o1 = api.I2.i$j.$allocate();
        ((api.I2.i$j) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** r(I)Z */
    public static int r(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.i) self).f;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).C1();
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.F.a.class);
                    if (oA1 == null) { block = 3; continue; }
                case 1:
                    oA1 = ((api.z1.m) oA1).a();
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.java.lang.Boolean) oA1).booleanValue();
                    block = 4; continue;
                case 3:
                    arg1 = 1;
                case 4:
                    return arg1;
            }
        }
    }

    /** t(I)Z */
    public static int t(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.i) self).f;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).C1();
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.F.a.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.F.a) oA1).j();
                    block = 3; continue;
                case 2:
                    arg1 = 1;
                case 3:
                    return arg1;
            }
        }
    }

    /** w(ZZZZZ)V */
    public static void w(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = ((api.I2.i) self).o;
        o8 = api.I2.i$l.$allocate();
        o1 = o8;
        o2 = self;
        i3 = arg1;
        i4 = arg2;
        i5 = arg3;
        i6 = arg4;
        i7 = arg5;
        ((api.I2.i$l) o1).$init(o2, i3, i4, i5, i6, i7);
        ((api.m3.P) o0).d(o8);
        return;
    }

    /** x(Z)V */
    public static void x(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.i) self).o;
        o1 = api.I2.i$m.$allocate();
        ((api.I2.i$m) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** y(Z)V */
    public static void y(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.i) self).o;
        o1 = api.I2.i$n.$allocate();
        ((api.I2.i$n) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** z(Z)V */
    public static void z(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.i) self).o;
        o1 = api.I2.i$o.$allocate();
        ((api.I2.i$o) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
