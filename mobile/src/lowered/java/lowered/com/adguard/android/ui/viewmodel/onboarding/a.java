package lowered.com.adguard.android.ui.viewmodel.onboarding;

/** com.adguard.android.ui.viewmodel.onboarding.a */
public final class a {
    public String A;
    /** Lm3/L; */
    public Object B;
    /** LD1/h; */
    public Object b;
    /** La1/a; */
    public Object c;
    /** Lj1/c; */
    public Object d;
    /** LJ/i; */
    public Object e;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object f;
    /** Ly/c; */
    public Object g;
    /** LY0/c; */
    public Object h;
    /** LK0/a; */
    public Object i;
    /** Lx/a; */
    public Object j;
    /** LJ3/t; */
    public Object k;
    /** Lm3/N; */
    public Object l;
    /** Lcom/adguard/android/ui/viewmodel/onboarding/a$c; */
    public Object m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    /** Lg5/l; */
    public Object s;
    /** Lg5/l; */
    public Object t;
    /** Lg5/l; */
    public Object u;
    /** Lg5/l; */
    public Object v;
    /** Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy; */
    public Object w;
    public boolean x;
    public boolean y;
    public String z;

    /** <init>(LD1/h;La1/a;Lj1/c;LJ/i;Lcom/adguard/android/management/filtering/a;Ly/c;LY0/c;LK0/a;Lx/a;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "distributionManager";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg10, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg11, o0);
        ((api.M5.a) self).$init(arg10);
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).b = arg1;
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).c = arg2;
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).d = arg3;
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).e = arg4;
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).f = arg5;
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).g = arg6;
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).h = arg7;
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).i = arg8;
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).j = arg9;
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).k = arg10;
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).l = arg11;
        arg2 = api.com.adguard.android.ui.viewmodel.onboarding.a$c.Standard;
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).m = arg2;
        iA2 = 1;
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).n = iA2;
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).o = iA2;
        arg2 = api.g5.l.$allocate();
        ((api.g5.l) arg2).$init();
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).s = arg2;
        arg2 = api.g5.l.$allocate();
        ((api.g5.l) arg2).$init();
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).t = arg2;
        arg2 = api.g5.l.$allocate();
        ((api.g5.l) arg2).$init();
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).u = arg2;
        arg2 = api.g5.l.$allocate();
        ((api.g5.l) arg2).$init();
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).v = arg2;
        arg2 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Base;
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).w = arg2;
        iA2 = ((api.x.a) arg9).e();
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).y = iA2;
        arg2 = "onboarding";
        arg3 = ((api.D1.h) arg1).f0(arg2);
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).z = arg3;
        arg1 = ((api.D1.h) arg1).m(arg2);
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).A = arg1;
        arg1 = "onboarding-view-model";
        arg1 = ((api.m3.N) arg11).b(arg1);
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).B = arg1;
        return;
    }

    /** c(Lcom/adguard/android/ui/viewmodel/onboarding/a;)Lcom/adguard/android/management/filtering/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) arg1).f;
        return arg1;
    }

    /** d(Lcom/adguard/android/ui/viewmodel/onboarding/a;)LJ/i; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) arg1).e;
        return arg1;
    }

    /** e(Lcom/adguard/android/ui/viewmodel/onboarding/a;)LD1/h; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) arg1).b;
        return arg1;
    }

    /** f(Lcom/adguard/android/ui/viewmodel/onboarding/a;)LK0/a; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) arg1).i;
        return arg1;
    }

    /** g(Lcom/adguard/android/ui/viewmodel/onboarding/a;)LY0/c; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) arg1).h;
        return arg1;
    }

    /** h(Lcom/adguard/android/ui/viewmodel/onboarding/a;Z)V */
    public static void h(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) arg1).r = arg2;
        return;
    }

    /** A(Landroid/content/Context;)Z */
    public static int A(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.com.adguard.android.service.vpn.LocalVpnService.G;
        iA1 = ((api.com.adguard.android.service.vpn.LocalVpnService$a) o0).o(arg1);
        return iA1;
    }

    /** B()V */
    public static void B(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).B;
        o1 = api.com.adguard.android.ui.viewmodel.onboarding.a$e.$allocate();
        ((api.com.adguard.android.ui.viewmodel.onboarding.a$e) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** C()V */
    public static void C(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).B;
        o1 = api.com.adguard.android.ui.viewmodel.onboarding.a$f.$allocate();
        ((api.com.adguard.android.ui.viewmodel.onboarding.a$f) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** D(Landroid/content/Context;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).l;
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.com.adguard.android.ui.viewmodel.onboarding.a$g.$allocate();
        ((api.com.adguard.android.ui.viewmodel.onboarding.a$g) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** E(Landroid/content/Context;)V */
    public static void E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).l;
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.com.adguard.android.ui.viewmodel.onboarding.a$h.$allocate();
        ((api.com.adguard.android.ui.viewmodel.onboarding.a$h) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** F()V */
    public static void F(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).t;
        i1 = 0;
        o1 = null;
        ((api.androidx.lifecycle.MutableLiveData) o0).setValue(o1);
        return;
    }

    /** G()V */
    public static void G(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).s;
        i1 = 0;
        o1 = null;
        ((api.androidx.lifecycle.MutableLiveData) o0).setValue(o1);
        return;
    }

    /** H(I)Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy; */
    public static Object H(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Companion;
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    oA1 = api.x5.e$a.ofOrNull$default(o0, arg1, o1, i2, o1);
                    oA1 = bridge.Runtime.cast(oA1, api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.class);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    oA1 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Base;
                case 2:
                    return oA1;
            }
        }
    }

    /** I()V */
    public static void I(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).c;
        i1 = 1;
        ((api.a1.a) o0).d8(i1);
        return;
    }

    /** J(Z)V */
    public static void J(Object self, int arg1) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).p = arg1;
        return;
    }

    /** K(Z)V */
    public static void K(Object self, int arg1) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).q = arg1;
        return;
    }

    /** L(Z)V */
    public static void L(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).c;
        ((api.a1.a) o0).h7(arg1);
        return;
    }

    /** M(Z)V */
    public static void M(Object self, int arg1) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).o = arg1;
        return;
    }

    /** N(Z)V */
    public static void N(Object self, int arg1) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).x = arg1;
        return;
    }

    /** O(Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)V */
    public static void O(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).m = arg1;
        return;
    }

    /** P(Z)V */
    public static void P(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).c;
        ((api.a1.a) o0).Y3(arg1);
        return;
    }

    /** Q(Z)V */
    public static void Q(Object self, int arg1) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).n = arg1;
        return;
    }

    /** R(Z)V */
    public static void R(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).c;
                    ((api.a1.a) o0).p6(arg1);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).k;
                    ((api.J3.t) oA1).a();
                case 2:
                    return;
            }
        }
    }

    /** S(I)V */
    public static void S(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).H(arg1);
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).w = oA1;
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).f;
        o1 = api.com.adguard.android.management.filtering.a.b;
        o1 = ((api.com.adguard.android.management.filtering.a$b) o1).d();
        ((api.com.adguard.android.management.filtering.a) o0).L9(o1);
        return;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).f;
                    i1 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).o;
                    i2 = 1;
                    i1 = i1 ^ i2;
                    ((api.com.adguard.android.management.filtering.a) o0).F5(i1);
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).f;
                    i1 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).n;
                    i3 = 0;
                    o3 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    i1 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).p;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = i3;
                    block = 5; continue;
                case 4:
                    i1 = i2;
                case 5:
                    ((api.com.adguard.android.management.filtering.a) o0).H7(i1);
                    o0 = api.com.adguard.android.management.filtering.a.b;
                    o0 = ((api.com.adguard.android.management.filtering.a$b) o0).c();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.android.model.filter.FilterGroup.class);
                    o4 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).f;
                    ((api.com.adguard.android.management.filtering.a) o4).ja(o1);
                    block = 6; continue;
                case 8:
                    i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).p;
                    i1 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).n;
                    if (i0 != i1) { block = 15; continue; }
                case 9:
                    o0 = api.com.adguard.android.management.filtering.a.b;
                    o0 = ((api.com.adguard.android.management.filtering.a$b) o0).d();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).l(i1);
                    block = 10; continue;
                case 12:
                    o0 = api.com.adguard.android.management.filtering.a.b;
                    o0 = ((api.com.adguard.android.management.filtering.a$b) o0).e();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 13:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 23; continue; }
                case 14:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).l(i1);
                    block = 13; continue;
                case 15:
                    if (i0 == 0) { block = 19; continue; }
                case 16:
                    o0 = api.com.adguard.android.management.filtering.a.b;
                    o0 = ((api.com.adguard.android.management.filtering.a$b) o0).d();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 17:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 23; continue; }
                case 18:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).l(i1);
                    block = 17; continue;
                case 19:
                    if (i1 == 0) { block = 23; continue; }
                case 20:
                    o0 = api.com.adguard.android.management.filtering.a.b;
                    o0 = ((api.com.adguard.android.management.filtering.a$b) o0).e();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 21:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).l(i1);
                    block = 21; continue;
                case 23:
                    i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).q;
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).f;
                    ((api.com.adguard.android.management.filtering.a) o0).i5(i2);
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).f;
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Security;
                    ((api.com.adguard.android.management.filtering.a) o0).Q4(o1);
                    block = 26; continue;
                case 25:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).f;
                    ((api.com.adguard.android.management.filtering.a) o0).i5(i3);
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).f;
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Security;
                    ((api.com.adguard.android.management.filtering.a) o0).ja(o1);
                case 26:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).m;
                    o1 = api.com.adguard.android.ui.viewmodel.onboarding.a$d.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    if (i0 == i2) { block = 32; continue; }
                case 27:
                    i1 = 2;
                    if (i0 == i1) { block = 31; continue; }
                case 28:
                    i1 = 3;
                    if (i0 == i1) { block = 30; continue; }
                case 29:
                    block = 33; continue;
                case 30:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).f;
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Privacy;
                    ((api.com.adguard.android.management.filtering.a) o0).Q4(o1);
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).f;
                    o1 = api.com.adguard.android.management.filtering.StealthModeLevel.High;
                    ((api.com.adguard.android.management.filtering.a) o0).m6(o1);
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).f;
                    ((api.com.adguard.android.management.filtering.a) o0).ub(i2);
                    block = 33; continue;
                case 31:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).f;
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Privacy;
                    ((api.com.adguard.android.management.filtering.a) o0).Q4(o1);
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).f;
                    o1 = api.com.adguard.android.management.filtering.StealthModeLevel.Standard;
                    ((api.com.adguard.android.management.filtering.a) o0).m6(o1);
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).f;
                    ((api.com.adguard.android.management.filtering.a) o0).ub(i2);
                    block = 33; continue;
                case 32:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).f;
                    ((api.com.adguard.android.management.filtering.a) o0).ub(i3);
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).f;
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Privacy;
                    ((api.com.adguard.android.management.filtering.a) o0).ja(o1);
                case 33:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).m;
                    ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).k(o0);
                    return;
            }
        }
    }

    /** k(Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.viewmodel.onboarding.a$c.None;
                    if (arg1 == o0) { block = 20; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.viewmodel.onboarding.a$c.Standard;
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    block = 20; continue;
                case 3:
                    arg1 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).g;
                    i0 = 1;
                    ((api.y.c) arg1).L6(i0);
                    arg1 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).g;
                    ((api.y.c) arg1).m5(i0);
                    arg1 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).g;
                    arg1 = ((api.y.c) arg1).u3();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.I3.a.class);
                    o2 = ((api.I3.a) o2).g();
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    o2 = api.f7.q.m();
                case 7:
                    api.f7.q.C(o1, o2);
                    block = 4; continue;
                case 8:
                    arg1 = ((api.java.lang.Iterable) o1).iterator();
                case 9:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 17; continue; }
                case 10:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I3.e.class);
                    o2 = ((api.I3.b) o2).d();
                    if (o2 == null) { block = 14; continue; }
                case 11:
                    i2 = ((api.java.util.Collection) o2).isEmpty();
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i2 = 0;
                    o2 = null;
                    block = 15; continue;
                case 14:
                    i2 = i0;
                case 15:
                    i2 = i2 ^ i0;
                    if (i2 == 0) { block = 9; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i1 = 0;
                    o1 = null;
                case 18:
                    o1 = bridge.Runtime.cast(o1, api.I3.e.class);
                    if (o1 == null) { block = 20; continue; }
                case 19:
                    arg1 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).g;
                    ((api.y.c) arg1).Z9(o1);
                case 20:
                    return;
            }
        }
    }

    /** l(I)V */
    public static void l(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).f;
                    oA1 = ((api.com.adguard.android.management.filtering.a) o0).L3(arg1);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).f;
                    i1 = 1;
                    ((api.com.adguard.android.management.filtering.a) o0).Y9(oA1, i1);
                case 2:
                    return;
            }
        }
    }

    /** m()Lg5/l; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).u;
        return o0;
    }

    /** n()Z */
    public static int n(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).c;
        i0 = ((api.a1.a) o0).f();
        return i0;
    }

    /** o()Z */
    public static int o(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).y;
        return i0;
    }

    /** p()Ljava/lang/String; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).z;
        return o0;
    }

    /** q()Z */
    public static int q(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).r;
        return i0;
    }

    /** r()Lg5/l; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).v;
        return o0;
    }

    /** s()Z */
    public static int s(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).x;
        return i0;
    }

    /** t()Z */
    public static int t(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).c;
        i0 = ((api.a1.a) o0).h2();
        return i0;
    }

    /** u()Ljava/lang/String; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).A;
        return o0;
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).d;
        i0 = ((api.j1.c) o0).Y0();
        return i0;
    }

    /** w()Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).w;
        return o0;
    }

    /** x()Z */
    public static int x(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).c;
        i0 = ((api.a1.a) o0).N();
        return i0;
    }

    /** y()Lg5/l; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).t;
        return o0;
    }

    /** z()Lg5/l; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) self).s;
        return o0;
    }
}
