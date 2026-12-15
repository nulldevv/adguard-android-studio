package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt (com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) */
public final class AppRulesFragment {
    /** Le7/g; */
    public Object iconCache;
    /** Le7/g; */
    public Object n;
    /** LA2/b; */
    public Object transitiveWarningHandler;
    /** LN4/Q; */
    public Object assistant;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recyclerView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object preloader;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$w.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$w) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).iconCache = o0;
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$x.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$x) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$y.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$y) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$z.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$z) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.FirewallAppRulesViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$A.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$A) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$B.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$B) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).n = o0;
        return;
    }

    /** B(LL4/b;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.f0(arg1, arg2);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)LN4/Q; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) arg1).assistant;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)Lx5/n; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) arg1).getIconCache();
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) arg1).preloader;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) arg1).recyclerView;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LX4/a;Z)LX4/a; */
    public static Object G(Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) arg1).a0(arg2, arg3);
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)LA2/b; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)LI2/B; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) arg1).getVm();
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ILandroid/os/Bundle;)V */
    public static void J(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;I)V */
    public static void K(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) arg1).c0(arg2);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LN4/Q;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) arg1).assistant = arg2;
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Landroid/view/View;Ljava/lang/String;LI2/B$g;)V */
    public static void M(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) arg1).d0(arg2, arg3, arg4);
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LC5/a;)LN4/Q; */
    public static Object N(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) arg1).g0(arg2);
        return arg1;
    }

    /** O(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LC5/a;)V */
    public static void O(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) arg1).h0(arg2);
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LX4/a;Landroid/view/View;)V */
    public static void P(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) arg1).i0(arg2, arg3);
        return;
    }

    /** Q(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)V */
    public static void Q(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) arg1).j0();
        return;
    }

    /** R(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void R(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) arg1).k0(arg2, arg3);
        return;
    }

    /** S(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Landroid/view/View;)V */
    public static void S(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) arg1).l0(arg2);
        return;
    }

    /** Z()Lx5/n; */
    public static Object getIconCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).iconCache;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.MemCache.class);
        return o0;
    }

    /** e0(Landroid/widget/ImageView;)V */
    public static void e0(Object self, Object option) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.h.f;
        o1 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$n) o1).$init(self, option);
        o0 = api.L4.PopupPackager$f.a(option, i0, o1);
        o1 = api.i2.a.$allocate();
        ((api.i2.a) o1).$init(o0);
        ((api.android.view.View) option).setOnClickListener(o1);
        return;
    }

    /** f0(LL4/b;Landroid/view/View;)V */
    public static void f0(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** j0()V */
    public static void j0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o1).$init(o0);
                    i0 = api.e.l.T8;
                    o0 = ((api.a5.AbstractSnackBuilder) o1).r(i0);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    i1 = -1;
                    o0 = ((api.a5.AbstractSnackBuilder) o0).k(i1);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) o0).y();
                    return;
            }
        }
    }

    /** k0(Ljava/lang/String;Landroid/view/View;)V */
    public static void k0(Object self, Object privacyUrl, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$u.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$u) o4).$init(self, sourceView);
                    o5 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$v.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$v) o5).$init(self);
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

    /** l0(Landroid/view/View;)V */
    public static void l0(Object self, Object sourceView) throws Throwable {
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

    /** n0(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LI2/B$c;Lkotlin/jvm/functions/Function1;LX4/a;ILjava/lang/Object;)Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b; */
    public static Object n0(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 1;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) arg1).m0(arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** p0(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Ljava/util/List;Ly4/b;Lkotlin/jvm/functions/Function1;LX4/a;ILjava/lang/Object;)Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e; */
    public static Object p0(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 2;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    iA3 = 0;
                    arg4 = null;
                case 2:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) arg1).o0(arg2, arg3, arg4, arg5);
                    return arg1;
            }
        }
    }

    /** T(Li2/j;)I */
    public static int T(Object self, Object iconState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$k.a;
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

    /** U(Li2/j;)I */
    public static int U(Object self, Object iconState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$k.a;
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

    /** V(Li2/j;)I */
    public static int V(Object self, Object iconState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$k.a;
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

    /** W(Li2/j;)I */
    public static int W(Object self, Object iconState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$k.a;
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

    /** X(Li2/j;)I */
    public static int X(Object self, Object iconState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$k.a;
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

    /** Y()Lz/e; */
    public static Object Y(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.CustomFirewallRulesScreen;
        return o0;
    }

    /** a0(LX4/a;Z)LX4/a; */
    public static Object a0(Object self, Object screenColorStrategy, int trafficFilteringAllowed) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (trafficFilteringAllowed == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    screenColorStrategy = api.X4.ColorStrategy.GrayedOut;
                case 3:
                    return screenColorStrategy;
            }
        }
    }

    /** b0()LI2/B; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).n;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.FirewallAppRulesViewModel.class);
        return o0;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).Y();
        return o0;
    }

    /** c0(I)V */
    public static void c0(Object self, int uid) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        i0 = api.e.f.t;
        o1 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o1).$init();
        o2 = "app_uid_key";
        ((api.android.os.BaseBundle) o1).putInt(o2, uid);
        oA1 = api.e7.Unit.a;
        ((api.Z4.NavigationFragment) self).o(i0, o1);
        return;
    }

    /** d0(Landroid/view/View;Ljava/lang/String;LI2/B$g;)V */
    public static void d0(Object self, Object view, Object label, Object firewallAppSettings) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        o0 = view;
        o0 = bridge.Runtime.cast(o0, api.p5.MiddleTextBlock.class);
        ((api.p5.MiddleTextBlock) o0).setMiddleTitle$2(label);
        label = view;
        label = bridge.Runtime.cast(label, api.p5.FirstBottomImage.class);
        o0 = ((api.I2.FirewallAppRulesViewModel$g) firewallAppSettings).d();
        i0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).W(o0);
        i1 = 0;
        o1 = null;
        i2 = 2;
        i3 = 0;
        o3 = null;
        api.p5.FirstBottomImage$a.a(label, i0, i1, i2, o3);
        label = view;
        label = bridge.Runtime.cast(label, api.p5.SecondBottomImage.class);
        o0 = ((api.I2.FirewallAppRulesViewModel$g) firewallAppSettings).e();
        i0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).X(o0);
        api.p5.SecondBottomImage$a.a(label, i0, i1, i2, o3);
        label = view;
        label = bridge.Runtime.cast(label, api.p5.ThirdBottomImage.class);
        o0 = ((api.I2.FirewallAppRulesViewModel$g) firewallAppSettings).a();
        i0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).T(o0);
        api.p5.ThirdBottomImage$a.a(label, i0, i1, i2, o3);
        label = view;
        label = bridge.Runtime.cast(label, api.p5.FourthBottomImage.class);
        o0 = ((api.I2.FirewallAppRulesViewModel$g) firewallAppSettings).b();
        i0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).U(o0);
        api.p5.FourthBottomImage$a.a(label, i0, i1, i2, o3);
        view = bridge.Runtime.cast(view, api.p5.FifthBottomImage.class);
        label = ((api.I2.FirewallAppRulesViewModel$g) firewallAppSettings).c();
        iA2 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).V(label);
        api.p5.FifthBottomImage$a.a(view, iA2, i1, i2, o3);
        return;
    }

    /** g0(LC5/a;)LN4/Q; */
    public static Object g0(Object self, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).recyclerView;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 2:
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o) o2).$init(self, configurationHolder);
                    iA1 = 2;
                    configurationHolder = api.N4.LinearRecyclerPackager$K.d(o0, o1, o2, iA1, o1);
                    return configurationHolder;
            }
        }
    }

    /** h0(LC5/a;)V */
    public static void h0(Object self, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null, o16 = null, o17 = null;
        int i3 = 0, i4 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) o0).transitiveWarningHandler;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$p.$allocate();
                    o3 = configurationHolder;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$p) o2).$init(o3);
                    o16 = api.A2.TransitiveWarningBundle.$allocate();
                    i3 = api.e.l.X8;
                    i4 = 0;
                    o4 = null;
                    o5 = new api.java.lang.Object[i4];
                    i17 = 0;
                    o17 = null;
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    o4 = o17;
                    block = 7; continue;
                case 6:
                    o4 = api.java.util.Arrays.copyOf(o5, i4);
                    o3 = ((api.android.content.Context) o1).getString(i3, o4);
                    i4 = 63;
                    o3 = api.androidx.core.text.HtmlCompat.fromHtml(o3, i4);
                    o4 = o3;
                case 7:
                    i3 = api.e.l.W8;
                    o5 = ((api.android.content.Context) o1).getText(i3);
                    o6 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$q) o6).$init(o2, o0);
                    o7 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$r) o7).$init(o0);
                    o8 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$s) o8).$init(o2);
                    i14 = 992;
                    i15 = 0;
                    o15 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = o16;
                    ((api.A2.TransitiveWarningBundle) o3).$init$2(o4, o5, o6, o7, o8, o9, o10, i11, i12, i13, i14, o15);
                    o1 = api.f7.q.e(o16);
                    o2 = ((api.androidx.fragment.app.Fragment) self).getParentFragment();
                    if (o2 == null) { block = 10; continue; }
                case 8:
                    o2 = ((api.androidx.fragment.app.Fragment) o2).getView();
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    o3 = api.A2.TransitiveWarningHandler.$allocate();
                    ((api.A2.TransitiveWarningHandler) o3).$init(o2, o1);
                    block = 11; continue;
                case 10:
                    o3 = o17;
                case 11:
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) o0).transitiveWarningHandler = o3;
                    return;
            }
        }
    }

    /** i0(LX4/a;Landroid/view/View;)V */
    public static void i0(Object self, Object colorStrategy, Object sourceView) throws Throwable {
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
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).getVm();
                    o1 = ((api.I2.FirewallAppRulesViewModel) o1).v();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).getVm();
                    o2 = ((api.I2.FirewallAppRulesViewModel) o2).u();
                    o4 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t) o4).$init(o1, self, colorStrategy, o2);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Add a new firewall app rule";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** m0(LI2/B$c;Lkotlin/jvm/functions/Function1;LX4/a;)Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b; */
    public static Object m0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i1 = 0, i2 = 0, i3 = 0, i7 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.I2.FirewallAppRulesViewModel$c) arg1).a();
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o4 = o0;
                    block = 5; continue;
                case 4:
                    o0 = ((api.I2.FirewallAppRulesViewModel$c) arg1).a();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    o0 = api.g.AppExtensions.a(o0, o1);
                    block = 3; continue;
                case 5:
                    o0 = api.C5.OptionalHolder.$allocate();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    ((api.C5.OptionalHolder) o0).$init(o2, i1, o2);
                    i3 = ((api.I2.FirewallAppRulesViewModel$c) arg1).d();
                    o12 = ((api.I2.FirewallAppRulesViewModel$c) arg1).b();
                    o1 = ((api.I2.FirewallAppRulesViewModel$c) arg1).a();
                    o13 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o13).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.h.AppsProvider$d.class);
                    o14 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$g.$allocate();
                    o7 = ((api.h.AppsProvider$d) o2).a();
                    o8 = ((api.h.AppsProvider$d) o2).b();
                    i9 = ((api.h.AppsProvider$d) o2).c();
                    o5 = o14;
                    o6 = self;
                    o10 = o0;
                    o11 = arg3;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$g) o5).$init(o6, o7, o8, i9, o10, o11);
                    ((api.java.util.Collection) o13).add(o14);
                    block = 6; continue;
                case 8:
                    i7 = ((api.I2.FirewallAppRulesViewModel$c) arg1).c();
                    o9 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b.$allocate();
                    o1 = o9;
                    o2 = self;
                    o5 = o12;
                    o6 = o13;
                    o8 = arg3;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b) o1).$init(o2, i3, o4, o5, o6, i7, o8);
                    ((api.C5.OptionalHolder) o0).e(o9);
                    return o9;
            }
        }
    }

    /** o0(Ljava/util/List;Ly4/b;Lkotlin/jvm/functions/Function1;LX4/a;)Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e; */
    public static Object o0(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i2 = 0, i3 = 0, i4 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg3;
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o5 = o1;
                    block = 5; continue;
                case 4:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    o1 = api.g.AppExtensions.a(o0, o1);
                    block = 3; continue;
                case 5:
                    o1 = api.C5.OptionalHolder.$allocate();
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    ((api.C5.OptionalHolder) o1).$init(o3, i2, o3);
                    o2 = api.f7.q.l0(arg1);
                    o2 = bridge.Runtime.cast(o2, api.h.AppsProvider$d.class);
                    i4 = ((api.h.AppsProvider$d) o2).c();
                    o13 = api.C5.Holder.$allocate();
                    o2 = api.java.lang.Boolean.FALSE;
                    ((api.C5.Holder) o13).$init(o2);
                    o14 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o14).$init(i2);
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.h.AppsProvider$d.class);
                    o3 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$f.$allocate();
                    o8 = ((api.h.AppsProvider$d) o2).a();
                    o9 = ((api.h.AppsProvider$d) o2).b();
                    i10 = ((api.h.AppsProvider$d) o2).c();
                    o6 = o3;
                    o7 = self;
                    o11 = o1;
                    o12 = arg4;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$f) o6).$init(o7, o8, o9, i10, o11, o12);
                    ((api.java.util.Collection) o14).add(o3);
                    block = 6; continue;
                case 8:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e.$allocate();
                    o2 = o0;
                    o3 = self;
                    o6 = o13;
                    o7 = o14;
                    o8 = arg2;
                    o9 = arg4;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e) o2).$init(o3, i4, o5, o6, o7, o8, o9);
                    return o0;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.P0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).assistant = o0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).transitiveWarningHandler = o0;
        return;
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).getVm();
        ((api.I2.FirewallAppRulesViewModel) o0).r();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.f.m2;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    i0 = api.e.f.V5;
                    o0 = ((api.android.view.View) savedInstanceState).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
                    i1 = api.e.f.i7;
                    o1 = ((api.android.view.View) savedInstanceState).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).e0(o1);
                case 2:
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i2 = api.e.f.l2;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o2 = api.f7.q.e(o2);
                    o2 = api.e7.Tuples$t.a(o1, o2);
                    o2 = api.f7.L.e(o2);
                    i3 = api.e.f.V5;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    i4 = api.e.f.z9;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    i5 = api.e.f.m9;
                    o5 = api.java.lang.Integer.valueOf(i5);
                    o3 = new api.java.lang.Integer[] {(api.java.lang.Integer) o3, (api.java.lang.Integer) o4, (api.java.lang.Integer) o5};
                    o3 = api.f7.q.p(o3);
                    o1 = api.e7.Tuples$t.a(o1, o3);
                    o1 = api.f7.L.e(o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) savedInstanceState).i(o2, o1);
                    i1 = api.e.f.U7;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o2 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).recyclerView = o1;
                    i1 = api.e.f.u7;
                    view = ((api.android.view.View) view).findViewById(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(view, o2);
                    view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).preloader = view;
                    view = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).getVm();
                    view = ((api.I2.FirewallAppRulesViewModel) view).getAppsLiveData();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$l) o2).$init(self, o0, savedInstanceState);
                    savedInstanceState = api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$m) savedInstanceState).$init(o2);
                    ((api.g5.RealTimeLiveData) view).observe(o1, savedInstanceState);
                    view = ((api.com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment) self).getVm();
                    iA2 = 1;
                    i0 = 0;
                    o0 = null;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, o0, iA2, o0);
                    return;
            }
        }
    }
}
