package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) */
public final class FirewallFragment {
    /** Le7/g; */
    public Object m;
    /** LA2/b; */
    public Object transitiveWarningHandler;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$u.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$u) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$v.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$v) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$w.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$w) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.FirewallViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$x.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$x) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$y.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$y) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).m = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment;)LI2/F; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) arg1).getVm();
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment;Landroid/widget/ImageView;Z)V */
    public static void C(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) arg1).O(arg2, arg3);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment;LC5/b;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) arg1).T(arg2);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment;LI2/F$b;Landroid/widget/TextView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;Landroid/widget/ImageView;)V */
    public static void E(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) arg1).U(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void F(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) arg1).V(arg2, arg3);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment;Landroid/view/View;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) arg1).W(arg2);
        return;
    }

    /** H(Li2/j;)I */
    public static int H(Object self, Object firewallIconsState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$b.a;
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

    /** I(Li2/j;)I */
    public static int I(Object self, Object firewallIconsState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$b.a;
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

    /** J(Li2/j;)I */
    public static int J(Object self, Object firewallIconsState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$b.a;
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

    /** K(Li2/j;)I */
    public static int K(Object self, Object firewallIconsState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$b.a;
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

    /** L(Li2/j;)I */
    public static int L(Object self, Object firewallIconsState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$b.a;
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

    /** T(LC5/b;)V */
    public static void T(Object self, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null, o16 = null;
        int i3 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) o0).transitiveWarningHandler;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$l.$allocate();
                    o3 = configurationHolder;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$l) o2).$init(o3);
                    i3 = api.e.l.La;
                    o5 = ((api.android.content.Context) o1).getText(i3);
                    i3 = api.e.l.Ka;
                    o6 = ((api.android.content.Context) o1).getText(i3);
                    o1 = api.A2.TransitiveWarningBundle.$allocate();
                    o7 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$m) o7).$init(o0, o2);
                    o8 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$n.e;
                    o9 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$o) o9).$init(o2);
                    o11 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$p) o11).$init(o0);
                    i15 = 672;
                    i16 = 0;
                    o16 = null;
                    i10 = 0;
                    o10 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 1;
                    i14 = 0;
                    o14 = null;
                    o4 = o1;
                    ((api.A2.TransitiveWarningBundle) o4).$init$2(o5, o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, o16);
                    o1 = api.f7.q.e(o1);
                    o2 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    o3 = api.A2.TransitiveWarningHandler.$allocate();
                    ((api.A2.TransitiveWarningHandler) o3).$init(o2, o1);
                    block = 7; continue;
                case 6:
                    i3 = 0;
                    o3 = null;
                case 7:
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) o0).transitiveWarningHandler = o3;
                    return;
            }
        }
    }

    /** V(Ljava/lang/String;Landroid/view/View;)V */
    public static void V(Object self, Object privacyUrl, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$s) o4).$init(self, sourceView);
                    o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$t.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$t) o5).$init(self);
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

    /** W(Landroid/view/View;)V */
    public static void W(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o8 = null;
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
                    i3 = api.e.l.lv;
                    i4 = api.e.l.kv;
                    i5 = api.e.l.jv;
                    i7 = 32;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    o2 = sourceView;
                    api.B2.RelatedToUsageAccessExtensions.b(o0, o1, o2, i3, i4, i5, o6, i7, o8);
                    return;
            }
        }
    }

    /** M()Lz/e; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.FirewallScreen;
        return o0;
    }

    /** N()LI2/F; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.FirewallViewModel.class);
        return o0;
    }

    /** O(Landroid/widget/ImageView;Z)V */
    public static void O(Object self, Object firewallIcon, int enabled) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (enabled == 0) { block = 2; continue; }
                case 1:
                    enabled = api.e.e.n1;
                    ((api.android.widget.ImageView) firewallIcon).setImageResource(enabled);
                    block = 3; continue;
                case 2:
                    enabled = api.e.e.o1;
                    ((api.android.widget.ImageView) firewallIcon).setImageResource(enabled);
                case 3:
                    return;
            }
        }
    }

    /** P(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LI2/F$b;)V */
    public static void P(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = ((api.I2.FirewallViewModel$b) arg2).getCustomFirewallRuleEnabled();
        o1 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$i) o1).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg1).u(i0, o1);
        i0 = api.e.e.c0;
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        api.p5.StartImage$a.a(arg1, i0, i3, i1, o2);
        o0 = ((api.I2.FirewallViewModel$b) arg2).getCustomRulesColorStrategy();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg1).setStartIconTintByColorStrategy(o0);
        arg2 = ((api.I2.FirewallViewModel$b) arg2).getCustomRulesColorStrategy();
        api.X4.ViewColorStrategyExtensions.h(arg1, arg2);
        return;
    }

    /** Q(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;LI2/F$b;)V */
    public static void Q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = ((api.I2.FirewallViewModel$b) arg2).getGlobalFirewallRuleEnabled();
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$j) o2).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII) arg1).s(i1, o2);
                    o1 = ((api.I2.FirewallViewModel$b) arg2).getIconForWifiInternetAccessState();
                    i1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).K(o1);
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    api.p5.FirstBottomImage$a.a(arg1, i1, i2, i3, o4);
                    o1 = ((api.I2.FirewallViewModel$b) arg2).getIconForWifiInternetAccessWhenScreenTurnedOffState();
                    i1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).L(o1);
                    api.p5.SecondBottomImage$a.a(arg1, i1, i2, i3, o4);
                    o1 = ((api.I2.FirewallViewModel$b) arg2).getIconForCellularInternetAccessState();
                    i1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).H(o1);
                    api.p5.ThirdBottomImage$a.a(arg1, i1, i2, i3, o4);
                    o1 = ((api.I2.FirewallViewModel$b) arg2).getIconForCellularInternetAccessWhenScreenTurnedOffState();
                    i1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).I(o1);
                    api.p5.FourthBottomImage$a.a(arg1, i1, i2, i3, o4);
                    o1 = ((api.I2.FirewallViewModel$b) arg2).getIconForRoamingInternetState();
                    i1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).J(o1);
                    api.p5.FifthBottomImage$a.a(arg1, i1, i2, i3, o4);
                    i1 = ((api.I2.FirewallViewModel$b) arg2).getFirewallEnabled();
                    if (i1 == 0) { block = 19; continue; }
                case 1:
                    i1 = ((api.I2.FirewallViewModel$b) arg2).getGlobalFirewallRuleEnabled();
                    if (i1 == 0) { block = 18; continue; }
                case 2:
                    o1 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a$d.b;
                    i5 = ((api.I2.FirewallViewModel$b) arg2).getWifiInternetAccessAllowed();
                    i5 = i5 ^ i0;
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = o4;
                case 5:
                    o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a$e.b;
                    i6 = ((api.I2.FirewallViewModel$b) arg2).getWifiInternetAccessAllowedWhenDeviceScreenTurnedOff();
                    i6 = i6 ^ i0;
                    if (i6 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o5 = o4;
                case 8:
                    o6 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a$a.b;
                    i7 = ((api.I2.FirewallViewModel$b) arg2).getCellularInternetAccessAllowed();
                    i7 = i7 ^ i0;
                    if (i7 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o6 = o4;
                case 11:
                    o7 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a$b.b;
                    i8 = ((api.I2.FirewallViewModel$b) arg2).getCellularInternetAccessAllowedWhenDeviceScreenTurnedOff();
                    i8 = i8 ^ i0;
                    if (i8 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o7 = o4;
                case 14:
                    o8 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a$c.b;
                    i9 = ((api.I2.FirewallViewModel$b) arg2).getRoamingInternetState();
                    i9 = i9 ^ i0;
                    if (i9 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    o8 = o4;
                case 17:
                    i9 = 5;
                    o9 = new api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a[i9];
                    ((Object[]) o9)[i2] = o1;
                    ((Object[]) o9)[i0] = o5;
                    ((Object[]) o9)[i3] = o6;
                    i0 = 3;
                    ((Object[]) o9)[i0] = o7;
                    i0 = 4;
                    ((Object[]) o9)[i0] = o8;
                    o0 = api.f7.q.r(o9);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).X(o0);
                    block = 20; continue;
                case 18:
                    i6 = api.e.l.U9;
                    o7 = new api.java.lang.Object[i2];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o5, i6, o7, o8, i9, o10);
                    block = 20; continue;
                case 19:
                    i6 = api.e.l.S9;
                    o7 = new api.java.lang.Object[i2];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o5, i6, o7, o8, i9, o10);
                case 20:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII) arg1).setMiddleSummary(o0);
                    i0 = api.e.e.p1;
                    api.p5.StartImage$a.a(arg1, i0, i2, i3, o4);
                    o0 = ((api.I2.FirewallViewModel$b) arg2).getGlobalRulesColorStrategy();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII) arg1).setStartIconTintByColorStrategy(o0);
                    arg2 = ((api.I2.FirewallViewModel$b) arg2).getGlobalRulesColorStrategy();
                    api.X4.ViewColorStrategyExtensions.h(arg1, arg2);
                    return;
            }
        }
    }

    /** R(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LI2/F$b;)V */
    public static void R(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = ((api.I2.FirewallViewModel$b) arg2).getNotificationEnabled();
        o1 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$k) o1).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg1).u(i0, o1);
        i0 = api.e.e.o0;
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        api.p5.StartImage$a.a(arg1, i0, i3, i1, o2);
        o0 = ((api.I2.FirewallViewModel$b) arg2).getNotificationsColorStrategy();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg1).setStartIconTintByColorStrategy(o0);
        arg2 = ((api.I2.FirewallViewModel$b) arg2).getNotificationsColorStrategy();
        api.X4.ViewColorStrategyExtensions.h(arg1, arg2);
        return;
    }

    /** S(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LI2/F$b;)V */
    public static void S(Object self, Object arg1, Object arg2) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = api.e.e.O0;
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        api.p5.StartImage$a.a(arg1, i0, i3, i1, o2);
        arg2 = ((api.I2.FirewallViewModel$b) arg2).getQuickActionColorStrategy();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setStartIconTintByColorStrategy(arg2);
        return;
    }

    /** U(LI2/F$b;Landroid/widget/TextView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;Landroid/widget/ImageView;)V */
    public static void U(Object self, Object configuration, Object summary, Object mainFirewallSwitch, Object globalRulesView, Object customFirewallRulesView, Object quickActionsView, Object notificationView, Object firewallIcon) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) summary).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = api.e.l.Ja;
                    i2 = 0;
                    o2 = null;
                    o3 = new api.java.lang.Object[i2];
                    o0 = api.y3.StringExtensions.a(o0, i1, o3);
                    ((api.android.widget.TextView) summary).setText(o0);
                    iA2 = ((api.I2.FirewallViewModel$b) configuration).getUsageStatsAccess();
                    if (iA2 != 0) { block = 4; continue; }
                case 1:
                    summary = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).transitiveWarningHandler;
                    if (summary == null) { block = 3; continue; }
                case 2:
                    ((api.A2.TransitiveWarningHandler) summary).c();
                case 3:
                    summary = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$q) summary).$init(mainFirewallSwitch, self, configuration);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) mainFirewallSwitch).w(i2, summary);
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).O(firewallIcon, i2);
                    block = 7; continue;
                case 4:
                    summary = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).transitiveWarningHandler;
                    if (summary == null) { block = 6; continue; }
                case 5:
                    ((api.A2.TransitiveWarningHandler) summary).b();
                case 6:
                    iA2 = ((api.I2.FirewallViewModel$b) configuration).getFirewallEnabled();
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$r) o0).$init(self, firewallIcon);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) mainFirewallSwitch).w(iA2, o0);
                    iA2 = ((api.I2.FirewallViewModel$b) configuration).getFirewallEnabled();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).O(firewallIcon, iA2);
                case 7:
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).P(customFirewallRulesView, configuration);
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).Q(globalRulesView, configuration);
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).S(quickActionsView, configuration);
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).R(notificationView, configuration);
                    return;
            }
        }
    }

    /** X(Ljava/util/List;)Ljava/lang/String; */
    public static Object X(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    i2 = 1;
                    if (i0 == i2) { block = 9; continue; }
                case 2:
                    i3 = 2;
                    if (i0 == i3) { block = 8; continue; }
                case 3:
                    i4 = 3;
                    if (i0 == i4) { block = 7; continue; }
                case 4:
                    i5 = 4;
                    if (i0 == i5) { block = 6; continue; }
                case 5:
                    i7 = api.e.l.T9;
                    o8 = new api.java.lang.Object[i1];
                    i10 = 4;
                    i11 = 0;
                    o11 = null;
                    i9 = 0;
                    o9 = null;
                    o6 = self;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o6, i7, o8, o9, i10, o11);
                    block = 11; continue;
                case 6:
                    i5 = api.e.l.R9;
                    o0 = ((api.java.util.List) arg1).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a.class);
                    o1 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$G.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$G) o1).$init(self);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a) o0).a(o1);
                    o1 = ((api.java.util.List) arg1).get(i2);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a.class);
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$H.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$H) o2).$init(self);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a) o1).a(o2);
                    o2 = ((api.java.util.List) arg1).get(i3);
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a.class);
                    o3 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$I.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$I) o3).$init(self);
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a) o2).a(o3);
                    arg1 = ((api.java.util.List) arg1).get(i4);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a.class);
                    o3 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$z.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$z) o3).$init(self);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a) arg1).a(o3);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) arg1};
                    i4 = 4;
                    iA1 = 0;
                    arg1 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    i1 = i5;
                    o5 = arg1;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    block = 11; continue;
                case 7:
                    i4 = api.e.l.Q9;
                    o0 = ((api.java.util.List) arg1).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a.class);
                    o1 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$D.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$D) o1).$init(self);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a) o0).a(o1);
                    o1 = ((api.java.util.List) arg1).get(i2);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a.class);
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$E.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$E) o2).$init(self);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a) o1).a(o2);
                    arg1 = ((api.java.util.List) arg1).get(i3);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a.class);
                    o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$F.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$F) o2).$init(self);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a) arg1).a(o2);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) arg1};
                    iA1 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    i1 = i4;
                    i4 = iA1;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    block = 11; continue;
                case 8:
                    i3 = api.e.l.P9;
                    o0 = ((api.java.util.List) arg1).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a.class);
                    o1 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$B.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$B) o1).$init(self);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a) o0).a(o1);
                    arg1 = ((api.java.util.List) arg1).get(i2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a.class);
                    o1 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$C.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$C) o1).$init(self);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a) arg1).a(o1);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) arg1};
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    iA1 = 0;
                    arg1 = null;
                    o0 = self;
                    i1 = i3;
                    o3 = arg1;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    block = 11; continue;
                case 9:
                    i2 = api.e.l.O9;
                    arg1 = ((api.java.util.List) arg1).get(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a.class);
                    o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$A.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$A) o0).$init(self);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a) arg1).a(o0);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    i1 = i2;
                    o2 = arg1;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    block = 11; continue;
                case 10:
                    iA1 = api.e.l.S9;
                    o2 = new api.java.lang.Object[i1];
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    i1 = iA1;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                case 11:
                    return arg1;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).M();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.O0;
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
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).transitiveWarningHandler = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).getVm();
        ((api.I2.FirewallViewModel) o0).g();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        o11 = self;
        o8 = view;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(o8, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        i0 = api.e.f.m9;
        o0 = ((api.android.view.View) o8).findViewById(i0);
        o9 = o0;
        o9 = bridge.Runtime.cast(o9, api.android.widget.TextView.class);
        i0 = api.e.f.S3;
        o0 = ((api.android.view.View) o8).findViewById(i0);
        o10 = o0;
        o10 = bridge.Runtime.cast(o10, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
        i0 = api.e.f.R3;
        o0 = ((api.android.view.View) o8).findViewById(i0);
        o12 = o0;
        o12 = bridge.Runtime.cast(o12, api.android.widget.ImageView.class);
        i2 = api.e.f.E5;
        i3 = api.e.f.w;
        o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$e) o5).$init(o11);
        i6 = 4;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        o0 = self;
        o1 = view;
        o0 = api.Z4.NavigationFragment.m(o0, o1, i2, i3, o4, o5, i6, o7);
        o13 = o0;
        o13 = bridge.Runtime.cast(o13, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII.class);
        i2 = api.e.f.j1;
        i3 = api.e.f.v;
        o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$d) o5).$init(o11);
        o0 = self;
        o0 = api.Z4.NavigationFragment.m(o0, o1, i2, i3, o4, o5, i6, o7);
        o14 = o0;
        o14 = bridge.Runtime.cast(o14, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS.class);
        i2 = api.e.f.T3;
        i3 = api.e.f.x;
        o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$f) o5).$init(o11);
        o0 = self;
        o0 = api.Z4.NavigationFragment.m(o0, o1, i2, i3, o4, o5, i6, o7);
        o15 = o0;
        o15 = bridge.Runtime.cast(o15, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS.class);
        i2 = api.e.f.Q7;
        i3 = api.e.f.y;
        o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$g) o5).$init(o11);
        o0 = self;
        o0 = api.Z4.NavigationFragment.m(o0, o1, i2, i3, o4, o5, i6, o7);
        o6 = o0;
        o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        i0 = api.e.f.F5;
        o0 = ((api.android.view.View) o8).findViewById(i0);
        o1 = "findViewById(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        i2 = api.e.f.l1;
        o2 = ((api.android.view.View) o8).findViewById(i2);
        api.kotlin.jvm.internal.Intrinsics.f(o2, o1);
        i3 = api.e.f.R7;
        o3 = ((api.android.view.View) o8).findViewById(i3);
        api.kotlin.jvm.internal.Intrinsics.f(o3, o1);
        o0 = new api.android.view.View[] {(api.android.view.View) o0, (api.android.view.View) o2, (api.android.view.View) o3};
        o16 = api.f7.q.p(o0);
        i0 = api.e.f.x7;
        o0 = ((api.android.view.View) o8).findViewById(i0);
        o17 = o0;
        o17 = bridge.Runtime.cast(o17, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).getVm();
        o8 = ((api.I2.FirewallViewModel) o0).getLiveData();
        o7 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$c.$allocate();
        o0 = o5;
        o1 = self;
        o2 = o9;
        o3 = o10;
        o4 = o13;
        o13 = o5;
        o5 = o14;
        o14 = o7;
        o7 = o15;
        o15 = o8;
        o8 = o12;
        o9 = o17;
        o10 = o16;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$c) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10);
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$h) o0).$init(o13);
        ((api.androidx.lifecycle.LiveData) o15).observe(o14, o0);
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallFragment) self).getVm();
        i1 = 0;
        o1 = null;
        i2 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(o11, o0, o1, i2, o1);
        return;
    }
}
