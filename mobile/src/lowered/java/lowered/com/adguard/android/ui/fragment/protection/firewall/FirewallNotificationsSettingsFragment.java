package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** FirewallNotificationsSettingsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) */
public final class FirewallNotificationsSettingsFragment {
    /** Le7/g; */
    public Object iconCache;
    /** Le7/g; */
    public Object n;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recyclerView;
    /** LA2/b; */
    public Object transitiveWarningHandler;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$m.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$m) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) self).iconCache = o0;
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$n) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$o) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$p) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.FirewallNotificationsSettingsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$q) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$r) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) self).n = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;)Lx5/n; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) arg1).getIconCache();
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;)LN4/Q; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) arg1).recyclerView;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;)LA2/b; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;)LI2/D; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) arg1).getVm();
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;ILandroid/os/Bundle;)V */
    public static void G(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;LN4/Q;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object I(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) arg1).P(arg2, arg3);
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;Landroid/view/View;LC5/b;)V */
    public static void J(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) arg1).Q(arg2, arg3);
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void K(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) arg1).R(arg2, arg3);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;Landroid/view/View;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) arg1).S(arg2);
        return;
    }

    /** N()Lx5/n; */
    public static Object getIconCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) self).iconCache;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.MemCache.class);
        return o0;
    }

    /** P(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object P(Object self, Object recyclerView, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$g) o0).$init(configurationHolder, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** Q(Landroid/view/View;LC5/b;)V */
    public static void Q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null;
        int i4 = 0, i5 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) o0).transitiveWarningHandler;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.android.view.View) arg1).getContext();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o3 = ((api.C5.OptionalHolder) arg2).a();
                    o3 = bridge.Runtime.cast(o3, api.I2.FirewallNotificationsSettingsViewModel$e.class);
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o3 = api.A2.TransitiveWarningBundle.$allocate();
                    i4 = api.e.l.pa;
                    i5 = 0;
                    o5 = null;
                    o6 = new api.java.lang.Object[i5];
                    if (i4 != 0) { block = 9; continue; }
                case 7:
                    i4 = 0;
                    o4 = null;
                case 8:
                    o5 = o4;
                    block = 10; continue;
                case 9:
                    o5 = api.java.util.Arrays.copyOf(o6, i5);
                    o4 = ((api.android.content.Context) o2).getString(i4, o5);
                    i5 = 63;
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i5);
                    block = 8; continue;
                case 10:
                    i4 = api.e.l.oa;
                    o6 = ((api.android.content.Context) o2).getText(i4);
                    o7 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$h) o7).$init(o0, o1);
                    o8 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$i) o8).$init(o0);
                    o9 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$j) o9).$init(o1);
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
                    o4 = o3;
                    ((api.A2.TransitiveWarningBundle) o4).$init$2(o5, o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, o16);
                    o1 = api.f7.q.e(o3);
                    o2 = api.A2.TransitiveWarningHandler.$allocate();
                    o3 = arg1;
                    ((api.A2.TransitiveWarningHandler) o2).$init(o3, o1);
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) o0).transitiveWarningHandler = o2;
                    return;
            }
        }
    }

    /** R(Ljava/lang/String;Landroid/view/View;)V */
    public static void R(Object self, Object privacyUrl, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$k) o4).$init(self, sourceView);
                    o5 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$l) o5).$init(self);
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

    /** S(Landroid/view/View;)V */
    public static void S(Object self, Object sourceView) throws Throwable {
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

    /** M()Lz/e; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.NotificationsFirewallScreen;
        return o0;
    }

    /** O()LI2/D; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) self).n;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.FirewallNotificationsSettingsViewModel.class);
        return o0;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) self).M();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.R0;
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
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) self).recyclerAssistant = o0;
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) self).transitiveWarningHandler;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o1).b();
                case 2:
                    ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) self).transitiveWarningHandler = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) self).getVm();
        ((api.I2.FirewallNotificationsSettingsViewModel) o0).l();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.U7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.recyclerview.widget.RecyclerView.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) self).recyclerView = savedInstanceState;
        savedInstanceState = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) self).getVm();
        savedInstanceState = ((api.I2.FirewallNotificationsSettingsViewModel) savedInstanceState).getConfigurationLiveData();
        o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o1 = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$e) o1).$init(self, view);
        view = api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$f) view).$init(o1);
        ((api.androidx.lifecycle.LiveData) savedInstanceState).observe(o0, view);
        view = ((api.com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment) self).getVm();
        iA2 = 0;
        savedInstanceState = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, savedInstanceState, i0, savedInstanceState);
        return;
    }
}
