package lowered.com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsSaveCAFragment.kt (com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) */
public final class HttpsSaveCAFragment {
    /** Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$a; */
    public static Object s;
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object p;
    /** LJ/q; */
    public Object certType;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment.s = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.R1.HttpsInstallTaskFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$h.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$h) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).bus = o0;
        o0 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$i) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$j) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$k) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.HttpsSaveCaViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$l) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$m) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).p = o0;
        o0 = api.J.SecurityCertificateType.Personal;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).certType = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).subscriptions = o0;
        return;
    }

    /** A()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** C(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment.P(arg1, arg2);
        return;
    }

    /** D(Landroid/view/View;Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;Landroid/view/View;)V */
    public static void D(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment.R(arg1, arg2, arg3);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;Landroid/view/View;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment.Q(arg1, arg2);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;)LJ/q; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) arg1).certType;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;)LI2/J; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) arg1).getVm();
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;)V */
    public static void H(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) arg1).M();
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;LJ/i$c$b;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) arg1).N(arg2);
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;LJ/i$c$a;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) arg1).O(arg2);
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;Landroid/view/View;)V */
    public static void P(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) arg1).M();
        return;
    }

    /** Q(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;Landroid/view/View;)V */
    public static void Q(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        api.kotlin.jvm.internal.Intrinsics.d(arg2);
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) arg1).S(arg2);
        return;
    }

    /** R(Landroid/view/View;Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;Landroid/view/View;)V */
    public static void R(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        arg3 = "$view";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        o0 = api.g5.Navigation.a;
        o1 = ((api.android.view.View) arg1).getContext();
        arg1 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) arg2).getVm();
        o2 = ((api.I2.HttpsSaveCaViewModel) arg1).e();
        i5 = 12;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.g5.Navigation.F(o0, o1, o2, o3, i4, i5, o6);
        return;
    }

    /** K()Lz/e; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.AdGuardCertificateScreen;
        return o0;
    }

    /** L()LI2/J; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).p;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.HttpsSaveCaViewModel.class);
        return o0;
    }

    /** M()V */
    public static void M(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).getVm();
                    o1 = api.z.EventName.SaveCertificateClick;
                    o2 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).K();
                    ((api.M5.TelemetryViewModel) o0).a(o1, o2);
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidROrNewer();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                    ((api.R1.HttpsInstallTaskFragment) self).B(i0);
                    o2 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    o1 = api.g5.Navigation.a;
                    i8 = 60;
                    i9 = 0;
                    o9 = null;
                    o3 = api.com.adguard.android.ui.activity.HttpsCaInstallationActivity.class;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    api.g5.Navigation.x(o1, o2, o3, o4, o5, o6, i7, i8, o9);
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o2 = "cert_type";
                    o0 = ((api.android.os.Bundle) o0).getSerializable(o2);
                    block = 7; continue;
                case 6:
                    o0 = o1;
                case 7:
                    i2 = (o0 instanceof api.J.SecurityCertificateType ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.J.SecurityCertificateType.class);
                case 9:
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    o1 = api.J.SecurityCertificateType.Personal;
                case 11:
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).certType = o1;
                    o0 = api.g5.FileManagerWrapper.a;
                    o1 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$b) o1).$init(self);
                    o2 = "application/x-x509-ca-cert";
                    i3 = 42;
                    ((api.g5.FileManagerWrapper) o0).j(self, i3, o1, o2);
                    return;
            }
        }
    }

    /** N(LJ/i$c$b;)V */
    public static void N(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        i0 = api.e.f.T;
        o1 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o1).$init();
        o2 = "cert_type";
        o3 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).certType;
        ((api.android.os.Bundle) o1).putSerializable(o2, o3);
        o2 = "cert_file_name";
        event = ((api.J.HttpsFilteringManager$c$b) event).a();
        ((api.android.os.BaseBundle) o1).putString(o2, event);
        event = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).K();
        api.x3.BundleExtensions.i(o1, event);
        event = api.e7.Unit.a;
        ((api.Z4.NavigationFragment) self).o(i0, o1);
        event = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).getBus();
        o0 = api.J.HttpsFilteringManager$c$b.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        ((api.m3.Bus$e) event).d(o0);
        return;
    }

    /** O(LJ/i$c$a;)V */
    public static void O(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o1).$init(o0);
                    i0 = api.e.l.Kc;
                    o0 = ((api.a5.AbstractSnackBuilder) o1).r(i0);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    i1 = api.e.l.Lc;
                    o2 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$c) o2).$init(self);
                    o0 = ((api.a5.DefaultSnackBuilder) o0).D(i1, o2);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) o0).y();
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).getBus();
                    event = ((api.java.lang.Object) event).$getClass();
                    event = api.kotlin.jvm.internal.Reflection.b(event);
                    ((api.m3.Bus$e) o0).d(event);
                    return;
            }
        }
    }

    /** S(Landroid/view/View;)V */
    public static void S(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$g) o4).$init(self, o0);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Ignore HTTPS filtering dialog";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).K();
        return o0;
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int requestCode, int resultCode, Object data) throws Throwable {
        Object oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onActivityResult(requestCode, resultCode, data);
                    i0 = 42;
                    if (requestCode != i0) { block = 5; continue; }
                case 1:
                    requestCode = -1;
                    if (resultCode != requestCode) { block = 5; continue; }
                case 2:
                    if (data == null) { block = 5; continue; }
                case 3:
                    oA1 = ((api.android.content.Intent) data).getData();
                    if (oA1 == null) { block = 5; continue; }
                case 4:
                    oA2 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).getVm();
                    data = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).certType;
                    ((api.I2.HttpsSaveCaViewModel) oA2).c(oA1, data);
                case 5:
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.c2;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).getBus();
        o1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        return;
    }

    /** onRequestPermissionsResult(I[Ljava/lang/String;[I)V */
    public static void onRequestPermissionsResult(Object self, int requestCode, Object permissions, Object grantResults) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o0 = "permissions";
        api.kotlin.jvm.internal.Intrinsics.g(permissions, o0);
        permissions = "grantResults";
        api.kotlin.jvm.internal.Intrinsics.g(grantResults, permissions);
        o2 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$d) o2).$init(self);
        i3 = api.e.l.Kc;
        o5 = api.g5.FileManagerWrapper$a.WRITE;
        o0 = self;
        o1 = grantResults;
        i4 = requestCode;
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.g(o0, o1, o2, i3, i4, o5);
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.R1.HttpsInstallTaskFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    if (savedInstanceState == null) { block = 4; continue; }
                case 1:
                    savedInstanceState = api.com.adguard.mobile.multikit.common.ui.extension.NavControllerExtensions.a(savedInstanceState);
                    if (savedInstanceState == null) { block = 4; continue; }
                case 2:
                    iA2 = ((api.androidx.navigation.NavGraph) savedInstanceState).getStartDestinationId();
                    i0 = api.e.f.T5;
                    if (iA2 != i0) { block = 4; continue; }
                case 3:
                    iA2 = api.e.f.n1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    i0 = 8;
                    ((api.android.view.View) savedInstanceState).setVisibility(i0);
                case 4:
                    iA2 = api.e.f.W6;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.Button.class);
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidROrNewer();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = api.e.l.Ic;
                    o0 = ((api.androidx.fragment.app.Fragment) self).getString(i0);
                    block = 7; continue;
                case 6:
                    i0 = api.e.l.Jc;
                    o0 = ((api.androidx.fragment.app.Fragment) self).getString(i0);
                case 7:
                    ((api.android.widget.TextView) savedInstanceState).setText(o0);
                    o0 = api.R1.f.$allocate();
                    ((api.R1.f) o0).$init(self);
                    ((api.android.view.View) savedInstanceState).setOnClickListener(o0);
                    iA2 = api.e.f.S6;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.ConstructButton.class);
                    o0 = api.R1.g.$allocate();
                    ((api.R1.g) o0).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) savedInstanceState).setOnClickListener(o0);
                    iA2 = api.e.f.E3;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.ImageView.class);
                    o0 = api.R1.h.$allocate();
                    ((api.R1.h) o0).$init(view, self);
                    ((api.android.view.View) savedInstanceState).setOnClickListener(o0);
                    view = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).subscriptions;
                    o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).getBus();
                    o5 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$e) o5).$init(self);
                    savedInstanceState = api.J.HttpsFilteringManager$c$b.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(savedInstanceState);
                    i2 = 1;
                    i3 = 1;
                    i4 = 1;
                    savedInstanceState = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
                    ((api.java.util.ArrayList) view).add(savedInstanceState);
                    view = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).subscriptions;
                    o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).getBus();
                    o5 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$f) o5).$init(self);
                    savedInstanceState = api.J.HttpsFilteringManager$c$a.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(savedInstanceState);
                    savedInstanceState = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
                    ((api.java.util.ArrayList) view).add(savedInstanceState);
                    view = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment) self).getVm();
                    iA2 = 1;
                    i0 = 0;
                    o0 = null;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, o0, iA2, o0);
                    return;
            }
        }
    }
}
