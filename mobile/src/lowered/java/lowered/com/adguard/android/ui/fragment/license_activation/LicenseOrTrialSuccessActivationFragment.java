package lowered.com.adguard.android.ui.fragment.license_activation;

/** com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment */
public final class LicenseOrTrialSuccessActivationFragment {
    /** Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$a; */
    public static Object l;
    /** Le7/g; */
    public Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment.l = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.Z4.m) self).$init();
        o0 = api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$d) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$e) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$f) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.N.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        o4 = api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$g) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$h) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment) self).k = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;)LI2/N; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment) arg1).C();
        return arg1;
    }

    /** E(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object E(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "insets";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        i0 = api.androidx.core.view.WindowInsetsCompat$Type.navigationBars();
        o0 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getInsets(i0);
        o1 = "getInsets(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        i0 = ((api.androidx.core.graphics.Insets) o0).bottom;
        i1 = ((api.android.view.View) arg1).getPaddingLeft();
        i2 = ((api.android.view.View) arg1).getPaddingTop();
        i3 = ((api.android.view.View) arg1).getPaddingRight();
        ((api.android.view.View) arg1).setPadding(i1, i2, i3, i0);
        return arg2;
    }

    /** F(Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;Landroid/view/View;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment) arg1).D();
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;Landroid/view/View;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment) arg1).D();
        return;
    }

    /** x(Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;Landroid/view/View;)V */
    public static void x(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment.F(arg1, arg2);
        return;
    }

    /** y(Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;Landroid/view/View;)V */
    public static void y(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment.G(arg1, arg2);
        return;
    }

    /** z(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object z(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment.E(arg1, arg2);
        return arg1;
    }

    /** B()Lz/e; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.e.OtherActivityScreen;
        return o0;
    }

    /** C()LI2/N; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment) self).k;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.N.class);
        return o0;
    }

    /** D()V */
    public static void D(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o9 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.g5.k.a;
                    o3 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o3).$init();
                    o1 = "navigate to about license";
                    i2 = 1;
                    ((api.android.os.BaseBundle) o3).putBoolean(o1, i2);
                    o1 = api.e7.E.a;
                    i7 = 56;
                    i8 = 0;
                    o8 = null;
                    o2 = api.com.adguard.android.ui.activity.MainActivity.class;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = o9;
                    api.g5.k.x(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    ((api.android.app.Activity) o9).finish();
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment) self).B();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "inflater";
                    api.kotlin.jvm.internal.p.g(arg1, arg3);
                    arg3 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    api.g.a.a(arg3);
                case 2:
                    iA3 = api.e.g.b1;
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
                    return arg1;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.Z4.m) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    arg2 = ((api.android.app.Activity) arg2).getIntent();
                    if (arg2 == null) { block = 4; continue; }
                case 2:
                    arg2 = ((api.android.content.Intent) arg2).getExtras();
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    o1 = "LICENSE_OR_TRIAL_SUCCESS_ACTIVATION_STRATEGY_KEY";
                    arg2 = ((api.android.os.Bundle) arg2).getSerializable(o1);
                    block = 5; continue;
                case 4:
                    arg2 = o0;
                case 5:
                    i1 = (arg2 instanceof api.w2.b ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    arg2 = bridge.Runtime.cast(arg2, api.w2.b.class);
                    block = 8; continue;
                case 7:
                    arg2 = o0;
                case 8:
                    if (arg2 != null) { block = 10; continue; }
                case 9:
                    iA1 = 0;
                    arg1 = null;
                    iA2 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.i.b(self, iA1, o0, iA2, o0);
                    return;
                case 10:
                    i0 = api.e.f.z9;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.android.widget.TextView.class);
                    i0 = api.e.f.m9;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.android.widget.TextView.class);
                    i0 = api.e.f.F3;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    i0 = api.e.f.u2;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o7 = o0;
                    o7 = bridge.Runtime.cast(o7, api.android.view.ViewGroup.class);
                    i0 = api.e.f.x7;
                    o6 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = api.S1.a.$allocate();
                    ((api.S1.a) o0).$init();
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(o7, o0);
                    i0 = api.e.f.t7;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.Button.class);
                    o1 = api.S1.b.$allocate();
                    ((api.S1.b) o1).$init(self);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                    i0 = api.e.f.i2;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
                    o1 = api.S1.c.$allocate();
                    ((api.S1.c) o1).$init(self);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                    i0 = api.e.f.S0;
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.class);
                    i0 = api.e.k.k;
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) arg1).setAnimation(i0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) arg1).H();
                    arg1 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment) self).C();
                    arg1 = ((api.I2.N) arg1).f();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o8 = api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b.$allocate();
                    o1 = o8;
                    o2 = self;
                    ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b) o1).$init(o2, o3, o4, o5, o6, o7);
                    o1 = api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$c) o1).$init(o8);
                    ((api.g5.l) arg1).observe(o0, o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment) self).C();
                    ((api.I2.N) arg1).g(arg2);
                    return;
            }
        }
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        int i0 = 0;
        ((api.com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment) self).D();
        i0 = 1;
        return i0;
    }
}
