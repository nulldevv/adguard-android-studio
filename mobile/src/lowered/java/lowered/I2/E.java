package lowered.I2;

/** I2.E */
public final class E {
    /** LI2/E$b; */
    public static Object j;
    /** LC3/n; */
    public static Object k;
    /** LH/x; */
    public Object b;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object c;
    /** Lh/d; */
    public Object d;
    /** LQ0/a; */
    public Object e;
    /** LD1/h; */
    public Object f;
    /** Lg5/l; */
    public Object g;
    /** LC5/b; */
    public Object h;
    /** Lm3/L; */
    public Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.E$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.E$b) o0).$init(o1);
        api.I2.E.j = o0;
        o0 = api.C3.q.a;
        o1 = api.I2.E.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.I2.E.k = o0;
        return;
    }

    /** <init>(LH/x;Lcom/adguard/android/management/filtering/a;Lh/d;LQ0/a;LD1/h;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "firewallManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "processManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        ((api.M5.a) self).$init(arg6);
        ((api.I2.E) self).b = arg1;
        ((api.I2.E) self).c = arg2;
        ((api.I2.E) self).d = arg3;
        ((api.I2.E) self).e = arg4;
        ((api.I2.E) self).f = arg5;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.E) self).g = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.I2.E) self).h = arg1;
        arg1 = "firewall_rule_details_view_model";
        arg1 = ((api.m3.N) arg7).b(arg1);
        ((api.I2.E) self).i = arg1;
        return;
    }

    /** c(LI2/E;)Lcom/adguard/android/management/filtering/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.E) arg1).c;
        return arg1;
    }

    /** d(LI2/E;)LH/x; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.E) arg1).b;
        return arg1;
    }

    /** e(LI2/E;Landroid/content/Context;IZ)V */
    public static void e(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        ((api.I2.E) arg1).k(arg2, arg3, arg4);
        return;
    }

    /** h(I)Z */
    public static int h(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.E) self).c;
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

    /** j(LI2/E;Landroid/content/Context;IZILjava/lang/Object;)V */
    public static void j(Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = 1;
                case 2:
                    ((api.I2.E) arg1).i(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** l(LI2/E;Landroid/content/Context;IZILjava/lang/Object;)V */
    public static void l(Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = 0;
                    oA3 = null;
                case 2:
                    ((api.I2.E) arg1).k(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** f(Landroid/content/Context;Ljava/lang/String;)LI2/E$a; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I2.E.k;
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
                    arg1 = api.I2.E$a.$allocate();
                    o5 = api.java.lang.Integer.valueOf(i1);
                    o2 = arg1;
                    o7 = arg2;
                    ((api.I2.E$a) o2).$init(i3, i4, o5, o6, o7, l8);
                    return arg1;
            }
        }
    }

    /** g()Lg5/l; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.E) self).g;
        return o0;
    }

    /** i(Landroid/content/Context;IZ)V */
    public static void i(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.E) self).i;
        o1 = api.I2.E$d.$allocate();
        ((api.I2.E$d) o1).$init(self, arg1, arg2, arg3);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** k(Landroid/content/Context;IZ)V */
    public static void k(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    i7 = arg2;
                    o2 = ((api.I2.E) o0).f;
                    o3 = "firewall_rule_details_view_model";
                    o14 = ((api.D1.h) o2).m(o3);
                    o2 = ((api.I2.E) o0).d;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    o2 = api.h.l$a.a(o2, i4, i5, o3);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o2).hasNext();
                    if (i6 == 0) { block = 4; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o2).next();
                    o8 = o6;
                    o8 = bridge.Runtime.cast(o8, api.h.d$d.class);
                    i8 = ((api.h.d$d) o8).c();
                    if (i8 != i7) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o3).add(o6);
                    block = 1; continue;
                case 4:
                    o2 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    i6 = api.f7.q.x(o3, i6);
                    ((api.java.util.ArrayList) o2).$init(i6);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 5:
                    i6 = ((api.java.util.Iterator) o3).hasNext();
                    if (i6 == 0) { block = 7; continue; }
                case 6:
                    o6 = ((api.java.util.Iterator) o3).next();
                    o6 = bridge.Runtime.cast(o6, api.h.d$d.class);
                    o8 = ((api.h.d$d) o6).b();
                    o6 = ((api.h.d$d) o6).a();
                    o6 = api.e7.t.a(o8, o6);
                    ((api.java.util.Collection) o2).add(o6);
                    block = 5; continue;
                case 7:
                    o2 = api.x3.g.b(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    o1 = ((api.I2.E) o0).h;
                    o2 = api.I2.E$c$b.$allocate();
                    ((api.I2.E$c$b) o2).$init(i7, o14);
                    ((api.C5.b) o1).e(o2);
                    o1 = ((api.I2.E) o0).g;
                    o2 = ((api.I2.E) o0).h;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
                case 9:
                    i8 = ((api.I2.E) o0).h(i7);
                    o3 = ((api.I2.E) o0).b;
                    i9 = ((api.H.x) o3).J8(i7);
                    o3 = ((api.I2.E) o0).b;
                    i10 = ((api.H.x) o3).N4(i7);
                    o3 = ((api.I2.E) o0).b;
                    i11 = ((api.H.x) o3).gb(i7);
                    o3 = ((api.I2.E) o0).b;
                    i12 = ((api.H.x) o3).R6(i7);
                    o3 = ((api.I2.E) o0).b;
                    i13 = ((api.H.x) o3).Z4(i7);
                    o3 = ((api.I2.E) o0).e;
                    i17 = ((api.Q0.a) o3).b();
                    o3 = ((api.I2.E) o0).c;
                    o3 = ((api.com.adguard.android.management.filtering.a) o3).C1();
                    o6 = api.java.lang.Integer.valueOf(arg2);
                    o3 = ((api.java.util.Map) o3).get(o6);
                    o3 = bridge.Runtime.cast(o3, api.F.a.class);
                    if (o3 == null) { block = 11; continue; }
                case 10:
                    i3 = ((api.F.a) o3).j();
                    i18 = i3;
                    block = 12; continue;
                case 11:
                    i18 = i5;
                case 12:
                    o3 = ((api.I2.E) o0).b;
                    o3 = ((api.H.x) o3).z8();
                    o6 = api.java.lang.Integer.valueOf(arg2);
                    o3 = ((api.java.util.Map) o3).get(o6);
                    o6 = o3;
                    o6 = bridge.Runtime.cast(o6, api.H.u.class);
                    o26 = api.H.B.$allocate();
                    o3 = ((api.I2.E) o0).b;
                    i20 = ((api.H.x) o3).lb();
                    o3 = ((api.I2.E) o0).b;
                    i21 = ((api.H.x) o3).D9();
                    o3 = ((api.I2.E) o0).b;
                    i22 = ((api.H.x) o3).R5();
                    o3 = ((api.I2.E) o0).b;
                    i23 = ((api.H.x) o3).z4();
                    o3 = ((api.I2.E) o0).b;
                    i24 = ((api.H.x) o3).u5();
                    o19 = o26;
                    ((api.H.B) o19).$init(i20, i21, i22, i23, i24);
                    o3 = ((api.I2.E) o0).b;
                    i3 = ((api.H.x) o3).G2();
                    o15 = ((api.I2.E) o0).b;
                    i15 = ((api.H.x) o15).Y2();
                    o4 = ((api.I2.E) o0).e;
                    i4 = ((api.Q0.a) o4).b();
                    if (i4 == 0) { block = 17; continue; }
                case 13:
                    if (i3 == 0) { block = 17; continue; }
                case 14:
                    if (i15 == 0) { block = 17; continue; }
                case 15:
                    if (i8 == 0) { block = 17; continue; }
                case 16:
                    i3 = i5;
                    block = 18; continue;
                case 17:
                    i3 = 0;
                    o3 = null;
                case 18:
                    o4 = ((api.I2.E) o0).g;
                    o4 = ((api.androidx.lifecycle.LiveData) o4).getValue();
                    o4 = bridge.Runtime.cast(o4, api.C5.b.class);
                    if (o4 == null) { block = 23; continue; }
                case 19:
                    o4 = ((api.C5.b) o4).a();
                    o4 = bridge.Runtime.cast(o4, api.I2.E$c.class);
                    if (o4 == null) { block = 23; continue; }
                case 20:
                    i4 = ((api.I2.E$c) o4).o();
                    if (i4 != 0) { block = 23; continue; }
                case 21:
                    if (i17 == 0) { block = 23; continue; }
                case 22:
                    o4 = api.z.d.FirewallActivated;
                    o15 = api.z.e.CustomFirewallRulesScreen;
                    ((api.M5.a) o0).a(o4, o15);
                case 23:
                    o4 = ((api.I2.E) o0).h;
                    i15 = ((api.java.util.List) o2).size();
                    if (i15 != i5) { block = 30; continue; }
                case 24:
                    o15 = api.f7.q.l0(o2);
                    o15 = bridge.Runtime.cast(o15, api.e7.n.class);
                    o15 = ((api.e7.n) o15).c();
                    o19 = o15;
                    o19 = bridge.Runtime.cast(o19, api.java.lang.String.class);
                    o15 = api.f7.q.l0(o2);
                    o15 = bridge.Runtime.cast(o15, api.e7.n.class);
                    o15 = ((api.e7.n) o15).d();
                    o27 = o15;
                    o27 = bridge.Runtime.cast(o27, api.java.lang.String.class);
                    o2 = api.f7.q.l0(o2);
                    o2 = bridge.Runtime.cast(o2, api.e7.n.class);
                    o2 = ((api.e7.n) o2).c();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o28 = ((api.I2.E) o0).f(o1, o2);
                    if (arg3 == 0) { block = 27; continue; }
                case 25:
                    if (o6 != null) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    i5 = 0;
                    o5 = null;
                case 28:
                    o1 = ((api.I2.E) o0).b;
                    i15 = ((api.H.x) o1).Y2();
                    o1 = ((api.I2.E) o0).b;
                    i16 = ((api.H.x) o1).G2();
                    o20 = api.X4.b.j(i3);
                    o1 = api.i2.j.Companion;
                    o2 = ((api.I2.E) o0).b;
                    i2 = ((api.H.x) o2).J8(i7);
                    o21 = ((api.i2.j$a) o1).a(i3, i2);
                    o2 = ((api.I2.E) o0).b;
                    i2 = ((api.H.x) o2).gb(i7);
                    o23 = ((api.i2.j$a) o1).a(i3, i2);
                    o2 = ((api.I2.E) o0).b;
                    i2 = ((api.H.x) o2).N4(i7);
                    o22 = ((api.i2.j$a) o1).a(i3, i2);
                    o2 = ((api.I2.E) o0).b;
                    i2 = ((api.H.x) o2).R6(i7);
                    o24 = ((api.i2.j$a) o1).a(i3, i2);
                    o2 = ((api.I2.E) o0).b;
                    i2 = ((api.H.x) o2).Z4(i7);
                    o25 = ((api.i2.j$a) o1).a(i3, i2);
                    o29 = api.I2.E$c$c.$allocate();
                    o1 = o29;
                    o2 = o19;
                    o3 = o27;
                    o30 = o4;
                    o4 = o28;
                    i7 = arg2;
                    o27 = o14;
                    o14 = o26;
                    o19 = o27;
                    ((api.I2.E$c$c) o1).$init(o2, o3, o4, i5, o6, i7, i8, i9, i10, i11, i12, i13, o14, i15, i16, i17, i18, o19, o20, o21, o22, o23, o24, o25);
                case 29:
                    o2 = o30;
                    block = 39; continue;
                case 30:
                    o30 = o4;
                    o27 = o14;
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o14 = ((api.java.lang.Iterable) o2).iterator();
                case 31:
                    i15 = ((api.java.util.Iterator) o14).hasNext();
                    if (i15 == 0) { block = 34; continue; }
                case 32:
                    o15 = ((api.java.util.Iterator) o14).next();
                    o15 = bridge.Runtime.cast(o15, api.e7.n.class);
                    o15 = ((api.e7.n) o15).c();
                    o15 = bridge.Runtime.cast(o15, api.java.lang.String.class);
                    o15 = ((api.I2.E) o0).f(o1, o15);
                    if (o15 == null) { block = 31; continue; }
                case 33:
                    ((api.java.util.Collection) o4).add(o15);
                    block = 31; continue;
                case 34:
                    o1 = api.x3.g.b(o4);
                    o4 = o1;
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    if (arg3 == 0) { block = 37; continue; }
                case 35:
                    if (o6 != null) { block = 37; continue; }
                case 36:
                    i16 = i5;
                    block = 38; continue;
                case 37:
                    i16 = 0;
                    o16 = null;
                case 38:
                    o1 = ((api.I2.E) o0).b;
                    i14 = ((api.H.x) o1).Y2();
                    o1 = ((api.I2.E) o0).b;
                    i15 = ((api.H.x) o1).G2();
                    o19 = api.X4.b.j(i3);
                    o1 = api.i2.j.Companion;
                    o5 = ((api.I2.E) o0).b;
                    i5 = ((api.H.x) o5).J8(i7);
                    o20 = ((api.i2.j$a) o1).a(i3, i5);
                    o5 = ((api.I2.E) o0).b;
                    i5 = ((api.H.x) o5).gb(i7);
                    o22 = ((api.i2.j$a) o1).a(i3, i5);
                    o5 = ((api.I2.E) o0).b;
                    i5 = ((api.H.x) o5).N4(i7);
                    o21 = ((api.i2.j$a) o1).a(i3, i5);
                    o5 = ((api.I2.E) o0).b;
                    i5 = ((api.H.x) o5).R6(i7);
                    o23 = ((api.i2.j$a) o1).a(i3, i5);
                    o5 = ((api.I2.E) o0).b;
                    i5 = ((api.H.x) o5).Z4(i7);
                    o24 = ((api.i2.j$a) o1).a(i3, i5);
                    o29 = api.I2.E$c$a.$allocate();
                    o1 = o29;
                    o3 = o4;
                    i4 = i16;
                    o5 = o6;
                    i6 = arg2;
                    i7 = i8;
                    i8 = i9;
                    i9 = i10;
                    i10 = i11;
                    i11 = i12;
                    i12 = i13;
                    o13 = o26;
                    i16 = i17;
                    i17 = i18;
                    o18 = o27;
                    ((api.I2.E$c$a) o1).$init(o2, o3, i4, o5, i6, i7, i8, i9, i10, i11, i12, o13, i14, i15, i16, i17, o18, o19, o20, o21, o22, o23, o24);
                    block = 29; continue;
                case 39:
                    ((api.C5.b) o2).e(o1);
                    o1 = ((api.I2.E) o0).g;
                    o2 = ((api.I2.E) o0).h;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
            }
        }
    }

    /** m(I)V */
    public static void m(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.E) self).i;
        o1 = api.I2.E$e.$allocate();
        ((api.I2.E$e) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** n(Landroid/content/Context;ILjava/lang/Boolean;)V */
    public static void n(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.E) self).i;
        o1 = api.I2.E$f.$allocate();
        ((api.I2.E$f) o1).$init(self, arg2, arg3, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** o(Landroid/content/Context;ILjava/lang/Boolean;)V */
    public static void o(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.E) self).i;
        o1 = api.I2.E$g.$allocate();
        ((api.I2.E$g) o1).$init(self, arg2, arg3, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** p(Landroid/content/Context;I)V */
    public static void p(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.E) self).i;
        o1 = api.I2.E$h.$allocate();
        ((api.I2.E$h) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** q(Landroid/content/Context;I)V */
    public static void q(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.E) self).i;
        o1 = api.I2.E$i.$allocate();
        ((api.I2.E$i) o1).$init(self, arg2, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** r(Landroid/content/Context;I)V */
    public static void r(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.E) self).i;
        o1 = api.I2.E$j.$allocate();
        ((api.I2.E$j) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** s(Landroid/content/Context;ILjava/lang/Boolean;)V */
    public static void s(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.E) self).i;
        o1 = api.I2.E$k.$allocate();
        ((api.I2.E$k) o1).$init(self, arg2, arg3, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** t(Landroid/content/Context;ILjava/lang/Boolean;)V */
    public static void t(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.E) self).i;
        o1 = api.I2.E$l.$allocate();
        ((api.I2.E$l) o1).$init(self, arg2, arg3, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** u(Landroid/content/Context;ILjava/lang/Boolean;)V */
    public static void u(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.E) self).i;
        o1 = api.I2.E$m.$allocate();
        ((api.I2.E$m) o1).$init(self, arg2, arg3, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
