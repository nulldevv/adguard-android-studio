package lowered.com.adguard.android.ui.fragment.preferences;

/** AboutLicenseFragment.kt (com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) */
public final class AboutLicenseFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$a; */
    public static Object F;
    /** LC3/a; */
    public static Object G;
    /** Landroid/widget/ImageView; */
    public Object icon;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;
    /** Lb5/a; */
    public Object checkingLicenseSnack;
    /** Lb5/a; */
    public Object cantUpdateLicenseSnack;
    /** Lb5/a; */
    public Object failedResetLicenseSnack;
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object n;
    /** Le7/g; */
    public Object localization;
    /** Landroid/view/ViewGroup; */
    public Object cardTrial;
    /** Landroid/widget/Button; */
    public Object buttonTrial;
    /** Landroid/view/ViewGroup; */
    public Object cardBindLicense;
    /** Landroid/widget/Button; */
    public Object primaryButton;
    /** Landroid/widget/Button; */
    public Object neutralButton;
    /** Landroid/widget/TextView; */
    public Object licenseStatus;
    /** Landroid/widget/TextView; */
    public Object licenseDescription;
    /** Landroid/widget/LinearLayout; */
    public Object licenseKeyLayout;
    /** Landroid/widget/LinearLayout; */
    public Object licenseKeyTouchArea;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object preloader;
    /** Landroid/widget/ImageView; */
    public Object licenseOption;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.F = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.G = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$C.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$C) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).bus = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$E.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$E) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$F.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$F) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$G.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$G) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.AboutLicenseViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$H.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$H) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$I.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$I) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).n = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$D.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$D) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).localization = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).subscriptions = o0;
        return;
    }

    /** A()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d;Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Landroid/widget/Button;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.W0(arg1, arg2, arg3, arg4);
        return;
    }

    /** C(Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.Z0(arg1, arg2);
        return;
    }

    /** D(Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.Y0(arg1, arg2);
        return;
    }

    /** E(LL4/b;Landroid/view/View;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.U0(arg1, arg2);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void F(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.G0(arg1, arg2, arg3);
        return;
    }

    /** F0(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V */
    public static void F0(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = "";
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    iA2 = 0;
                    arg3 = null;
                case 4:
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).E0(arg2, arg3);
                    return;
            }
        }
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$b;Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Landroid/view/View;)V */
    public static void G(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.P0(arg1, arg2, arg3);
        return;
    }

    /** G0(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void G0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    o1 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg3 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).getVm();
                    ((api.I2.AboutLicenseViewModel) arg3).v();
                    o0 = api.g5.Navigation.a;
                    o3 = ((api.androidx.fragment.app.Fragment) arg1).getView();
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = arg2;
                    api.g5.Navigation.F(o0, o1, o2, o3, i4, i5, o6);
                    return;
            }
        }
    }

    /** H(Landroid/widget/LinearLayout;Ljava/lang/String;Landroid/widget/TextView;Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int H(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA0 = 0;
        iA0 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.M0(arg1, arg2, arg3, arg4, arg5, arg6);
        return iA0;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;LN0/k$m;)Z */
    public static int I(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).l0(arg2);
        return iA0;
    }

    /** J(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;LN0/k$r;)Z */
    public static int J(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).m0(arg2);
        return iA0;
    }

    /** K(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;)V */
    public static void K(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).p0();
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;)V */
    public static void L(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).r0();
        return;
    }

    /** L0(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Ljava/lang/String;ILjava/lang/Object;)V */
    public static void L0(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).K0(arg2);
                    return;
            }
        }
    }

    /** M(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object M(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).preloader;
        return arg1;
    }

    /** M0(Landroid/widget/LinearLayout;Ljava/lang/String;Landroid/widget/TextView;Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int M0(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$licenseKeyLayout";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    i0 = ((api.android.view.MotionEvent) arg6).getAction();
                    i7 = 1;
                    if (i0 != i7) { block = 2; continue; }
                case 1:
                    o0 = api.g5.Clipboard.a;
                    o1 = ((api.android.view.View) arg1).getContext();
                    o2 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = arg1;
                    o3 = arg2;
                    api.g5.Clipboard.b(o0, o1, o2, o3, i4, i5, o6);
                    i2 = api.e.l.a;
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    i5 = 4;
                    i4 = 0;
                    o4 = null;
                    o1 = arg4;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o1, i2, o3, o4, i5, o6);
                    ((api.android.widget.TextView) arg3).setText(o0);
                    o0 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o0).$init(arg1);
                    i1 = api.e.l.b;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    i3 = 4;
                    i5 = 0;
                    o5 = null;
                    arg1 = arg4;
                    iA1 = i1;
                    arg3 = o2;
                    arg4 = o5;
                    iA4 = i3;
                    arg6 = o4;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(arg1, iA1, arg3, arg4, iA4, arg6);
                    o0 = ((api.a5.AbstractSnackBuilder) o0).v(o1);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    i1 = -1;
                    o0 = ((api.a5.AbstractSnackBuilder) o0).k(i1);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) o0).y();
                case 2:
                    return i7;
            }
        }
    }

    /** N(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;)LI2/b; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).getVm();
        return arg1;
    }

    /** O(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lw2/a;)V */
    public static void O(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).y0(arg2);
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lw2/c;)V */
    public static void P(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).z0(arg2);
        return;
    }

    /** P0(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$b;Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Landroid/view/View;)V */
    public static void P0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$strategy";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = (arg1 instanceof api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$b$b ? 1 : 0);
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    i0 = (arg1 instanceof api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$b$c ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    api.kotlin.jvm.internal.Intrinsics.d(arg3);
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg2).h1(arg3);
                    block = 7; continue;
                case 3:
                    i0 = (arg1 instanceof api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$b$a ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.androidx.fragment.app.Fragment) arg2).getActivity();
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg2).getVm();
                    o1 = api.z.EventName.AlreadyPurchasedClick;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg2).t0();
                    ((api.M5.TelemetryViewModel) o0).a(o1, o3);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$b$a.class);
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$b$a) arg1).c();
                    o5 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$b$a) arg1).a();
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$b$a) arg1).b();
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg2).getVm();
                    o7 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg2).t0();
                    api.kotlin.jvm.internal.Intrinsics.d(arg3);
                    o9 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$r) o9).$init(arg2);
                    o10 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$s) o10).$init(arg2);
                    o1 = arg2;
                    o8 = arg3;
                    api.w2.RelatedToLicenseExtensions.a(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10);
                case 7:
                    return;
            }
        }
    }

    /** Q(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;LI2/b$d$d;)V */
    public static void Q(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).A0(arg2);
        return;
    }

    /** R(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Ljava/lang/String;Ljava/lang/String;)V */
    public static void R(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).E0(arg2, arg3);
        return;
    }

    /** S(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Ljava/lang/String;)V */
    public static void S(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).K0(arg2);
        return;
    }

    /** T(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;LI2/b$d$d;)V */
    public static void T(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).N0(arg2);
        return;
    }

    /** U(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$b;)V */
    public static void U(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).O0(arg2);
        return;
    }

    /** U0(LL4/b;Landroid/view/View;)V */
    public static void U0(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** V(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;)V */
    public static void V(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).T0(arg2);
        return;
    }

    /** W(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d;)V */
    public static void W(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).V0(arg2);
        return;
    }

    /** W0(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d;Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Landroid/widget/Button;Landroid/view/View;)V */
    public static void W0(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i5 = 0, i6 = 0, i7 = 0, iA0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "$strategy";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
                    arg4 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
                    arg4 = "$primaryButton";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
                    iA3 = (arg1 instanceof api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$a ? 1 : 0);
                    o0 = "getContext(...)";
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    arg4 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg2).getVm();
                    o1 = api.z.EventName.PurchaseClick;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg2).t0();
                    ((api.M5.TelemetryViewModel) arg4).a(o1, o2);
                    arg2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg2).getVm();
                    ((api.I2.AboutLicenseViewModel) arg2).v();
                    o1 = api.g5.Navigation.a;
                    o2 = ((api.android.view.View) arg3).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$a.class);
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$a) arg1).a();
                    i6 = 8;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o4 = arg3;
                    api.g5.Navigation.F(o1, o2, o3, o4, i5, i6, o7);
                    block = 7; continue;
                case 2:
                    iA3 = (arg1 instanceof api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$c ? 1 : 0);
                    if (iA3 == 0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg2).getVm();
                    ((api.I2.AboutLicenseViewModel) arg2).v();
                    o1 = api.g5.Navigation.a;
                    o2 = ((api.android.view.View) arg3).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$c.class);
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$c) arg1).a();
                    i6 = 8;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o4 = arg3;
                    api.g5.Navigation.F(o1, o2, o3, o4, i5, i6, o7);
                    block = 7; continue;
                case 4:
                    iA3 = (arg1 instanceof api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$d ? 1 : 0);
                    if (iA3 == 0) { block = 6; continue; }
                case 5:
                    arg2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg2).getVm();
                    ((api.I2.AboutLicenseViewModel) arg2).v();
                    o1 = api.g5.Navigation.a;
                    o2 = ((api.android.view.View) arg3).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$d.class);
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$d) arg1).a();
                    i6 = 8;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o4 = arg3;
                    api.g5.Navigation.F(o1, o2, o3, o4, i5, i6, o7);
                    block = 7; continue;
                case 6:
                    iA0 = (arg1 instanceof api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$b ? 1 : 0);
                case 7:
                    return;
            }
        }
    }

    /** X(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;LI2/b$d$d;)V */
    public static void X(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).X0(arg2);
        return;
    }

    /** Y(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;)V */
    public static void Y(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).b1();
        return;
    }

    /** Y0(Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void Y0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$tmp0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg2);
        return;
    }

    /** Z(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;)V */
    public static void Z(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).c1();
        return;
    }

    /** Z0(Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void Z0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$tmp0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg2);
        return;
    }

    /** a0(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;)V */
    public static void a0(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).d1();
        return;
    }

    /** b0(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;)V */
    public static void b0(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).e1();
        return;
    }

    /** c0(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;)V */
    public static void c0(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).f1();
        return;
    }

    /** d0(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;)V */
    public static void d0(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).g1();
        return;
    }

    /** e0(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Landroid/view/View;)V */
    public static void e0(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) arg1).h1(arg2);
        return;
    }

    /** u0()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** z0(Lw2/c;)V */
    public static void z0(Object self, Object event) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).getBus();
        event = ((api.java.lang.Object) event).$getClass();
        event = api.kotlin.jvm.internal.Reflection.b(event);
        ((api.m3.Bus$e) o0).d(event);
        event = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).getVm();
        ((api.I2.AboutLicenseViewModel) event).v();
        return;
    }

    /** A0(LI2/b$d$d;)V */
    public static void A0(Object self, Object state) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (state instanceof api.I2.AboutLicenseViewModel$d$d$l ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    state = bridge.Runtime.cast(state, api.I2.AboutLicenseViewModel$d$d$l.class);
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).a1(state);
                    block = 20; continue;
                case 2:
                    i0 = (state instanceof api.I2.AboutLicenseViewModel$d$d$j ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    state = bridge.Runtime.cast(state, api.I2.AboutLicenseViewModel$d$d$j.class);
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).R0(state);
                    block = 20; continue;
                case 4:
                    i0 = (state instanceof api.I2.AboutLicenseViewModel$d$d$i ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    state = bridge.Runtime.cast(state, api.I2.AboutLicenseViewModel$d$d$i.class);
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).Q0(state);
                    block = 20; continue;
                case 6:
                    i0 = (state instanceof api.I2.AboutLicenseViewModel$d$d$c ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    state = bridge.Runtime.cast(state, api.I2.AboutLicenseViewModel$d$d$c.class);
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).D0(state);
                    block = 20; continue;
                case 8:
                    i0 = (state instanceof api.I2.AboutLicenseViewModel$d$d$k ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    state = bridge.Runtime.cast(state, api.I2.AboutLicenseViewModel$d$d$k.class);
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).S0(state);
                    block = 20; continue;
                case 10:
                    i0 = (state instanceof api.I2.AboutLicenseViewModel$d$d$e ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    state = bridge.Runtime.cast(state, api.I2.AboutLicenseViewModel$d$d$e.class);
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).H0(state);
                    block = 20; continue;
                case 12:
                    i0 = (state instanceof api.I2.AboutLicenseViewModel$d$d$f ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    state = bridge.Runtime.cast(state, api.I2.AboutLicenseViewModel$d$d$f.class);
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).I0(state);
                    block = 20; continue;
                case 14:
                    i0 = (state instanceof api.I2.AboutLicenseViewModel$d$d$g ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    state = bridge.Runtime.cast(state, api.I2.AboutLicenseViewModel$d$d$g.class);
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).J0(state);
                    block = 20; continue;
                case 16:
                    i0 = (state instanceof api.I2.AboutLicenseViewModel$d$d$a ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    state = bridge.Runtime.cast(state, api.I2.AboutLicenseViewModel$d$d$a.class);
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).B0(state);
                    block = 20; continue;
                case 18:
                    i0 = (state instanceof api.I2.AboutLicenseViewModel$d$d$b ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    state = bridge.Runtime.cast(state, api.I2.AboutLicenseViewModel$d$d$b.class);
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).C0(state);
                case 20:
                    return;
            }
        }
    }

    /** B0(LI2/b$d$d$a;)V */
    public static void B0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i2 = 0, i4 = 0, i10 = 0, i11 = 0;
        o0 = api.h5.Animation.a;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).s0();
        o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).icon;
        o3 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseStatus;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseDescription;
        o5 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseKeyLayout;
        o6 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseOption;
        o7 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).primaryButton;
        o8 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).neutralButton;
        o9 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardBindLicense;
        i10 = 8;
        o10 = new api.android.view.View[i10];
        i11 = 0;
        o11 = null;
        ((Object[]) o10)[i11] = o2;
        i2 = 1;
        ((Object[]) o10)[i2] = o3;
        i2 = 2;
        ((Object[]) o10)[i2] = o4;
        i2 = 3;
        ((Object[]) o10)[i2] = o5;
        i2 = 4;
        ((Object[]) o10)[i2] = o6;
        i2 = 5;
        ((Object[]) o10)[i2] = o7;
        i2 = 6;
        ((Object[]) o10)[i2] = o8;
        i2 = 7;
        ((Object[]) o10)[i2] = o9;
        o5 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$l) o5).$init(self, state);
        i2 = 1;
        i4 = 1;
        o3 = o10;
        ((api.h5.Animation) o0).o(o1, i2, o3, i4, o5);
        return;
    }

    /** C0(LI2/b$d$d$b;)V */
    public static void C0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i2 = 0, i4 = 0, i9 = 0, i10 = 0;
        o0 = api.h5.Animation.a;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).s0();
        o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).icon;
        o3 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseStatus;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseDescription;
        o5 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseKeyLayout;
        o6 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseOption;
        o7 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).primaryButton;
        o8 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).neutralButton;
        i9 = 7;
        o9 = new api.android.view.View[i9];
        i10 = 0;
        o10 = null;
        ((Object[]) o9)[i10] = o2;
        i2 = 1;
        ((Object[]) o9)[i2] = o3;
        i2 = 2;
        ((Object[]) o9)[i2] = o4;
        i2 = 3;
        ((Object[]) o9)[i2] = o5;
        i2 = 4;
        ((Object[]) o9)[i2] = o6;
        i2 = 5;
        ((Object[]) o9)[i2] = o7;
        i2 = 6;
        ((Object[]) o9)[i2] = o8;
        o5 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$m) o5).$init(self, state);
        i2 = 1;
        i4 = 1;
        o3 = o9;
        ((api.h5.Animation) o0).o(o1, i2, o3, i4, o5);
        return;
    }

    /** D0(LI2/b$d$d$c;)V */
    public static void D0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i4 = 0, i8 = 0, i9 = 0;
        o0 = api.h5.Animation.a;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).s0();
        o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).icon;
        o3 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseStatus;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseDescription;
        o5 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseKeyLayout;
        o6 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseOption;
        o7 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).neutralButton;
        i8 = 6;
        o8 = new api.android.view.View[i8];
        i9 = 0;
        o9 = null;
        ((Object[]) o8)[i9] = o2;
        i2 = 1;
        ((Object[]) o8)[i2] = o3;
        i2 = 2;
        ((Object[]) o8)[i2] = o4;
        i2 = 3;
        ((Object[]) o8)[i2] = o5;
        i2 = 4;
        ((Object[]) o8)[i2] = o6;
        i2 = 5;
        ((Object[]) o8)[i2] = o7;
        o5 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$n) o5).$init(self, state);
        i2 = 1;
        i4 = 1;
        o3 = o8;
        ((api.h5.Animation) o0).o(o1, i2, o3, i4, o5);
        return;
    }

    /** E0(Ljava/lang/String;Ljava/lang/String;)V */
    public static void E0(Object self, Object licenseKeyOwner, Object bindLicenseUrl) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (licenseKeyOwner != null) { block = 9; continue; }
                case 1:
                    if (bindLicenseUrl != null) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    licenseKeyOwner = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardBindLicense;
                    if (licenseKeyOwner == null) { block = 5; continue; }
                case 4:
                    api.W4.VisibilityExtensions.c(licenseKeyOwner);
                case 5:
                    licenseKeyOwner = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardBindLicense;
                    if (licenseKeyOwner == null) { block = 8; continue; }
                case 6:
                    i0 = api.e.f.t1;
                    licenseKeyOwner = ((api.android.view.View) licenseKeyOwner).findViewById(i0);
                    licenseKeyOwner = bridge.Runtime.cast(licenseKeyOwner, api.android.widget.Button.class);
                    if (licenseKeyOwner == null) { block = 8; continue; }
                case 7:
                    o0 = api.W1.g.$allocate();
                    ((api.W1.g) o0).$init(self, bindLicenseUrl);
                    ((api.android.view.View) licenseKeyOwner).setOnClickListener(o0);
                case 8:
                    return;
                case 9:
                    licenseKeyOwner = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardBindLicense;
                    if (licenseKeyOwner == null) { block = 11; continue; }
                case 10:
                    iA2 = 1;
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    api.W4.VisibilityExtensions.b(licenseKeyOwner, i1, iA2, o0);
                case 11:
                    return;
            }
        }
    }

    /** H0(LI2/b$d$d$e;)V */
    public static void H0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i2 = 0, i4 = 0, i10 = 0, i11 = 0;
        o0 = api.h5.Animation.a;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).s0();
        o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).icon;
        o3 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseStatus;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseDescription;
        o5 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseKeyLayout;
        o6 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseOption;
        o7 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).primaryButton;
        o8 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).neutralButton;
        o9 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardBindLicense;
        i10 = 8;
        o10 = new api.android.view.View[i10];
        i11 = 0;
        o11 = null;
        ((Object[]) o10)[i11] = o2;
        i2 = 1;
        ((Object[]) o10)[i2] = o3;
        i2 = 2;
        ((Object[]) o10)[i2] = o4;
        i2 = 3;
        ((Object[]) o10)[i2] = o5;
        i2 = 4;
        ((Object[]) o10)[i2] = o6;
        i2 = 5;
        ((Object[]) o10)[i2] = o7;
        i2 = 6;
        ((Object[]) o10)[i2] = o8;
        i2 = 7;
        ((Object[]) o10)[i2] = o9;
        o5 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$o) o5).$init(self, state);
        i2 = 1;
        i4 = 1;
        o3 = o10;
        ((api.h5.Animation) o0).o(o1, i2, o3, i4, o5);
        return;
    }

    /** I0(LI2/b$d$d$f;)V */
    public static void I0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i2 = 0, i4 = 0, i9 = 0, i10 = 0;
        o0 = api.h5.Animation.a;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).s0();
        o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).icon;
        o3 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseStatus;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseDescription;
        o5 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseKeyLayout;
        o6 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseOption;
        o7 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).primaryButton;
        o8 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).neutralButton;
        i9 = 7;
        o9 = new api.android.view.View[i9];
        i10 = 0;
        o10 = null;
        ((Object[]) o9)[i10] = o2;
        i2 = 1;
        ((Object[]) o9)[i2] = o3;
        i2 = 2;
        ((Object[]) o9)[i2] = o4;
        i2 = 3;
        ((Object[]) o9)[i2] = o5;
        i2 = 4;
        ((Object[]) o9)[i2] = o6;
        i2 = 5;
        ((Object[]) o9)[i2] = o7;
        i2 = 6;
        ((Object[]) o9)[i2] = o8;
        o5 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$p) o5).$init(self, state);
        i2 = 1;
        i4 = 1;
        o3 = o9;
        ((api.h5.Animation) o0).o(o1, i2, o3, i4, o5);
        return;
    }

    /** J0(LI2/b$d$d$g;)V */
    public static void J0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i2 = 0, i4 = 0, i10 = 0, i11 = 0;
        o0 = api.h5.Animation.a;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).s0();
        o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).icon;
        o3 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseStatus;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseDescription;
        o5 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseOption;
        o6 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).primaryButton;
        o7 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).neutralButton;
        o8 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardTrial;
        o9 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).buttonTrial;
        i10 = 8;
        o10 = new api.android.view.View[i10];
        i11 = 0;
        o11 = null;
        ((Object[]) o10)[i11] = o2;
        i2 = 1;
        ((Object[]) o10)[i2] = o3;
        i2 = 2;
        ((Object[]) o10)[i2] = o4;
        i2 = 3;
        ((Object[]) o10)[i2] = o5;
        i2 = 4;
        ((Object[]) o10)[i2] = o6;
        i2 = 5;
        ((Object[]) o10)[i2] = o7;
        i2 = 6;
        ((Object[]) o10)[i2] = o8;
        i2 = 7;
        ((Object[]) o10)[i2] = o9;
        o5 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$q) o5).$init(self, state);
        i2 = 1;
        i4 = 1;
        o3 = o10;
        ((api.h5.Animation) o0).o(o1, i2, o3, i4, o5);
        return;
    }

    /** K0(Ljava/lang/String;)V */
    public static void K0(Object self, Object licenseKey) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseKeyLayout;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseKeyTouchArea;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    if (licenseKey != null) { block = 6; continue; }
                case 5:
                    iA1 = 0;
                    licenseKey = null;
                    ((api.android.view.View) o1).setOnTouchListener(licenseKey);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    api.W4.VisibilityExtensions.b(o0, i1, i2, licenseKey);
                    return;
                case 6:
                    api.W4.VisibilityExtensions.c(o0);
                    i2 = api.e.f.q6;
                    o2 = ((api.android.view.View) o0).findViewById(i2);
                    o2 = bridge.Runtime.cast(o2, api.android.widget.TextView.class);
                    i4 = api.e.l.a;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).w0(licenseKey);
                    o5 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = self;
                    o3 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o3, i4, o5, o6, i7, o8);
                    ((api.android.widget.TextView) o2).setText(o3);
                    o3 = api.W1.c.$allocate();
                    ((api.W1.c) o3).$init(o0, licenseKey, o2, self);
                    ((api.android.view.View) o1).setOnTouchListener(o3);
                    return;
            }
        }
    }

    /** N0(LI2/b$d$d;)V */
    public static void N0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseDescription;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseStatus;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i2 = (state instanceof api.I2.AboutLicenseViewModel$d$d$c ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    i5 = api.e.l.H;
                    o6 = new api.java.lang.Object[i3];
                    i8 = 4;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o4 = self;
                    o4 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o4, i5, o6, o7, i8, o9);
                    block = 24; continue;
                case 6:
                    i4 = (state instanceof api.I2.AboutLicenseViewModel$d$d$g ? 1 : 0);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    i6 = api.e.l.F;
                    o7 = new api.java.lang.Object[i3];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    o4 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o5, i6, o7, o8, i9, o10);
                    block = 24; continue;
                case 8:
                    i4 = (state instanceof api.I2.AboutLicenseViewModel$d$d$a ? 1 : 0);
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    o4 = state;
                    o4 = bridge.Runtime.cast(o4, api.I2.AboutLicenseViewModel$d$d$a.class);
                    o4 = ((api.I2.AboutLicenseViewModel$d$d$a) o4).g();
                    i6 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).i1(o4);
                    o7 = new api.java.lang.Object[i3];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    o4 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o5, i6, o7, o8, i9, o10);
                    block = 24; continue;
                case 10:
                    i4 = (state instanceof api.I2.AboutLicenseViewModel$d$d$e ? 1 : 0);
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    o4 = state;
                    o4 = bridge.Runtime.cast(o4, api.I2.AboutLicenseViewModel$d$d$e.class);
                    o4 = ((api.I2.AboutLicenseViewModel$d$d$e) o4).h();
                    i6 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).i1(o4);
                    o7 = new api.java.lang.Object[i3];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    o4 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o5, i6, o7, o8, i9, o10);
                    block = 24; continue;
                case 12:
                    i4 = (state instanceof api.I2.AboutLicenseViewModel$d$d$i ? 1 : 0);
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    o4 = state;
                    o4 = bridge.Runtime.cast(o4, api.I2.AboutLicenseViewModel$d$d$i.class);
                    o4 = ((api.I2.AboutLicenseViewModel$d$d$i) o4).h();
                    i6 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).i1(o4);
                    o7 = new api.java.lang.Object[i3];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    o4 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o5, i6, o7, o8, i9, o10);
                    block = 24; continue;
                case 14:
                    i4 = (state instanceof api.I2.AboutLicenseViewModel$d$d$j ? 1 : 0);
                    if (i4 == 0) { block = 16; continue; }
                case 15:
                    o4 = state;
                    o4 = bridge.Runtime.cast(o4, api.I2.AboutLicenseViewModel$d$d$j.class);
                    o4 = ((api.I2.AboutLicenseViewModel$d$d$j) o4).i();
                    i6 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).j1(o4);
                    o7 = new api.java.lang.Object[i3];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    o4 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o5, i6, o7, o8, i9, o10);
                    block = 24; continue;
                case 16:
                    i4 = (state instanceof api.I2.AboutLicenseViewModel$d$d$k ? 1 : 0);
                    if (i4 == 0) { block = 18; continue; }
                case 17:
                    o4 = state;
                    o4 = bridge.Runtime.cast(o4, api.I2.AboutLicenseViewModel$d$d$k.class);
                    o4 = ((api.I2.AboutLicenseViewModel$d$d$k) o4).i();
                    i6 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).j1(o4);
                    o7 = new api.java.lang.Object[i3];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    o4 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o5, i6, o7, o8, i9, o10);
                    block = 24; continue;
                case 18:
                    i4 = (state instanceof api.I2.AboutLicenseViewModel$d$d$f ? 1 : 0);
                    if (i4 == 0) { block = 20; continue; }
                case 19:
                    block = 23; continue;
                case 20:
                    i4 = (state instanceof api.I2.AboutLicenseViewModel$d$d$b ? 1 : 0);
                    if (i4 == 0) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    i4 = (state instanceof api.I2.AboutLicenseViewModel$d$d$l ? 1 : 0);
                    if (i4 == 0) { block = 49; continue; }
                case 23:
                    i6 = api.e.l.K;
                    o7 = new api.java.lang.Object[i3];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    o4 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o5, i6, o7, o8, i9, o10);
                case 24:
                    ((api.android.widget.TextView) o1).setText(o4);
                    i1 = 0;
                    o1 = null;
                    if (i2 == 0) { block = 26; continue; }
                case 25:
                    i4 = 1;
                    api.W4.VisibilityExtensions.b(o0, i3, i4, o1);
                    block = 27; continue;
                case 26:
                    api.W4.VisibilityExtensions.c(o0);
                case 27:
                    o4 = ((api.android.view.View) o0).getContext();
                    o5 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    i5 = api.e.b.G;
                    i4 = api.y3.ColorExtensions.a(o4, i5);
                    i5 = (state instanceof api.I2.AboutLicenseViewModel$d$d$g ? 1 : 0);
                    if (i5 == 0) { block = 29; continue; }
                case 28:
                    state = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) state).$init();
                    i6 = api.e.l.G;
                    o7 = new api.java.lang.Object[i3];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o5, i6, o7, o8, i9, o10);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).f0(state, o1, i4);
                    block = 47; continue;
                case 29:
                    i5 = (state instanceof api.I2.AboutLicenseViewModel$d$d$l ? 1 : 0);
                    if (i5 == 0) { block = 31; continue; }
                case 30:
                    o1 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o1).$init();
                    state = bridge.Runtime.cast(state, api.I2.AboutLicenseViewModel$d$d$h.class);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).j0(o1, state);
                    block = 47; continue;
                case 31:
                    i5 = (state instanceof api.I2.AboutLicenseViewModel$d$d$k ? 1 : 0);
                    if (i5 == 0) { block = 33; continue; }
                case 32:
                    o1 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o1).$init();
                    state = bridge.Runtime.cast(state, api.I2.AboutLicenseViewModel$d$d$h.class);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).j0(o1, state);
                    block = 47; continue;
                case 33:
                    i5 = (state instanceof api.I2.AboutLicenseViewModel$d$d$i ? 1 : 0);
                    if (i5 == 0) { block = 35; continue; }
                case 34:
                    o1 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o1).$init();
                    state = bridge.Runtime.cast(state, api.I2.AboutLicenseViewModel$d$d$h.class);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).j0(o1, state);
                    block = 47; continue;
                case 35:
                    i5 = (state instanceof api.I2.AboutLicenseViewModel$d$d$j ? 1 : 0);
                    if (i5 == 0) { block = 37; continue; }
                case 36:
                    o1 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o1).$init();
                    state = bridge.Runtime.cast(state, api.I2.AboutLicenseViewModel$d$d$h.class);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).j0(o1, state);
                    block = 47; continue;
                case 37:
                    i5 = (state instanceof api.I2.AboutLicenseViewModel$d$d$a ? 1 : 0);
                    if (i5 == 0) { block = 39; continue; }
                case 38:
                    o1 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o1).$init();
                    state = bridge.Runtime.cast(state, api.I2.AboutLicenseViewModel$d$d$h.class);
                    state = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).j0(o1, state);
                    state = api.x3.SpannableStringBuilderExtensions.a(state);
                    state = api.x3.SpannableStringBuilderExtensions.a(state);
                    i6 = api.e.l.A;
                    o7 = new api.java.lang.Object[i3];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o5, i6, o7, o8, i9, o10);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).f0(state, o1, i4);
                    block = 47; continue;
                case 39:
                    i5 = (state instanceof api.I2.AboutLicenseViewModel$d$d$e ? 1 : 0);
                    if (i5 == 0) { block = 41; continue; }
                case 40:
                    o1 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o1).$init();
                    state = bridge.Runtime.cast(state, api.I2.AboutLicenseViewModel$d$d$h.class);
                    state = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).j0(o1, state);
                    state = api.x3.SpannableStringBuilderExtensions.a(state);
                    state = api.x3.SpannableStringBuilderExtensions.a(state);
                    i6 = api.e.l.D;
                    o7 = new api.java.lang.Object[i3];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o5, i6, o7, o8, i9, o10);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).f0(state, o1, i4);
                    block = 47; continue;
                case 41:
                    if (i2 == 0) { block = 43; continue; }
                case 42:
                    block = 47; continue;
                case 43:
                    i1 = (state instanceof api.I2.AboutLicenseViewModel$d$d$b ? 1 : 0);
                    if (i1 == 0) { block = 45; continue; }
                case 44:
                    o1 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o1).$init();
                    state = bridge.Runtime.cast(state, api.I2.AboutLicenseViewModel$d$d$h.class);
                    state = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).j0(o1, state);
                    state = api.x3.SpannableStringBuilderExtensions.a(state);
                    state = api.x3.SpannableStringBuilderExtensions.a(state);
                    i6 = api.e.l.A;
                    o7 = new api.java.lang.Object[i3];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o5, i6, o7, o8, i9, o10);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).f0(state, o1, i4);
                    block = 47; continue;
                case 45:
                    i1 = (state instanceof api.I2.AboutLicenseViewModel$d$d$f ? 1 : 0);
                    if (i1 == 0) { block = 48; continue; }
                case 46:
                    o1 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o1).$init();
                    state = bridge.Runtime.cast(state, api.I2.AboutLicenseViewModel$d$d$h.class);
                    state = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).j0(o1, state);
                    state = api.x3.SpannableStringBuilderExtensions.a(state);
                    state = api.x3.SpannableStringBuilderExtensions.a(state);
                    i6 = api.e.l.D;
                    o7 = new api.java.lang.Object[i3];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o5, i6, o7, o8, i9, o10);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).f0(state, o1, i4);
                case 47:
                    ((api.android.widget.TextView) o0).setText(o1);
                    return;
                case 48:
                    state = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
                case 49:
                    state = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
            }
        }
    }

    /** O0(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$b;)V */
    public static void O0(Object self, Object strategy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).neutralButton;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = (strategy instanceof api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$b$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o3 = strategy;
                    block = 5; continue;
                case 4:
                    o3 = o2;
                case 5:
                    i4 = 0;
                    o4 = null;
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    iA1 = 1;
                    api.W4.VisibilityExtensions.b(o0, i4, iA1, o2);
                    return;
                case 7:
                    api.W4.VisibilityExtensions.c(o0);
                    i2 = (strategy instanceof api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$b$c ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    i4 = api.e.l.p;
                    block = 12; continue;
                case 9:
                    i2 = (strategy instanceof api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$b$a ? 1 : 0);
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    i4 = api.e.l.d;
                    block = 12; continue;
                case 11:
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    ((api.android.widget.TextView) o0).setText(i4);
                    o1 = api.W1.d.$allocate();
                    ((api.W1.d) o1).$init(strategy, self);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                    return;
                case 13:
                    strategy = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) strategy).$init();
                    throw (Throwable) strategy;
            }
        }
    }

    /** Q0(LI2/b$d$d$i;)V */
    public static void Q0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i2 = 0, i4 = 0, i10 = 0, i11 = 0;
        o0 = api.h5.Animation.a;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).s0();
        o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).icon;
        o3 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseStatus;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseDescription;
        o5 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseOption;
        o6 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseKeyLayout;
        o7 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).primaryButton;
        o8 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).neutralButton;
        o9 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardBindLicense;
        i10 = 8;
        o10 = new api.android.view.View[i10];
        i11 = 0;
        o11 = null;
        ((Object[]) o10)[i11] = o2;
        i2 = 1;
        ((Object[]) o10)[i2] = o3;
        i2 = 2;
        ((Object[]) o10)[i2] = o4;
        i2 = 3;
        ((Object[]) o10)[i2] = o5;
        i2 = 4;
        ((Object[]) o10)[i2] = o6;
        i2 = 5;
        ((Object[]) o10)[i2] = o7;
        i2 = 6;
        ((Object[]) o10)[i2] = o8;
        i2 = 7;
        ((Object[]) o10)[i2] = o9;
        o5 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$t.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$t) o5).$init(self, state);
        i2 = 1;
        i4 = 1;
        o3 = o10;
        ((api.h5.Animation) o0).o(o1, i2, o3, i4, o5);
        return;
    }

    /** R0(LI2/b$d$d$j;)V */
    public static void R0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i2 = 0, i4 = 0, i10 = 0, i11 = 0;
        o0 = api.h5.Animation.a;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).s0();
        o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).icon;
        o3 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseStatus;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseDescription;
        o5 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseOption;
        o6 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseKeyLayout;
        o7 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).primaryButton;
        o8 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).neutralButton;
        o9 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardBindLicense;
        i10 = 8;
        o10 = new api.android.view.View[i10];
        i11 = 0;
        o11 = null;
        ((Object[]) o10)[i11] = o2;
        i2 = 1;
        ((Object[]) o10)[i2] = o3;
        i2 = 2;
        ((Object[]) o10)[i2] = o4;
        i2 = 3;
        ((Object[]) o10)[i2] = o5;
        i2 = 4;
        ((Object[]) o10)[i2] = o6;
        i2 = 5;
        ((Object[]) o10)[i2] = o7;
        i2 = 6;
        ((Object[]) o10)[i2] = o8;
        i2 = 7;
        ((Object[]) o10)[i2] = o9;
        o5 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$u.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$u) o5).$init(self, state);
        i2 = 1;
        i4 = 1;
        o3 = o10;
        ((api.h5.Animation) o0).o(o1, i2, o3, i4, o5);
        return;
    }

    /** S0(LI2/b$d$d$k;)V */
    public static void S0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i2 = 0, i4 = 0, i10 = 0, i11 = 0;
        o0 = api.h5.Animation.a;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).s0();
        o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).icon;
        o3 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseStatus;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseDescription;
        o5 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseOption;
        o6 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseKeyLayout;
        o7 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).primaryButton;
        o8 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).neutralButton;
        o9 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardBindLicense;
        i10 = 8;
        o10 = new api.android.view.View[i10];
        i11 = 0;
        o11 = null;
        ((Object[]) o10)[i11] = o2;
        i2 = 1;
        ((Object[]) o10)[i2] = o3;
        i2 = 2;
        ((Object[]) o10)[i2] = o4;
        i2 = 3;
        ((Object[]) o10)[i2] = o5;
        i2 = 4;
        ((Object[]) o10)[i2] = o6;
        i2 = 5;
        ((Object[]) o10)[i2] = o7;
        i2 = 6;
        ((Object[]) o10)[i2] = o8;
        i2 = 7;
        ((Object[]) o10)[i2] = o9;
        o5 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$v.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$v) o5).$init(self, state);
        i2 = 1;
        i4 = 1;
        o3 = o10;
        ((api.h5.Animation) o0).o(o1, i2, o3, i4, o5);
        return;
    }

    /** T0(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;)V */
    public static void T0(Object self, Object config) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseOption;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = api.e.h.l;
                    o2 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w) o2).$init(config, self, o0);
                    config = api.L4.PopupPackager$f.a(o0, i1, o2);
                    o1 = api.W1.i.$allocate();
                    ((api.W1.i) o1).$init(config);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                    return;
            }
        }
    }

    /** V0(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d;)V */
    public static void V0(Object self, Object strategy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).primaryButton;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = (strategy instanceof api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o3 = strategy;
                    block = 5; continue;
                case 4:
                    o3 = o2;
                case 5:
                    i4 = 0;
                    o4 = null;
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    iA1 = 1;
                    api.W4.VisibilityExtensions.b(o0, i4, iA1, o2);
                    return;
                case 7:
                    api.W4.VisibilityExtensions.c(o0);
                    i2 = (strategy instanceof api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$a ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    i4 = api.e.l.e;
                    block = 14; continue;
                case 9:
                    i2 = (strategy instanceof api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$c ? 1 : 0);
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    i4 = api.e.l.s;
                    block = 14; continue;
                case 11:
                    i2 = (strategy instanceof api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$d ? 1 : 0);
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    i4 = api.e.l.M;
                    block = 14; continue;
                case 13:
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    ((api.android.widget.TextView) o0).setText(i4);
                    o1 = api.W1.h.$allocate();
                    ((api.W1.h) o1).$init(strategy, self, o0);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                    return;
                case 15:
                    strategy = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) strategy).$init();
                    throw (Throwable) strategy;
            }
        }
    }

    /** X0(LI2/b$d$d;)V */
    public static void X0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = (state instanceof api.I2.AboutLicenseViewModel$d$d$g ? 1 : 0);
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    if (i1 != 0) { block = 8; continue; }
                case 3:
                    state = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardTrial;
                    if (state == null) { block = 5; continue; }
                case 4:
                    api.W4.VisibilityExtensions.b(state, i3, i2, o4);
                case 5:
                    state = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).buttonTrial;
                    if (state == null) { block = 7; continue; }
                case 6:
                    api.W4.VisibilityExtensions.b(state, i3, i2, o4);
                case 7:
                    return;
                case 8:
                    o1 = state;
                    o1 = bridge.Runtime.cast(o1, api.I2.AboutLicenseViewModel$d$d$g.class);
                    o5 = ((api.I2.AboutLicenseViewModel$d$d$g) o1).f();
                    if (o5 == null) { block = 46; continue; }
                case 9:
                    o5 = ((api.L0.ExtTrialInfo) o5).a();
                    if (o5 == null) { block = 46; continue; }
                case 10:
                    i5 = ((api.java.lang.Boolean) o5).booleanValue();
                    o5 = api.x3.BooleanExtensions.b(i5);
                    if (o5 == null) { block = 46; continue; }
                case 11:
                    o1 = ((api.I2.AboutLicenseViewModel$d$d$g) o1).f();
                    o1 = ((api.L0.ExtTrialInfo) o1).b();
                    if (o1 == null) { block = 14; continue; }
                case 12:
                    i5 = ((api.java.lang.Number) o1).intValue();
                    if (i5 <= 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    o1 = o4;
                case 15:
                    o5 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$x.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$x) o5).$init(self, state);
                    if (o1 == null) { block = 37; continue; }
                case 16:
                    state = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).buttonTrial;
                    if (state == null) { block = 18; continue; }
                case 17:
                    api.W4.VisibilityExtensions.b(state, i3, i2, o4);
                case 18:
                    state = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardTrial;
                    if (state == null) { block = 20; continue; }
                case 19:
                    api.W4.VisibilityExtensions.c(state);
                case 20:
                    state = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardTrial;
                    if (state == null) { block = 22; continue; }
                case 21:
                    i2 = api.e.f.I9;
                    state = ((api.android.view.View) state).findViewById(i2);
                    state = bridge.Runtime.cast(state, api.android.widget.TextView.class);
                    block = 23; continue;
                case 22:
                    state = o4;
                case 23:
                    if (state != null) { block = 25; continue; }
                case 24:
                    block = 29; continue;
                case 25:
                    i2 = api.e.l.L;
                    o6 = new api.java.lang.Object[i3];
                    if (i2 != 0) { block = 27; continue; }
                case 26:
                    o2 = o4;
                    block = 28; continue;
                case 27:
                    o6 = api.java.util.Arrays.copyOf(o6, i3);
                    o2 = ((api.android.content.Context) o0).getString(i2, o6);
                    i6 = 63;
                    o2 = api.androidx.core.text.HtmlCompat.fromHtml(o2, i6);
                case 28:
                    ((api.android.widget.TextView) state).setText(o2);
                case 29:
                    state = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardTrial;
                    if (state == null) { block = 31; continue; }
                case 30:
                    i2 = api.e.f.H9;
                    state = ((api.android.view.View) state).findViewById(i2);
                    o4 = state;
                    o4 = bridge.Runtime.cast(o4, api.android.widget.TextView.class);
                case 31:
                    if (o4 != null) { block = 33; continue; }
                case 32:
                    block = 34; continue;
                case 33:
                    iA1 = api.e.j.b;
                    i2 = ((api.java.lang.Integer) o1).intValue();
                    o6 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    state = api.y3.StringExtensions.c(o0, iA1, i2, i3, o6);
                    ((api.android.widget.TextView) o4).setText(state);
                case 34:
                    state = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardTrial;
                    if (state == null) { block = 45; continue; }
                case 35:
                    i2 = api.e.f.G9;
                    state = ((api.android.view.View) state).findViewById(i2);
                    state = bridge.Runtime.cast(state, api.android.widget.Button.class);
                    if (state == null) { block = 45; continue; }
                case 36:
                    i2 = api.e.j.a;
                    i4 = ((api.java.lang.Integer) o1).intValue();
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    o0 = api.y3.StringExtensions.c(o0, i2, i4, i3, o1);
                    ((api.android.widget.TextView) state).setText(o0);
                    o0 = api.W1.e.$allocate();
                    ((api.W1.e) o0).$init(o5);
                    ((api.android.view.View) state).setOnClickListener(o0);
                    block = 45; continue;
                case 37:
                    state = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardTrial;
                    if (state == null) { block = 39; continue; }
                case 38:
                    api.W4.VisibilityExtensions.b(state, i3, i2, o4);
                case 39:
                    state = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).buttonTrial;
                    if (state == null) { block = 41; continue; }
                case 40:
                    api.W4.VisibilityExtensions.c(state);
                case 41:
                    state = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).buttonTrial;
                    if (state == null) { block = 43; continue; }
                case 42:
                    i0 = api.e.l.n;
                    ((api.android.widget.TextView) state).setText(i0);
                case 43:
                    state = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).buttonTrial;
                    if (state == null) { block = 45; continue; }
                case 44:
                    o0 = api.W1.f.$allocate();
                    ((api.W1.f) o0).$init(o5);
                    ((api.android.view.View) state).setOnClickListener(o0);
                case 45:
                    return;
                case 46:
                    state = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardTrial;
                    if (state == null) { block = 48; continue; }
                case 47:
                    api.W4.VisibilityExtensions.b(state, i3, i2, o4);
                case 48:
                    state = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).buttonTrial;
                    if (state == null) { block = 50; continue; }
                case 49:
                    api.W4.VisibilityExtensions.b(state, i3, i2, o4);
                case 50:
                    return;
            }
        }
    }

    /** a1(LI2/b$d$d$l;)V */
    public static void a1(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i2 = 0, i4 = 0, i9 = 0, i10 = 0;
        o0 = api.h5.Animation.a;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).s0();
        o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).icon;
        o3 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseStatus;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseDescription;
        o5 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseKeyLayout;
        o6 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseOption;
        o7 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).primaryButton;
        o8 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).neutralButton;
        i9 = 7;
        o9 = new api.android.view.View[i9];
        i10 = 0;
        o10 = null;
        ((Object[]) o9)[i10] = o2;
        i2 = 1;
        ((Object[]) o9)[i2] = o3;
        i2 = 2;
        ((Object[]) o9)[i2] = o4;
        i2 = 3;
        ((Object[]) o9)[i2] = o5;
        i2 = 4;
        ((Object[]) o9)[i2] = o6;
        i2 = 5;
        ((Object[]) o9)[i2] = o7;
        i2 = 6;
        ((Object[]) o9)[i2] = o8;
        o5 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$y.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$y) o5).$init(self, state);
        i2 = 1;
        i4 = 1;
        o3 = o9;
        ((api.h5.Animation) o0).o(o1, i2, o3, i4, o5);
        return;
    }

    /** b1()V */
    public static void b1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = api.h5.Animation.a;
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).s0();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.java.util.Arrays.copyOf(o0, i1);
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.android.view.View[].class);
                    i6 = 8;
                    i7 = 0;
                    o7 = null;
                    i2 = 1;
                    l3 = 0L;
                    i5 = 0;
                    o5 = null;
                    o0 = o8;
                    api.h5.Animation.l(o0, o1, i2, l3, o5, i6, o7);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).preloader;
                    i1 = 1;
                    o2 = new api.android.view.View[i1];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o2)[i3] = o0;
                    l3 = 0L;
                    ((api.h5.Animation) o8).f(o2, i1, l3);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).preloader;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) o0).d();
                case 2:
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).t0();
        return o0;
    }

    /** c1()V */
    public static void c1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$z.e;
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "License reactivated dialog";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** d1()V */
    public static void d1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cantUpdateLicenseSnack;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.b5.SnackbarWrapper) o0).d();
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o1 = api.a5.Snack$h.$allocate();
                    i2 = api.e.f.a4;
                    o0 = ((api.android.view.View) o0).findViewById(i2);
                    o2 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    ((api.a5.Snack$h) o1).$init(o0);
                    i0 = api.e.e.d1;
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    o0 = api.a5.SnackMessageBuilder$a.b(o1, i0, i2, i3, o4);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    i6 = api.e.l.w;
                    o7 = new api.java.lang.Object[i2];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o5, i6, o7, o8, i9, o10);
                    o0 = ((api.a5.AbstractSnackBuilder) o0).v(o1);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    o0 = ((api.a5.AbstractSnackBuilder) o0).k(i2);
                    o0 = bridge.Runtime.cast(o0, api.a5.SnackMessageBuilder.class);
                    i1 = 1;
                    o0 = api.a5.SnackMessageBuilder$a.a(o0, i1, o4, i3, o4);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    o0 = ((api.a5.AbstractSnackBuilder) o0).j();
                    o0 = bridge.Runtime.cast(o0, api.b5.DefaultSnackbarWrapper.class);
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cantUpdateLicenseSnack = o0;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.b5.SnackbarWrapper) o0).d();
                case 8:
                    return;
            }
        }
    }

    /** e1()V */
    public static void e1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).t0();
                    o2 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$A.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$A) o2).$init(self);
                    api.w2.RelatedToLicenseExtensions.b(self, o0, o1, o2);
                    return;
            }
        }
    }

    /** f0(Landroid/text/SpannableStringBuilder;Ljava/lang/String;I)Landroid/text/SpannableStringBuilder; */
    public static Object f0(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA2 = 0;
        o0 = api.android.text.SpannableString.$allocate();
        ((api.android.text.SpannableString) o0).$init(arg2);
        o1 = api.android.text.style.ForegroundColorSpan.$allocate();
        ((api.android.text.style.ForegroundColorSpan) o1).$init(arg3);
        iA2 = ((api.java.lang.String) arg2).length();
        arg3 = 33;
        i2 = 0;
        o2 = null;
        ((api.android.text.SpannableString) o0).setSpan(o1, i2, iA2, arg3);
        arg1 = ((api.android.text.SpannableStringBuilder) arg1).append(o0);
        arg2 = "append(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        return arg1;
    }

    /** f1()V */
    public static void f1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).checkingLicenseSnack;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.b5.SnackbarWrapper) o0).d();
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o1 = api.a5.Snack$h.$allocate();
                    i2 = api.e.f.a4;
                    o0 = ((api.android.view.View) o0).findViewById(i2);
                    o2 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    ((api.a5.Snack$h) o1).$init(o0);
                    i4 = api.e.l.x;
                    i0 = 0;
                    o0 = null;
                    o5 = new api.java.lang.Object[i0];
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = self;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o3, i4, o5, o6, i7, o8);
                    o0 = ((api.a5.AbstractSnackBuilder) o1).v(o0);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    i1 = -2;
                    o0 = ((api.a5.AbstractSnackBuilder) o0).k(i1);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    o0 = ((api.a5.AbstractSnackBuilder) o0).j();
                    o0 = bridge.Runtime.cast(o0, api.b5.DefaultSnackbarWrapper.class);
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).checkingLicenseSnack = o0;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.b5.SnackbarWrapper) o0).d();
                case 8:
                    return;
            }
        }
    }

    /** g0(Landroid/text/SpannableStringBuilder;Ljava/lang/Integer;Ljava/lang/Integer;)Landroid/text/SpannableStringBuilder; */
    public static Object g0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    if (arg3 == null) { block = 3; continue; }
                case 2:
                    i1 = api.e.l.f;
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg3};
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    arg2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    arg1 = ((api.android.text.SpannableStringBuilder) arg1).append(arg2);
                    arg2 = "append(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                case 3:
                    return arg1;
            }
        }
    }

    /** g1()V */
    public static void g1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).failedResetLicenseSnack;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.b5.SnackbarWrapper) o0).d();
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o1 = api.a5.Snack$h.$allocate();
                    i2 = api.e.f.a4;
                    o0 = ((api.android.view.View) o0).findViewById(i2);
                    o2 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    ((api.a5.Snack$h) o1).$init(o0);
                    i0 = api.e.e.d1;
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    o0 = api.a5.SnackMessageBuilder$a.b(o1, i0, i2, i3, o4);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    i6 = api.e.l.y;
                    o7 = new api.java.lang.Object[i2];
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o5, i6, o7, o8, i9, o10);
                    o0 = ((api.a5.AbstractSnackBuilder) o0).v(o1);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    o0 = ((api.a5.AbstractSnackBuilder) o0).k(i2);
                    o0 = bridge.Runtime.cast(o0, api.a5.SnackMessageBuilder.class);
                    i1 = 1;
                    o0 = api.a5.SnackMessageBuilder$a.a(o0, i1, o4, i3, o4);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    o0 = ((api.a5.AbstractSnackBuilder) o0).j();
                    o0 = bridge.Runtime.cast(o0, api.b5.DefaultSnackbarWrapper.class);
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).failedResetLicenseSnack = o0;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.b5.SnackbarWrapper) o0).d();
                case 8:
                    return;
            }
        }
    }

    /** h0(Landroid/text/SpannableStringBuilder;LN0/k$l;)Landroid/text/SpannableStringBuilder; */
    public static Object h0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.N0.PlusState$l$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 8; continue;
                case 2:
                    i0 = (arg2 instanceof api.N0.PlusState$l$c ? 1 : 0);
                    o1 = "append(...)";
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i3 = api.e.l.N;
                    o0 = api.a3.DateFormatter.a;
                    arg2 = bridge.Runtime.cast(arg2, api.N0.PlusState$l$c.class);
                    arg2 = ((api.N0.PlusState$l$c) arg2).a();
                    o2 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.G;
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).getLocalization();
                    o5 = api.a3.DateFormatStrategy.Date;
                    arg2 = ((api.a3.DateFormatter) o0).b(arg2, o2, o4, o5);
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = self;
                    arg2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o2, i3, o4, o5, i6, o7);
                    arg1 = ((api.android.text.SpannableStringBuilder) arg1).append(arg2);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    arg1 = api.x3.SpannableStringBuilderExtensions.a(arg1);
                    block = 8; continue;
                case 4:
                    i0 = (arg2 instanceof api.N0.PlusState$l$a ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i3 = api.e.l.o;
                    iA2 = 0;
                    arg2 = null;
                    o4 = new api.java.lang.Object[iA2];
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = self;
                    arg2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o2, i3, o4, o5, i6, o7);
                    arg1 = ((api.android.text.SpannableStringBuilder) arg1).append(arg2);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    arg1 = api.x3.SpannableStringBuilderExtensions.a(arg1);
                    block = 8; continue;
                case 6:
                    i0 = (arg2 instanceof api.N0.PlusState$l$d ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    i3 = api.e.l.q;
                    o0 = api.a3.DateFormatter.a;
                    arg2 = bridge.Runtime.cast(arg2, api.N0.PlusState$l$d.class);
                    arg2 = ((api.N0.PlusState$l$d) arg2).a();
                    o2 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.G;
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).getLocalization();
                    o5 = api.a3.DateFormatStrategy.Date;
                    arg2 = ((api.a3.DateFormatter) o0).b(arg2, o2, o4, o5);
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = self;
                    arg2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o2, i3, o4, o5, i6, o7);
                    arg1 = ((api.android.text.SpannableStringBuilder) arg1).append(arg2);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    arg1 = api.x3.SpannableStringBuilderExtensions.a(arg1);
                case 8:
                    return arg1;
                case 9:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** h1(Landroid/view/View;)V */
    public static void h1(Object self, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Reset license dialog";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** i0(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)Landroid/text/SpannableStringBuilder; */
    public static Object i0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 6; continue; }
                case 1:
                    arg2 = api.x3.StringExtensions.e(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    if (arg2 == null) { block = 6; continue; }
                case 2:
                    i0 = api.N8.o.y(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = arg1;
                    block = 5; continue;
                case 4:
                    o0 = api.x3.SpannableStringBuilderExtensions.a(arg1);
                case 5:
                    i2 = api.e.l.r;
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    arg2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o1, i2, o3, o4, i5, o6);
                    arg2 = ((api.android.text.SpannableStringBuilder) o0).append(arg2);
                    block = 7; continue;
                case 6:
                    iA2 = 0;
                    arg2 = null;
                case 7:
                    if (arg2 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = arg2;
                case 10:
                    return arg1;
            }
        }
    }

    /** i1(LN0/k$m;)I */
    public static int i1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$e.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 8; continue;
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 4; continue;
                        case 6: block = 3; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    iA1 = api.e.l.C;
                    block = 9; continue;
                case 3:
                    iA1 = api.e.l.B;
                    block = 9; continue;
                case 4:
                    iA1 = api.e.l.z;
                    block = 9; continue;
                case 5:
                    iA1 = api.e.l.J;
                    block = 9; continue;
                case 6:
                    iA1 = api.e.l.E;
                    block = 9; continue;
                case 7:
                    iA1 = api.e.l.I;
                    block = 9; continue;
                case 8:
                    iA1 = api.e.l.H;
                case 9:
                    return iA1;
            }
        }
    }

    /** j0(Landroid/text/SpannableStringBuilder;LI2/b$d$d$h;)Landroid/text/SpannableStringBuilder; */
    public static Object j0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.I2.AboutLicenseViewModel$d$d$d ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.I2.AboutLicenseViewModel$d$d$d.class);
                    o0 = ((api.I2.AboutLicenseViewModel$d$d$d) o0).c();
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).h0(arg1, o0);
                    block = 4; continue;
                case 2:
                    i0 = (arg2 instanceof api.I2.AboutLicenseViewModel$d$d$m ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.I2.AboutLicenseViewModel$d$d$m.class);
                    o0 = ((api.I2.AboutLicenseViewModel$d$d$m) o0).c();
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).k0(arg1, o0);
                case 4:
                    o0 = ((api.I2.AboutLicenseViewModel$d$d$h) arg2).b();
                    o1 = ((api.I2.AboutLicenseViewModel$d$d$h) arg2).d();
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).g0(arg1, o0, o1);
                    arg2 = ((api.I2.AboutLicenseViewModel$d$d$h) arg2).a();
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).i0(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** j1(LN0/k$r;)I */
    public static int j1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$e.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 8; continue;
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 4; continue;
                        case 6: block = 3; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    iA1 = api.e.l.C;
                    block = 9; continue;
                case 3:
                    iA1 = api.e.l.B;
                    block = 9; continue;
                case 4:
                    iA1 = api.e.l.z;
                    block = 9; continue;
                case 5:
                    iA1 = api.e.l.J;
                    block = 9; continue;
                case 6:
                    iA1 = api.e.l.E;
                    block = 9; continue;
                case 7:
                    iA1 = api.e.l.I;
                    block = 9; continue;
                case 8:
                    iA1 = api.e.l.H;
                case 9:
                    return iA1;
            }
        }
    }

    /** k0(Landroid/text/SpannableStringBuilder;Ljava/util/Date;)Landroid/text/SpannableStringBuilder; */
    public static Object k0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i1 = api.e.l.N;
                    o0 = api.a3.DateFormatter.a;
                    o2 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.G;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).getLocalization();
                    o4 = api.a3.DateFormatStrategy.Date;
                    arg2 = ((api.a3.DateFormatter) o0).b(arg2, o2, o3, o4);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    arg2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    arg1 = ((api.android.text.SpannableStringBuilder) arg1).append(arg2);
                    arg2 = "append(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg1 = api.x3.SpannableStringBuilderExtensions.a(arg1);
                    return arg1;
            }
        }
    }

    /** l0(LN0/k$m;)Z */
    public static int l0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N0.PlusState$m.Custom;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** m0(LN0/k$r;)Z */
    public static int m0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N0.PlusState$r.Custom;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** n0()V */
    public static void n0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).p0();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).o0();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).q0();
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).checkingLicenseSnack = o0;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cantUpdateLicenseSnack = o0;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).failedResetLicenseSnack = o0;
        return;
    }

    /** o0()V */
    public static void o0(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cantUpdateLicenseSnack;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.b5.SnackbarWrapper) o0).a();
                case 2:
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
        iA3 = api.e.g.Z;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).getBus();
        o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).n0();
        return;
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onStart();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).getVm();
        i1 = 1;
        ((api.I2.AboutLicenseViewModel) o0).s(i1);
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).subscriptions;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).getBus();
        o5 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$i) o5).$init(self);
        o1 = api.w2.LicenseNavigationEvents$c.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        i2 = 0;
        o2 = null;
        i3 = 1;
        i4 = 1;
        o0 = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) savedInstanceState).add(o0);
        savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).subscriptions;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).getBus();
        o5 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$j) o5).$init(self);
        o1 = api.w2.LicenseNavigationEvents$a.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        i2 = 1;
        o0 = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) savedInstanceState).add(o0);
        iA2 = api.e.f.o2;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.Button.class);
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).primaryButton = savedInstanceState;
        iA2 = api.e.f.n2;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.Button.class);
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).neutralButton = savedInstanceState;
        iA2 = api.e.f.t6;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseStatus = savedInstanceState;
        iA2 = api.e.f.o6;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseDescription = savedInstanceState;
        iA2 = api.e.f.x7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).preloader = savedInstanceState;
        iA2 = api.e.f.s6;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.ImageView.class);
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseOption = savedInstanceState;
        iA2 = api.e.f.p6;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.LinearLayout.class);
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseKeyLayout = savedInstanceState;
        iA2 = api.e.f.r6;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.LinearLayout.class);
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseKeyTouchArea = savedInstanceState;
        iA2 = api.e.f.V5;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.ImageView.class);
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).icon = savedInstanceState;
        iA2 = api.e.f.M1;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.view.ViewGroup.class);
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardTrial = savedInstanceState;
        iA2 = api.e.f.H1;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.Button.class);
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).buttonTrial = savedInstanceState;
        iA2 = api.e.f.L1;
        view = ((api.android.view.View) view).findViewById(iA2);
        view = bridge.Runtime.cast(view, api.android.view.ViewGroup.class);
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardBindLicense = view;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).b1();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).x0();
        view = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).getVm();
        iA2 = 0;
        savedInstanceState = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, savedInstanceState, i0, savedInstanceState);
        return;
    }

    /** p0()V */
    public static void p0(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).checkingLicenseSnack;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.b5.SnackbarWrapper) o0).a();
                case 2:
                    return;
            }
        }
    }

    /** q0()V */
    public static void q0(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).failedResetLicenseSnack;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.b5.SnackbarWrapper) o0).a();
                case 2:
                    return;
            }
        }
    }

    /** r0()V */
    public static void r0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).primaryButton;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.W4.VisibilityExtensions.b(o0, i3, i2, o1);
                case 2:
                    o0 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$b$c.a;
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).O0(o0);
                    o0 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c$b.f;
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).T0(o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardTrial;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    api.W4.VisibilityExtensions.b(o0, i3, i2, o1);
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).buttonTrial;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    api.W4.VisibilityExtensions.b(o0, i3, i2, o1);
                case 6:
                    return;
            }
        }
    }

    /** s0()[Landroid/view/View; */
    public static Object s0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i11 = 0, i12 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).icon;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).primaryButton;
        o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).neutralButton;
        o3 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseStatus;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseDescription;
        o5 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseKeyLayout;
        o6 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).licenseOption;
        o7 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).preloader;
        o8 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardTrial;
        o9 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).buttonTrial;
        o10 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).cardBindLicense;
        i11 = 11;
        o11 = new api.android.view.View[i11];
        i12 = 0;
        o12 = null;
        ((Object[]) o11)[i12] = o0;
        i0 = 1;
        ((Object[]) o11)[i0] = o1;
        i0 = 2;
        ((Object[]) o11)[i0] = o2;
        i0 = 3;
        ((Object[]) o11)[i0] = o3;
        i0 = 4;
        ((Object[]) o11)[i0] = o4;
        i0 = 5;
        ((Object[]) o11)[i0] = o5;
        i0 = 6;
        ((Object[]) o11)[i0] = o6;
        i0 = 7;
        ((Object[]) o11)[i0] = o7;
        i0 = 8;
        ((Object[]) o11)[i0] = o8;
        i0 = 9;
        ((Object[]) o11)[i0] = o9;
        i0 = 10;
        ((Object[]) o11)[i0] = o10;
        return o11;
    }

    /** t0()Lz/e; */
    public static Object t0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.LicenseSettingsScreen;
        return o0;
    }

    /** v0()LI2/b; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).n;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.AboutLicenseViewModel.class);
        return o0;
    }

    /** w0(Ljava/lang/String;)Ljava/lang/String; */
    public static Object w0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 2;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.java.lang.String) arg1).substring(i0, i1);
                    o2 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    i3 = ((api.java.lang.String) arg1).length();
                    i3 = i3 - i1;
                    i3 = api.java.lang.Math.min(i1, i3);
                    i4 = ((api.java.lang.String) arg1).length();
                    i4 = i4 - i1;
                    o3 = ((api.java.lang.String) arg1).substring(i3, i4);
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o2);
                    o4 = api.N8.Regex$k.$allocate();
                    o5 = ".";
                    ((api.N8.Regex$k) o4).$init(o5);
                    o5 = "*";
                    o3 = ((api.N8.Regex$k) o4).f(o3, o5);
                    i4 = ((api.java.lang.String) arg1).length();
                    i4 = i4 - i1;
                    i1 = api.java.lang.Math.max(i1, i4);
                    i4 = ((api.java.lang.String) arg1).length();
                    arg1 = ((api.java.lang.String) arg1).substring(i1, i4);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                case 2:
                    return arg1;
            }
        }
    }

    /** x0()V */
    public static void x0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).getVm();
        o0 = ((api.I2.AboutLicenseViewModel) o0).getConfigurationLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$f) o2).$init(self);
        o3 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$k) o3).$init(o2);
        ((api.androidx.lifecycle.LiveData) o0).observe(o1, o3);
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).getVm();
        o0 = ((api.I2.AboutLicenseViewModel) o0).getReactivationLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$g) o2).$init(self);
        o3 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$k) o3).$init(o2);
        ((api.g5.RealTimeLiveData) o0).observe(o1, o3);
        return;
    }

    /** y0(Lw2/a;)V */
    public static void y0(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).getBus();
                    o1 = ((api.java.lang.Object) event).$getClass();
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    ((api.m3.Bus$e) o0).d(o1);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).getVm();
                    ((api.I2.AboutLicenseViewModel) o0).u();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) self).t0();
                    o2 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$h) o2).$init(self, event);
                    api.w2.RelatedToLicenseExtensions.b(self, o0, o1, o2);
                    return;
            }
        }
    }
}
