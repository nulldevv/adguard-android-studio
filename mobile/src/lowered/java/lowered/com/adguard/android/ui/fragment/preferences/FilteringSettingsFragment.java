package lowered.com.adguard.android.ui.fragment.preferences;

/** FilteringSettingsFragment.kt (com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment) */
public final class FilteringSettingsFragment {
    /** Lo2/u; */
    public Object catalogHost;
    /** Le7/g; */
    public Object n;
    /** LN4/Q; */
    public Object recyclerAssistant;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i5 = 0, i6 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o7 = api.o2.FragmentSettingHost.$allocate();
        o3 = ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment) self).F();
        o4 = api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment$a) o4).$init(self);
        i5 = 2;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        o0 = o7;
        o1 = self;
        ((api.o2.FragmentSettingHost) o0).$init(o1, o2, o3, o4, i5, o6);
        ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment) self).catalogHost = o7;
        o0 = api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment$d) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment$e) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment$f) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.FilteringSettingsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment$g) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment$h) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment) self).n = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;)Lo2/u; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment) arg1).catalogHost;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;)LN4/Q; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;ILandroid/os/Bundle;)V */
    public static void D(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;LN4/Q;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** F()Lz/e; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.FilteringScreen;
        return o0;
    }

    /** G()LI2/y; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment) self).n;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.FilteringSettingsViewModel.class);
        return o0;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment) self).F();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.x1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment) self).recyclerAssistant = o0;
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.m2;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
        i0 = 1;
        ((api.com.google.android.material.appbar.AppBarLayout) savedInstanceState).setExpanded(i0);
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
        o3 = new api.java.lang.Integer[] {(api.java.lang.Integer) o3, (api.java.lang.Integer) o4};
        o3 = api.f7.q.p(o3);
        o1 = api.e7.Tuples$t.a(o1, o3);
        o1 = api.f7.L.e(o1);
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) savedInstanceState).i(o2, o1);
        i1 = api.e.f.u7;
        o1 = ((api.android.view.View) view).findViewById(i1);
        o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        i2 = api.e.f.U7;
        view = ((api.android.view.View) view).findViewById(i2);
        view = bridge.Runtime.cast(view, api.androidx.recyclerview.widget.RecyclerView.class);
        o2 = ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment) self).getVm();
        o2 = ((api.I2.CatalogViewModel) o2).getRowsLiveData();
        o3 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o4 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
        o4 = api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment$b) o4).$init(self, view, o1, savedInstanceState);
        view = api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment$c) view).$init(o4);
        ((api.g5.RealTimeLiveData) o2).observe(o3, view);
        view = ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment) self).getVm();
        iA2 = 0;
        savedInstanceState = null;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, savedInstanceState, i0, savedInstanceState);
        view = ((api.com.adguard.android.ui.fragment.preferences.FilteringSettingsFragment) self).getVm();
        ((api.I2.CatalogViewModel) view).f();
        return;
    }
}
