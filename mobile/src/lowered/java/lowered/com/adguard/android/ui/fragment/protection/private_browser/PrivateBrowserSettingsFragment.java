package lowered.com.adguard.android.ui.fragment.protection.private_browser;

/** PrivateBrowserSettingsFragment.kt (com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment) */
public final class PrivateBrowserSettingsFragment {
    /** Le7/g; */
    public Object m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$c) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$d) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$e) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.PrivateBrowserSettingsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$f) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$g) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment) self).m = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/protection/private_browser/PrivateBrowserSettingsFragment;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment.F(arg1, arg2);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/private_browser/PrivateBrowserSettingsFragment;)LI2/S; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment) arg1).getVm();
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/private_browser/PrivateBrowserSettingsFragment;Landroid/view/View;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        o0 = api.g5.Navigation.a;
        o1 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
        arg2 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) arg2).$init();
        arg1 = ((api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment) arg1).D();
        o3 = api.x3.BundleExtensions.i(arg2, arg1);
        i7 = 24;
        i8 = 0;
        o8 = null;
        o2 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.class;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0x80000;
        api.g5.Navigation.x(o0, o1, o2, o3, o4, o5, i6, i7, o8);
        return;
    }

    /** D()Lz/e; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.PrivateBrowserSettingsScreen;
        return o0;
    }

    /** E()LI2/S; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.PrivateBrowserSettingsViewModel.class);
        return o0;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment) self).D();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.U1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment) self).getVm();
        ((api.I2.PrivateBrowserSettingsViewModel) o0).f();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null, o10 = null, o12 = null;
        int i0 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.u7;
        o3 = ((api.android.view.View) view).findViewById(iA2);
        iA2 = api.e.f.u2;
        o4 = ((api.android.view.View) view).findViewById(iA2);
        iA2 = api.e.f.B8;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o2 = savedInstanceState;
        o2 = bridge.Runtime.cast(o2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
        i7 = api.e.f.K2;
        i8 = api.e.f.i0;
        i11 = 12;
        i12 = 0;
        o12 = null;
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        o5 = self;
        o6 = view;
        savedInstanceState = api.Z4.NavigationFragment.m(o5, o6, i7, i8, o9, o10, i11, o12);
        o1 = savedInstanceState;
        o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        i7 = api.e.f.D2;
        i8 = api.e.f.h0;
        api.Z4.NavigationFragment.m(o5, o6, i7, i8, o9, o10, i11, o12);
        iA2 = api.e.f.f7;
        view = ((api.android.view.View) view).findViewById(iA2);
        view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        savedInstanceState = api.j2.a.$allocate();
        ((api.j2.a) savedInstanceState).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener(savedInstanceState);
        view = ((api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment) self).getVm();
        view = ((api.I2.PrivateBrowserSettingsViewModel) view).e();
        savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o0 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
        o6 = api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$a.$allocate();
        o0 = o6;
        ((api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$a) o0).$init(o1, o2, o3, o4, o5);
        o0 = api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$b) o0).$init(o6);
        ((api.g5.RealTimeLiveData) view).observe(savedInstanceState, o0);
        view = ((api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment) self).getVm();
        iA2 = 0;
        savedInstanceState = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, savedInstanceState, i0, savedInstanceState);
        return;
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o11 = null;
        int i0 = 0, i2 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    o1 = "navigate to private browser settings";
                    i0 = ((api.android.os.BaseBundle) o0).getBoolean(o1);
                    i2 = 1;
                    if (i0 != i2) { block = 7; continue; }
                case 2:
                    o4 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    i0 = ((api.Z4.NavigationFragment) self).$parent$v();
                    return i0;
                case 4:
                    o3 = api.g5.Navigation.a;
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o5 = ((api.com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment) self).D();
                    o6 = api.x3.BundleExtensions.i(o0, o5);
                    i10 = 24;
                    i11 = 0;
                    o11 = null;
                    o5 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.class;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0x80000;
                    api.g5.Navigation.x(o3, o4, o5, o6, o7, o8, i9, i10, o11);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.android.os.Bundle) o0).remove(o1);
                case 6:
                    return i2;
                case 7:
                    i0 = ((api.Z4.NavigationFragment) self).$parent$v();
                    return i0;
            }
        }
    }
}
