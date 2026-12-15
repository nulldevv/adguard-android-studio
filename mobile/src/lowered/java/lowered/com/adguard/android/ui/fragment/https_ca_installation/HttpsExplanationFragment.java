package lowered.com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsExplanationFragment.kt (com.adguard.android.ui.fragment.https_ca_installation.HttpsExplanationFragment) */
public final class HttpsExplanationFragment {
    /** Le7/g; */
    public Object m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsExplanationFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsExplanationFragment$a) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsExplanationFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsExplanationFragment$b) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsExplanationFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsExplanationFragment$c) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.HttpsExplanationViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsExplanationFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsExplanationFragment$d) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsExplanationFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsExplanationFragment$e) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsExplanationFragment) self).m = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsExplanationFragment;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.https_ca_installation.HttpsExplanationFragment.E(arg1, arg2);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsExplanationFragment;Landroid/view/View;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg2 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsExplanationFragment) arg1).getVm();
        o0 = api.z.EventName.ContinueToEnableHttpsFilteringClick;
        o1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsExplanationFragment) arg1).C();
        ((api.M5.TelemetryViewModel) arg2).a(o0, o1);
        iA1 = api.e.f.Q;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsExplanationFragment) arg1).C();
        o0 = api.x3.BundleExtensions.i(o0, o1);
        ((api.Z4.NavigationFragment) arg1).o(iA1, o0);
        return;
    }

    /** C()Lz/e; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.WhyFilterHttpsTrafficScreen;
        return o0;
    }

    /** D()LI2/H; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsExplanationFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.HttpsExplanationViewModel.class);
        return o0;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsExplanationFragment) self).C();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.W0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.W6;
        view = ((api.android.view.View) view).findViewById(iA2);
        view = bridge.Runtime.cast(view, api.android.widget.Button.class);
        savedInstanceState = api.R1.a.$allocate();
        ((api.R1.a) savedInstanceState).$init(self);
        ((api.android.view.View) view).setOnClickListener(savedInstanceState);
        view = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsExplanationFragment) self).getVm();
        iA2 = 0;
        savedInstanceState = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, savedInstanceState, i0, savedInstanceState);
        return;
    }
}
