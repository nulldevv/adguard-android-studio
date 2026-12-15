package lowered.com.adguard.android.ui.fragment.preferences;

/** AdGuardVPNIntegrationFragment.kt (com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) */
public final class AdGuardVPNIntegrationFragment {
    /** Le7/g; */
    public Object k;
    /** Le7/g; */
    public Object configurations;
    /** Le7/g; */
    public Object links;
    /** LN4/Q; */
    public Object assistant;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object preloader;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recycler;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$l.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$l) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$m) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$n) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.AdGuardVPNIntegrationViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$o) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$p) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) self).k = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$j) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) self).configurations = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$k) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) self).links = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) arg1).preloader;
        return arg1;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) arg1).recycler;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;)LI2/e; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) arg1).getVm();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;LN4/Q;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) arg1).assistant = arg2;
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;LC5/b;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q; */
    public static Object E(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) arg1).N(arg2, arg3);
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;Landroid/view/View;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) arg1).O(arg2);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;Landroid/view/View;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) arg1).P(arg2);
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;)V */
    public static void H(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) arg1).Q();
        return;
    }

    /** I()LD1/a; */
    public static Object getConfigurations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) self).configurations;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.Configurations.class);
        return o0;
    }

    /** K()LD1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) self).links;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.Links.class);
        return o0;
    }

    /** N(LC5/b;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q; */
    public static Object N(Object self, Object configurationHolder, Object recycler) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$g) o0).$init(configurationHolder, self);
        iA1 = 2;
        i1 = 0;
        o1 = null;
        configurationHolder = api.N4.LinearRecyclerPackager$K.d(recycler, o1, o0, iA1, o1);
        return configurationHolder;
    }

    /** x(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;)LN4/Q; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) arg1).assistant;
        return arg1;
    }

    /** y(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;)LD1/a; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) arg1).getConfigurations();
        return arg1;
    }

    /** z(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;)LD1/h; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) arg1).getLinks();
        return arg1;
    }

    /** J()Lz/e; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.VpnScreen;
        return o0;
    }

    /** L()LI2/e; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) self).k;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.AdGuardVPNIntegrationViewModel.class);
        return o0;
    }

    /** M()V */
    public static void M(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) self).getVm();
        o0 = ((api.I2.AdGuardVPNIntegrationViewModel) o0).getUiEffectLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o3 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$d) o3).$init(self);
        o4 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$f) o4).$init(o3);
        ((api.g5.RealTimeLiveData) o0).observe(o1, o4);
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) self).getVm();
        o0 = ((api.I2.AdGuardVPNIntegrationViewModel) o0).getIntegrationStateLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$e) o2).$init(self);
        o3 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$f) o3).$init(o2);
        ((api.g5.RealTimeLiveData) o0).observe(o1, o3);
        return;
    }

    /** O(Landroid/view/View;)V */
    public static void O(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.b2.AdGuardVPNIntegrationSupport.a;
                    o2 = api.b2.AdGuardVPNIntegrationSupport$a$a.e;
                    o4 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$h) o4).$init(o1, self);
                    i6 = 8;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o3 = sourceView;
                    api.b2.AdGuardVPNIntegrationSupport.e(o0, o1, o2, o3, o4, o5, i6, o7);
                case 2:
                    return;
            }
        }
    }

    /** P(Landroid/view/View;)V */
    public static void P(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.b2.AdGuardVPNIntegrationSupport.a;
                    o2 = api.b2.AdGuardVPNIntegrationSupport$a$b.e;
                    o4 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$i.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) self).getVm();
                    ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$i) o4).$init(o3);
                    i6 = 8;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o3 = sourceView;
                    api.b2.AdGuardVPNIntegrationSupport.e(o0, o1, o2, o3, o4, o5, i6, o7);
                case 2:
                    return;
            }
        }
    }

    /** Q()V */
    public static void Q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i4 = 0;
        o0 = api.h5.Animation.a;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) self).preloader;
        i2 = 1;
        o3 = new api.android.view.View[i2];
        i4 = 0;
        o4 = null;
        ((Object[]) o3)[i4] = o1;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) self).recycler;
        o5 = new api.android.view.View[i2];
        ((Object[]) o5)[i4] = o1;
        o6 = api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$q) o6).$init(self);
        i4 = 1;
        o1 = o3;
        o3 = o5;
        o5 = o6;
        ((api.h5.Animation) o0).o(o1, i2, o3, i4, o5);
        return;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) self).J();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.c0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) self).getVm();
        ((api.I2.AdGuardVPNIntegrationViewModel) o0).n();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.U7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.recyclerview.widget.RecyclerView.class);
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) self).recycler = savedInstanceState;
        iA2 = api.e.f.u7;
        view = ((api.android.view.View) view).findViewById(iA2);
        view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) self).preloader = view;
        ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) self).M();
        view = ((api.com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment) self).getVm();
        iA2 = 0;
        savedInstanceState = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, savedInstanceState, i0, savedInstanceState);
        return;
    }
}
