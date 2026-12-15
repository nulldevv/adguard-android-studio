package lowered.com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsInstallCAFragment.kt (com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i) */
public final class HttpsInstallCAFragment$i {
    /** Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment; */
    public Object e;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object i;
    /** Landroid/widget/TextView; */
    public Object j;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object k;

    /** <init>(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/widget/TextView;Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;LI2/I$c;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;LI2/I$c;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "$configuration";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        arg3 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment.E(arg1);
        o0 = api.z.EventName.OpenSettingsInstallationInstructionsClick;
        o1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment) arg1).I();
        ((api.M5.TelemetryViewModel) arg3).a(o0, o1);
        arg2 = ((api.I2.HttpsInstallCaViewModel$c) arg2).getSettingsNavigationType();
        api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment.G(arg1, arg2);
        return;
    }

    /** b(LI2/I$c;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = "configuration";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o1);
                    o1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i) self).e;
                    o1 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment.D(o1);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = api.h5.Animation.a;
                    o3 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i) self).i;
                    o4 = "$progress";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o4 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i) self).j;
                    o5 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i) self).k;
                    i6 = 3;
                    o6 = new api.android.view.View[i6];
                    i7 = 0;
                    o7 = null;
                    ((Object[]) o6)[i7] = o4;
                    ((Object[]) o6)[i0] = o1;
                    i4 = 2;
                    ((Object[]) o6)[i4] = o5;
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i5 = 0;
                    o5 = null;
                    o4 = o6;
                    i6 = i7;
                    o7 = o8;
                    api.h5.Animation.q(o2, o3, o4, o5, i6, o7);
                    o2 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i) self).e;
                    o2 = ((api.androidx.fragment.app.Fragment) o2).getArguments();
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o4 = "cert_type";
                    o2 = ((api.android.os.Bundle) o2).getSerializable(o4);
                    block = 5; continue;
                case 4:
                    o2 = o3;
                case 5:
                    i4 = (o2 instanceof api.J.SecurityCertificateType ? 1 : 0);
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.J.SecurityCertificateType.class);
                case 7:
                    if (o3 != null) { block = 9; continue; }
                case 8:
                    o3 = api.J.SecurityCertificateType.Personal;
                case 9:
                    i2 = ((api.I2.HttpsInstallCaViewModel$c) arg1).getCertInstalled();
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o2 = api.J.SecurityCertificateType.Personal;
                    if (o3 == o2) { block = 13; continue; }
                case 11:
                    i2 = ((api.I2.HttpsInstallCaViewModel$c) arg1).getCertAndIntermediateCertInstalled();
                    if (i2 == 0) { block = 15; continue; }
                case 12:
                    o2 = api.J.SecurityCertificateType.Intermediate;
                    if (o3 != o2) { block = 15; continue; }
                case 13:
                    o2 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i) self).e;
                    o2 = ((api.androidx.fragment.app.Fragment) o2).getActivity();
                    if (o2 == null) { block = 15; continue; }
                case 14:
                    o3 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i) self).e;
                    o3 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment.E(o3);
                    ((api.I2.HttpsInstallCaViewModel) o3).n(i0);
                    i0 = -1;
                    ((api.android.app.Activity) o2).setResult(i0);
                    ((api.android.app.Activity) o2).finish();
                case 15:
                    o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i) self).k;
                    o3 = "$recycler";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment.H(o0, o2, arg1);
                    o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i) self).e;
                    o2 = api.R1.d.$allocate();
                    ((api.R1.d) o2).$init(o0, arg1);
                    ((api.android.view.View) o1).setOnClickListener(o2);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.I2.HttpsInstallCaViewModel$c.class);
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
