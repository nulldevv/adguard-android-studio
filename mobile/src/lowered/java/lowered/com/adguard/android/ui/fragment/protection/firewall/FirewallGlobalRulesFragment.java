package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallGlobalRulesFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) */
public final class FirewallGlobalRulesFragment {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS; */
    public Object globalRuleSwitch;
    /** Landroid/widget/ImageView; */
    public Object titleIconImageView;
    /** Le7/g; */
    public Object o;
    /** LA2/b; */
    public Object transitiveWarningHandler;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$p.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$p) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$q) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$r) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.FirewallGlobalRuleViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$s.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$s) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$t.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$t) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).o = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) arg1).globalRuleSwitch;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;)LI2/C; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) arg1).getVm();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;ILandroid/os/Bundle;)V */
    public static void D(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;LC5/b;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) arg1).Q(arg2);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;LI2/C$b;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V */
    public static void F(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) arg1).R(arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void G(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) arg1).S(arg2, arg3);
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;Landroid/view/View;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) arg1).T(arg2);
        return;
    }

    /** I(Li2/j;)I */
    public static int I(Object self, Object firewallIconsState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$a.a;
                    iA1 = ((api.java.lang.Enum) firewallIconsState).ordinal();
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
                    firewallIconsState = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) firewallIconsState).$init();
                    throw (Throwable) firewallIconsState;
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

    /** J(Li2/j;)I */
    public static int J(Object self, Object firewallIconsState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$a.a;
                    iA1 = ((api.java.lang.Enum) firewallIconsState).ordinal();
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
                    firewallIconsState = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) firewallIconsState).$init();
                    throw (Throwable) firewallIconsState;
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

    /** K(Li2/j;)I */
    public static int K(Object self, Object firewallIconsState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$a.a;
                    iA1 = ((api.java.lang.Enum) firewallIconsState).ordinal();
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
                    firewallIconsState = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) firewallIconsState).$init();
                    throw (Throwable) firewallIconsState;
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

    /** L(Li2/j;)I */
    public static int L(Object self, Object firewallIconsState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$a.a;
                    iA1 = ((api.java.lang.Enum) firewallIconsState).ordinal();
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
                    firewallIconsState = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) firewallIconsState).$init();
                    throw (Throwable) firewallIconsState;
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

    /** M(Li2/j;)I */
    public static int M(Object self, Object firewallIconsState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$a.a;
                    iA1 = ((api.java.lang.Enum) firewallIconsState).ordinal();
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
                    firewallIconsState = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) firewallIconsState).$init();
                    throw (Throwable) firewallIconsState;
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

    /** Q(LC5/b;)V */
    public static void Q(Object self, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o15 = null, o16 = null, o17 = null;
        int i3 = 0, i4 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) o0).transitiveWarningHandler;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$d.$allocate();
                    o3 = configurationHolder;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$d) o2).$init(o3);
                    o16 = api.A2.TransitiveWarningBundle.$allocate();
                    i3 = api.e.l.W9;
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
                    i3 = api.e.l.V9;
                    o5 = ((api.android.content.Context) o1).getText(i3);
                    o6 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$e) o6).$init(o2, o0);
                    o7 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$f) o7).$init(o0);
                    o8 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$g) o8).$init(o2);
                    i14 = 736;
                    i15 = 0;
                    o15 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 1;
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
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) o0).transitiveWarningHandler = o3;
                    return;
            }
        }
    }

    /** S(Ljava/lang/String;Landroid/view/View;)V */
    public static void S(Object self, Object privacyUrl, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$n) o4).$init(self, sourceView);
                    o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$o) o5).$init(self);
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

    /** T(Landroid/view/View;)V */
    public static void T(Object self, Object sourceView) throws Throwable {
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

    /** N()Lz/e; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.GlobalFirewallRulesScreen;
        return o0;
    }

    /** O()LI2/C; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).o;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.FirewallGlobalRuleViewModel.class);
        return o0;
    }

    /** P(Z)V */
    public static void P(Object self, int state) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (state == 0) { block = 3; continue; }
                case 1:
                    oA1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).titleIconImageView;
                    if (oA1 == null) { block = 5; continue; }
                case 2:
                    i0 = api.e.e.q1;
                    ((api.android.widget.ImageView) oA1).setImageResource(i0);
                    block = 5; continue;
                case 3:
                    oA1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).titleIconImageView;
                    if (oA1 == null) { block = 5; continue; }
                case 4:
                    i0 = api.e.e.r1;
                    ((api.android.widget.ImageView) oA1).setImageResource(i0);
                case 5:
                    return;
            }
        }
    }

    /** R(LI2/C$b;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V */
    public static void R(Object self, Object configuration, Object wifiAccessView, Object wifiAccessWhenDevicesScreenTurnedOffView, Object cellularAccessView, Object cellularAccessWhenDevicesScreenTurnedOffView, Object roamingStateView) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).globalRuleSwitch;
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i4 = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).f();
                    o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$h) o5).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o0).w(i4, o5);
                    o4 = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).c();
                    api.X4.ViewColorStrategyExtensions.h(o0, o4);
                    i4 = api.e.e.p1;
                    api.p5.StartImage$a.a(o0, i4, i3, i2, o1);
                    o4 = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).c();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o0).setStartIconTintByColorStrategy(o4);
                case 2:
                    i0 = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).f();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).d();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    block = 6; continue;
                case 5:
                    i0 = i3;
                case 6:
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).P(i0);
                    o0 = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).c();
                    api.X4.ViewColorStrategyExtensions.h(wifiAccessView, o0);
                    i0 = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).o();
                    o4 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$i) o4).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) wifiAccessView).w(i0, o4);
                    o0 = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).j();
                    i0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).L(o0);
                    api.p5.StartImage$a.a(wifiAccessView, i0, i3, i2, o1);
                    wifiAccessView = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).c();
                    api.X4.ViewColorStrategyExtensions.h(wifiAccessWhenDevicesScreenTurnedOffView, wifiAccessView);
                    iA2 = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).p();
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$j) o0).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) wifiAccessWhenDevicesScreenTurnedOffView).w(iA2, o0);
                    wifiAccessView = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).k();
                    iA2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).M(wifiAccessView);
                    api.p5.StartImage$a.a(wifiAccessWhenDevicesScreenTurnedOffView, iA2, i3, i2, o1);
                    wifiAccessView = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).c();
                    api.X4.ViewColorStrategyExtensions.h(cellularAccessView, wifiAccessView);
                    iA2 = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).a();
                    wifiAccessWhenDevicesScreenTurnedOffView = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$k) wifiAccessWhenDevicesScreenTurnedOffView).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) cellularAccessView).w(iA2, wifiAccessWhenDevicesScreenTurnedOffView);
                    wifiAccessView = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).g();
                    iA2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).I(wifiAccessView);
                    api.p5.StartImage$a.a(cellularAccessView, iA2, i3, i2, o1);
                    wifiAccessView = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).c();
                    api.X4.ViewColorStrategyExtensions.h(cellularAccessWhenDevicesScreenTurnedOffView, wifiAccessView);
                    iA2 = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).b();
                    wifiAccessWhenDevicesScreenTurnedOffView = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$l) wifiAccessWhenDevicesScreenTurnedOffView).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) cellularAccessWhenDevicesScreenTurnedOffView).w(iA2, wifiAccessWhenDevicesScreenTurnedOffView);
                    wifiAccessView = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).h();
                    iA2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).J(wifiAccessView);
                    api.p5.StartImage$a.a(cellularAccessWhenDevicesScreenTurnedOffView, iA2, i3, i2, o1);
                    wifiAccessView = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).c();
                    api.X4.ViewColorStrategyExtensions.h(roamingStateView, wifiAccessView);
                    iA2 = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).m();
                    wifiAccessWhenDevicesScreenTurnedOffView = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$m) wifiAccessWhenDevicesScreenTurnedOffView).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) roamingStateView).w(iA2, wifiAccessWhenDevicesScreenTurnedOffView);
                    configuration = ((api.I2.FirewallGlobalRuleViewModel$b) configuration).i();
                    iA1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).K(configuration);
                    api.p5.StartImage$a.a(roamingStateView, iA1, i3, i2, o1);
                    configuration = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).transitiveWarningHandler;
                    if (configuration == null) { block = 8; continue; }
                case 7:
                    ((api.A2.TransitiveWarningHandler) configuration).c();
                case 8:
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).N();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.Q0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).transitiveWarningHandler;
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
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).getVm();
        ((api.I2.FirewallGlobalRuleViewModel) o0).g();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i8 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.V5;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.ImageView.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).titleIconImageView = savedInstanceState;
        iA2 = api.e.f.G5;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) savedInstanceState).setEnabled(i0);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).globalRuleSwitch = savedInstanceState;
        iA2 = api.e.f.W9;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o3 = savedInstanceState;
        o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o3).setEnabled(i0);
        o1 = "apply(...)";
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o1);
        iA2 = api.e.f.Y9;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o4 = savedInstanceState;
        o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o4).setEnabled(i0);
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o1);
        iA2 = api.e.f.N1;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o5 = savedInstanceState;
        o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o5).setEnabled(i0);
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o1);
        iA2 = api.e.f.P1;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o6 = savedInstanceState;
        o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o6).setEnabled(i0);
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o1);
        iA2 = api.e.f.p8;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o7 = savedInstanceState;
        o7 = bridge.Runtime.cast(o7, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o7).setEnabled(i0);
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o1);
        iA2 = api.e.f.X9;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o0 = "findViewById(...)";
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
        i1 = api.e.f.Z9;
        o1 = ((api.android.view.View) view).findViewById(i1);
        api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
        i2 = api.e.f.O1;
        o2 = ((api.android.view.View) view).findViewById(i2);
        api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
        i8 = api.e.f.Q1;
        o8 = ((api.android.view.View) view).findViewById(i8);
        api.kotlin.jvm.internal.Intrinsics.f(o8, o0);
        o9 = new api.android.view.View[] {(api.android.view.View) savedInstanceState, (api.android.view.View) o1, (api.android.view.View) o2, (api.android.view.View) o8};
        iA2 = api.e.f.x7;
        view = ((api.android.view.View) view).findViewById(iA2);
        api.kotlin.jvm.internal.Intrinsics.f(view, o0);
        o8 = view;
        o8 = bridge.Runtime.cast(o8, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        view = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).getVm();
        view = ((api.I2.FirewallGlobalRuleViewModel) view).getLiveData();
        savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$b.$allocate();
        o1 = o0;
        o2 = self;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$b) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9);
        o1 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$c) o1).$init(o0);
        ((api.androidx.lifecycle.LiveData) view).observe(savedInstanceState, o1);
        view = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).getVm();
        ((api.I2.FirewallGlobalRuleViewModel) view).g();
        view = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment) self).getVm();
        iA2 = 0;
        savedInstanceState = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, savedInstanceState, i0, savedInstanceState);
        return;
    }
}
