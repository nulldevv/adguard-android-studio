package lowered.I2;

/** I2.b0 */
public final class b0 {
    /** LK0/a; */
    public Object b;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object c;
    /** Lg5/l; */
    public Object d;
    /** LC5/b; */
    public Object e;
    /** Lm3/L; */
    public Object f;

    /** <init>(LK0/a;Lcom/adguard/android/management/filtering/a;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.M5.a) self).$init(arg3);
        ((api.I2.b0) self).b = arg1;
        ((api.I2.b0) self).c = arg2;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.b0) self).d = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.I2.b0) self).e = arg1;
        arg1 = "tracking-protection-vm";
        arg1 = ((api.m3.N) arg4).b(arg1);
        ((api.I2.b0) self).f = arg1;
        return;
    }

    /** c(LI2/b0;)Lcom/adguard/android/management/filtering/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.b0) arg1).c;
        return arg1;
    }

    /** d(LI2/b0;Lcom/adguard/android/management/filtering/StealthModeLevel;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.I2.b0) arg1).h(arg2);
        return;
    }

    /** A(Z)V */
    public static void A(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.b0) self).e;
                    o0 = ((api.C5.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.b0$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.I2.b0$a) o0).u();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = api.I2.b0$v.$allocate();
                    ((api.I2.b0$v) o1).$init(self, arg1);
                    ((api.I2.b0) self).e(o0, o1);
                    return;
            }
        }
    }

    /** B(Lcom/adguard/android/management/filtering/StealthModeLevel;)V */
    public static void B(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "stealthModeLevel";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.I2.b0$w.$allocate();
        ((api.I2.b0$w) o0).$init(self, arg1);
        ((api.I2.b0) self).e(arg1, o0);
        return;
    }

    /** C(I)V */
    public static void C(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$x.$allocate();
        ((api.I2.b0$x) o1).$init(self, arg1);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }

    /** D(Lp1/d;Z)V */
    public static void D(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$y.$allocate();
        ((api.I2.b0$y) o1).$init(self, arg1, arg2);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }

    /** e(Lcom/adguard/android/management/filtering/StealthModeLevel;Lt7/a;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.b0) self).f;
        o1 = api.I2.b0$b.$allocate();
        ((api.I2.b0$b) o1).$init(arg2, self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** f()Lg5/l; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.b0) self).d;
        return o0;
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.b0) self).f;
        o1 = api.I2.b0$c.$allocate();
        ((api.I2.b0$c) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** h(Lcom/adguard/android/management/filtering/StealthModeLevel;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o8 = null, o21 = null, o23 = null, o25 = null, o28 = null, o29 = null, o30 = null, o31 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i22 = 0, i24 = 0, i26 = 0, i27 = 0, i31 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.I2.b0) o0).b;
                    o2 = api.K0.a$a$a.a;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    o1 = api.K0.a$b.a(o1, o2, o4, i3, o4);
                    i6 = api.M0.a.a(o1);
                    o1 = ((api.I2.b0) o0).c;
                    i7 = ((api.com.adguard.android.management.filtering.a) o1).I2();
                    o1 = ((api.I2.b0) o0).c;
                    i27 = ((api.com.adguard.android.management.filtering.a) o1).g1();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.I2.b0) o0).c;
                    o1 = ((api.com.adguard.android.management.filtering.a) o1).J5();
                    o8 = o1;
                    block = 3; continue;
                case 2:
                    o8 = arg1;
                case 3:
                    o1 = ((api.I2.b0) o0).c;
                    i9 = ((api.com.adguard.android.management.filtering.a) o1).o();
                    o1 = ((api.I2.b0) o0).c;
                    i10 = ((api.com.adguard.android.management.filtering.a) o1).H1();
                    o1 = ((api.I2.b0) o0).c;
                    i11 = ((api.com.adguard.android.management.filtering.a) o1).C();
                    o1 = ((api.I2.b0) o0).c;
                    i12 = ((api.com.adguard.android.management.filtering.a) o1).H();
                    o1 = ((api.I2.b0) o0).c;
                    i13 = ((api.com.adguard.android.management.filtering.a) o1).O0();
                    o1 = ((api.I2.b0) o0).c;
                    i14 = ((api.com.adguard.android.management.filtering.a) o1).X0();
                    o1 = ((api.I2.b0) o0).c;
                    i15 = ((api.com.adguard.android.management.filtering.a) o1).G3();
                    o1 = ((api.I2.b0) o0).c;
                    i16 = ((api.com.adguard.android.management.filtering.a) o1).i0();
                    o1 = ((api.I2.b0) o0).c;
                    i17 = ((api.com.adguard.android.management.filtering.a) o1).A();
                    o1 = ((api.I2.b0) o0).c;
                    i18 = ((api.com.adguard.android.management.filtering.a) o1).m2();
                    o1 = ((api.I2.b0) o0).c;
                    i19 = ((api.com.adguard.android.management.filtering.a) o1).y1();
                    o1 = ((api.I2.b0) o0).c;
                    i20 = ((api.com.adguard.android.management.filtering.a) o1).A3();
                    o1 = ((api.I2.b0) o0).c;
                    o21 = ((api.com.adguard.android.management.filtering.a) o1).k0();
                    o1 = ((api.I2.b0) o0).c;
                    i22 = ((api.com.adguard.android.management.filtering.a) o1).V2();
                    o1 = ((api.I2.b0) o0).c;
                    o23 = ((api.com.adguard.android.management.filtering.a) o1).t3();
                    o1 = ((api.I2.b0) o0).c;
                    i24 = ((api.com.adguard.android.management.filtering.a) o1).h();
                    o1 = ((api.I2.b0) o0).c;
                    o25 = ((api.com.adguard.android.management.filtering.a) o1).t2();
                    o1 = ((api.I2.b0) o0).c;
                    i26 = ((api.com.adguard.android.management.filtering.a) o1).B2();
                    o1 = ((api.I2.b0) o0).c;
                    i2 = 3;
                    o28 = ((api.com.adguard.android.management.filtering.a) o1).L3(i2);
                    o1 = ((api.I2.b0) o0).c;
                    i3 = 17;
                    o29 = ((api.com.adguard.android.management.filtering.a) o1).L3(i3);
                    o1 = ((api.I2.b0) o0).c;
                    o5 = api.com.adguard.android.model.filter.FilterGroup.Privacy;
                    o1 = ((api.com.adguard.android.management.filtering.a) o1).X5(o5);
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = o4;
                case 6:
                    if (o1 == null) { block = 16; continue; }
                case 7:
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 8:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 16; continue; }
                case 9:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o30 = o5;
                    o30 = bridge.Runtime.cast(o30, api.p1.d.class);
                    o31 = ((api.p1.d) o30).c();
                    i31 = ((api.p1.b) o31).a();
                    if (i31 == 0) { block = 15; continue; }
                case 10:
                    i3 = ((api.p1.d) o30).b();
                    if (i3 == i2) { block = 14; continue; }
                case 11:
                    i3 = ((api.p1.d) o30).b();
                    i2 = 17;
                    if (i3 == i2) { block = 13; continue; }
                case 12:
                    ((api.java.util.Collection) o4).add(o5);
                case 13:
                    i3 = i2;
                    i2 = 3;
                    block = 8; continue;
                case 14:
                    i2 = 17;
                    block = 13; continue;
                case 15:
                    i2 = i3;
                    block = 13; continue;
                case 16:
                    o1 = api.x3.g.b(o4);
                    o30 = o1;
                    o30 = bridge.Runtime.cast(o30, api.java.util.List.class);
                    o31 = api.X4.b.j(i7);
                    o1 = api.I2.b0$a.$allocate();
                    o5 = o1;
                    ((api.I2.b0$a) o5).$init(i6, i7, o8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, o21, i22, o23, i24, o25, i26, i27, o28, o29, o30, o31);
                    o2 = ((api.I2.b0) o0).e;
                    ((api.C5.b) o2).e(o1);
                    o1 = ((api.I2.b0) o0).d;
                    o2 = ((api.I2.b0) o0).e;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
            }
        }
    }

    /** i(Z)V */
    public static void i(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$d.$allocate();
        ((api.I2.b0$d) o1).$init(self, arg1);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }

    /** j(Z)V */
    public static void j(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$e.$allocate();
        ((api.I2.b0$e) o1).$init(self, arg1);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }

    /** k(Z)V */
    public static void k(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$f.$allocate();
        ((api.I2.b0$f) o1).$init(self, arg1);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }

    /** l(Ljava/lang/String;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$g.$allocate();
        ((api.I2.b0$g) o1).$init(self, arg1);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }

    /** m(Ljava/lang/String;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$h.$allocate();
        ((api.I2.b0$h) o1).$init(self, arg1);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }

    /** n(Ljava/lang/String;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$i.$allocate();
        ((api.I2.b0$i) o1).$init(self, arg1);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }

    /** o(Z)V */
    public static void o(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$j.$allocate();
        ((api.I2.b0$j) o1).$init(self, arg1);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }

    /** p(Z)V */
    public static void p(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$k.$allocate();
        ((api.I2.b0$k) o1).$init(self, arg1);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }

    /** q(I)V */
    public static void q(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$l.$allocate();
        ((api.I2.b0$l) o1).$init(self, arg1);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }

    /** r(Z)V */
    public static void r(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$m.$allocate();
        ((api.I2.b0$m) o1).$init(self, arg1);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }

    /** s(Z)V */
    public static void s(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$n.$allocate();
        ((api.I2.b0$n) o1).$init(self, arg1);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }

    /** t(Z)V */
    public static void t(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$o.$allocate();
        ((api.I2.b0$o) o1).$init(self, arg1);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }

    /** u(Z)V */
    public static void u(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$p.$allocate();
        ((api.I2.b0$p) o1).$init(self, arg1);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }

    /** v(Z)V */
    public static void v(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$q.$allocate();
        ((api.I2.b0$q) o1).$init(self, arg1);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }

    /** w(Z)V */
    public static void w(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$r.$allocate();
        ((api.I2.b0$r) o1).$init(self, arg1);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }

    /** x(Z)V */
    public static void x(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$s.$allocate();
        ((api.I2.b0$s) o1).$init(self, arg1);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }

    /** y(Z)V */
    public static void y(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$t.$allocate();
        ((api.I2.b0$t) o1).$init(self, arg1);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }

    /** z(Z)V */
    public static void z(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.b0$u.$allocate();
        ((api.I2.b0$u) o1).$init(self, arg1);
        ((api.I2.b0) self).e(o0, o1);
        return;
    }
}
