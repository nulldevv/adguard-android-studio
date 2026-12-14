package lowered.com.adguard.android.ui.fragment.https_ca_installation;

/** com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment */
public final class HttpsInstallCAFragment {
    /** Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$b; */
    public static Object p;
    /** LC3/a; */
    public static Object q;
    /** Le7/g; */
    public Object m;
    /** Landroid/widget/Button; */
    public Object n;
    public String o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$b) o0).$init(o1);
        api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment.p = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment.q = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.j) self).$init();
        o0 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$l.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$l) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$m) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$n) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.I.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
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
        arg1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) arg1).o;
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
        arg1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) arg1).n;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;)LI2/I; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) arg1).J();
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;ILandroid/os/Bundle;)V */
    public static void F(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.k) arg1).o(arg2, arg3);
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
        o0 = api.z.e.InstallationInstructionsScreen;
        return o0;
    }

    /** J()LI2/I; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) self).m;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.I.class);
        return o0;
    }

    /** K(LI2/I$e;)V */
    public static void K(Object self, Object arg1) throws Throwable {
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
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o2)[iA1];
                    i2 = 1;
                    if (iA1 == i2) { block = 8; continue; }
                case 5:
                    i2 = 2;
                    if (iA1 == i2) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    arg1 = api.g5.k.a;
                    o2 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$h) o2).$init(o1);
                    api.G2.d.c(arg1, o0, o2);
                    block = 9; continue;
                case 8:
                    arg1 = api.g5.k.a;
                    o2 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$g) o2).$init(o1);
                    api.G2.d.b(arg1, o0, o2);
                case 9:
                    return;
            }
        }
    }

    /** L(Landroidx/recyclerview/widget/RecyclerView;LI2/I$c;)LN4/Q; */
    public static Object L(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k) o0).$init(self, arg1, arg2);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        arg1 = api.N4.K.d(arg1, o1, o0, iA2, o1);
        return arg1;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) self).I();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.a1;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) self).J();
        ((api.I2.I) o0).m();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.f.x7;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    i0 = api.e.f.z9;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    i1 = api.e.f.U7;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView.class);
                    i2 = api.e.f.W6;
                    arg1 = ((api.android.view.View) arg1).findViewById(i2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) self).n = arg1;
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i2 = 0;
                    o2 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o3 = "cert_file_name";
                    arg1 = ((api.android.os.BaseBundle) arg1).getString(o3);
                    block = 3; continue;
                case 2:
                    arg1 = o2;
                case 3:
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) self).o = arg1;
                    arg1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) self).J();
                    arg1 = ((api.I2.I) arg1).l();
                    o3 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o4 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.f(o3, o4);
                    o4 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i) o4).$init(self, arg2, o0, o1);
                    arg2 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$j) arg2).$init(o4);
                    ((api.g5.l) arg1).observe(o3, arg2);
                    arg1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) self).J();
                    iA2 = 1;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, arg1, o2, iA2, o2);
                    return;
            }
        }
    }
}
