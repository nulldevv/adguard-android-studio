package lowered.com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsInstallCAFragment.kt (com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) */
public final class HttpsInstallCAFragment {
    /** Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$b; */
    public static Object p;
    /** LC3/a; */
    public static Object q;
    /** Le7/g; */
    public Object m;
    /** Landroid/widget/Button; */
    public Object nextButton;
    public String certFileName;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$b) o0).$init(o1);
        api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment.p = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment.q = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$l.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$l) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$m) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$n) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.HttpsInstallCaViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$o) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$p) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) self).m = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;)Ljava/lang/String; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) arg1).certFileName;
        return arg1;
    }

    /** C()LC3/a; */
    public static Object C() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment.q;
        return o0;
    }

    /** D(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;)Landroid/widget/Button; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) arg1).nextButton;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;)LI2/I; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) arg1).getVm();
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;ILandroid/os/Bundle;)V */
    public static void F(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;LI2/I$e;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) arg1).K(arg2);
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;Landroidx/recyclerview/widget/RecyclerView;LI2/I$c;)LN4/Q; */
    public static Object H(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) arg1).L(arg2, arg3);
        return arg1;
    }

    /** I()Lz/e; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.InstallationInstructionsScreen;
        return o0;
    }

    /** J()LI2/I; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.HttpsInstallCaViewModel.class);
        return o0;
    }

    /** K(LI2/I$e;)V */
    public static void K(Object self, Object type) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$f.a;
                    iA1 = ((api.java.lang.Enum) type).ordinal();
                    iA1 = ((int[]) o2)[iA1];
                    i2 = 1;
                    if (iA1 == i2) { block = 8; continue; }
                case 5:
                    i2 = 2;
                    if (iA1 == i2) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    type = api.g5.Navigation.a;
                    o2 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$h) o2).$init(o1);
                    api.G2.NavigationExtensions.c(type, o0, o2);
                    block = 9; continue;
                case 8:
                    type = api.g5.Navigation.a;
                    o2 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$g) o2).$init(o1);
                    api.G2.NavigationExtensions.b(type, o0, o2);
                case 9:
                    return;
            }
        }
    }

    /** L(Landroidx/recyclerview/widget/RecyclerView;LI2/I$c;)LN4/Q; */
    public static Object L(Object self, Object recycler, Object configuration) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k) o0).$init(self, recycler, configuration);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recycler = api.N4.LinearRecyclerPackager$K.d(recycler, o1, o0, iA2, o1);
        return recycler;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) self).I();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.a1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) self).getVm();
        ((api.I2.HttpsInstallCaViewModel) o0).m();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.f.x7;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    i0 = api.e.f.z9;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    i1 = api.e.f.U7;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView.class);
                    i2 = api.e.f.W6;
                    view = ((api.android.view.View) view).findViewById(i2);
                    view = bridge.Runtime.cast(view, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) self).nextButton = view;
                    view = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i2 = 0;
                    o2 = null;
                    if (view == null) { block = 2; continue; }
                case 1:
                    o3 = "cert_file_name";
                    view = ((api.android.os.BaseBundle) view).getString(o3);
                    block = 3; continue;
                case 2:
                    view = o2;
                case 3:
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) self).certFileName = view;
                    view = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) self).getVm();
                    view = ((api.I2.HttpsInstallCaViewModel) view).getLiveData();
                    o3 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o4 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o4 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i) o4).$init(self, savedInstanceState, o0, o1);
                    savedInstanceState = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$j) savedInstanceState).$init(o4);
                    ((api.g5.RealTimeLiveData) view).observe(o3, savedInstanceState);
                    view = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) self).getVm();
                    iA2 = 1;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, o2, iA2, o2);
                    return;
            }
        }
    }
}
