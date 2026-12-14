package lowered.com.adguard.android.ui.fragment.https_ca_installation;

/** com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment */
public final class HttpsSecureFragment {
    /** Le7/g; */
    public Object m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.j) self).$init();
        o0 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment$a) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment$b) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment$c) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.K.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        o4 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment$d) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment$e) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment) self).m = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSecureFragment;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment.F(arg1, arg2);
        return;
    }

    /** E()V */
    public static void E(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0;
        i0 = api.e.f.U;
        o1 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o1).$init();
        o2 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment) self).C();
        o1 = api.x3.c.i(o1, o2);
        ((api.Z4.k) self).o(i0, o1);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSecureFragment;Landroid/view/View;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        arg2 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment) arg1).D();
        o0 = api.z.d.NextFilteringIsSafeClick;
        o1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment) arg1).C();
        ((api.M5.a) arg2).a(o0, o1);
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment) arg1).E();
        return;
    }

    /** C()Lz/e; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.e.HttpsFilteringIsSafeScreen;
        return o0;
    }

    /** D()LI2/K; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment) self).m;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.K.class);
        return o0;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment) self).C();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.X0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.f.W6;
        arg1 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = api.R1.k.$allocate();
        ((api.R1.k) arg2).$init(self);
        ((api.android.view.View) arg1).setOnClickListener(arg2);
        arg1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSecureFragment) self).D();
        iA2 = 0;
        arg2 = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, arg1, arg2, i0, arg2);
        return;
    }
}
