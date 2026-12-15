package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) */
public final class SecurityCertificateFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$b; */
    public static Object u;
    /** LC3/a; */
    public static Object v;
    /** Ljava/util/List; */
    public static Object w;
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object links;
    /** Le7/g; */
    public Object magiskHelper;
    /** Le7/g; */
    public Object threading;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** Lb5/a; */
    public Object httpsFilteringDisabledSnack;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recyclerView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object preloader;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$b) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.u = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.v = o0;
        o0 = "me.weishu.kernelsu";
        o1 = "com.rifsxd.ksunext";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.f7.q.p(o0);
        api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.w = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c0.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c0) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d0.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d0) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e0.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e0) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.S2.SecurityCertificateViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f0.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f0) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g0.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g0) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).m = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$Z.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$Z) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).links = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a0.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a0) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).magiskHelper = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$b0.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$b0) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).threading = o0;
        return;
    }

    /** B(LL4/b;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.X0(arg1, arg2);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LS2/i$d$a$a;)Ljava/util/List; */
    public static Object C(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).p0(arg2);
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LS2/i$d$a$b;)Ljava/util/List; */
    public static Object D(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).q0(arg2);
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LS2/i$d$b$a;)Ljava/util/List; */
    public static Object E(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).r0(arg2);
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LS2/i$d$b$b;)Ljava/util/List; */
    public static Object F(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).s0(arg2);
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LS2/i$d$b$c;)Ljava/util/List; */
    public static Object G(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).t0(arg2);
        return arg1;
    }

    /** G0()LD1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).links;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.Links.class);
        return o0;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LS2/i$d$b$d;)Ljava/util/List; */
    public static Object H(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).u0(arg2);
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LS2/i$d$b$e;)Ljava/util/List; */
    public static Object I(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).v0(arg2);
        return arg1;
    }

    /** I0()Lm3/N; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).threading;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
        return o0;
    }

    /** J(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LS2/i$d$b$f;)Ljava/util/List; */
    public static Object J(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).w0(arg2);
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LS2/i$d$b$g;)Ljava/util/List; */
    public static Object K(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).x0(arg2);
        return arg1;
    }

    /** L(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LS2/i$d$b$h;)Ljava/util/List; */
    public static Object L(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).y0(arg2);
        return arg1;
    }

    /** M(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LS2/i$d$b$i;)Ljava/util/List; */
    public static Object M(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).z0(arg2);
        return arg1;
    }

    /** N(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LS2/i$d$b$j;)Ljava/util/List; */
    public static Object N(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).A0(arg2);
        return arg1;
    }

    /** O(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LS2/i$d$b$k;)Ljava/util/List; */
    public static Object O(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).B0(arg2);
        return arg1;
    }

    /** P(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LS2/i$d$b$l;)Ljava/util/List; */
    public static Object P(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).C0(arg2);
        return arg1;
    }

    /** Q(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LS2/i$d$b$m;)Ljava/util/List; */
    public static Object Q(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).D0(arg2);
        return arg1;
    }

    /** R(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;)V */
    public static void R(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).F0();
        return;
    }

    /** S()LC3/a; */
    public static Object S() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.v;
        return o0;
    }

    /** T(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;)LD1/h; */
    public static Object T(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).getLinks();
        return arg1;
    }

    /** U(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object U(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).preloader;
        return arg1;
    }

    /** V(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;)LN4/Q; */
    public static Object V(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** W(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object W(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).recyclerView;
        return arg1;
    }

    /** X(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;)Lm3/N; */
    public static Object X(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).getThreading();
        return arg1;
    }

    /** X0(LL4/b;Landroid/view/View;)V */
    public static void X0(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** Y(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;)LS2/i; */
    public static Object Y(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).getVm();
        return arg1;
    }

    /** Y0(LC5/b;)LN4/Q; */
    public static Object Y0(Object self, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).recyclerView;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 2:
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S) o2).$init(configurationHolder, self);
                    iA1 = 2;
                    configurationHolder = api.N4.LinearRecyclerPackager$K.d(o0, o1, o2, iA1, o1);
                    return configurationHolder;
            }
        }
    }

    /** Z(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;)V */
    public static void Z(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).K0();
        return;
    }

    /** a0(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;)V */
    public static void a0(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).L0();
        return;
    }

    /** b0(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;)V */
    public static void b0(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.BackButtonFragment) arg1).y();
        return;
    }

    /** c0(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LI5/b$b$a;Landroid/view/View;)V */
    public static void c0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).P0(arg2, arg3);
        return;
    }

    /** d0(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LI5/b$b$a;)I */
    public static int d0(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).Q0(arg2);
        return iA0;
    }

    /** e0(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;)V */
    public static void e0(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).R0();
        return;
    }

    /** f0(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;)V */
    public static void f0(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).S0();
        return;
    }

    /** g0(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LJ/q;Ly4/p;ILt7/a;Lt7/a;)V */
    public static void g0(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).U0(arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** h0(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LI5/b$b$a;)I */
    public static int h0(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).V0(arg2);
        return iA0;
    }

    /** i0(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LN4/Q;)V */
    public static void i0(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** j0(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;Landroid/view/View;LS2/i$d;)V */
    public static void j0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).W0(arg2, arg3);
        return;
    }

    /** k0(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LC5/b;)LN4/Q; */
    public static Object k0(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).Y0(arg2);
        return arg1;
    }

    /** l0(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;IIZLy4/p;)V */
    public static void l0(Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).Z0(arg2, arg3, arg4, arg5);
        return;
    }

    /** m0(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;Landroid/view/View;LS2/i$d;)V */
    public static void m0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).a1(arg2, arg3);
        return;
    }

    /** n0(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LS2/i$d;Landroid/view/View;)V */
    public static void n0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).d1(arg2, arg3);
        return;
    }

    /** o0(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;I)V */
    public static void o0(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) arg1).h1(arg2);
        return;
    }

    /** A0(LS2/i$d$b$j;)Ljava/util/List; */
    public static Object A0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    i1 = api.e.l.ll;
                    o0 = ((api.android.content.Context) o0).getString(i1);
                    o1 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i4 = api.e.l.ul;
                    i5 = api.e.l.nl;
                    i7 = 0;
                    o7 = null;
                    o2 = o1;
                    o3 = self;
                    o6 = o0;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o2).$init(o3, i4, i5, o6, i7);
                    i2 = api.e.l.cl;
                    i3 = api.e.l.Vk;
                    arg1 = ((api.S2.SecurityCertificateViewModel$d$b) arg1).g();
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).E0(i2, i3, arg1);
                    o8 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i4 = api.e.l.tl;
                    i5 = api.e.l.ml;
                    o2 = o8;
                    o3 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o2).$init(o3, i4, i5, o6, i7);
                    i0 = 3;
                    o0 = new api.N4.RecyclerEntities$S[i0];
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o0)[i2] = o1;
                    i1 = 1;
                    ((Object[]) o0)[i1] = arg1;
                    iA1 = 2;
                    ((Object[]) o0)[iA1] = o8;
                    arg1 = api.f7.q.p(o0);
                    return arg1;
            }
        }
    }

    /** B0(LS2/i$d$b$k;)Ljava/util/List; */
    public static Object B0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i9 = 0, i10 = 0, i12 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    i1 = api.e.l.ll;
                    o6 = ((api.android.content.Context) o0).getString(i1);
                    o1 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o1);
                    i2 = api.e.l.jl;
                    o11 = ((api.android.content.Context) o0).getString(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o11, o1);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i4 = api.e.l.ul;
                    i5 = api.e.l.nl;
                    i7 = 0;
                    o7 = null;
                    o2 = o0;
                    o3 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o2).$init(o3, i4, i5, o6, i7);
                    i1 = api.e.l.cl;
                    i2 = api.e.l.Vk;
                    arg1 = ((api.S2.SecurityCertificateViewModel$d$b) arg1).g();
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).E0(i1, i2, arg1);
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i9 = api.e.l.tl;
                    i10 = api.e.l.ql;
                    i12 = 0;
                    o12 = null;
                    o7 = o1;
                    o8 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o7).$init(o8, i9, i10, o11, i12);
                    i2 = 3;
                    o2 = new api.N4.RecyclerEntities$S[i2];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o2)[i3] = o0;
                    i0 = 1;
                    ((Object[]) o2)[i0] = arg1;
                    iA1 = 2;
                    ((Object[]) o2)[iA1] = o1;
                    arg1 = api.f7.q.p(o2);
                    return arg1;
            }
        }
    }

    /** C0(LS2/i$d$b$l;)Ljava/util/List; */
    public static Object C0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    i8 = 2;
                    i9 = 0;
                    o9 = null;
                    i10 = 3;
                    i11 = 1;
                    o6 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o6 != null) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                    return o0;
                case 2:
                    o0 = api.b2.DateUtils.a;
                    i1 = api.e.l.Ik;
                    o2 = ((api.S2.SecurityCertificateViewModel$d$b$l) arg1).j();
                    o12 = ((api.b2.DateUtils) o0).b(o7, i1, o2);
                    i1 = api.e.l.Ik;
                    o2 = ((api.S2.SecurityCertificateViewModel$d$b$l) arg1).l();
                    o0 = ((api.b2.DateUtils) o0).b(o7, i1, o2);
                    i1 = api.e.l.Hk;
                    o13 = ((api.android.content.Context) o6).getString(i1);
                    o1 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o13, o1);
                    o14 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i2 = api.e.l.ul;
                    i3 = api.e.l.nl;
                    i1 = ((api.S2.SecurityCertificateViewModel$d$b$l) arg1).k();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o4 = o0;
                    block = 5; continue;
                case 4:
                    o4 = o13;
                case 5:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$l) arg1).k();
                    i5 = i0 ^ 1;
                    o0 = o14;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o0).$init(o1, i2, i3, o4, i5);
                    o15 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i2 = api.e.l.tl;
                    i3 = api.e.l.ol;
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$l) arg1).i();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o4 = o12;
                    block = 8; continue;
                case 7:
                    o4 = o13;
                case 8:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$l) arg1).i();
                    i5 = i0 ^ 1;
                    o0 = o15;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o0).$init(o1, i2, i3, o4, i5);
                    i0 = api.e.l.Tk;
                    o1 = ((api.S2.SecurityCertificateViewModel$d$b) arg1).g();
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) o7).T0(o1);
                    block = 11; continue;
                case 10:
                    i1 = api.e.l.Qk;
                case 11:
                    o2 = ((api.S2.SecurityCertificateViewModel$d$b) arg1).g();
                    o12 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) o7).E0(i0, i1, o2);
                    o13 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d.$allocate();
                    i2 = api.e.l.Pk;
                    i3 = api.e.l.Uk;
                    i4 = api.e.l.Ok;
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$v.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$v) o5).$init(o6);
                    o0 = api.e7.Tuples$n.$allocate();
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$w.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$w) o1).$init(o7);
                    o6 = "reinstall-intermediate-ca";
                    ((api.e7.Tuples$n) o0).$init(o6, o1);
                    o6 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o0};
                    o0 = o13;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d) o0).$init(o1, i2, i3, i4, o5, o6);
                    o6 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e.$allocate();
                    i2 = api.e.l.Tk;
                    i3 = api.e.l.Qk;
                    i4 = api.e.l.Jk;
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$B.$allocate();
                    o1 = arg1;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$B) o5).$init(o7, o1);
                    o0 = o6;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) o0).$init(o1, i2, i3, i4, o5);
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$l) arg1).k();
                    if (i0 == 0) { block = 14; continue; }
                case 12:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$l) arg1).i();
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = new api.N4.RecyclerEntities$S[i10];
                    ((Object[]) o0)[i9] = o14;
                    ((Object[]) o0)[i11] = o12;
                    ((Object[]) o0)[i8] = o15;
                    o0 = api.f7.q.p(o0);
                    block = 21; continue;
                case 14:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$l) arg1).k();
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$l) arg1).i();
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    o0 = new api.N4.RecyclerEntities$S[i10];
                    ((Object[]) o0)[i9] = o14;
                    ((Object[]) o0)[i11] = o6;
                    ((Object[]) o0)[i8] = o15;
                    o0 = api.f7.q.p(o0);
                    block = 21; continue;
                case 17:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$l) arg1).k();
                    if (i0 != 0) { block = 20; continue; }
                case 18:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$l) arg1).i();
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = new api.N4.RecyclerEntities$S[i10];
                    ((Object[]) o0)[i9] = o14;
                    ((Object[]) o0)[i11] = o13;
                    ((Object[]) o0)[i8] = o15;
                    o0 = api.f7.q.p(o0);
                    block = 21; continue;
                case 20:
                    o0 = new api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a[] {(api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o14, (api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o15};
                    o0 = api.f7.q.p(o0);
                case 21:
                    return o0;
            }
        }
    }

    /** D0(LS2/i$d$b$m;)Ljava/util/List; */
    public static Object D0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i9 = 0, i10 = 0, i12 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    i1 = api.e.l.ll;
                    o6 = ((api.android.content.Context) o0).getString(i1);
                    o0 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o0);
                    o0 = api.b2.DateUtils.a;
                    i1 = api.e.l.Ik;
                    o2 = ((api.S2.SecurityCertificateViewModel$d$b$m) arg1).i();
                    o11 = ((api.b2.DateUtils) o0).b(self, i1, o2);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i9 = api.e.l.ul;
                    i10 = api.e.l.pl;
                    i12 = 1;
                    o7 = o0;
                    o8 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o7).$init(o8, i9, i10, o11, i12);
                    i1 = api.e.l.cl;
                    i2 = api.e.l.Vk;
                    arg1 = ((api.S2.SecurityCertificateViewModel$d$b) arg1).g();
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).E0(i1, i2, arg1);
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i4 = api.e.l.tl;
                    i5 = api.e.l.ml;
                    i7 = 0;
                    o7 = null;
                    o2 = o1;
                    o3 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o2).$init(o3, i4, i5, o6, i7);
                    i2 = 3;
                    o2 = new api.N4.RecyclerEntities$S[i2];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o2)[i3] = o0;
                    i0 = 1;
                    ((Object[]) o2)[i0] = arg1;
                    iA1 = 2;
                    ((Object[]) o2)[iA1] = o1;
                    arg1 = api.f7.q.p(o2);
                    return arg1;
            }
        }
    }

    /** E0(IILI5/b$b$a;)LN4/S; */
    public static Object E0(Object self, int title, int summary, Object rootManager) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (rootManager == null) { block = 2; continue; }
                case 1:
                    o6 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e.$allocate();
                    i4 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).Q0(rootManager);
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$I.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$I) o5).$init(self, rootManager);
                    o0 = o6;
                    o1 = self;
                    i2 = title;
                    i3 = summary;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) o0).$init(o1, i2, i3, i4, o5);
                    block = 3; continue;
                case 2:
                    o6 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g) o6).$init(self, title, summary);
                case 3:
                    return o6;
            }
        }
    }

    /** F0()V */
    public static void F0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0;
        o0 = api.g5.FileManagerWrapper.a;
        o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$J.$allocate();
        o2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).getVm();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$J) o1).$init(o2);
        o2 = "application/x-x509-ca-cert";
        i3 = 69;
        ((api.g5.FileManagerWrapper) o0).j(self, i3, o1, o2);
        return;
    }

    /** H0()LJ/n; */
    public static Object getMagiskHelper(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).magiskHelper;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.J.MagiskHelper.class);
        return o0;
    }

    /** J0()LS2/i; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.S2.SecurityCertificateViewModel.class);
        return o0;
    }

    /** K0()V */
    public static void K0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidROrNewer();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.activity.HttpsCaActivationActivity.x;
                    i1 = 1;
                    o2 = api.J.SecurityCertificateType.Intermediate;
                    ((api.com.adguard.android.ui.activity.HttpsCaActivationActivity$a) o0).b(self, i1, o2);
                    block = 3; continue;
                case 2:
                    o3 = api.g5.Navigation.a;
                    o4 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    o6 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o6).$init();
                    o0 = "cert_type";
                    o1 = api.J.SecurityCertificateType.Intermediate;
                    ((api.android.os.Bundle) o6).putSerializable(o0, o1);
                    o0 = api.e7.Unit.a;
                    i10 = 56;
                    i11 = 0;
                    o11 = null;
                    o5 = api.com.adguard.android.ui.activity.HttpsCaInstallationActivity.class;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    api.g5.Navigation.x(o3, o4, o5, o6, o7, o8, i9, i10, o11);
                case 3:
                    return;
            }
        }
    }

    /** L0()V */
    public static void L0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidROrNewer();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.com.adguard.android.ui.activity.HttpsCaActivationActivity.x;
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = self;
                    api.com.adguard.android.ui.activity.HttpsCaActivationActivity$a.d(o1, o2, i3, o4, i5, o6);
                    block = 3; continue;
                case 2:
                    o7 = api.g5.Navigation.a;
                    o8 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    i14 = 60;
                    i15 = 0;
                    o15 = null;
                    o9 = api.com.adguard.android.ui.activity.HttpsCaInstallationActivity.class;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    api.g5.Navigation.x(o7, o8, o9, o10, o11, o12, i13, i14, o15);
                case 3:
                    return;
            }
        }
    }

    /** M0(LI5/b$b$a;)I */
    public static int M0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I5.RootState$b$a$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.l.al;
                    block = 4; continue;
                case 2:
                    o0 = api.I5.RootState$b$a$b.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = api.e.l.bl;
                case 4:
                    return iA1;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** N0(Landroid/view/View;)V */
    public static void N0(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.content.Context) o0).getPackageManager();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).b1(sourceView);
                    return;
                case 5:
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.w;
                    o1 = ((api.java.util.List) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 13; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                case 8:
                    try {
                        o3 = ((api.android.content.pm.PackageManager) o0).getLaunchIntentForPackage(o2);
                        if (o3 != null) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        ((api.androidx.fragment.app.Fragment) self).startActivity(o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    return;
                case 12:
                    o3 = caughtError;
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.v;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Failed to open ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ":";
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.AsyncLoggerDecorator) o4).error(o2, o3);
                    block = 6; continue;
                case 13:
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).b1(sourceView);
                    return;
            }
        }
    }

    /** O0(Landroid/view/View;)V */
    public static void O0(Object self, Object sourceView) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).getMagiskHelper();
                    o0 = ((api.J.MagiskHelper) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).c1(sourceView);
                    return;
                case 2:
                    try {
                        ((api.androidx.fragment.app.Fragment) self).startActivity(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).c1(sourceView);
                case 5:
                    return;
            }
        }
    }

    /** P0(LI5/b$b$a;Landroid/view/View;)V */
    public static void P0(Object self, Object rootManager, Object sourceView) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I5.RootState$b$a$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(rootManager, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).N0(sourceView);
                    block = 4; continue;
                case 2:
                    o0 = api.I5.RootState$b$a$b.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(rootManager, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).O0(sourceView);
                case 4:
                    return;
            }
        }
    }

    /** Q0(LI5/b$b$a;)I */
    public static int Q0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I5.RootState$b$a$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.l.Mk;
                    block = 4; continue;
                case 2:
                    o0 = api.I5.RootState$b$a$b.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = api.e.l.Nk;
                case 4:
                    return iA1;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** R0()V */
    public static void R0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).getVm();
        o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$N.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$N) o1).$init(self);
        ((api.S2.SecurityCertificateViewModel) o0).i(o1);
        return;
    }

    /** S0()V */
    public static void S0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).getVm();
        o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$O.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$O) o1).$init(self);
        ((api.S2.SecurityCertificateViewModel) o0).j(o1);
        return;
    }

    /** T0(LI5/b$b$a;)I */
    public static int T0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I5.RootState$b$a$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.l.Rk;
                    block = 4; continue;
                case 2:
                    o0 = api.I5.RootState$b$a$b.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = api.e.l.Sk;
                case 4:
                    return iA1;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** U0(LJ/q;Ly4/p;ILt7/a;Lt7/a;)V */
    public static void U0(Object self, Object certificateType, Object dialog, int failureActId, Object onCertificateMissing, Object onRemoved) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).getVm();
        o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$P.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$P) o1).$init(dialog, failureActId, onCertificateMissing, onRemoved);
        ((api.S2.SecurityCertificateViewModel) o0).t(certificateType, o1);
        return;
    }

    /** V0(LI5/b$b$a;)I */
    public static int V0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I5.RootState$b$a$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.l.Gr;
                    block = 4; continue;
                case 2:
                    o0 = api.I5.RootState$b$a$b.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = api.e.l.Hr;
                case 4:
                    return iA1;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** W0(Landroid/view/View;LS2/i$d;)V */
    public static void W0(Object self, Object option, Object configuration) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.S2.SecurityCertificateViewModel$d) configuration).d();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = api.e.h.s;
                    block = 3; continue;
                case 2:
                    i0 = api.e.h.t;
                case 3:
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$R.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$R) o1).$init(option, self, configuration);
                    configuration = api.L4.PopupPackager$f.a(option, i0, o1);
                    o0 = api.Z1.v.$allocate();
                    ((api.Z1.v) o0).$init(configuration);
                    ((api.android.view.View) option).setOnClickListener(o0);
                    return;
            }
        }
    }

    /** Z0(IIZLy4/p;)V */
    public static void Z0(Object self, int removeFromUserId, int nextSceneId, int certificateInUser, Object dialog) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (certificateInUser == 0) { block = 2; continue; }
                case 1:
                    ((api.y4.SceneDialog$p) dialog).e(removeFromUserId);
                    block = 3; continue;
                case 2:
                    ((api.y4.SceneDialog$p) dialog).e(nextSceneId);
                case 3:
                    return;
            }
        }
    }

    /** a1(Landroid/view/View;LS2/i$d;)V */
    public static void a1(Object self, Object view, Object configuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.S2.SecurityCertificateViewModel$d) configuration).c();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).httpsFilteringDisabledSnack;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o1 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o1).$init(view);
                    iA1 = api.e.l.Vd;
                    i2 = 0;
                    o2 = null;
                    o3 = new api.java.lang.Object[i2];
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    iA1 = 0;
                    view = null;
                    block = 9; continue;
                case 8:
                    o2 = api.java.util.Arrays.copyOf(o3, i2);
                    view = ((api.android.content.Context) o0).getString(iA1, o2);
                    i2 = 63;
                    view = api.androidx.core.text.HtmlCompat.fromHtml(view, i2);
                case 9:
                    if (view != null) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    view = ((api.a5.AbstractSnackBuilder) o1).t(view);
                    view = bridge.Runtime.cast(view, api.a5.Snack$h.class);
                    i1 = -2;
                    view = ((api.a5.AbstractSnackBuilder) view).k(i1);
                    view = bridge.Runtime.cast(view, api.a5.Snack$h.class);
                    i1 = api.e.l.Ud;
                    o0 = ((api.android.content.Context) o0).getText(i1);
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$T.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$T) o1).$init(self, configuration);
                    view = ((api.a5.DefaultSnackBuilder) view).E(o0, o1);
                    view = bridge.Runtime.cast(view, api.a5.Snack$h.class);
                    view = ((api.a5.AbstractSnackBuilder) view).j();
                    view = bridge.Runtime.cast(view, api.b5.DefaultSnackbarWrapper.class);
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).httpsFilteringDisabledSnack = view;
                    if (view == null) { block = 13; continue; }
                case 12:
                    ((api.b5.SnackbarWrapper) view).d();
                case 13:
                    return;
            }
        }
    }

    /** b1(Landroid/view/View;)V */
    public static void b1(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$U.e;
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Cannot open KernelSU";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** c1(Landroid/view/View;)V */
    public static void c1(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$V.e;
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Cannot open Magisk";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** d1(LS2/i$d;Landroid/view/View;)V */
    public static void d1(Object self, Object configuration, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.S2.SecurityCertificateViewModel$d) configuration).d();
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    o0 = "null cannot be cast to non-null type com.adguard.android.ui.viewmodel.preferences.network.SecurityCertificateViewModel.Configuration.Rooted";
                    api.kotlin.jvm.internal.Intrinsics.e(configuration, o0);
                    configuration = bridge.Runtime.cast(configuration, api.S2.SecurityCertificateViewModel$d$b.class);
                    o0 = ((api.S2.SecurityCertificateViewModel$d$b) configuration).h();
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$h.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 2:
                    i1 = 2;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 3;
                    if (i0 == i1) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    iA1 = ((api.S2.SecurityCertificateViewModel$d$b) configuration).f();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).f1(iA1, sourceView);
                    block = 10; continue;
                case 6:
                    o0 = ((api.S2.SecurityCertificateViewModel$d$b) configuration).g();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).g1(o0, sourceView);
                    block = 10; continue;
                case 8:
                    iA1 = ((api.S2.SecurityCertificateViewModel$d$b) configuration).f();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).f1(iA1, sourceView);
                    block = 10; continue;
                case 9:
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).e1(sourceView);
                case 10:
                    return;
            }
        }
    }

    /** e1(Landroid/view/View;)V */
    public static void e1(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$W.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$W) o4).$init(o0, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Remove HTTPS CA from user storage";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** f1(ZLandroid/view/View;)V */
    public static void f1(Object self, int certificateInUser, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA1 = null;
        int i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o6 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = api.kotlin.jvm.internal.Ref$D.$allocate();
                    ((api.kotlin.jvm.internal.Ref$D) o3).$init();
                    o4 = api.kotlin.jvm.internal.Ref$D.$allocate();
                    ((api.kotlin.jvm.internal.Ref$D) o4).$init();
                    o7 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X.$allocate();
                    o0 = o7;
                    o1 = self;
                    i2 = certificateInUser;
                    o5 = o6;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X) o0).$init(o1, i2, o3, o4, o5);
                    i5 = 4;
                    certificateInUser = 0;
                    oA1 = null;
                    o1 = "Remove CA from legacy rooted devices";
                    i2 = 0;
                    o2 = null;
                    o0 = o6;
                    o3 = sourceView;
                    o4 = o7;
                    o6 = oA1;
                    api.C4.SceneDialogPackager$i.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** g1(LI5/b$b$a;Landroid/view/View;)V */
    public static void g1(Object self, Object rootManager, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$Y.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$Y) o4).$init(self, rootManager, sourceView);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Remove HTTPS CA for Modern Rooted devices";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** h1(I)V */
    public static void h1(Object self, int warningId) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o1).$init(o0);
                    oA1 = ((api.a5.AbstractSnackBuilder) o1).r(warningId);
                    oA1 = bridge.Runtime.cast(oA1, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) oA1).y();
                case 2:
                    return;
            }
        }
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int requestCode, int resultCode, Object data) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, oA1 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onActivityResult(requestCode, resultCode, data);
                    i0 = 69;
                    if (requestCode != i0) { block = 8; continue; }
                case 1:
                    requestCode = -1;
                    if (resultCode == requestCode) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i5 = 14;
                    i6 = 0;
                    o6 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = self;
                    api.b2.RelatedToHttpsFilteringExtension.c(o0, o1, o2, o3, o4, i5, o6);
                case 5:
                    if (data == null) { block = 8; continue; }
                case 6:
                    oA1 = ((api.android.content.Intent) data).getData();
                    if (oA1 == null) { block = 8; continue; }
                case 7:
                    oA2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).getVm();
                    ((api.S2.SecurityCertificateViewModel) oA2).l(oA1);
                case 8:
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.d2;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).httpsFilteringDisabledSnack;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.b5.SnackbarWrapper) o0).a();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).httpsFilteringDisabledSnack = o0;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).recyclerAssistant = o0;
                    return;
            }
        }
    }

    /** onRequestPermissionsResult(I[Ljava/lang/String;[I)V */
    public static void onRequestPermissionsResult(Object self, int requestCode, Object permissions, Object grantResults) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o0 = "permissions";
        api.kotlin.jvm.internal.Intrinsics.g(permissions, o0);
        permissions = "grantResults";
        api.kotlin.jvm.internal.Intrinsics.g(grantResults, permissions);
        o2 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$K.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$K) o2).$init(self);
        i3 = api.e.l.tr;
        o5 = api.g5.FileManagerWrapper$a.WRITE;
        o0 = self;
        o1 = grantResults;
        i4 = requestCode;
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.g(o0, o1, o2, i3, i4, o5);
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).recyclerView;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 2:
                    i2 = 0;
                    o2 = null;
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i2));
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).preloader;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = "preloader";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    block = 5; continue;
                case 4:
                    o1 = o0;
                case 5:
                    i0 = 0x3f800000;
                    ((api.android.view.View) o1).setAlpha(Float.intBitsToFloat(i0));
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).getVm();
                    ((api.S2.SecurityCertificateViewModel) o0).s();
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.u7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o0 = "findViewById(...)";
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).preloader = savedInstanceState;
        iA2 = api.e.f.U7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.recyclerview.widget.RecyclerView.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).recyclerView = savedInstanceState;
        savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).getVm();
        savedInstanceState = ((api.S2.SecurityCertificateViewModel) savedInstanceState).getLiveData();
        o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o1 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$L.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$L) o2).$init(self, view);
        view = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$Q.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$Q) view).$init(o2);
        ((api.g5.RealTimeLiveData) savedInstanceState).observe(o0, view);
        view = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).getVm();
        view = ((api.S2.SecurityCertificateViewModel) view).getExportCertificateStateLiveData();
        savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o1);
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$M.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$M) o0).$init(self);
        o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$Q.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$Q) o1).$init(o0);
        ((api.g5.RealTimeLiveData) view).observe(savedInstanceState, o1);
        return;
    }

    /** p0(LS2/i$d$a$a;)Ljava/util/List; */
    public static Object p0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i6 = 1;
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                    return o0;
                case 2:
                    o1 = api.b2.DateUtils.a;
                    i2 = api.e.l.Ik;
                    o3 = ((api.S2.SecurityCertificateViewModel$d$a$a) arg1).f();
                    o7 = ((api.b2.DateUtils) o1).b(self, i2, o3);
                    i1 = api.e.l.Hk;
                    o8 = ((api.android.content.Context) o0).getString(i1);
                    o0 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o8, o0);
                    o9 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g.$allocate();
                    i0 = api.e.l.il;
                    i1 = api.e.l.hl;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g) o9).$init(self, i0, i1);
                    o10 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e.$allocate();
                    i2 = api.e.l.el;
                    i3 = api.e.l.Yk;
                    i4 = api.e.l.Kk;
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$D.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$D) o5).$init(self);
                    o0 = o10;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) o0).$init(o1, i2, i3, i4, o5);
                    o11 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i2 = api.e.l.ul;
                    i3 = api.e.l.pl;
                    i0 = ((api.S2.SecurityCertificateViewModel$d$a$a) arg1).e();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o4 = o7;
                    block = 5; continue;
                case 4:
                    o4 = o8;
                case 5:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$a$a) arg1).e();
                    i5 = i0 ^ 1;
                    o0 = o11;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o0).$init(o1, i2, i3, o4, i5);
                    i0 = ((api.S2.SecurityCertificateViewModel$d$a$a) arg1).e();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o9 = o10;
                case 8:
                    i0 = 2;
                    o0 = new api.N4.RecyclerEntities$S[i0];
                    i1 = 0;
                    o1 = null;
                    ((Object[]) o0)[i1] = o11;
                    ((Object[]) o0)[i6] = o9;
                    o0 = api.f7.q.p(o0);
                    return o0;
            }
        }
    }

    /** q0(LS2/i$d$a$b;)Ljava/util/List; */
    public static Object q0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    i0 = api.e.l.jl;
                    o5 = ((api.android.content.Context) arg1).getString(i0);
                    arg1 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, arg1);
                    arg1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i3 = api.e.l.ul;
                    i4 = api.e.l.rl;
                    i6 = 0;
                    o6 = null;
                    o1 = arg1;
                    o2 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o1).$init(o2, i3, i4, o5, i6);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e.$allocate();
                    i9 = api.e.l.el;
                    i10 = api.e.l.Yk;
                    i11 = api.e.l.Kk;
                    o12 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$i) o12).$init(self);
                    o7 = o0;
                    o8 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) o7).$init(o8, i9, i10, i11, o12);
                    i1 = 2;
                    o1 = new api.N4.RecyclerEntities$S[i1];
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o1)[i2] = arg1;
                    iA1 = 1;
                    ((Object[]) o1)[iA1] = o0;
                    arg1 = api.f7.q.p(o1);
                    return arg1;
            }
        }
    }

    /** r0(LS2/i$d$b$a;)Ljava/util/List; */
    public static Object r0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i9 = 0, i10 = 0, i12 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    i1 = api.e.l.jl;
                    o6 = ((api.android.content.Context) o0).getString(i1);
                    o1 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o1);
                    i2 = api.e.l.ll;
                    o11 = ((api.android.content.Context) o0).getString(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o11, o1);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i4 = api.e.l.ul;
                    i5 = api.e.l.rl;
                    i7 = 0;
                    o7 = null;
                    o2 = o0;
                    o3 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o2).$init(o3, i4, i5, o6, i7);
                    i1 = api.e.l.cl;
                    i2 = api.e.l.Vk;
                    arg1 = ((api.S2.SecurityCertificateViewModel$d$b) arg1).g();
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).E0(i1, i2, arg1);
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i9 = api.e.l.tl;
                    i10 = api.e.l.ml;
                    i12 = 0;
                    o12 = null;
                    o7 = o1;
                    o8 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o7).$init(o8, i9, i10, o11, i12);
                    i2 = 3;
                    o2 = new api.N4.RecyclerEntities$S[i2];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o2)[i3] = o0;
                    i0 = 1;
                    ((Object[]) o2)[i0] = arg1;
                    iA1 = 2;
                    ((Object[]) o2)[iA1] = o1;
                    arg1 = api.f7.q.p(o2);
                    return arg1;
            }
        }
    }

    /** s0(LS2/i$d$b$b;)Ljava/util/List; */
    public static Object s0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i7 = 1;
                    o6 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o6 != null) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                    return o0;
                case 2:
                    o0 = api.b2.DateUtils.a;
                    i1 = api.e.l.Ik;
                    o2 = ((api.S2.SecurityCertificateViewModel$d$b$b) arg1).j();
                    o8 = ((api.b2.DateUtils) o0).b(self, i1, o2);
                    i0 = api.e.l.jl;
                    o9 = ((api.android.content.Context) o6).getString(i0);
                    o0 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o9, o0);
                    i1 = api.e.l.Hk;
                    o10 = ((api.android.content.Context) o6).getString(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o10, o0);
                    o11 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e.$allocate();
                    i2 = api.e.l.el;
                    i3 = api.e.l.Yk;
                    i4 = api.e.l.Kk;
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$q) o5).$init(self);
                    o0 = o11;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) o0).$init(o1, i2, i3, i4, o5);
                    o12 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d.$allocate();
                    i2 = api.e.l.Pk;
                    i3 = api.e.l.Uk;
                    i4 = api.e.l.Ok;
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$G.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$G) o5).$init(o6);
                    o0 = api.e7.Tuples$n.$allocate();
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$H.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$H) o1).$init(self);
                    o6 = "reinstall-intermediate-ca";
                    ((api.e7.Tuples$n) o0).$init(o6, o1);
                    o6 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o0};
                    o0 = o12;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d) o0).$init(o1, i2, i3, i4, o5, o6);
                    o6 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i2 = api.e.l.ul;
                    i3 = api.e.l.rl;
                    i5 = 0;
                    o5 = null;
                    o0 = o6;
                    o4 = o9;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o0).$init(o1, i2, i3, o4, i5);
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$b) arg1).i();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o11 = o12;
                case 5:
                    o9 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i2 = api.e.l.tl;
                    i3 = api.e.l.ol;
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$b) arg1).i();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o4 = o8;
                    block = 8; continue;
                case 7:
                    o4 = o10;
                case 8:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$b) arg1).i();
                    i5 = i0 ^ 1;
                    o0 = o9;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o0).$init(o1, i2, i3, o4, i5);
                    i0 = 3;
                    o0 = new api.N4.RecyclerEntities$S[i0];
                    i1 = 0;
                    o1 = null;
                    ((Object[]) o0)[i1] = o6;
                    ((Object[]) o0)[i7] = o11;
                    i1 = 2;
                    ((Object[]) o0)[i1] = o9;
                    o0 = api.f7.q.p(o0);
                    return o0;
            }
        }
    }

    /** t0(LS2/i$d$b$c;)Ljava/util/List; */
    public static Object t0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    i8 = 2;
                    i9 = 0;
                    o9 = null;
                    i10 = 3;
                    i11 = 1;
                    o6 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o6 != null) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                    return o0;
                case 2:
                    o0 = api.b2.DateUtils.a;
                    i1 = api.e.l.Ik;
                    o2 = ((api.S2.SecurityCertificateViewModel$d$b$c) arg1).j();
                    o12 = ((api.b2.DateUtils) o0).b(o7, i1, o2);
                    i1 = api.e.l.Ik;
                    o2 = ((api.S2.SecurityCertificateViewModel$d$b$c) arg1).l();
                    o0 = ((api.b2.DateUtils) o0).b(o7, i1, o2);
                    i1 = api.e.l.Hk;
                    o13 = ((api.android.content.Context) o6).getString(i1);
                    o1 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o13, o1);
                    o14 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i2 = api.e.l.ul;
                    i3 = api.e.l.nl;
                    i1 = ((api.S2.SecurityCertificateViewModel$d$b$c) arg1).k();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o4 = o0;
                    block = 5; continue;
                case 4:
                    o4 = o13;
                case 5:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$c) arg1).k();
                    i5 = i0 ^ 1;
                    o0 = o14;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o0).$init(o1, i2, i3, o4, i5);
                    o15 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i2 = api.e.l.tl;
                    i3 = api.e.l.ol;
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$c) arg1).i();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o4 = o12;
                    block = 8; continue;
                case 7:
                    o4 = o13;
                case 8:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$c) arg1).i();
                    i5 = i0 ^ 1;
                    o0 = o15;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o0).$init(o1, i2, i3, o4, i5);
                    i0 = api.e.l.Tk;
                    o1 = ((api.S2.SecurityCertificateViewModel$d$b) arg1).g();
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) o7).T0(o1);
                    block = 11; continue;
                case 10:
                    i1 = api.e.l.Qk;
                case 11:
                    o2 = ((api.S2.SecurityCertificateViewModel$d$b) arg1).g();
                    o12 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) o7).E0(i0, i1, o2);
                    o13 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d.$allocate();
                    i2 = api.e.l.Pk;
                    i3 = api.e.l.Uk;
                    i4 = api.e.l.Ok;
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$x.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$x) o5).$init(o6);
                    o0 = api.e7.Tuples$n.$allocate();
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$y.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$y) o1).$init(o7);
                    o6 = "reinstall-intermediate-ca";
                    ((api.e7.Tuples$n) o0).$init(o6, o1);
                    o6 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o0};
                    o0 = o13;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d) o0).$init(o1, i2, i3, i4, o5, o6);
                    o6 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e.$allocate();
                    i2 = api.e.l.Tk;
                    i3 = api.e.l.Qk;
                    i4 = api.e.l.Jk;
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$C.$allocate();
                    o1 = arg1;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$C) o5).$init(o7, o1);
                    o0 = o6;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) o0).$init(o1, i2, i3, i4, o5);
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$c) arg1).k();
                    if (i0 == 0) { block = 14; continue; }
                case 12:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$c) arg1).i();
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = new api.N4.RecyclerEntities$S[i10];
                    ((Object[]) o0)[i9] = o14;
                    ((Object[]) o0)[i11] = o12;
                    ((Object[]) o0)[i8] = o15;
                    o0 = api.f7.q.p(o0);
                    block = 21; continue;
                case 14:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$c) arg1).k();
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$c) arg1).i();
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    o0 = new api.N4.RecyclerEntities$S[i10];
                    ((Object[]) o0)[i9] = o14;
                    ((Object[]) o0)[i11] = o6;
                    ((Object[]) o0)[i8] = o15;
                    o0 = api.f7.q.p(o0);
                    block = 21; continue;
                case 17:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$c) arg1).k();
                    if (i0 != 0) { block = 20; continue; }
                case 18:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$c) arg1).i();
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = new api.N4.RecyclerEntities$S[i10];
                    ((Object[]) o0)[i9] = o14;
                    ((Object[]) o0)[i11] = o13;
                    ((Object[]) o0)[i8] = o15;
                    o0 = api.f7.q.p(o0);
                    block = 21; continue;
                case 20:
                    o0 = new api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a[] {(api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o14, (api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o15};
                    o0 = api.f7.q.p(o0);
                case 21:
                    return o0;
            }
        }
    }

    /** u0(LS2/i$d$b$d;)Ljava/util/List; */
    public static Object u0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i6 = 1;
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                    return o0;
                case 2:
                    i1 = api.e.l.jl;
                    o7 = ((api.android.content.Context) o0).getString(i1);
                    o1 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o1);
                    o2 = api.b2.DateUtils.a;
                    i3 = api.e.l.Ik;
                    o4 = ((api.S2.SecurityCertificateViewModel$d$b$d) arg1).j();
                    o8 = ((api.b2.DateUtils) o2).b(self, i3, o4);
                    i2 = api.e.l.Hk;
                    o9 = ((api.android.content.Context) o0).getString(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o9, o1);
                    o10 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e.$allocate();
                    i2 = api.e.l.el;
                    i3 = api.e.l.Yk;
                    i4 = api.e.l.Kk;
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$E.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$E) o5).$init(self);
                    o0 = o10;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) o0).$init(o1, i2, i3, i4, o5);
                    o11 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e.$allocate();
                    i2 = api.e.l.dl;
                    i3 = api.e.l.Wk;
                    i4 = api.e.l.Kk;
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$o) o5).$init(self);
                    o0 = o11;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) o0).$init(o1, i2, i3, i4, o5);
                    o12 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i2 = api.e.l.ul;
                    i3 = api.e.l.pl;
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$d) arg1).i();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o4 = o8;
                    block = 5; continue;
                case 4:
                    o4 = o9;
                case 5:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$d) arg1).i();
                    i5 = i0 ^ 1;
                    o0 = o12;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o0).$init(o1, i2, i3, o4, i5);
                    o8 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i2 = api.e.l.tl;
                    i3 = api.e.l.sl;
                    i5 = 0;
                    o5 = null;
                    o0 = o8;
                    o4 = o7;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o0).$init(o1, i2, i3, o4, i5);
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$d) arg1).i();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o10 = o11;
                case 7:
                    i0 = 3;
                    o0 = new api.N4.RecyclerEntities$S[i0];
                    i1 = 0;
                    o1 = null;
                    ((Object[]) o0)[i1] = o12;
                    ((Object[]) o0)[i6] = o8;
                    i1 = 2;
                    ((Object[]) o0)[i1] = o10;
                    o0 = api.f7.q.p(o0);
                    return o0;
            }
        }
    }

    /** v0(LS2/i$d$b$e;)Ljava/util/List; */
    public static Object v0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    i8 = 2;
                    i9 = 1;
                    i10 = 0;
                    o10 = null;
                    i11 = 3;
                    o12 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o12 != null) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                    return o0;
                case 2:
                    o0 = api.b2.DateUtils.a;
                    i1 = api.e.l.Ik;
                    o2 = ((api.S2.SecurityCertificateViewModel$d$b$e) arg1).j();
                    o6 = ((api.b2.DateUtils) o0).b(o7, i1, o2);
                    i0 = api.e.l.kl;
                    o4 = ((api.android.content.Context) o12).getString(i0);
                    o0 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o0);
                    o13 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i2 = api.e.l.ul;
                    i3 = api.e.l.pl;
                    i5 = 0;
                    o5 = null;
                    o0 = o13;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o0).$init(o1, i2, i3, o4, i5);
                    o14 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i2 = api.e.l.tl;
                    i3 = api.e.l.sl;
                    i5 = 1;
                    o0 = o14;
                    o4 = o6;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o0).$init(o1, i2, i3, o4, i5);
                    o15 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e.$allocate();
                    i2 = api.e.l.fl;
                    i3 = api.e.l.Zk;
                    i4 = api.e.l.Lk;
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$n) o5).$init(o7, o12);
                    o0 = o15;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) o0).$init(o1, i2, i3, i4, o5);
                    o16 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d.$allocate();
                    i2 = api.e.l.Tk;
                    i3 = api.e.l.Uk;
                    i4 = api.e.l.Ok;
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$z.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$z) o5).$init(o12);
                    o0 = api.e7.Tuples$n.$allocate();
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$A.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$A) o1).$init(o7);
                    o6 = "reinstall-personal-ca";
                    ((api.e7.Tuples$n) o0).$init(o6, o1);
                    o6 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o0};
                    o0 = o16;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d) o0).$init(o1, i2, i3, i4, o5, o6);
                    o17 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d.$allocate();
                    i2 = api.e.l.Pk;
                    i3 = api.e.l.Uk;
                    i4 = api.e.l.Ok;
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$r) o5).$init(o12);
                    o0 = api.e7.Tuples$n.$allocate();
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$s) o1).$init(o7);
                    o6 = "reinstall-intermediate-ca";
                    ((api.e7.Tuples$n) o0).$init(o6, o1);
                    o6 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o0};
                    o0 = o17;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d) o0).$init(o1, i2, i3, i4, o5, o6);
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$e) arg1).k();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$e) arg1).i();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = new api.N4.RecyclerEntities$S[i11];
                    ((Object[]) o0)[i10] = o13;
                    ((Object[]) o0)[i9] = o16;
                    ((Object[]) o0)[i8] = o14;
                    o0 = api.f7.q.p(o0);
                    block = 12; continue;
                case 5:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$e) arg1).k();
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$e) arg1).i();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = new api.N4.RecyclerEntities$S[i11];
                    ((Object[]) o0)[i10] = o13;
                    ((Object[]) o0)[i9] = o16;
                    ((Object[]) o0)[i8] = o14;
                    o0 = api.f7.q.p(o0);
                    block = 12; continue;
                case 8:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$e) arg1).k();
                    if (i0 != 0) { block = 11; continue; }
                case 9:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$e) arg1).i();
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = new api.N4.RecyclerEntities$S[i11];
                    ((Object[]) o0)[i10] = o13;
                    ((Object[]) o0)[i9] = o17;
                    ((Object[]) o0)[i8] = o14;
                    o0 = api.f7.q.p(o0);
                    block = 12; continue;
                case 11:
                    o0 = new api.N4.RecyclerEntities$S[i11];
                    ((Object[]) o0)[i10] = o13;
                    ((Object[]) o0)[i9] = o15;
                    ((Object[]) o0)[i8] = o14;
                    o0 = api.f7.q.p(o0);
                case 12:
                    return o0;
            }
        }
    }

    /** w0(LS2/i$d$b$f;)Ljava/util/List; */
    public static Object w0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    o1 = api.b2.DateUtils.a;
                    i2 = api.e.l.Ik;
                    o3 = ((api.S2.SecurityCertificateViewModel$d$b$f) arg1).i();
                    o8 = ((api.b2.DateUtils) o1).b(self, i2, o3);
                    i1 = api.e.l.ll;
                    o6 = ((api.android.content.Context) o0).getString(i1);
                    o0 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o0);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i4 = api.e.l.ul;
                    i5 = api.e.l.nl;
                    i7 = 0;
                    o7 = null;
                    o2 = o0;
                    o3 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o2).$init(o3, i4, i5, o6, i7);
                    i1 = api.e.l.cl;
                    i2 = api.e.l.Vk;
                    arg1 = ((api.S2.SecurityCertificateViewModel$d$b) arg1).g();
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) self).E0(i1, i2, arg1);
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i6 = api.e.l.tl;
                    i7 = api.e.l.ol;
                    i9 = 1;
                    o4 = o1;
                    o5 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o4).$init(o5, i6, i7, o8, i9);
                    i2 = 3;
                    o2 = new api.N4.RecyclerEntities$S[i2];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o2)[i3] = o0;
                    i0 = 1;
                    ((Object[]) o2)[i0] = arg1;
                    iA1 = 2;
                    ((Object[]) o2)[iA1] = o1;
                    arg1 = api.f7.q.p(o2);
                    return arg1;
            }
        }
    }

    /** x0(LS2/i$d$b$g;)Ljava/util/List; */
    public static Object x0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i6 = 1;
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                    return o0;
                case 2:
                    i1 = api.e.l.jl;
                    o7 = ((api.android.content.Context) o0).getString(i1);
                    o1 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o1);
                    o2 = api.b2.DateUtils.a;
                    i3 = api.e.l.Ik;
                    o4 = ((api.S2.SecurityCertificateViewModel$d$b$g) arg1).j();
                    o8 = ((api.b2.DateUtils) o2).b(self, i3, o4);
                    i2 = api.e.l.Hk;
                    o9 = ((api.android.content.Context) o0).getString(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o9, o1);
                    o10 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e.$allocate();
                    i2 = api.e.l.el;
                    i3 = api.e.l.Yk;
                    i4 = api.e.l.Kk;
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$F.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$F) o5).$init(self);
                    o0 = o10;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) o0).$init(o1, i2, i3, i4, o5);
                    o11 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e.$allocate();
                    i2 = api.e.l.dl;
                    i3 = api.e.l.Xk;
                    i4 = api.e.l.Kk;
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$p) o5).$init(self);
                    o0 = o11;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) o0).$init(o1, i2, i3, i4, o5);
                    o12 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i2 = api.e.l.ul;
                    i3 = api.e.l.pl;
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$g) arg1).i();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o4 = o8;
                    block = 5; continue;
                case 4:
                    o4 = o9;
                case 5:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$g) arg1).i();
                    i5 = i0 ^ 1;
                    o0 = o12;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o0).$init(o1, i2, i3, o4, i5);
                    o8 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i2 = api.e.l.tl;
                    i3 = api.e.l.ql;
                    i5 = 0;
                    o5 = null;
                    o0 = o8;
                    o4 = o7;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o0).$init(o1, i2, i3, o4, i5);
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$g) arg1).i();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o10 = o11;
                case 7:
                    i0 = 3;
                    o0 = new api.N4.RecyclerEntities$S[i0];
                    i1 = 0;
                    o1 = null;
                    ((Object[]) o0)[i1] = o12;
                    ((Object[]) o0)[i6] = o8;
                    i1 = 2;
                    ((Object[]) o0)[i1] = o10;
                    o0 = api.f7.q.p(o0);
                    return o0;
            }
        }
    }

    /** y0(LS2/i$d$b$h;)Ljava/util/List; */
    public static Object y0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    i8 = 2;
                    i9 = 0;
                    o9 = null;
                    i10 = 3;
                    i11 = 1;
                    o12 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o12 != null) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                    return o0;
                case 2:
                    o0 = api.b2.DateUtils.a;
                    i1 = api.e.l.Ik;
                    o2 = ((api.S2.SecurityCertificateViewModel$d$b$h) arg1).j();
                    o6 = ((api.b2.DateUtils) o0).b(o7, i1, o2);
                    i0 = api.e.l.kl;
                    o0 = ((api.android.content.Context) o12).getString(i0);
                    o1 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i2 = api.e.l.Hk;
                    o13 = ((api.android.content.Context) o12).getString(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o13, o1);
                    i2 = api.e.l.gl;
                    o14 = ((api.android.content.Context) o12).getString(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o14, o1);
                    o1 = ((api.S2.SecurityCertificateViewModel$d$b) arg1).g();
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment) o7).M0(o1);
                case 4:
                    i15 = i1;
                    block = 6; continue;
                case 5:
                    i1 = api.e.l.Zk;
                    block = 4; continue;
                case 6:
                    o16 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i2 = api.e.l.ul;
                    i3 = api.e.l.pl;
                    i1 = ((api.S2.SecurityCertificateViewModel$d$b$h) arg1).k();
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    o4 = o0;
                    block = 9; continue;
                case 8:
                    o4 = o13;
                case 9:
                    i5 = 0;
                    o5 = null;
                    o0 = o16;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o0).$init(o1, i2, i3, o4, i5);
                    o17 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i2 = api.e.l.tl;
                    i3 = api.e.l.ol;
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$h) arg1).i();
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    o4 = o6;
                    block = 12; continue;
                case 11:
                    o4 = o13;
                case 12:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$h) arg1).i();
                    i5 = i0 ^ 1;
                    o0 = o17;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o0).$init(o1, i2, i3, o4, i5);
                    o13 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f.$allocate();
                    o0 = api.e7.Tuples$n.$allocate();
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$m) o1).$init(o12, o7);
                    o2 = "adguardcert-download";
                    ((api.e7.Tuples$n) o0).$init(o2, o1);
                    o0 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o0};
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f) o13).$init(o7, o14, i15, o0);
                    o14 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d.$allocate();
                    i2 = api.e.l.Tk;
                    i3 = api.e.l.Uk;
                    i4 = api.e.l.Ok;
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$k) o5).$init(o12);
                    o0 = api.e7.Tuples$n.$allocate();
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$l) o1).$init(o7);
                    o6 = "reinstall-personal-ca";
                    ((api.e7.Tuples$n) o0).$init(o6, o1);
                    o6 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o0};
                    o0 = o14;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d) o0).$init(o1, i2, i3, i4, o5, o6);
                    o15 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d.$allocate();
                    i2 = api.e.l.Pk;
                    i3 = api.e.l.Uk;
                    i4 = api.e.l.Ok;
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$t.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$t) o5).$init(o12);
                    o0 = api.e7.Tuples$n.$allocate();
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$u.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$u) o1).$init(o7);
                    o6 = "reinstall-intermediate-ca";
                    ((api.e7.Tuples$n) o0).$init(o6, o1);
                    o6 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o0};
                    o0 = o15;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d) o0).$init(o1, i2, i3, i4, o5, o6);
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$h) arg1).k();
                    if (i0 == 0) { block = 15; continue; }
                case 13:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$h) arg1).i();
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o0 = new api.N4.RecyclerEntities$S[i10];
                    ((Object[]) o0)[i9] = o16;
                    ((Object[]) o0)[i11] = o14;
                    ((Object[]) o0)[i8] = o17;
                    o0 = api.f7.q.p(o0);
                    block = 22; continue;
                case 15:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$h) arg1).k();
                    if (i0 == 0) { block = 18; continue; }
                case 16:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$h) arg1).i();
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    o0 = new api.N4.RecyclerEntities$S[i10];
                    ((Object[]) o0)[i9] = o16;
                    ((Object[]) o0)[i11] = o14;
                    ((Object[]) o0)[i8] = o17;
                    o0 = api.f7.q.p(o0);
                    block = 22; continue;
                case 18:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$h) arg1).k();
                    if (i0 != 0) { block = 21; continue; }
                case 19:
                    i0 = ((api.S2.SecurityCertificateViewModel$d$b$h) arg1).i();
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    o0 = new api.N4.RecyclerEntities$S[i10];
                    ((Object[]) o0)[i9] = o16;
                    ((Object[]) o0)[i11] = o17;
                    ((Object[]) o0)[i8] = o15;
                    o0 = api.f7.q.p(o0);
                    block = 22; continue;
                case 21:
                    o0 = new api.N4.RecyclerEntities$S[i10];
                    ((Object[]) o0)[i9] = o16;
                    ((Object[]) o0)[i11] = o13;
                    ((Object[]) o0)[i8] = o17;
                    o0 = api.f7.q.p(o0);
                case 22:
                    return o0;
            }
        }
    }

    /** z0(LS2/i$d$b$i;)Ljava/util/List; */
    public static Object z0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    i0 = api.e.l.jl;
                    arg1 = ((api.android.content.Context) arg1).getString(i0);
                    o0 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i3 = api.e.l.ul;
                    i4 = api.e.l.rl;
                    i6 = 0;
                    o6 = null;
                    o1 = o0;
                    o2 = self;
                    o5 = arg1;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o1).$init(o2, i3, i4, o5, i6);
                    o13 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e.$allocate();
                    i9 = api.e.l.el;
                    i10 = api.e.l.Yk;
                    i11 = api.e.l.Kk;
                    o12 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$j) o12).$init(self);
                    o7 = o13;
                    o8 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e) o7).$init(o8, i9, i10, i11, o12);
                    o7 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a.$allocate();
                    i3 = api.e.l.tl;
                    i4 = api.e.l.ql;
                    o1 = o7;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a) o1).$init(o2, i3, i4, o5, i6);
                    iA1 = 3;
                    arg1 = new api.N4.RecyclerEntities$S[iA1];
                    i1 = 0;
                    o1 = null;
                    ((Object[]) arg1)[i1] = o0;
                    i0 = 1;
                    ((Object[]) arg1)[i0] = o13;
                    i0 = 2;
                    ((Object[]) arg1)[i0] = o7;
                    arg1 = api.f7.q.p(arg1);
                    return arg1;
            }
        }
    }
}
