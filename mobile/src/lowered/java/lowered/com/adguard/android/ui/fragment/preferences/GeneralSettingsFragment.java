package lowered.com.adguard.android.ui.fragment.preferences;

/** com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment */
public final class GeneralSettingsFragment {
    /** Lo2/u; */
    public Object m;
    /** Le7/g; */
    public Object n;
    /** LN4/Q; */
    public Object o;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        ((api.P1.j) self).$init();
        o7 = api.o2.u.$allocate();
        o4 = api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment$a) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = o7;
        o1 = self;
        ((api.o2.u) o0).$init(o1, o2, o3, o4, i5, o6);
        ((api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment) self).m = o7;
        o0 = api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment$d) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment$e) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment$f) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.J2.b.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment$g) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment$h) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment) self).n = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/GeneralSettingsFragment;)LN4/Q; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment) arg1).o;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/GeneralSettingsFragment;)Lo2/u; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment) arg1).m;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/GeneralSettingsFragment;ILandroid/os/Bundle;)V */
    public static void D(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.k) arg1).o(arg2, arg3);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/GeneralSettingsFragment;LN4/Q;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment) arg1).o = arg2;
        return;
    }

    /** F()Lz/e; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.e.GeneralSettings;
        return o0;
    }

    /** G()LJ2/b; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment) self).n;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.J2.b.class);
        return o0;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment) self).F();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.U0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment) self).o = o0;
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.f.m2;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
        i0 = 1;
        ((api.com.google.android.material.appbar.AppBarLayout) arg2).setExpanded(i0);
        o1 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
        i2 = api.e.f.l2;
        o2 = api.java.lang.Integer.valueOf(i2);
        o2 = api.f7.q.e(o2);
        o2 = api.e7.t.a(o1, o2);
        o2 = api.f7.L.e(o2);
        i3 = api.e.f.V5;
        o3 = api.java.lang.Integer.valueOf(i3);
        i4 = api.e.f.z9;
        o4 = api.java.lang.Integer.valueOf(i4);
        o3 = new api.java.lang.Integer[] {(api.java.lang.Integer) o3, (api.java.lang.Integer) o4};
        o3 = api.f7.q.p(o3);
        o1 = api.e7.t.a(o1, o3);
        o1 = api.f7.L.e(o1);
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) arg2).i(o2, o1);
        i1 = api.e.f.u7;
        o1 = ((api.android.view.View) arg1).findViewById(i1);
        o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        i2 = api.e.f.U7;
        arg1 = ((api.android.view.View) arg1).findViewById(i2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView.class);
        o2 = ((api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment) self).G();
        o2 = ((api.I2.p) o2).c();
        o3 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o4 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.f(o3, o4);
        o4 = api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment$b) o4).$init(self, arg1, o1, arg2);
        arg1 = api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment$c) arg1).$init(o4);
        ((api.g5.l) o2).observe(o3, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment) self).G();
        ((api.I2.p) arg1).f();
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.GeneralSettingsFragment) self).G();
        iA2 = 0;
        arg2 = null;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, arg1, arg2, i0, arg2);
        return;
    }
}
