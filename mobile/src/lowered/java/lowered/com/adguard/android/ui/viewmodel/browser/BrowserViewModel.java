package lowered.com.adguard.android.ui.viewmodel.browser;

/** com.adguard.android.ui.viewmodel.browser.BrowserViewModel */
public final class BrowserViewModel {
    /** Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$d; */
    public static Object E;
    /** LC3/a; */
    public static Object F;
    /** LC5/b; */
    public Object A;
    /** LC5/b; */
    public Object B;
    /** Ljava/util/ArrayList; */
    public Object C;
    /** Lm3/H; */
    public Object D;
    /** Landroid/content/Context; */
    public Object b;
    /** La1/a; */
    public Object c;
    /** LO0/a; */
    public Object d;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object e;
    /** LC/d; */
    public Object f;
    /** LK0/a; */
    public Object g;
    /** LI0/d; */
    public Object h;
    /** LT0/g; */
    public Object i;
    /** Lm3/e; */
    public Object j;
    /** Lv2/A; */
    public Object k;
    /** Lm3/N; */
    public Object l;
    /** Lg5/l; */
    public Object m;
    /** Lg5/l; */
    public Object n;
    /** Lg5/l; */
    public Object o;
    /** Lv2/c; */
    public Object p;
    /** LK2/c; */
    public Object q;
    /** Ljava/util/HashMap; */
    public Object r;
    /** LU0/a; */
    public Object s;
    /** LU0/b; */
    public Object t;
    /** LK2/b; */
    public Object u;
    /** Lcom/adguard/corelibs/proxy/ProxyFilter; */
    public Object v;
    /** Ljava/util/ArrayList; */
    public Object w;
    /** Ls1/d; */
    public Object x;
    /** Lm3/L; */
    public Object y;
    /** Lm3/L; */
    public Object z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$d) o0).$init(o1);
        api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.E = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LF5/f;La1/a;LO0/a;Lcom/adguard/android/management/filtering/a;LC/d;LK0/a;LI0/d;LT0/g;Lm3/e;Lv2/A;Lm3/N;Lq4/a;LJ3/t;LX3/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14, Object arg15) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i11 = 0, i14 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        o0 = self;
        o2 = arg1;
        o8 = arg2;
        o1 = arg3;
        o3 = arg4;
        o4 = arg5;
        o5 = arg6;
        o6 = arg7;
        o7 = arg8;
        o9 = arg9;
        o10 = arg10;
        o11 = arg11;
        o12 = arg12;
        o13 = arg13;
        o14 = arg14;
        o15 = arg15;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(o2, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(o8, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(o1, o0);
        o0 = "privateBrowserManager";
        api.kotlin.jvm.internal.p.g(o3, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(o4, o0);
        o0 = "extensionsManager";
        api.kotlin.jvm.internal.p.g(o5, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.g(o6, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.p.g(o7, o0);
        o0 = "protectionManager";
        api.kotlin.jvm.internal.p.g(o9, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(o10, o0);
        o0 = "suggestionProvider";
        api.kotlin.jvm.internal.p.g(o11, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(o12, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.g(o13, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(o14, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.g(o15, o0);
        o0 = self;
        ((api.M5.a) o0).$init(o14);
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).b = o2;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).c = o1;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).d = o3;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).e = o4;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).f = o5;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).g = o6;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).h = o7;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).i = o9;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).j = o10;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).k = o11;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).l = o12;
        o1 = api.g5.l.$allocate();
        ((api.g5.l) o1).$init();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).m = o1;
        o4 = api.g5.l.$allocate();
        ((api.g5.l) o4).$init();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).n = o4;
        o1 = api.g5.l.$allocate();
        ((api.g5.l) o1).$init();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).o = o1;
        o1 = api.v2.c.$allocate();
        ((api.v2.c) o1).$init(o3);
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).p = o1;
        o9 = api.K2.c.$allocate();
        o5 = api.C5.b.$allocate();
        i14 = 0;
        o14 = null;
        i7 = 1;
        ((api.C5.b) o5).$init(o14, i7, o14);
        o1 = o9;
        o6 = arg11;
        i11 = i7;
        o7 = arg12;
        ((api.K2.c) o1).$init(o2, o3, o4, o5, o6, o7);
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).q = o9;
        o1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o1).$init();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).r = o1;
        o1 = api.U0.a.$allocate();
        ((api.U0.a) o1).$init(o8, o13);
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).s = o1;
        o1 = api.U0.b.$allocate();
        ((api.U0.b) o1).$init(o15);
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).t = o1;
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).w = o1;
        o1 = "browser-tabs";
        o1 = ((api.m3.N) o12).b(o1);
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).y = o1;
        o1 = "browser-view-model";
        o1 = ((api.m3.N) o12).b(o1);
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).z = o1;
        o1 = api.C5.b.$allocate();
        ((api.C5.b) o1).$init(o14, i11, o14);
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).A = o1;
        o1 = api.C5.b.$allocate();
        ((api.C5.b) o1).$init(o14, i11, o14);
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).B = o1;
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).C = o1;
        o2 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$a.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$a) o2).$init(o0);
        o3 = api.e4.b.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 1;
        arg1 = arg10;
        arg2 = o3;
        iA3 = i4;
        iA4 = i5;
        iA5 = i6;
        arg6 = o2;
        o2 = ((api.m3.e) arg1).b(arg2, iA3, iA4, iA5, arg6);
        ((api.java.util.ArrayList) o1).add(o2);
        o2 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$b.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$b) o2).$init(o0);
        o3 = api.N0.l.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        arg2 = o3;
        arg6 = o2;
        o2 = ((api.m3.e) arg1).b(arg2, iA3, iA4, iA5, arg6);
        ((api.java.util.ArrayList) o1).add(o2);
        o2 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$c.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$c) o2).$init(o0);
        o3 = api.T0.i.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        arg2 = o3;
        arg6 = o2;
        o2 = ((api.m3.e) arg1).b(arg2, iA3, iA4, iA5, arg6);
        ((api.java.util.ArrayList) o1).add(o2);
        return;
    }

    /** A(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Z */
    public static int A(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).s0();
        return iA0;
    }

    /** B(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)Z */
    public static int B(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).u0(arg2);
        return iA0;
    }

    /** C(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)Z */
    public static int C(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).v0(arg2);
        return iA0;
    }

    /** D(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)Z */
    public static int D(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).w0(arg2);
        return iA0;
    }

    /** E(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;Ljava/lang/String;)V */
    public static void E(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).x0(arg2, arg3);
        return;
    }

    /** E0(LN0/l;)V */
    public static void E0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$u.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$u) o0).$init(self);
        ((api.m3.P) arg1).d(o0);
        return;
    }

    /** F(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V */
    public static void F(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).A0();
        return;
    }

    /** G(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;)V */
    public static void G(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).C0(arg2, arg3);
        return;
    }

    /** G0(Le4/b;)V */
    public static void G0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$w.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$w) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** H(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;LN0/l;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).E0(arg2);
        return;
    }

    /** I(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;LT0/i;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).F0(arg2);
        return;
    }

    /** J(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Le4/b;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).G0(arg2);
        return;
    }

    /** K(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V */
    public static void K(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).J0();
        return;
    }

    /** L(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Le4/b;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).S0(arg2);
        return;
    }

    /** M(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V */
    public static void M(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).W0();
        return;
    }

    /** N(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)V */
    public static void N(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).Z0(arg2);
        return;
    }

    /** O(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;)Ls1/d; */
    public static Object O(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).b1(arg2);
        return arg1;
    }

    /** O0(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;ZILjava/lang/Object;)V */
    public static void O0(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).N0(arg2, arg3);
                    return;
            }
        }
    }

    /** P(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ls1/d;)V */
    public static void P(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).x = arg2;
        return;
    }

    /** c(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V */
    public static void c(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).R();
        return;
    }

    /** d(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).T();
        return;
    }

    /** e(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V */
    public static void e(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).W();
        return;
    }

    /** f(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Z)V */
    public static void f(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).Z(arg2);
        return;
    }

    /** g(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ln0/d;LI0/d$b$a;)Lcom/adguard/corelibs/network/OutboundProxyConfig; */
    public static Object g(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).f0(arg2, arg3);
        return arg1;
    }

    /** h(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V */
    public static void h(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).h0();
        return;
    }

    /** i(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lv2/c; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).p;
        return arg1;
    }

    /** j(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LC5/b; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).A;
        return arg1;
    }

    /** k(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Landroid/content/Context; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).b;
        return arg1;
    }

    /** l(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LU0/a; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).s;
        return arg1;
    }

    /** m(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lcom/adguard/android/management/filtering/a; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).e;
        return arg1;
    }

    /** n(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LK2/c; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).q;
        return arg1;
    }

    /** o()LC3/a; */
    public static Object o() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
        return o0;
    }

    /** p(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Ljava/util/ArrayList; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).w;
        return arg1;
    }

    /** q(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;LK2/b;)Lcom/adguard/corelibs/proxy/ProxyFilter; */
    public static Object q(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).l0(arg2);
        return arg1;
    }

    /** r(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LK2/b; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).m0();
        return arg1;
    }

    /** s(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LU0/b; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).t;
        return arg1;
    }

    /** t(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LO0/a; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).d;
        return arg1;
    }

    /** u(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lcom/adguard/corelibs/proxy/ProxyFilter; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).v;
        return arg1;
    }

    /** v(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Ls1/d; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).x;
        return arg1;
    }

    /** w(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lm3/L; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).y;
        return arg1;
    }

    /** x(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lv2/A; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).k;
        return arg1;
    }

    /** y(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Ljava/util/HashMap; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).r;
        return arg1;
    }

    /** z(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lm3/N; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).l;
        return arg1;
    }

    /** z0(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;ILjava/lang/Object;)V */
    public static void z0(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).y0(arg2);
                    return;
            }
        }
    }

    /** A0()V */
    public static void A0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        long l3 = 0L;
        o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
        o1 = "Request \'navigate to splash screen\' received";
        ((api.C3.a) o0).debug(o1);
        o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).A;
        o2 = api.com.adguard.android.ui.viewmodel.browser.a$a.$allocate();
        l3 = api.java.lang.System.currentTimeMillis();
        ((api.com.adguard.android.ui.viewmodel.browser.a$a) o2).$init(l3);
        ((api.C5.b) o1).e(o2);
        o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).m;
        o2 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).A;
        ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
        o1 = "Request \'navigate to splash screen\' processed";
        ((api.C3.a) o0).debug(o1);
        return;
    }

    /** B0(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;)V */
    public static void B0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null;
        int i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Request \'normalize protection configuration with user rule ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o6 = " for normalizationStrategy ";
                    ((api.java.lang.StringBuilder) o4).append(o6);
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    o7 = "\' received";
                    ((api.java.lang.StringBuilder) o4).append(o7);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.a) o3).debug(o4);
                    o4 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).u;
                    if (o4 != null) { block = 2; continue; }
                case 1:
                    o1 = "Cannot normalize user filter due to protection configuration absence";
                    ((api.C3.a) o3).debug(o1);
                    return;
                case 2:
                    o7 = ((api.K2.b) o4).c();
                    o8 = ((api.com.adguard.android.management.filtering.a$c) o7).a();
                    o9 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$r.e;
                    o8 = api.x3.o.a(o8, o9);
                    if (o8 != null) { block = 4; continue; }
                case 3:
                    o1 = "Cannot normalize user filter due to it\'s absence";
                    ((api.C3.a) o3).debug(o1);
                    return;
                case 4:
                    o9 = ((api.java.util.Map$Entry) o8).getValue();
                    o10 = o9;
                    o10 = bridge.Runtime.cast(o10, api.java.lang.CharSequence.class);
                    o9 = "\n";
                    o11 = new api.java.lang.String[] {(api.java.lang.String) o9};
                    i14 = 6;
                    i15 = 0;
                    o15 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    o9 = api.N8.o.D0(o10, o11, i12, i13, i14, o15);
                    o10 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$f.c;
                    i11 = ((api.java.lang.Enum) arg2).ordinal();
                    i10 = ((int[]) o10)[i11];
                    i11 = 1;
                    if (i10 == i11) { block = 9; continue; }
                case 5:
                    i11 = 2;
                    if (i10 != i11) { block = 8; continue; }
                case 6:
                    o9 = api.f7.q.E0(o9, o1);
                case 7:
                    o10 = o9;
                    block = 10; continue;
                case 8:
                    o1 = api.e7.l.$allocate();
                    ((api.e7.l) o1).$init();
                    throw (Throwable) o1;
                case 9:
                    o9 = api.f7.q.I0(o9, o1);
                    block = 7; continue;
                case 10:
                    i17 = 62;
                    i18 = 0;
                    o18 = null;
                    o11 = "\n";
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    o9 = api.f7.q.u0(o10, o11, o12, o13, i14, o15, o16, i17, o18);
                    o10 = ((api.com.adguard.android.management.filtering.a$c) o7).a();
                    o10 = api.f7.L.w(o10);
                    o8 = ((api.java.util.Map$Entry) o8).getKey();
                    ((api.java.util.Map) o10).put(o8, o9);
                    i12 = ((api.K2.b) o4).a();
                    o8 = api.com.adguard.android.management.filtering.a$c.$allocate();
                    o14 = ((api.com.adguard.android.management.filtering.a$c) o7).c();
                    i15 = ((api.com.adguard.android.management.filtering.a$c) o7).b();
                    i16 = ((api.com.adguard.android.management.filtering.a$c) o7).f();
                    o17 = ((api.com.adguard.android.management.filtering.a$c) o7).e();
                    o18 = ((api.com.adguard.android.management.filtering.a$c) o7).d();
                    o13 = o8;
                    ((api.com.adguard.android.management.filtering.a$c) o13).$init(o14, i15, i16, o17, o18);
                    ((api.com.adguard.android.management.filtering.a$c) o8).g(o10);
                    o7 = api.e7.E.a;
                    o14 = ((api.K2.b) o4).b();
                    o15 = ((api.K2.b) o4).d();
                    o16 = ((api.K2.b) o4).e();
                    o4 = api.K2.b.$allocate();
                    o11 = o4;
                    ((api.K2.b) o11).$init(i12, o13, o14, o15, o16);
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).i1(o4);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(o6);
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    o1 = "\' processed";
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.a) o3).debug(o1);
                    return;
            }
        }
    }

    /** C0(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;)V */
    public static void C0(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).B0(arg1, arg2);
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).g0();
        return;
    }

    /** D0(Ljava/lang/String;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;)V */
    public static void D0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sessionId";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "lifeCycleOwner";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "observer";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = ((api.androidx.lifecycle.LifecycleOwner) arg2).getLifecycle();
                    o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$observeTabConfigurationLiveData$1.$allocate();
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$observeTabConfigurationLiveData$1) o1).$init(arg2, self, arg1);
                    ((api.androidx.lifecycle.Lifecycle) o0).addObserver(o1);
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
                    o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$s.$allocate();
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$s) o1).$init(self, arg1);
                    arg1 = ((api.m3.L) o0).b(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.C5.b.class);
                    arg1 = ((api.C5.b) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.K2.g.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.K2.g) arg1).F();
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$N.$allocate();
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$N) o0).$init(arg3);
                    ((api.androidx.lifecycle.LiveData) arg1).observe(arg2, o0);
                    return;
            }
        }
    }

    /** F0(LT0/i;)V */
    public static void F0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$v.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$v) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** H0()V */
    public static void H0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$x.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$x) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** I0()V */
    public static void I0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$y.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$y) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** J0()V */
    public static void J0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
                    o1 = "Request \'open previous tab or finish\' received";
                    ((api.C3.a) o0).debug(o1);
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).h0();
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).x;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.s1.d) o1).g();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    i2 = 0;
                    o2 = null;
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).x0(o1, o2);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Request \'open previous tab or finish\' processed: opening tab for session ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.a) o0).debug(o1);
                    return;
                case 3:
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).A;
                    o2 = api.com.adguard.android.ui.viewmodel.browser.a$c.a;
                    ((api.C5.b) o1).e(o2);
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).m;
                    o2 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).A;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    o1 = "Request \'open previous tab or finish\' processed: finishing browser";
                    ((api.C3.a) o0).debug(o1);
                    return;
            }
        }
    }

    /** K0()V */
    public static void K0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$z.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$z) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** L0(Ljava/lang/String;)V */
    public static void L0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sessionId";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$A.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$A) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** M0()V */
    public static void M0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$B.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$B) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** N0(Ljava/lang/String;Z)V */
    public static void N0(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "input";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$C.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$C) o1).$init(arg1, self, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** P0()V */
    public static void P0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$D.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$D) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** Q()Z */
    public static int Q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).z;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$g.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$g) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        o0 = ((api.m3.s) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** Q0(Ljava/lang/String;Ljava/lang/String;)V */
    public static void Q0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sessionId";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "input";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$E.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$E) o1).$init(arg1, arg2, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** R()V */
    public static void R(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).D;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.m3.H) o0).cancel();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).D = o0;
                    return;
            }
        }
    }

    /** R0(LK2/b;)V */
    public static void R0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "Name";
        o1 = "Value";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.f7.q.p(o0);
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$F.$allocate();
        o2 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$F) o1).$init(o2);
        o2 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$G.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$G) o2).$init(self, arg1);
        api.U3.f.a(o0, o1, o2);
        return;
    }

    /** S(Ljava/lang/String;)V */
    public static void S(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$h.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$h) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** S0(Le4/b;)V */
    public static void S0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
                    o1 = ((api.e4.b) arg1).a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Event \'storage state changed\' received, key: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.a) o0).info(o1);
                    o1 = ((api.e4.b) arg1).a();
                    i2 = (o1 instanceof api.z1.p ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o1 = bridge.Runtime.cast(o1, api.z1.p.class);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.e4.b) arg1).a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown storage key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.a) o0).warn(arg1);
                    return;
                case 5:
                    arg1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$f.b;
                    i2 = ((api.java.lang.Enum) o1).ordinal();
                    iA1 = ((int[]) arg1)[i2];
                    o2 = "\' key doesn\'t influence the private browser";
                    o3 = "Do nothing, the \'";
                    switch (iA1) {
                        case 1: block = 11; continue;
                        case 2: block = 11; continue;
                        case 3: block = 11; continue;
                        case 4: block = 11; continue;
                        case 5: block = 11; continue;
                        case 6: block = 11; continue;
                        case 7: block = 11; continue;
                        case 8: block = 11; continue;
                        case 9: block = 11; continue;
                        case 10: block = 11; continue;
                        case 11: block = 11; continue;
                        case 12: block = 11; continue;
                        case 13: block = 11; continue;
                        case 14: block = 11; continue;
                        case 15: block = 11; continue;
                        case 16: block = 11; continue;
                        case 17: block = 11; continue;
                        case 18: block = 11; continue;
                        case 19: block = 11; continue;
                        case 20: block = 11; continue;
                        case 21: block = 11; continue;
                        case 22: block = 11; continue;
                        case 23: block = 11; continue;
                        case 24: block = 11; continue;
                        case 25: block = 11; continue;
                        case 26: block = 11; continue;
                        case 27: block = 11; continue;
                        case 28: block = 11; continue;
                        case 29: block = 11; continue;
                        case 30: block = 11; continue;
                        case 31: block = 11; continue;
                        case 32: block = 11; continue;
                        case 33: block = 11; continue;
                        case 34: block = 11; continue;
                        case 35: block = 11; continue;
                        case 36: block = 11; continue;
                        case 37: block = 11; continue;
                        case 38: block = 11; continue;
                        case 39: block = 11; continue;
                        case 40: block = 11; continue;
                        case 41: block = 11; continue;
                        case 42: block = 11; continue;
                        case 43: block = 11; continue;
                        case 44: block = 11; continue;
                        case 45: block = 11; continue;
                        case 46: block = 11; continue;
                        case 47: block = 11; continue;
                        case 48: block = 11; continue;
                        case 49: block = 11; continue;
                        case 50: block = 11; continue;
                        case 51: block = 11; continue;
                        case 52: block = 11; continue;
                        case 53: block = 11; continue;
                        case 54: block = 11; continue;
                        case 55: block = 11; continue;
                        case 56: block = 11; continue;
                        case 57: block = 11; continue;
                        case 58: block = 11; continue;
                        case 59: block = 11; continue;
                        case 60: block = 11; continue;
                        case 61: block = 11; continue;
                        case 62: block = 11; continue;
                        case 63: block = 11; continue;
                        case 64: block = 11; continue;
                        case 65: block = 10; continue;
                        case 66: block = 10; continue;
                        case 67: block = 10; continue;
                        case 68: block = 10; continue;
                        case 69: block = 10; continue;
                        case 70: block = 10; continue;
                        case 71: block = 10; continue;
                        case 72: block = 10; continue;
                        case 73: block = 10; continue;
                        case 74: block = 10; continue;
                        case 75: block = 10; continue;
                        case 76: block = 10; continue;
                        case 77: block = 10; continue;
                        case 78: block = 10; continue;
                        case 79: block = 10; continue;
                        case 80: block = 10; continue;
                        case 81: block = 10; continue;
                        case 82: block = 10; continue;
                        case 83: block = 10; continue;
                        case 84: block = 10; continue;
                        case 85: block = 10; continue;
                        case 86: block = 10; continue;
                        case 87: block = 10; continue;
                        case 88: block = 10; continue;
                        case 89: block = 10; continue;
                        case 90: block = 10; continue;
                        case 91: block = 10; continue;
                        case 92: block = 10; continue;
                        case 93: block = 10; continue;
                        case 94: block = 10; continue;
                        case 95: block = 10; continue;
                        case 96: block = 10; continue;
                        case 97: block = 10; continue;
                        case 98: block = 10; continue;
                        case 99: block = 10; continue;
                        case 100: block = 10; continue;
                        case 101: block = 10; continue;
                        case 102: block = 10; continue;
                        case 103: block = 10; continue;
                        case 104: block = 10; continue;
                        case 105: block = 10; continue;
                        case 106: block = 10; continue;
                        case 107: block = 10; continue;
                        case 108: block = 10; continue;
                        case 109: block = 10; continue;
                        case 110: block = 10; continue;
                        case 111: block = 10; continue;
                        case 112: block = 10; continue;
                        case 113: block = 10; continue;
                        case 114: block = 10; continue;
                        case 115: block = 10; continue;
                        case 116: block = 10; continue;
                        case 117: block = 10; continue;
                        case 118: block = 10; continue;
                        case 119: block = 10; continue;
                        case 120: block = 10; continue;
                        case 121: block = 10; continue;
                        case 122: block = 10; continue;
                        case 123: block = 10; continue;
                        case 124: block = 10; continue;
                        case 125: block = 10; continue;
                        case 126: block = 10; continue;
                        case 127: block = 10; continue;
                        case 128: block = 10; continue;
                        case 129: block = 8; continue;
                        case 130: block = 8; continue;
                        case 131: block = 8; continue;
                        case 132: block = 8; continue;
                        case 133: block = 8; continue;
                        case 134: block = 8; continue;
                        case 135: block = 8; continue;
                        case 136: block = 8; continue;
                        case 137: block = 8; continue;
                        case 138: block = 8; continue;
                        case 139: block = 8; continue;
                        case 140: block = 8; continue;
                        case 141: block = 8; continue;
                        case 142: block = 8; continue;
                        case 143: block = 8; continue;
                        case 144: block = 8; continue;
                        case 145: block = 8; continue;
                        case 146: block = 8; continue;
                        case 147: block = 8; continue;
                        case 148: block = 8; continue;
                        case 149: block = 8; continue;
                        case 150: block = 8; continue;
                        case 151: block = 8; continue;
                        case 152: block = 8; continue;
                        case 153: block = 8; continue;
                        case 154: block = 8; continue;
                        case 155: block = 8; continue;
                        case 156: block = 8; continue;
                        case 157: block = 8; continue;
                        case 158: block = 8; continue;
                        case 159: block = 8; continue;
                        case 160: block = 8; continue;
                        case 161: block = 8; continue;
                        case 162: block = 8; continue;
                        case 163: block = 8; continue;
                        case 164: block = 8; continue;
                        case 165: block = 8; continue;
                        case 166: block = 8; continue;
                        case 167: block = 8; continue;
                        case 168: block = 8; continue;
                        case 169: block = 8; continue;
                        case 170: block = 8; continue;
                        case 171: block = 8; continue;
                        case 172: block = 8; continue;
                        case 173: block = 8; continue;
                        case 174: block = 8; continue;
                        case 175: block = 8; continue;
                        case 176: block = 8; continue;
                        case 177: block = 8; continue;
                        case 178: block = 7; continue;
                        case 179: block = 7; continue;
                        case 180: block = 7; continue;
                        case 181: block = 7; continue;
                        case 182: block = 7; continue;
                        case 183: block = 7; continue;
                        case 184: block = 7; continue;
                        case 185: block = 7; continue;
                        case 186: block = 7; continue;
                        case 187: block = 7; continue;
                        case 188: block = 7; continue;
                        case 189: block = 7; continue;
                        case 190: block = 7; continue;
                        case 191: block = 7; continue;
                        case 192: block = 7; continue;
                        case 193: block = 7; continue;
                        case 194: block = 7; continue;
                        case 195: block = 7; continue;
                        case 196: block = 7; continue;
                        case 197: block = 7; continue;
                        case 198: block = 7; continue;
                        case 199: block = 7; continue;
                        case 200: block = 7; continue;
                        case 201: block = 7; continue;
                        case 202: block = 7; continue;
                        case 203: block = 7; continue;
                        case 204: block = 7; continue;
                        case 205: block = 7; continue;
                        case 206: block = 7; continue;
                        case 207: block = 7; continue;
                        case 208: block = 7; continue;
                        case 209: block = 7; continue;
                        case 210: block = 7; continue;
                        case 211: block = 7; continue;
                        case 212: block = 7; continue;
                        case 213: block = 7; continue;
                        case 214: block = 7; continue;
                        case 215: block = 7; continue;
                        case 216: block = 7; continue;
                        case 217: block = 7; continue;
                        case 218: block = 7; continue;
                        case 219: block = 7; continue;
                        case 220: block = 7; continue;
                        case 221: block = 7; continue;
                        case 222: block = 7; continue;
                        case 223: block = 7; continue;
                        case 224: block = 7; continue;
                        case 225: block = 7; continue;
                        case 226: block = 7; continue;
                    }
                case 6:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 7:
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).T();
                    block = 12; continue;
                case 8:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                case 9:
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    ((api.java.lang.StringBuilder) arg1).append$2(o1);
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.C3.a) o0).info(arg1);
                    block = 12; continue;
                case 10:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    block = 9; continue;
                case 11:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    block = 9; continue;
                case 12:
                    return;
            }
        }
    }

    /** T()V */
    public static void T(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).i;
                    o0 = ((api.T0.g) o0).r0();
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).d0(o0);
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).u;
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).i1(o0);
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).e0(o0);
                    o2 = ((api.K2.b) o0).e();
                    o0 = ((api.K2.b) o0).d();
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).f0(o2, o0);
                    o2 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).r;
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.K2.g.class);
                    ((api.K2.g) o3).N(o1, o0);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** T0()V */
    public static void T0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$H.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$H) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** U()V */
    public static void U(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$i.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$i) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** U0(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lv2/l;)V */
    public static void U0(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = "sessionId";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "input";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o7 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I.$allocate();
        o1 = o7;
        o2 = self;
        o3 = arg1;
        o4 = arg2;
        o5 = arg3;
        o6 = arg4;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I) o1).$init(o2, o3, o4, o5, o6);
        ((api.m3.P) o0).d(o7);
        return;
    }

    /** V()V */
    public static void V(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$j.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$j) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** V0()V */
    public static void V0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$J.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$J) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** W()V */
    public static void W(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).d;
        ((api.O0.a) o0).Z7();
        return;
    }

    /** W0()V */
    public static void W0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
                    o1 = "Request \'provide opened tabs\' received";
                    ((api.C3.a) o0).debug(o1);
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).B;
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).w;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.s1.d.class);
                    i4 = ((api.s1.d) o4).f();
                    i4 = i4 ^ 1;
                    if (i4 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 4:
                    ((api.C5.b) o0).e(o2);
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).o;
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).B;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
                    o1 = "Request \'provide opened tabs\' processed";
                    ((api.C3.a) o0).debug(o1);
                    return;
            }
        }
    }

    /** X(Ljava/lang/String;)V */
    public static void X(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sessionId";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$k.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$k) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** X0(Ljava/lang/String;Ljava/lang/String;)V */
    public static void X0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$K.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$K) o1).$init(arg1, self, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** Y()V */
    public static void Y(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$l.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$l) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** Y0(Ljava/lang/String;)V */
    public static void Y0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sessionId";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$L.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$L) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** Z(Z)V */
    public static void Z(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = "close all tabs, clear sensitive data and open home screen";
                    block = 3; continue;
                case 2:
                    o0 = "close all tabs and open home screen";
                case 3:
                    o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Request \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o4 = "\' received";
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.a) o1).debug(o2);
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).w;
                    o2 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o1, i4);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.s1.d.class);
                    o4 = ((api.s1.d) o4).g();
                    ((api.java.util.Collection) o2).add(o4);
                    block = 4; continue;
                case 6:
                    o1 = ((api.java.lang.Iterable) o2).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).Z0(o2);
                    block = 7; continue;
                case 9:
                    if (arg1 == 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).d;
                    ((api.O0.a) o1).Z8();
                case 11:
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).A;
                    o2 = api.com.adguard.android.ui.viewmodel.browser.a$b.$allocate();
                    ((api.com.adguard.android.ui.viewmodel.browser.a$b) o2).$init(arg1);
                    ((api.C5.b) o1).e(o2);
                    oA1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).m;
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).A;
                    ((api.androidx.lifecycle.MutableLiveData) oA1).postValue(o1);
                    oA1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "\' processed";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.a) oA1).debug(o0);
                    return;
            }
        }
    }

    /** Z0(Ljava/lang/String;)V */
    public static void Z0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
                    o1 = "Request \'remove tab and cancel session\' received";
                    ((api.C3.a) o0).debug(o1);
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).r;
                    o1 = ((api.java.util.HashMap) o1).remove(arg1);
                    o1 = bridge.Runtime.cast(o1, api.K2.g.class);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.K2.g) o1).E();
                    o1 = api.e7.E.a;
                    block = 3; continue;
                case 2:
                    o1 = o2;
                case 3:
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Failed to remove assistant for session ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.a) o0).warn(o1);
                case 5:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).w;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.s1.d.class);
                    o3 = ((api.s1.d) o3).g();
                    i3 = api.kotlin.jvm.internal.p.b(o3, arg1);
                    if (i3 == 0) { block = 6; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o1 = o2;
                case 10:
                    o1 = bridge.Runtime.cast(o1, api.s1.d.class);
                    if (o1 == null) { block = 18; continue; }
                case 11:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).w;
                    ((api.java.util.ArrayList) o0).remove(o1);
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).x;
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    o0 = ((api.s1.d) o0).g();
                    block = 14; continue;
                case 13:
                    o0 = o2;
                case 14:
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (iA1 == 0) { block = 19; continue; }
                case 15:
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).x = o2;
                    arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).w;
                    arg1 = api.f7.q.y0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.s1.d.class);
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).x = arg1;
                    if (arg1 == null) { block = 19; continue; }
                case 16:
                    arg1 = ((api.s1.d) arg1).g();
                    if (arg1 == null) { block = 19; continue; }
                case 17:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).p;
                    ((api.v2.c) o0).k(arg1);
                    block = 19; continue;
                case 18:
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to remove tab for session ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.a) o0).warn(arg1);
                case 19:
                    arg1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
                    o0 = "Request \'remove tab and cancel session\' processed";
                    ((api.C3.a) arg1).debug(o0);
                    return;
            }
        }
    }

    /** a0(J)V */
    public static void a0(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        long l0 = 0L, l2 = 0L;
        l0 = api.java.lang.System.currentTimeMillis();
        l0 = l0 - arg1;
        arg1 = 1750L;
        arg1 = arg1 - l0;
        l2 = 0L;
        arg1 = api.z7.l.d(arg1, l2);
        o2 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "Closing splash screen: elapsed=";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append(l0);
        o0 = "ms, remainingDelay=";
        ((api.java.lang.StringBuilder) o3).append(o0);
        ((api.java.lang.StringBuilder) o3).append(arg1);
        o0 = "ms";
        ((api.java.lang.StringBuilder) o3).append(o0);
        o0 = ((api.java.lang.StringBuilder) o3).$toString();
        ((api.C3.a) o2).debug(o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$m.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$m) o1).$init(self);
        ((api.m3.P) o0).a(arg1, o1);
        return;
    }

    /** a1(Ljava/lang/String;)V */
    public static void a1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sessionId";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$M.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$M) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** b0(Ljava/lang/String;Z)V */
    public static void b0(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sessionId";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$n.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$n) o1).$init(arg1, arg2, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** b1(Ljava/lang/String;)Ls1/d; */
    public static Object b1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).R();
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).w;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.s1.d.class);
                    o4 = ((api.s1.d) o3).g();
                    i4 = api.kotlin.jvm.internal.p.b(o4, arg1);
                    if (i4 == 0) { block = 1; continue; }
                case 3:
                    i3 = ((api.s1.d) o3).f();
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = o2;
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.s1.d.class);
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Pending delete tab for session ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " not found";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.a) o0).warn(arg1);
                    return o2;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    ((api.s1.d) o1).n(iA1);
                    return o1;
            }
        }
    }

    /** c0(Ljava/lang/String;)V */
    public static void c0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sessionId";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$o.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$o) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** c1()V */
    public static void c1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l2 = 0L;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).R();
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).l;
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$O.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$O) o1).$init(self);
        l2 = 5000L;
        o0 = ((api.m3.P) o0).a(l2, o1);
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).D = o0;
        return;
    }

    /** d0(Ln0/d;)LK2/b; */
    public static Object d0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i5 = 0;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).g;
        o0 = ((api.K0.a) o0).cb();
        i2 = api.M0.a.a(o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).e;
        o3 = ((api.com.adguard.android.management.filtering.a) o0).a9(i2);
        o0 = api.K2.b.$allocate();
        o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).f;
        o4 = ((api.C.d) o1).b(i2);
        o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).h;
        i5 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).r0(arg1);
        o1 = ((api.I0.d) o1).b(i5);
        o5 = ((api.I0.d$b) o1).a();
        o1 = o0;
        o6 = arg1;
        ((api.K2.b) o1).$init(i2, o3, o4, o5, o6);
        return o0;
    }

    /** d1(Ljava/lang/String;)V */
    public static void d1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$P.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$P) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** e0(LK2/b;)Lcom/adguard/corelibs/proxy/ProxyFilter; */
    public static Object e0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
        o1 = "Request \'create and set ProxyFilter\' received";
        ((api.C3.a) o0).debug(o1);
        o1 = api.com.adguard.corelibs.proxy.ProxyFilter.$allocate();
        o2 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).s;
        o3 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).b;
        o4 = ((api.K2.b) arg1).c();
        arg1 = ((api.K2.b) arg1).b();
        arg1 = ((api.U0.a) o2).h(o3, o4, arg1);
        ((api.com.adguard.corelibs.proxy.ProxyFilter) o1).$init(arg1);
        arg1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) arg1).$init();
        o2 = "Request \'create and set ProxyFilter\' processed, returning new ProxyFilter ";
        ((api.java.lang.StringBuilder) arg1).append(o2);
        ((api.java.lang.StringBuilder) arg1).append$2(o1);
        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
        ((api.C3.a) o0).debug(arg1);
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).j1(o1);
        return o1;
    }

    /** e1()V */
    public static void e1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$Q.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$Q) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** f0(Ln0/d;LI0/d$b$a;)Lcom/adguard/corelibs/network/OutboundProxyConfig; */
    public static Object f0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).r0(arg1);
                    i2 = 1;
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    arg2 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).t;
                    i1 = ((api.n0.d) arg1).c();
                    o2 = ((api.n0.d) arg1).d();
                    arg1 = ((api.n0.d) arg1).b();
                    arg1 = ((api.U0.b) arg2).c(i1, o2, arg1);
                    block = 6; continue;
                case 3:
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.I0.d$b$a) arg2).a();
                    block = 6; continue;
                case 5:
                    arg1 = o0;
                case 6:
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    o0 = api.I0.a.a(arg1);
                case 8:
                    return o0;
            }
        }
    }

    /** f1()V */
    public static void f1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$R.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$R) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** g0()V */
    public static void g0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).e;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).d();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).e;
                    i1 = 1;
                    ((api.com.adguard.android.management.filtering.a) o0).j2(i1);
                    return;
            }
        }
    }

    /** g1(Ljava/lang/String;)V */
    public static void g1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$S.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$S) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** h0()V */
    public static void h0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).R();
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).w;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.s1.d.class);
                    i3 = ((api.s1.d) o3).f();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.s1.d.class);
                    o2 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
                    o3 = ((api.s1.d) o1).g();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Finalizing pending delete tab for session ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.a) o2).debug(o3);
                    o2 = ((api.s1.d) o1).g();
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).Z0(o2);
                    o2 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).A;
                    o3 = api.com.adguard.android.ui.viewmodel.browser.a$l.$allocate();
                    o1 = ((api.s1.d) o1).g();
                    ((api.com.adguard.android.ui.viewmodel.browser.a$l) o3).$init(o1);
                    ((api.C5.b) o2).e(o3);
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).m;
                    o2 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).A;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** h1(Ljava/lang/String;Landroid/webkit/WebView;Z)V */
    public static void h1(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sessionId";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "webView";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$T.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$T) o1).$init(self, arg1, arg2, arg3);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** i0()Lg5/l; */
    public static Object i0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).m;
        return o0;
    }

    /** i1(LK2/b;)V */
    public static void i1(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).u = arg1;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).R0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** j0()Lg5/l; */
    public static Object j0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).n;
        return o0;
    }

    /** j1(Lcom/adguard/corelibs/proxy/ProxyFilter;)V */
    public static void j1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).v;
                    i0 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).v;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Setting new ProxyFilter: [old=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ", new=";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    o1 = "]";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.a) o0).debug(o1);
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).v;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    api.x3.f.a(o1);
                case 4:
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).v = arg1;
                    arg1 = "New ProxyFilter has been set";
                    ((api.C3.a) o0).debug(arg1);
                    return;
            }
        }
    }

    /** k0()Lg5/l; */
    public static Object k0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).o;
        return o0;
    }

    /** k1(Ljava/lang/String;Ljava/lang/String;)V */
    public static void k1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$U.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$U) o1).$init(arg1, self, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** l0(LK2/b;)Lcom/adguard/corelibs/proxy/ProxyFilter; */
    public static Object l0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
                    o1 = "Request \'get or create and set ProxyFilter\' received";
                    ((api.C3.a) o0).debug(o1);
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).v;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o2 = "Request \'get or create and set ProxyFilter\' processed, returning previously created ProxyFilter ";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    ((api.java.lang.StringBuilder) arg1).append$2(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.C3.a) o0).debug(arg1);
                    return o1;
                case 2:
                    arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).e0(arg1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Request \'get or create and set ProxyFilter\' processed, returning new ProxyFilter ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.a) o0).debug(o1);
                    return arg1;
            }
        }
    }

    /** l1(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lv2/l;)V */
    public static void l1(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sessionId";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$V.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$V) o1).$init(self, arg1, arg2, arg3);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** m0()LK2/b; */
    public static Object m0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
                    o1 = "Request \'get or create protection configuration\' received";
                    ((api.C3.a) o0).debug(o1);
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).u;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = "Request \'get or create protection configuration\' processed, returning previously created protection configuration";
                    ((api.C3.a) o0).debug(o2);
                    return o1;
                case 2:
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).i;
                    o1 = ((api.T0.g) o1).r0();
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).d0(o1);
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).i1(o1);
                    o2 = "Request \'get or create protection configuration\' processed, returning new protection configuration";
                    ((api.C3.a) o0).debug(o2);
                    return o1;
            }
        }
    }

    /** m1()V */
    public static void m1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$W.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$W) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** n0(Ljava/lang/String;)Ls1/d; */
    public static Object n0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sessionId";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).w;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.s1.d.class);
                    o2 = ((api.s1.d) o2).g();
                    i2 = api.kotlin.jvm.internal.p.b(o2, arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.s1.d.class);
                    return o1;
            }
        }
    }

    /** n1(Ljava/lang/String;)V */
    public static void n1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sessionId";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$X.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$X) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** o0()I */
    public static int o0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).w;
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.s1.d.class);
                    i1 = ((api.s1.d) o1).f();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i2 = i2 + 1;
                    if (i2 >= 0) { block = 4; continue; }
                case 7:
                    api.f7.q.v();
                    block = 4; continue;
                case 8:
                    return i2;
            }
        }
    }

    /** o1(Ljava/lang/String;)V */
    public static void o1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sessionId";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$Y.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$Y) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.M5.c) self).$parent$onCleared();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).R();
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).j;
        o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).C;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$t.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$t) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** p0()Lcom/adguard/android/storage/Theme; */
    public static Object p0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).c;
        o0 = ((api.a1.a) o0).e();
        return o0;
    }

    /** q0()V */
    public static void q0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).z;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$p.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$p) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** r0(Ln0/d;)Z */
    public static int r0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.n0.d) arg1).a();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.n0.d) arg1).e();
                    o0 = api.com.adguard.kit.integration.WorkState.CollectiveWork;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** s0()Z */
    public static int s0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).c;
                    o0 = ((api.a1.a) o0).e();
                    o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$f.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 8; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 4;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = api.e7.l.$allocate();
                    ((api.e7.l) o0).$init();
                    throw (Throwable) o0;
                case 6:
                    o0 = api.g5.t.a;
                    i1 = ((api.g5.t) o0).a();
                    block = 8; continue;
                case 7:
                    i1 = 0;
                    o1 = null;
                case 8:
                    return i1;
            }
        }
    }

    /** t0(Ljava/lang/String;Ljava/lang/String;)V */
    public static void t0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sessionId";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "input";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).y;
        o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$q.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$q) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** u0(Ljava/lang/String;)Z */
    public static int u0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).h0();
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).w;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.s1.d.class);
                    o3 = ((api.s1.d) o3).g();
                    i3 = api.kotlin.jvm.internal.p.b(o3, arg1);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.s1.d.class);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Tab for session ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " not found";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.a) o0).warn(arg1);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 7:
                    i0 = 1;
                    ((api.s1.d) o1).n(i0);
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).x;
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o1 = ((api.s1.d) o1).g();
                    block = 10; continue;
                case 9:
                    o1 = o2;
                case 10:
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 == 0) { block = 18; continue; }
                case 11:
                    arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).w;
                    i1 = ((api.java.util.List) arg1).size();
                    arg1 = ((api.java.util.List) arg1).listIterator(i1);
                case 12:
                    i1 = ((api.java.util.ListIterator) arg1).hasPrevious();
                    if (i1 == 0) { block = 15; continue; }
                case 13:
                    o1 = ((api.java.util.ListIterator) arg1).previous();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.s1.d.class);
                    i3 = ((api.s1.d) o3).f();
                    i3 = i3 ^ i0;
                    if (i3 == 0) { block = 12; continue; }
                case 14:
                    o2 = o1;
                case 15:
                    o2 = bridge.Runtime.cast(o2, api.s1.d.class);
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).x = o2;
                    if (o2 == null) { block = 18; continue; }
                case 16:
                    arg1 = ((api.s1.d) o2).g();
                    if (arg1 == null) { block = 18; continue; }
                case 17:
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).p;
                    ((api.v2.c) o1).k(arg1);
                case 18:
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).c1();
                    return i0;
            }
        }
    }

    /** v0(Ljava/lang/String;)Z */
    public static int v0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).u0(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).A;
                    o1 = api.com.adguard.android.ui.viewmodel.browser.a$e.$allocate();
                    ((api.com.adguard.android.ui.viewmodel.browser.a$e) o1).$init(arg1);
                    ((api.C5.b) o0).e(o1);
                    arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).m;
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).A;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** w0(Ljava/lang/String;)Z */
    public static int w0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).u0(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).A;
                    o1 = api.com.adguard.android.ui.viewmodel.browser.a$f.$allocate();
                    ((api.com.adguard.android.ui.viewmodel.browser.a$f) o1).$init(arg1);
                    ((api.C5.b) o0).e(o1);
                    arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).m;
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).A;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).W0();
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** x0(Ljava/lang/String;Ljava/lang/String;)V */
    public static void x0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Request \'navigate to existing tab for session ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o3 = " and finish tab for session ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    o4 = "\' received";
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.a) o0).debug(o1);
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).w;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o4 = o1;
                    o4 = bridge.Runtime.cast(o4, api.s1.d.class);
                    o4 = ((api.s1.d) o4).g();
                    i4 = api.kotlin.jvm.internal.p.b(o4, arg1);
                    if (i4 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.s1.d.class);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    arg2 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot find a tab with id ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.a) arg2).debug(arg1);
                    return;
                case 7:
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).x = o1;
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).p;
                    o1 = ((api.s1.d) o1).g();
                    ((api.v2.c) o0).k(o1);
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).A;
                    o1 = api.com.adguard.android.ui.viewmodel.browser.a$h.$allocate();
                    ((api.com.adguard.android.ui.viewmodel.browser.a$h) o1).$init(arg1, arg2);
                    ((api.C5.b) o0).e(o1);
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).m;
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).A;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg1 = "\' processed";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.a) o0).debug(arg1);
                    return;
            }
        }
    }

    /** y0(Ljava/lang/String;)V */
    public static void y0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.F;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Request \'navigate to home screen and finish tab for session ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        o3 = "\' received";
        ((api.java.lang.StringBuilder) o1).append(o3);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.a) o0).debug(o1);
        o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).A;
        o3 = api.com.adguard.android.ui.viewmodel.browser.a$i.$allocate();
        ((api.com.adguard.android.ui.viewmodel.browser.a$i) o3).$init(arg1);
        ((api.C5.b) o1).e(o3);
        o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).m;
        o3 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) self).A;
        ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o3);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = "\' processed";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.a) o0).debug(arg1);
        return;
    }
}
