package lowered.com.adguard.android.ui.fragment.protection;

/** ProtectionFragment.kt (com.adguard.android.ui.fragment.protection.ProtectionFragment) */
public final class ProtectionFragment {
    /** Le7/g; */
    public Object k;
    /** Le7/g; */
    public Object localizationManager;
    /** LJ5/a; */
    public Object stateBox;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS; */
    public Object adBlocking;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS; */
    public Object browsingSecurity;
    /** Landroid/view/View; */
    public Object browsingSecurityDivider;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS; */
    public Object dnsModule;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS; */
    public Object firewallModule;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS; */
    public Object stealthMode;
    /** Landroid/view/View; */
    public Object settingsWrapper;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object preloader;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object adguardVpnIntegrationView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object aboutYoutubePlayer;
    /** Landroid/view/View; */
    public Object adguardVpnIntegrationViewDivider;
    /** Landroid/view/View; */
    public Object protectionLevelBadge;
    /** Landroid/widget/TextView; */
    public Object protectionLevelBadgeSubtitle;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$u.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$u) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$v.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$v) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$w.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$w) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.ProtectionViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$x.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$x) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$y.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$y) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).k = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$t.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$t) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).localizationManager = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) arg1).browsingSecurity;
        return arg1;
    }

    /** B(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Landroid/view/View; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) arg1).browsingSecurityDivider;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lp0/a; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) arg1).getLocalizationManager();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) arg1).preloader;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Landroid/view/View; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) arg1).settingsWrapper;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)LJ5/a; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) arg1).stateBox;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) arg1).stealthMode;
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)LI2/U; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) arg1).getVm();
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;ILandroid/os/Bundle;)V */
    public static void I(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) arg1).aboutYoutubePlayer = arg2;
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;ZLjava/lang/String;)V */
    public static void K(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) arg1).X(arg2, arg3);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void L(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) arg1).Y(arg2, arg3);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Landroid/view/View;)V */
    public static void M(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) arg1).Z(arg2);
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Landroid/view/View;Z)V */
    public static void N(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) arg1).a0(arg2, arg3);
        return;
    }

    /** O(LJ5/b;)LJ5/b; */
    public static Object O(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$b.FullFunctionalityAvailable;
        o1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$c) o1).$init(self);
        arg1 = ((api.J5.StateBoxBuilder) arg1).a(o0, o1);
        return arg1;
    }

    /** Q(LJ5/b;)LJ5/b; */
    public static Object Q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$b.Waiting;
        o1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$e) o1).$init(self);
        arg1 = ((api.J5.StateBoxBuilder) arg1).a(o0, o1);
        return arg1;
    }

    /** S()Lp0/a; */
    public static Object getLocalizationManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).localizationManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p0.LocalizationManager.class);
        return o0;
    }

    /** W(Landroid/view/View;)V */
    public static void W(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).getVm();
        o0 = ((api.I2.ProtectionViewModel) o0).getUiEffectLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o3 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$i) o3).$init(arg1);
        o4 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$o) o4).$init(o3);
        ((api.g5.RealTimeLiveData) o0).observe(o1, o4);
        o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).getVm();
        o0 = ((api.I2.ProtectionViewModel) o0).getConfigurationLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$j) o2).$init(self, arg1);
        arg1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$o) arg1).$init(o2);
        ((api.g5.RealTimeLiveData) o0).observe(o1, arg1);
        return;
    }

    /** Y(Ljava/lang/String;Landroid/view/View;)V */
    public static void Y(Object self, Object privacyUrl, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$r) o4).$init(self, sourceView);
                    o5 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$s) o5).$init(self);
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

    /** Z(Landroid/view/View;)V */
    public static void Z(Object self, Object sourceView) throws Throwable {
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

    /** x(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) arg1).aboutYoutubePlayer;
        return arg1;
    }

    /** y(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) arg1).adguardVpnIntegrationView;
        return arg1;
    }

    /** z(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Landroid/view/View; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) arg1).adguardVpnIntegrationViewDivider;
        return arg1;
    }

    /** P(LJ5/b;Landroid/view/View;)LJ5/b; */
    public static Object P(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$b.FullFunctionalityUnavailable;
        o1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d) o1).$init(arg2, self);
        arg1 = ((api.J5.StateBoxBuilder) arg1).a(o0, o1);
        return arg1;
    }

    /** R()Lz/e; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.ProtectionScreen;
        return o0;
    }

    /** T()LI2/U; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).k;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.ProtectionViewModel.class);
        return o0;
    }

    /** U(Landroid/view/View;)V */
    public static void U(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0;
        i2 = api.e.f.a3;
        i3 = api.e.f.r0;
        o5 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$f) o5).$init(self);
        i6 = 4;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        o0 = self;
        o1 = arg1;
        o0 = api.Z4.NavigationFragment.m(o0, o1, i2, i3, o4, o5, i6, o7);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS.class);
        o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).getVm();
        i1 = ((api.I2.ProtectionViewModel) o1).getDnsModuleEnabled();
        o2 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$g) o2).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) o0).u(i1, o2);
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).dnsModule = o0;
        i5 = api.e.f.Q3;
        i6 = api.e.f.q0;
        o8 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$h) o8).$init(self);
        i9 = 4;
        i10 = 0;
        o10 = null;
        o3 = self;
        o4 = arg1;
        o0 = api.Z4.NavigationFragment.m(o3, o4, i5, i6, o7, o8, i9, o10);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS.class);
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).firewallModule = o0;
        i0 = api.e.f.y8;
        arg1 = ((api.android.view.View) arg1).findViewById(i0);
        o0 = "findViewById(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = 0;
        o0 = null;
        o0 = new api.android.view.View[i0];
        i1 = 0;
        o1 = null;
        i2 = 2;
        api.W4.ShadowExtensions$o.h(arg1, o0, o1, i2, o1);
        return;
    }

    /** V(Landroid/view/View;)V */
    public static void V(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.J5.StateBoxBuilder.$allocate();
        o1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o1).$init();
        ((api.J5.StateBoxBuilder) o0).$init(o1);
        o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).Q(o0);
        o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).O(o0);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).P(o0, arg1);
        o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$b.Waiting;
        arg1 = ((api.J5.StateBoxBuilder) arg1).c(o0);
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).stateBox = arg1;
        return;
    }

    /** X(ZLjava/lang/String;)V */
    public static void X(Object self, int usageAccessGiven, Object privacyUrl) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (usageAccessGiven == 0) { block = 3; continue; }
                case 1:
                    oA1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).firewallModule;
                    if (oA1 == null) { block = 5; continue; }
                case 2:
                    iA2 = 0;
                    privacyUrl = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) oA1).setMiddleNote(privacyUrl);
                    privacyUrl = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).getVm();
                    iA2 = ((api.I2.ProtectionViewModel) privacyUrl).getFirewallEnabled();
                    o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$p) o0).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) oA1).u(iA2, o0);
                    block = 5; continue;
                case 3:
                    oA1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).firewallModule;
                    if (oA1 == null) { block = 5; continue; }
                case 4:
                    i0 = api.e.l.qv;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) oA1).setMiddleNote(i0);
                    o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$q) o0).$init(oA1, self, privacyUrl);
                    iA2 = 0;
                    privacyUrl = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) oA1).u(iA2, o0);
                case 5:
                    return;
            }
        }
    }

    /** a0(Landroid/view/View;Z)V */
    public static void a0(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    if (arg2 == 0) { block = 12; continue; }
                case 1:
                    oA2 = ((api.android.view.View) arg1).getContext();
                    o2 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(oA2, o2);
                    i3 = api.e.b.E;
                    arg2 = api.y3.ColorExtensions.a(oA2, i3);
                    oA2 = api.y3.ColorExtensions.c(arg2, i1);
                    o1 = api.j5.CustomizableLinkMovementMethod.$allocate();
                    o3 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$z.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$z) o3).$init(self, arg1);
                    o4 = "showPromoActivity";
                    o3 = api.e7.Tuples$t.a(o4, o3);
                    o3 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o3};
                    ((api.j5.CustomizableLinkMovementMethod) o1).$init(arg1, o3);
                    o3 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).protectionLevelBadgeSubtitle;
                    if (o3 != null) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    arg1 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    i2 = api.e.l.pv;
                    oA2 = new api.java.lang.Object[] {(api.java.lang.Object) oA2, (api.java.lang.Object) o4};
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 2;
                    oA2 = api.java.util.Arrays.copyOf(oA2, i0);
                    arg1 = ((api.android.content.Context) arg1).getString(i2, oA2);
                    arg2 = 63;
                    o0 = api.androidx.core.text.HtmlCompat.fromHtml(arg1, arg2);
                case 6:
                    ((api.android.widget.TextView) o3).setText(o0);
                case 7:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).protectionLevelBadgeSubtitle;
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    ((api.android.widget.TextView) arg1).setMovementMethod(o1);
                case 10:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).protectionLevelBadge;
                    if (arg1 == null) { block = 14; continue; }
                case 11:
                    api.W4.VisibilityExtensions.c(arg1);
                    block = 14; continue;
                case 12:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).protectionLevelBadge;
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    arg2 = 1;
                    api.W4.VisibilityExtensions.b(arg1, i1, arg2, o0);
                case 14:
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).R();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.X1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).getVm();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).R();
                    ((api.I2.ProtectionViewModel) o0).v(o1);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).dnsModule;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).getVm();
                    i1 = ((api.I2.ProtectionViewModel) o1).getDnsModuleEnabled();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) o0).setCheckedQuietly(i1);
                case 2:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        i3 = api.e.f.F0;
        i4 = api.e.f.m0;
        o6 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$k) o6).$init(self);
        i7 = 4;
        i8 = 0;
        o8 = null;
        i5 = 0;
        o5 = null;
        o1 = self;
        o2 = view;
        savedInstanceState = api.Z4.NavigationFragment.m(o1, o2, i3, i4, o5, o6, i7, o8);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS.class);
        o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).getVm();
        i0 = ((api.I2.ProtectionViewModel) o0).getAdBlockingEnabled();
        o1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$l) o1).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) savedInstanceState).u(i0, o1);
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).adBlocking = savedInstanceState;
        i4 = api.e.f.z1;
        i5 = api.e.f.p0;
        o7 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$m) o7).$init(self);
        i8 = 4;
        i9 = 0;
        o9 = null;
        i6 = 0;
        o6 = null;
        o2 = self;
        o3 = view;
        savedInstanceState = api.Z4.NavigationFragment.m(o2, o3, i4, i5, o6, o7, i8, o9);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS.class);
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).browsingSecurity = savedInstanceState;
        iA2 = api.e.f.A1;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).browsingSecurityDivider = savedInstanceState;
        i2 = api.e.f.C9;
        i3 = api.e.f.t0;
        o5 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$n) o5).$init(self);
        i6 = 4;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        o0 = self;
        o1 = view;
        savedInstanceState = api.Z4.NavigationFragment.m(o0, o1, i2, i3, o4, o5, i6, o7);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS.class);
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).stealthMode = savedInstanceState;
        iA2 = api.e.f.E7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).settingsWrapper = savedInstanceState;
        iA2 = api.e.f.M0;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).adguardVpnIntegrationView = savedInstanceState;
        iA2 = api.e.f.N0;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).adguardVpnIntegrationViewDivider = savedInstanceState;
        iA2 = api.e.f.u7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).preloader = savedInstanceState;
        iA2 = api.e.f.C7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).protectionLevelBadge = savedInstanceState;
        iA2 = api.e.f.D7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).protectionLevelBadgeSubtitle = savedInstanceState;
        iA2 = api.e.f.m2;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
        o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
        i1 = api.e.f.l2;
        o1 = api.java.lang.Integer.valueOf(i1);
        o1 = api.f7.q.e(o1);
        o1 = api.e7.Tuples$t.a(o0, o1);
        o1 = api.f7.L.e(o1);
        i2 = api.e.f.z9;
        o2 = api.java.lang.Integer.valueOf(i2);
        o2 = api.f7.q.e(o2);
        o0 = api.e7.Tuples$t.a(o0, o2);
        o0 = api.f7.L.e(o0);
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) savedInstanceState).i(o1, o0);
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).U(view);
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).V(view);
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).W(view);
        view = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment) self).getVm();
        iA2 = 0;
        savedInstanceState = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, savedInstanceState, i0, savedInstanceState);
        return;
    }
}
