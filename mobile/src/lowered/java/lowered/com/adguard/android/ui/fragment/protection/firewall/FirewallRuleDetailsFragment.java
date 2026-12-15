package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) */
public final class FirewallRuleDetailsFragment {
    /** Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$h; */
    public static Object s;
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object iconCache;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** Lt7/a; */
    public Object showAppsListInGroup;
    /** LA2/b; */
    public Object transitiveWarningHandler;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$c; */
    public Object currentlyShownBalloon;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$h.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$h) o0).$init(o1);
        api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.s = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$J.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$J) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$K.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$K) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$L.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$L) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.FirewallRuleDetailsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$M.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$M) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$N.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$N) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).m = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$I.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$I) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).iconCache = o0;
        return;
    }

    /** A0(Landroid/view/View;)V */
    public static void A0(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i7 = 60;
                    i8 = 0;
                    o8 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    o2 = sourceView;
                    api.B2.RelatedToUsageAccessExtensions.b(o0, o1, o2, i3, i4, i5, o6, i7, o8);
                    return;
            }
        }
    }

    /** B(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Li2/j;)I */
    public static int B(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).h0(arg2);
        return iA0;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Li2/j;)I */
    public static int C(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).i0(arg2);
        return iA0;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Li2/j;)I */
    public static int D(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).j0(arg2);
        return iA0;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Li2/j;)I */
    public static int E(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).k0(arg2);
        return iA0;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Li2/j;)I */
    public static int F(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).l0(arg2);
        return iA0;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILH/u;LI2/E$c;)Ljava/util/List; */
    public static Object G(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).m0(arg2, arg3, arg4);
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILH/u;)Ljava/util/List; */
    public static Object H(Object arg1, int arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).n0(arg2, arg3);
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;LI2/E$a;Landroid/content/Context;)Ljava/lang/String; */
    public static Object I(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).o0(arg2, arg3);
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;)Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$c; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).currentlyShownBalloon;
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;)Lx5/n; */
    public static Object K(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).getIconCache();
        return arg1;
    }

    /** L(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;)LN4/Q; */
    public static Object L(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** M(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ZLjava/lang/Boolean;ZIIII)Ljava/lang/String; */
    public static Object M(Object arg1, int arg2, Object arg3, int arg4, int arg5, int arg6, int arg7, int arg8) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).r0(arg2, arg3, arg4, arg5, arg6, arg7, arg8);
        return arg1;
    }

    /** N(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;)Lt7/a; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).showAppsListInGroup;
        return arg1;
    }

    /** O(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;)LA2/b; */
    public static Object O(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** P(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;)LI2/E; */
    public static Object P(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).getVm();
        return arg1;
    }

    /** Q(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;LH/u;)Z */
    public static int Q(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).t0(arg2);
        return iA0;
    }

    /** R(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;LH/u;)Z */
    public static int R(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).u0(arg2);
        return iA0;
    }

    /** S(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILandroid/os/Bundle;)V */
    public static void S(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** T(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;[IILandroid/os/Bundle;)V */
    public static void T(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).s(arg2, arg3, arg4);
        return;
    }

    /** U(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$c;)V */
    public static void U(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).currentlyShownBalloon = arg2;
        return;
    }

    /** V(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;LN4/Q;)V */
    public static void V(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** W(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Lt7/a;)V */
    public static void W(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).showAppsListInGroup = arg2;
        return;
    }

    /** X(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;LA2/b;)V */
    public static void X(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).transitiveWarningHandler = arg2;
        return;
    }

    /** Y(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object Y(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).v0(arg2, arg3);
        return arg1;
    }

    /** Z(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;LC5/b;I)V */
    public static void Z(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).w0(arg2, arg3);
        return;
    }

    /** a0(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Landroid/view/View;Ljava/lang/String;)V */
    public static void a0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).x0(arg2, arg3);
        return;
    }

    /** b0(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Ljava/util/List;Landroid/view/View;)V */
    public static void b0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).y0(arg2, arg3);
        return;
    }

    /** c0(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void c0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).z0(arg2, arg3);
        return;
    }

    /** d0(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Landroid/view/View;)V */
    public static void d0(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) arg1).A0(arg2);
        return;
    }

    /** h0(Li2/j;)I */
    public static int h0(Object self, Object iconState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$t.a;
                    iA1 = ((api.java.lang.Enum) iconState).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    iA1 = api.e.e.F0;
                    block = 9; continue;
                case 5:
                    iconState = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) iconState).$init();
                    throw (Throwable) iconState;
                case 6:
                    iA1 = api.e.e.H0;
                    block = 9; continue;
                case 7:
                    iA1 = api.e.e.E0;
                    block = 9; continue;
                case 8:
                    iA1 = api.e.e.G0;
                case 9:
                    return iA1;
            }
        }
    }

    /** i0(Li2/j;)I */
    public static int i0(Object self, Object iconState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$t.a;
                    iA1 = ((api.java.lang.Enum) iconState).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    iA1 = api.e.e.B0;
                    block = 9; continue;
                case 5:
                    iconState = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) iconState).$init();
                    throw (Throwable) iconState;
                case 6:
                    iA1 = api.e.e.D0;
                    block = 9; continue;
                case 7:
                    iA1 = api.e.e.A0;
                    block = 9; continue;
                case 8:
                    iA1 = api.e.e.C0;
                case 9:
                    return iA1;
            }
        }
    }

    /** j0(Li2/j;)I */
    public static int j0(Object self, Object iconState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$t.a;
                    iA1 = ((api.java.lang.Enum) iconState).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    iA1 = api.e.e.u2;
                    block = 9; continue;
                case 5:
                    iconState = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) iconState).$init();
                    throw (Throwable) iconState;
                case 6:
                    iA1 = api.e.e.w2;
                    block = 9; continue;
                case 7:
                    iA1 = api.e.e.t2;
                    block = 9; continue;
                case 8:
                    iA1 = api.e.e.v2;
                case 9:
                    return iA1;
            }
        }
    }

    /** k0(Li2/j;)I */
    public static int k0(Object self, Object iconState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$t.a;
                    iA1 = ((api.java.lang.Enum) iconState).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    iA1 = api.e.e.o3;
                    block = 9; continue;
                case 5:
                    iconState = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) iconState).$init();
                    throw (Throwable) iconState;
                case 6:
                    iA1 = api.e.e.q3;
                    block = 9; continue;
                case 7:
                    iA1 = api.e.e.n3;
                    block = 9; continue;
                case 8:
                    iA1 = api.e.e.p3;
                case 9:
                    return iA1;
            }
        }
    }

    /** l0(Li2/j;)I */
    public static int l0(Object self, Object iconState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$t.a;
                    iA1 = ((api.java.lang.Enum) iconState).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    iA1 = api.e.e.k3;
                    block = 9; continue;
                case 5:
                    iconState = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) iconState).$init();
                    throw (Throwable) iconState;
                case 6:
                    iA1 = api.e.e.m3;
                    block = 9; continue;
                case 7:
                    iA1 = api.e.e.j3;
                    block = 9; continue;
                case 8:
                    iA1 = api.e.e.l3;
                case 9:
                    return iA1;
            }
        }
    }

    /** q0()Lx5/n; */
    public static Object getIconCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).iconCache;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.MemCache.class);
        return o0;
    }

    /** v0(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object v0(Object self, Object recyclerView, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A) o0).$init(self, recyclerView, configurationHolder);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** z0(Ljava/lang/String;Landroid/view/View;)V */
    public static void z0(Object self, Object privacyUrl, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$G.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$G) o4).$init(self, sourceView);
                    o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$H.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$H) o5).$init(self);
                    i7 = 32;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    o2 = sourceView;
                    o3 = privacyUrl;
                    api.B2.RelatedToUsageAccessExtensions.d(o0, o1, o2, o3, o4, o5, o6, i7, o8);
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).p0();
        return o0;
    }

    /** e0()V */
    public static void e0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$m) o0).$init(self);
                    o1 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o1 == null) { block = 9; continue; }
                case 1:
                    ((api.android.view.View) o1).setOnTouchListener(o0);
                    i2 = (o1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (o1 == null) { block = 9; continue; }
                case 5:
                    o1 = api.androidx.core.view.ViewGroupKt.getChildren(o1);
                    if (o1 == null) { block = 9; continue; }
                case 6:
                    o1 = ((api.M8.Sequence) o1).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    ((api.android.view.View) o2).setOnTouchListener(o0);
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** f0(Ljava/lang/StringBuilder;ILjava/lang/Integer;Landroid/content/Context;)Ljava/lang/StringBuilder; */
    public static Object f0(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 6; continue; }
                case 1:
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                    i0 = 0;
                    o0 = null;
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    i1 = 1;
                case 4:
                    try {
                        arg3 = api.java.util.Arrays.copyOf(arg3, i1);
                        o0 = ((api.android.content.Context) arg4).getString(arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    ((api.java.lang.StringBuilder) arg1).append$3(o0);
                    oA2 = "append(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, oA2);
                    iA3 = 10;
                    ((api.java.lang.StringBuilder) arg1).append$3(iA3);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, oA2);
                case 6:
                    return arg1;
            }
        }
    }

    /** g0(Ljava/lang/StringBuilder;ILjava/lang/String;Landroid/content/Context;)Ljava/lang/StringBuilder; */
    public static Object g0(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 8; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg3).length();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                    i0 = 0;
                    o0 = null;
                    if (arg2 != 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    i1 = 1;
                case 6:
                    try {
                        arg3 = api.java.util.Arrays.copyOf(arg3, i1);
                        o0 = ((api.android.content.Context) arg4).getString(arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    ((api.java.lang.StringBuilder) arg1).append$3(o0);
                case 8:
                    return arg1;
            }
        }
    }

    /** m0(ILH/u;LI2/E$c;)Ljava/util/List; */
    public static Object m0(Object self, int uid, Object customFirewallRule, Object configuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (customFirewallRule == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetOnWiFiIsAllowed();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$v.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$v) o2).$init(self, uid, i1, configuration);
                    block = 4; continue;
                case 3:
                    o2 = o0;
                case 4:
                    if (customFirewallRule == null) { block = 7; continue; }
                case 5:
                    o1 = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetOnWiFiIsAllowedWhenScreenTurnedOff();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    o3 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$x.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$x) o3).$init(self, uid, i1, configuration);
                    block = 8; continue;
                case 7:
                    o3 = o0;
                case 8:
                    if (customFirewallRule == null) { block = 11; continue; }
                case 9:
                    o1 = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetOnCellularIsAllowed();
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    o4 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$e) o4).$init(self, uid, i1, configuration);
                    block = 12; continue;
                case 11:
                    o4 = o0;
                case 12:
                    if (customFirewallRule == null) { block = 15; continue; }
                case 13:
                    o1 = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetOnCellularIsAllowedWhenScreenTurnedOff();
                    if (o1 == null) { block = 15; continue; }
                case 14:
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$g) o5).$init(self, uid, i1, configuration);
                    block = 16; continue;
                case 15:
                    o5 = o0;
                case 16:
                    if (customFirewallRule == null) { block = 19; continue; }
                case 17:
                    customFirewallRule = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetRoamingState();
                    if (customFirewallRule == null) { block = 19; continue; }
                case 18:
                    iA2 = ((api.java.lang.Boolean) customFirewallRule).booleanValue();
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$p) o0).$init(self, uid, iA2, configuration);
                case 19:
                    uid = 5;
                    oA1 = new api.N4.RecyclerEntities$S[uid];
                    iA2 = 0;
                    customFirewallRule = null;
                    ((Object[]) oA1)[iA2] = o2;
                    iA2 = 1;
                    ((Object[]) oA1)[iA2] = o3;
                    iA2 = 2;
                    ((Object[]) oA1)[iA2] = o4;
                    iA2 = 3;
                    ((Object[]) oA1)[iA2] = o5;
                    iA2 = 4;
                    ((Object[]) oA1)[iA2] = o0;
                    oA1 = api.f7.q.r(oA1);
                    return oA1;
            }
        }
    }

    /** n0(ILH/u;)Ljava/util/List; */
    public static Object n0(Object self, int uid, Object customFirewallRule) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f7.q.c();
                    i1 = 0;
                    o1 = null;
                    if (customFirewallRule == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetOnWiFiIsAllowed();
                    block = 3; continue;
                case 2:
                    o2 = o1;
                case 3:
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$u.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$u) o2).$init(self, uid);
                    ((api.java.util.List) o0).add(o2);
                case 5:
                    if (customFirewallRule == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetOnWiFiIsAllowedWhenScreenTurnedOff();
                    block = 8; continue;
                case 7:
                    o2 = o1;
                case 8:
                    if (o2 != null) { block = 10; continue; }
                case 9:
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$w.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$w) o2).$init(self, uid);
                    ((api.java.util.List) o0).add(o2);
                case 10:
                    if (customFirewallRule == null) { block = 12; continue; }
                case 11:
                    o2 = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetOnCellularIsAllowed();
                    block = 13; continue;
                case 12:
                    o2 = o1;
                case 13:
                    if (o2 != null) { block = 15; continue; }
                case 14:
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$d) o2).$init(self, uid);
                    ((api.java.util.List) o0).add(o2);
                case 15:
                    if (customFirewallRule == null) { block = 17; continue; }
                case 16:
                    o2 = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetOnCellularIsAllowedWhenScreenTurnedOff();
                    block = 18; continue;
                case 17:
                    o2 = o1;
                case 18:
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$f) o2).$init(self, uid);
                    ((api.java.util.List) o0).add(o2);
                case 20:
                    if (customFirewallRule == null) { block = 22; continue; }
                case 21:
                    o1 = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetRoamingState();
                case 22:
                    if (o1 != null) { block = 24; continue; }
                case 23:
                    customFirewallRule = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$o) customFirewallRule).$init(self, uid);
                    ((api.java.util.List) o0).add(customFirewallRule);
                case 24:
                    oA1 = api.f7.q.a(o0);
                    return oA1;
            }
        }
    }

    /** o0(LI2/E$a;Landroid/content/Context;)Ljava/lang/String; */
    public static Object o0(Object self, Object appInfo, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = api.e.l.a2;
                    o2 = ((api.I2.FirewallRuleDetailsViewModel$a) appInfo).c();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    i3 = 0;
                    o3 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    block = 4; continue;
                case 2:
                    i4 = 1;
                case 3:
                    try {
                        o2 = api.java.util.Arrays.copyOf(o2, i4);
                        o3 = ((api.android.content.Context) context).getString(i1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    o3 = "";
                case 6:
                    ((api.java.lang.StringBuilder) o0).append$3(o3);
                    o1 = "append(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i2 = 10;
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i3 = api.e.l.Y1;
                    o4 = ((api.I2.FirewallRuleDetailsViewModel$a) appInfo).b();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).f0(o0, i3, o4, context);
                    i3 = api.e.l.c2;
                    i4 = ((api.I2.FirewallRuleDetailsViewModel$a) appInfo).e();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).f0(o0, i3, o4, context);
                    i3 = api.e.l.b2;
                    i4 = ((api.I2.FirewallRuleDetailsViewModel$a) appInfo).d();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).f0(o0, i3, o4, context);
                    i3 = api.e.l.d2;
                    o4 = ((api.I2.FirewallRuleDetailsViewModel$a) appInfo).f();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).g0(o0, i3, o4, context);
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = api.e.l.X1;
                    l2 = ((api.I2.FirewallRuleDetailsViewModel$a) appInfo).a();
                    appInfo = api.java.lang.String.valueOf(l2);
                    appInfo = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).g0(o0, i1, appInfo, context);
                    appInfo = ((api.java.lang.StringBuilder) appInfo).$toString();
                    context = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(appInfo, context);
                    return appInfo;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.T0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).recyclerAssistant = o0;
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).transitiveWarningHandler;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o1).b();
                case 2:
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).transitiveWarningHandler = o0;
                    return;
            }
        }
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).currentlyShownBalloon;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$c) o0).b();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.com.skydoves.balloon.Balloon) o0).D();
                case 3:
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = "app_uid_key";
                    i4 = ((api.android.os.BaseBundle) o0).getInt(o1);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).getVm();
                    o3 = ((api.android.view.View) o0).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o0);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    api.I2.FirewallRuleDetailsViewModel.j(o2, o3, i4, i5, i6, o7);
                case 3:
                    return;
                case 4:
                    i0 = 0;
                    o0 = null;
                    i1 = 3;
                    i2 = 0;
                    o2 = null;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, i0, o2, i1, o2);
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o0 = "app_uid_key";
                    i3 = ((api.android.os.BaseBundle) savedInstanceState).getInt(o0);
                    iA2 = api.e.f.U7;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.recyclerview.widget.RecyclerView.class);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).getVm();
                    o0 = ((api.I2.FirewallRuleDetailsViewModel) o0).getConfigurationLiveData();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$y.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$y) o2).$init(self, i3, savedInstanceState);
                    savedInstanceState = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$z.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$z) savedInstanceState).$init(o2);
                    ((api.g5.RealTimeLiveData) o0).observe(o1, savedInstanceState);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).getVm();
                    o2 = ((api.android.view.View) view).getContext();
                    view = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, view);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    api.I2.FirewallRuleDetailsViewModel.j(o1, o2, i3, i4, i5, o6);
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).e0();
                    return;
                case 2:
                    iA1 = 0;
                    view = null;
                    iA2 = 3;
                    i0 = 0;
                    o0 = null;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, iA1, o0, iA2, o0);
                    return;
            }
        }
    }

    /** p0()Lz/e; */
    public static Object p0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.CustomFirewallRulesScreen;
        return o0;
    }

    /** r0(ZLjava/lang/Boolean;ZIIII)Ljava/lang/String; */
    public static Object r0(Object self, int trafficFilteringAllowed, Object trafficFilteringAllowedByCustomRule, int trafficFilteringAllowedByGlobalRule, int trafficFilteringAllowedByCustomRuleDescription, int trafficFilteringAllowedByGlobalRuleDescription, int trafficFilteringBlockedByCustomRuleDescription, int trafficFilteringBlockedByGlobalRuleDescription) throws Throwable {
        Object oA1 = null, oA4 = null, oA5 = null, oA7 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (trafficFilteringAllowed != 0) { block = 3; continue; }
                case 1:
                    trafficFilteringAllowedByCustomRuleDescription = api.e.l.Y8;
                case 2:
                    trafficFilteringAllowedByGlobalRule = trafficFilteringAllowedByCustomRuleDescription;
                    block = 10; continue;
                case 3:
                    oA1 = api.java.lang.Boolean.TRUE;
                    trafficFilteringAllowed = api.kotlin.jvm.internal.Intrinsics.b(trafficFilteringAllowedByCustomRule, oA1);
                    if (trafficFilteringAllowed == 0) { block = 5; continue; }
                case 4:
                    block = 2; continue;
                case 5:
                    oA1 = api.java.lang.Boolean.FALSE;
                    trafficFilteringAllowed = api.kotlin.jvm.internal.Intrinsics.b(trafficFilteringAllowedByCustomRule, oA1);
                    if (trafficFilteringAllowed == 0) { block = 7; continue; }
                case 6:
                    trafficFilteringAllowedByGlobalRule = trafficFilteringBlockedByCustomRuleDescription;
                    block = 10; continue;
                case 7:
                    if (trafficFilteringAllowedByGlobalRule == 0) { block = 9; continue; }
                case 8:
                    trafficFilteringAllowedByGlobalRule = trafficFilteringAllowedByGlobalRuleDescription;
                    block = 10; continue;
                case 9:
                    trafficFilteringAllowedByGlobalRule = trafficFilteringBlockedByGlobalRuleDescription;
                case 10:
                    trafficFilteringAllowed = 0;
                    oA1 = null;
                    oA4 = new api.java.lang.Object[trafficFilteringAllowed];
                    trafficFilteringBlockedByCustomRuleDescription = 4;
                    trafficFilteringBlockedByGlobalRuleDescription = 0;
                    oA7 = null;
                    trafficFilteringAllowedByGlobalRuleDescription = 0;
                    oA5 = null;
                    trafficFilteringAllowedByCustomRule = self;
                    oA1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(trafficFilteringAllowedByCustomRule, trafficFilteringAllowedByGlobalRule, oA4, oA5, trafficFilteringBlockedByCustomRuleDescription, oA7);
                    return oA1;
            }
        }
    }

    /** s0()LI2/E; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.FirewallRuleDetailsViewModel.class);
        return o0;
    }

    /** t0(LH/u;)Z */
    public static int t0(Object self, Object customFirewallRule) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (customFirewallRule == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetOnWiFiIsAllowed();
                    block = 3; continue;
                case 2:
                    o1 = o0;
                case 3:
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i1 = i3;
                    block = 6; continue;
                case 5:
                    i1 = i2;
                case 6:
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    if (customFirewallRule == null) { block = 8; continue; }
                case 7:
                    o4 = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetOnWiFiIsAllowedWhenScreenTurnedOff();
                    block = 9; continue;
                case 8:
                    o4 = o0;
                case 9:
                    if (o4 == null) { block = 11; continue; }
                case 10:
                    i4 = i3;
                    block = 12; continue;
                case 11:
                    i4 = i2;
                case 12:
                    o4 = api.java.lang.Boolean.valueOf(i4);
                    if (customFirewallRule == null) { block = 14; continue; }
                case 13:
                    o5 = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetOnCellularIsAllowed();
                    block = 15; continue;
                case 14:
                    o5 = o0;
                case 15:
                    if (o5 == null) { block = 17; continue; }
                case 16:
                    i5 = i3;
                    block = 18; continue;
                case 17:
                    i5 = i2;
                case 18:
                    o5 = api.java.lang.Boolean.valueOf(i5);
                    if (customFirewallRule == null) { block = 20; continue; }
                case 19:
                    o6 = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetOnCellularIsAllowedWhenScreenTurnedOff();
                    block = 21; continue;
                case 20:
                    o6 = o0;
                case 21:
                    if (o6 == null) { block = 23; continue; }
                case 22:
                    i6 = i3;
                    block = 24; continue;
                case 23:
                    i6 = i2;
                case 24:
                    o6 = api.java.lang.Boolean.valueOf(i6);
                    if (customFirewallRule == null) { block = 26; continue; }
                case 25:
                    o0 = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetRoamingState();
                case 26:
                    if (o0 == null) { block = 28; continue; }
                case 27:
                    iA1 = i3;
                    block = 29; continue;
                case 28:
                    iA1 = i2;
                case 29:
                    customFirewallRule = api.java.lang.Boolean.valueOf(iA1);
                    customFirewallRule = new api.java.lang.Boolean[] {(api.java.lang.Boolean) o1, (api.java.lang.Boolean) o4, (api.java.lang.Boolean) o5, (api.java.lang.Boolean) o6, (api.java.lang.Boolean) customFirewallRule};
                    customFirewallRule = api.f7.q.p(customFirewallRule);
                    i0 = (customFirewallRule instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 32; continue; }
                case 30:
                    i0 = ((api.java.util.Collection) customFirewallRule).isEmpty();
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    i2 = i3;
                    block = 35; continue;
                case 32:
                    customFirewallRule = ((api.java.lang.Iterable) customFirewallRule).iterator();
                case 33:
                    i0 = ((api.java.util.Iterator) customFirewallRule).hasNext();
                    if (i0 == 0) { block = 31; continue; }
                case 34:
                    o0 = ((api.java.util.Iterator) customFirewallRule).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 != 0) { block = 33; continue; }
                case 35:
                    return i2;
            }
        }
    }

    /** u0(LH/u;)Z */
    public static int u0(Object self, Object customFirewallRule) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (customFirewallRule == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetOnWiFiIsAllowed();
                    block = 3; continue;
                case 2:
                    o1 = o0;
                case 3:
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = i3;
                case 6:
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    if (customFirewallRule == null) { block = 8; continue; }
                case 7:
                    o4 = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetOnWiFiIsAllowedWhenScreenTurnedOff();
                    block = 9; continue;
                case 8:
                    o4 = o0;
                case 9:
                    if (o4 == null) { block = 11; continue; }
                case 10:
                    i4 = i2;
                    block = 12; continue;
                case 11:
                    i4 = i3;
                case 12:
                    o4 = api.java.lang.Boolean.valueOf(i4);
                    if (customFirewallRule == null) { block = 14; continue; }
                case 13:
                    o5 = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetOnCellularIsAllowed();
                    block = 15; continue;
                case 14:
                    o5 = o0;
                case 15:
                    if (o5 == null) { block = 17; continue; }
                case 16:
                    i5 = i2;
                    block = 18; continue;
                case 17:
                    i5 = i3;
                case 18:
                    o5 = api.java.lang.Boolean.valueOf(i5);
                    if (customFirewallRule == null) { block = 20; continue; }
                case 19:
                    o6 = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetOnCellularIsAllowedWhenScreenTurnedOff();
                    block = 21; continue;
                case 20:
                    o6 = o0;
                case 21:
                    if (o6 == null) { block = 23; continue; }
                case 22:
                    i6 = i2;
                    block = 24; continue;
                case 23:
                    i6 = i3;
                case 24:
                    o6 = api.java.lang.Boolean.valueOf(i6);
                    if (customFirewallRule == null) { block = 26; continue; }
                case 25:
                    o0 = ((api.z1.PersistentCustomFirewallRuleBundle) customFirewallRule).getInternetRoamingState();
                case 26:
                    if (o0 == null) { block = 28; continue; }
                case 27:
                    iA1 = i2;
                    block = 29; continue;
                case 28:
                    iA1 = i3;
                case 29:
                    customFirewallRule = api.java.lang.Boolean.valueOf(iA1);
                    customFirewallRule = new api.java.lang.Boolean[] {(api.java.lang.Boolean) o1, (api.java.lang.Boolean) o4, (api.java.lang.Boolean) o5, (api.java.lang.Boolean) o6, (api.java.lang.Boolean) customFirewallRule};
                    customFirewallRule = api.f7.q.p(customFirewallRule);
                    i0 = (customFirewallRule instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 32; continue; }
                case 30:
                    i0 = ((api.java.util.Collection) customFirewallRule).isEmpty();
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    i2 = i3;
                    block = 35; continue;
                case 32:
                    customFirewallRule = ((api.java.lang.Iterable) customFirewallRule).iterator();
                case 33:
                    i0 = ((api.java.util.Iterator) customFirewallRule).hasNext();
                    if (i0 == 0) { block = 31; continue; }
                case 34:
                    o0 = ((api.java.util.Iterator) customFirewallRule).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 33; continue; }
                case 35:
                    return i2;
            }
        }
    }

    /** w0(LC5/b;I)V */
    public static void w0(Object self, Object configurationHolder, int appUid) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null, o17 = null, o18 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = appUid;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) o0).transitiveWarningHandler;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o3 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$B.$allocate();
                    o4 = configurationHolder;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$B) o3).$init(o4);
                    o17 = api.A2.TransitiveWarningBundle.$allocate();
                    o4 = ((api.t7.Functions$a) o3).invoke();
                    o4 = bridge.Runtime.cast(o4, api.I2.FirewallRuleDetailsViewModel$c.class);
                    i5 = 1;
                    if (o4 == null) { block = 15; continue; }
                case 5:
                    i4 = ((api.I2.FirewallRuleDetailsViewModel$c) o4).o();
                    if (i4 != i5) { block = 15; continue; }
                case 6:
                    o4 = ((api.t7.Functions$a) o3).invoke();
                    o4 = bridge.Runtime.cast(o4, api.I2.FirewallRuleDetailsViewModel$c.class);
                    if (o4 == null) { block = 15; continue; }
                case 7:
                    i4 = ((api.I2.FirewallRuleDetailsViewModel$c) o4).e();
                    if (i4 != i5) { block = 15; continue; }
                case 8:
                    o4 = ((api.t7.Functions$a) o3).invoke();
                    o4 = bridge.Runtime.cast(o4, api.I2.FirewallRuleDetailsViewModel$c.class);
                    if (o4 == null) { block = 14; continue; }
                case 9:
                    i4 = ((api.I2.FirewallRuleDetailsViewModel$c) o4).c();
                    if (i4 != i5) { block = 14; continue; }
                case 10:
                    o4 = ((api.t7.Functions$a) o3).invoke();
                    o4 = bridge.Runtime.cast(o4, api.I2.FirewallRuleDetailsViewModel$c.class);
                    if (o4 == null) { block = 13; continue; }
                case 11:
                    i4 = ((api.I2.FirewallRuleDetailsViewModel$c) o4).m();
                    if (i4 != i5) { block = 13; continue; }
                case 12:
                    i4 = api.e.l.x9;
                    block = 16; continue;
                case 13:
                    i4 = api.e.l.z9;
                    block = 16; continue;
                case 14:
                    i4 = api.e.l.w9;
                    block = 16; continue;
                case 15:
                    i4 = api.e.l.x9;
                case 16:
                    i6 = 0;
                    o6 = null;
                    o7 = new api.java.lang.Object[i6];
                    i18 = 0;
                    o18 = null;
                    if (i4 != 0) { block = 18; continue; }
                case 17:
                    o6 = o18;
                    block = 19; continue;
                case 18:
                    o6 = api.java.util.Arrays.copyOf(o7, i6);
                    o4 = ((api.android.content.Context) o2).getString(i4, o6);
                    i6 = 63;
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i6);
                    o6 = o4;
                case 19:
                    o4 = ((api.t7.Functions$a) o3).invoke();
                    o4 = bridge.Runtime.cast(o4, api.I2.FirewallRuleDetailsViewModel$c.class);
                    if (o4 == null) { block = 29; continue; }
                case 20:
                    i4 = ((api.I2.FirewallRuleDetailsViewModel$c) o4).c();
                    if (i4 != i5) { block = 29; continue; }
                case 21:
                    o4 = ((api.t7.Functions$a) o3).invoke();
                    o4 = bridge.Runtime.cast(o4, api.I2.FirewallRuleDetailsViewModel$c.class);
                    if (o4 == null) { block = 29; continue; }
                case 22:
                    i4 = ((api.I2.FirewallRuleDetailsViewModel$c) o4).o();
                    if (i4 != i5) { block = 29; continue; }
                case 23:
                    o4 = ((api.t7.Functions$a) o3).invoke();
                    o4 = bridge.Runtime.cast(o4, api.I2.FirewallRuleDetailsViewModel$c.class);
                    if (o4 == null) { block = 29; continue; }
                case 24:
                    i4 = ((api.I2.FirewallRuleDetailsViewModel$c) o4).e();
                    if (i4 != i5) { block = 29; continue; }
                case 25:
                    o4 = ((api.t7.Functions$a) o3).invoke();
                    o4 = bridge.Runtime.cast(o4, api.I2.FirewallRuleDetailsViewModel$c.class);
                    if (o4 == null) { block = 28; continue; }
                case 26:
                    i4 = ((api.I2.FirewallRuleDetailsViewModel$c) o4).m();
                    if (i4 != i5) { block = 28; continue; }
                case 27:
                    i4 = api.e.l.A9;
                    block = 30; continue;
                case 28:
                    i4 = api.e.l.y9;
                    block = 30; continue;
                case 29:
                    i4 = api.e.l.A9;
                case 30:
                    o7 = ((api.android.content.Context) o2).getText(i4);
                    o8 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$C.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$C) o8).$init(o0, o3, o2, i1);
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D) o2).$init(o3, o0, i1);
                    o9 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$E.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$E) o9).$init(o3);
                    i15 = 992;
                    i16 = 0;
                    o16 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    o4 = o17;
                    o5 = o6;
                    o6 = o7;
                    o7 = o8;
                    o8 = o2;
                    ((api.A2.TransitiveWarningBundle) o4).$init$2(o5, o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, o16);
                    o1 = api.f7.q.e(o17);
                    o2 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o2 == null) { block = 32; continue; }
                case 31:
                    o3 = api.A2.TransitiveWarningHandler.$allocate();
                    ((api.A2.TransitiveWarningHandler) o3).$init(o2, o1);
                    block = 33; continue;
                case 32:
                    o3 = o18;
                case 33:
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) o0).transitiveWarningHandler = o3;
                    return;
            }
        }
    }

    /** x0(Landroid/view/View;Ljava/lang/String;)V */
    public static void x0(Object self, Object anchor, Object message) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).currentlyShownBalloon;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$c) o0).a();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(anchor, o1);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$c) o0).b();
                    ((api.com.skydoves.balloon.Balloon) o0).D();
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o1 = api.com.skydoves.balloon.Balloon$b.$allocate();
                    ((api.com.skydoves.balloon.Balloon$b) o1).$init(o0);
                    ((api.com.skydoves.balloon.Balloon$b) o1).J = message;
                    iA2 = 1;
                    ((api.com.skydoves.balloon.Balloon$b) o1).m0 = iA2;
                    iA2 = 0;
                    message = null;
                    ((api.com.skydoves.balloon.Balloon$b) o1).n0 = iA2;
                    ((api.com.skydoves.balloon.Balloon$b) o1).o0 = iA2;
                    ((api.com.skydoves.balloon.Balloon$b) o1).s = iA2;
                    ((api.com.skydoves.balloon.Balloon$b) o1).t = iA2;
                    ((api.com.skydoves.balloon.Balloon$b) o1).d(iA2);
                    i2 = api.e.d.c;
                    iA2 = api.y3.DimensionExtensions.c(o0, i2, iA2);
                    ((api.com.skydoves.balloon.Balloon$b) o1).e(iA2);
                    iA2 = api.e.b.u;
                    iA2 = Float.floatToRawIntBits(api.y3.DimensionExtensions.b(o0, iA2));
                    ((api.com.skydoves.balloon.Balloon$b) o1).o(Float.intBitsToFloat(iA2));
                    iA2 = api.e.b.r;
                    iA2 = api.y3.ColorExtensions.a(o0, iA2);
                    ((api.com.skydoves.balloon.Balloon$b) o1).n(iA2);
                    iA2 = api.e.b.L;
                    iA2 = api.y3.DimensionExtensions.d(o0, iA2);
                    ((api.com.skydoves.balloon.Balloon$b) o1).i(iA2);
                    iA2 = api.e.b.M;
                    iA2 = api.y3.DimensionExtensions.d(o0, iA2);
                    ((api.com.skydoves.balloon.Balloon$b) o1).m(iA2);
                    iA2 = api.e.b.o;
                    iA2 = api.y3.ColorExtensions.a(o0, iA2);
                    ((api.com.skydoves.balloon.Balloon$b) o1).c(iA2);
                    message = ((api.com.skydoves.balloon.Balloon$b) o1).a();
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = message;
                    o3 = anchor;
                    api.com.skydoves.balloon.Balloon.n0(o2, o3, i4, i5, i6, o7);
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$c) o0).$init(anchor, message);
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment) self).currentlyShownBalloon = o0;
                    return;
            }
        }
    }

    /** y0(Ljava/util/List;Landroid/view/View;)V */
    public static void y0(Object self, Object appInfos, Object sourceView) throws Throwable {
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
                    o1 = api.kotlin.jvm.internal.Ref$G.$allocate();
                    ((api.kotlin.jvm.internal.Ref$G) o1).$init();
                    o2 = "";
                    ((api.kotlin.jvm.internal.Ref$G) o1).e = o2;
                    o4 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$F.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$F) o4).$init(appInfos, self, o1, o0);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Technical information dialog";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }
}
