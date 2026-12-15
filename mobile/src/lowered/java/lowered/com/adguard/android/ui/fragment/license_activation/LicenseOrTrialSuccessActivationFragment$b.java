package lowered.com.adguard.android.ui.fragment.license_activation;

/** LicenseOrTrialSuccessActivationFragment.kt (com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) */
public final class LicenseOrTrialSuccessActivationFragment$b {
    /** Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment; */
    public Object e;
    /** Landroid/widget/TextView; */
    public Object i;
    /** Landroid/widget/TextView; */
    public Object j;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object k;
    /** Landroid/view/View; */
    public Object l;
    /** Landroid/view/ViewGroup; */
    public Object m;

    /** <init>(Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;Landroid/widget/TextView;Landroid/widget/TextView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Landroid/view/View;Landroid/view/ViewGroup;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).m = arg6;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LI2/N$b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.I2.LicenseOrTrialSuccessActivationViewModel$b$a ? 1 : 0);
                    i1 = 3;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o4 = api.z.EventRefererPage.FullVersionActivatedScreen;
                    block = 4; continue;
                case 2:
                    i4 = (arg1 instanceof api.I2.LicenseOrTrialSuccessActivationViewModel$b$b ? 1 : 0);
                    if (i4 == 0) { block = 28; continue; }
                case 3:
                    o4 = api.z.EventRefererPage.TrialStartedScreen;
                case 4:
                    o5 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).i;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o6 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).e;
                    i7 = api.e.l.d0;
                    o8 = new api.java.lang.Object[i3];
                    i10 = 4;
                    i11 = 0;
                    o11 = null;
                    i9 = 0;
                    o9 = null;
                    o6 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o6, i7, o8, o9, i10, o11);
                    block = 8; continue;
                case 6:
                    i6 = (arg1 instanceof api.I2.LicenseOrTrialSuccessActivationViewModel$b$b ? 1 : 0);
                    if (i6 == 0) { block = 25; continue; }
                case 7:
                    o7 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).e;
                    i8 = api.e.l.e0;
                    o9 = new api.java.lang.Object[i3];
                    i11 = 4;
                    i12 = 0;
                    o12 = null;
                    i10 = 0;
                    o10 = null;
                    o6 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o7, i8, o9, o10, i11, o12);
                case 8:
                    ((api.android.widget.TextView) o5).setText(o6);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o5 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).j;
                    i6 = 8;
                    ((api.android.view.View) o5).setVisibility(i6);
                    block = 17; continue;
                case 10:
                    i5 = (arg1 instanceof api.I2.LicenseOrTrialSuccessActivationViewModel$b$b ? 1 : 0);
                    if (i5 == 0) { block = 15; continue; }
                case 11:
                    o5 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).j;
                    ((api.android.view.View) o5).setVisibility(i3);
                    o5 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).j;
                    o6 = arg1;
                    o6 = bridge.Runtime.cast(o6, api.I2.LicenseOrTrialSuccessActivationViewModel$b$b.class);
                    o7 = ((api.I2.LicenseOrTrialSuccessActivationViewModel$b$b) o6).a();
                    if (o7 == null) { block = 13; continue; }
                case 12:
                    o8 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).e;
                    i9 = api.e.l.b0;
                    o6 = ((api.I2.LicenseOrTrialSuccessActivationViewModel$b$b) o6).a();
                    o10 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                    i12 = 4;
                    i13 = 0;
                    o13 = null;
                    i11 = 0;
                    o11 = null;
                    o6 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o8, i9, o10, o11, i12, o13);
                    block = 14; continue;
                case 13:
                    o7 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).e;
                    i8 = api.e.l.c0;
                    o9 = new api.java.lang.Object[i3];
                    i11 = 4;
                    i12 = 0;
                    o12 = null;
                    i10 = 0;
                    o10 = null;
                    o6 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o7, i8, o9, o10, i11, o12);
                case 14:
                    ((api.android.widget.TextView) o5).setText(o6);
                    block = 17; continue;
                case 15:
                    i5 = (arg1 instanceof api.I2.LicenseOrTrialSuccessActivationViewModel$b$c ? 1 : 0);
                    if (i5 == 0) { block = 17; continue; }
                case 16:
                    arg1 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).e;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(arg1, i3, o2, i1, o2);
                    return;
                case 17:
                    o5 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).k;
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    o6 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).e;
                    i7 = api.e.l.Y;
                    o8 = new api.java.lang.Object[i3];
                    i10 = 4;
                    i11 = 0;
                    o11 = null;
                    i9 = 0;
                    o9 = null;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o6, i7, o8, o9, i10, o11);
                    block = 21; continue;
                case 19:
                    i0 = (arg1 instanceof api.I2.LicenseOrTrialSuccessActivationViewModel$b$b ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 20:
                    o6 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).e;
                    i7 = api.e.l.Z;
                    o8 = new api.java.lang.Object[i3];
                    i10 = 4;
                    i11 = 0;
                    o11 = null;
                    i9 = 0;
                    o9 = null;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o6, i7, o8, o9, i10, o11);
                case 21:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o5).setMiddleTitle(arg1);
                    o6 = api.h5.Animation.a;
                    arg1 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).l;
                    o7 = new api.android.view.View[] {(api.android.view.View) arg1};
                    arg1 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).m;
                    i0 = 1;
                    o9 = new api.android.view.View[i0];
                    ((Object[]) o9)[i3] = arg1;
                    i12 = 26;
                    i13 = 0;
                    o13 = null;
                    i8 = 0;
                    o8 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    api.h5.Animation.r(o6, o7, i8, o9, i10, o11, i12, o13);
                    arg1 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).e;
                    o0 = api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment.A(arg1);
                    ((api.Z4.NavigationTelemetryTrackingFragment) arg1).i(o0, o4);
                    return;
                case 22:
                    iA1 = (arg1 instanceof api.I2.LicenseOrTrialSuccessActivationViewModel$b$c ? 1 : 0);
                    if (iA1 == 0) { block = 24; continue; }
                case 23:
                    arg1 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).e;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(arg1, i3, o2, i1, o2);
                    return;
                case 24:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 25:
                    iA1 = (arg1 instanceof api.I2.LicenseOrTrialSuccessActivationViewModel$b$c ? 1 : 0);
                    if (iA1 == 0) { block = 27; continue; }
                case 26:
                    arg1 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).e;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(arg1, i3, o2, i1, o2);
                    return;
                case 27:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 28:
                    iA1 = (arg1 instanceof api.I2.LicenseOrTrialSuccessActivationViewModel$b$c ? 1 : 0);
                    if (iA1 == 0) { block = 30; continue; }
                case 29:
                    arg1 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).e;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(arg1, i3, o2, i1, o2);
                    return;
                case 30:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.I2.LicenseOrTrialSuccessActivationViewModel$b.class);
        ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
