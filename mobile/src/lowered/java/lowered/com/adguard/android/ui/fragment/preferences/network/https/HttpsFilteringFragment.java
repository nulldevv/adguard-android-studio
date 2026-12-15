package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteringFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) */
public final class HttpsFilteringFragment {
    /** Lo2/u; */
    public Object catalogHost;
    /** Le7/g; */
    public Object n;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** Landroid/widget/ImageView; */
    public Object titleIcon;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o7 = api.o2.FragmentSettingHost.$allocate();
        o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$a) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = o7;
        o1 = self;
        ((api.o2.FragmentSettingHost) o0).$init(o1, o2, o3, o4, i5, o6);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) self).catalogHost = o7;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$d) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$e) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$f) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.S2.HttpsFilteringViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$g) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$h) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) self).n = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;)Lo2/u; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) arg1).catalogHost;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;)LN4/Q; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;)Landroid/widget/ImageView; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) arg1).titleIcon;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;ILandroid/os/Bundle;)V */
    public static void E(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;LN4/Q;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** G()LS2/d; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) self).n;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.S2.HttpsFilteringViewModel.class);
        return o0;
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int requestCode, int resultCode, Object data) throws Throwable {
        ((api.androidx.fragment.app.Fragment) self).$parent$onActivityResult(requestCode, resultCode, data);
        api.b2.RelatedToHttpsFilteringExtension.a(self, requestCode, resultCode);
        return;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.B1;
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
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) self).recyclerAssistant = o0;
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) self).getVm();
        ((api.I2.CatalogViewModel) o0).f();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.V5;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.ImageView.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) self).titleIcon = savedInstanceState;
        iA2 = api.e.f.m2;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o4 = savedInstanceState;
        o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
        iA2 = 1;
        ((api.com.google.android.material.appbar.AppBarLayout) o4).setExpanded(iA2);
        savedInstanceState = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
        i0 = api.e.f.l2;
        o0 = api.java.lang.Integer.valueOf(i0);
        o0 = api.f7.q.e(o0);
        o0 = api.e7.Tuples$t.a(savedInstanceState, o0);
        o0 = api.f7.L.e(o0);
        i1 = api.e.f.V5;
        o1 = api.java.lang.Integer.valueOf(i1);
        i2 = api.e.f.z9;
        o2 = api.java.lang.Integer.valueOf(i2);
        i3 = api.e.f.m9;
        o3 = api.java.lang.Integer.valueOf(i3);
        o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o2, (api.java.lang.Integer) o3};
        o1 = api.f7.q.p(o1);
        savedInstanceState = api.e7.Tuples$t.a(savedInstanceState, o1);
        savedInstanceState = api.f7.L.e(savedInstanceState);
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o4).i(o0, savedInstanceState);
        iA2 = api.e.f.U7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o5 = savedInstanceState;
        o5 = bridge.Runtime.cast(o5, api.androidx.recyclerview.widget.RecyclerView.class);
        iA2 = api.e.f.u7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o3 = savedInstanceState;
        o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) self).getVm();
        savedInstanceState = ((api.S2.HttpsFilteringViewModel) savedInstanceState).g();
        o6 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o0 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o6, o0);
        o7 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$b.$allocate();
        o0 = o7;
        o1 = self;
        o2 = view;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$b) o0).$init(o1, o2, o3, o4, o5);
        view = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$c) view).$init(o7);
        ((api.g5.RealTimeLiveData) savedInstanceState).observe(o6, view);
        return;
    }
}
