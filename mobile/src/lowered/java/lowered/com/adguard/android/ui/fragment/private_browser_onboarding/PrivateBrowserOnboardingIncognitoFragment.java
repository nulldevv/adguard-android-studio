package lowered.com.adguard.android.ui.fragment.private_browser_onboarding;

/** com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingIncognitoFragment */
public final class PrivateBrowserOnboardingIncognitoFragment {
    /** Le7/g; */
    public Object k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        ((api.Z4.m) self).$init();
        o0 = api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingIncognitoFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingIncognitoFragment$a) o0).$init(o1);
        o2 = api.I2.Q.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o3 = api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingIncognitoFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingIncognitoFragment$b) o3).$init(self);
        o4 = api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingIncognitoFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingIncognitoFragment$c) o4).$init(o1, self);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o2, o3, o4, o0);
        ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingIncognitoFragment) self).k = o0;
        return;
    }

    /** A()LI2/Q; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingIncognitoFragment) self).k;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.Q.class);
        return o0;
    }

    /** B(Lcom/adguard/android/ui/fragment/private_browser_onboarding/PrivateBrowserOnboardingIncognitoFragment;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        arg2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
        o0 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingIncognitoFragment) arg1).A();
        o1 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingIncognitoFragment) arg1).z();
        api.v2.y.a(arg1, arg2, o0, o1);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/private_browser_onboarding/PrivateBrowserOnboardingIncognitoFragment;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        iA1 = api.e.f.i5;
        i0 = 0;
        o0 = null;
        i1 = 2;
        api.Z4.k.p(arg1, iA1, o0, i1, o0);
        return;
    }

    /** x(Lcom/adguard/android/ui/fragment/private_browser_onboarding/PrivateBrowserOnboardingIncognitoFragment;Landroid/view/View;)V */
    public static void x(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingIncognitoFragment.C(arg1, arg2);
        return;
    }

    /** y(Lcom/adguard/android/ui/fragment/private_browser_onboarding/PrivateBrowserOnboardingIncognitoFragment;Landroid/view/View;)V */
    public static void y(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingIncognitoFragment.B(arg1, arg2);
        return;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingIncognitoFragment) self).z();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.S1;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.Z4.m) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.f.i2;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o0 = "findViewById(...)";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.ImageView.class);
        i1 = api.e.f.t7;
        arg1 = ((api.android.view.View) arg1).findViewById(i1);
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
        o0 = api.c2.c.$allocate();
        ((api.c2.c) o0).$init(self);
        ((api.android.view.View) arg2).setOnClickListener(o0);
        arg2 = api.c2.d.$allocate();
        ((api.c2.d) arg2).$init(self);
        ((api.android.view.View) arg1).setOnClickListener(arg2);
        arg1 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingIncognitoFragment) self).A();
        iA2 = 0;
        arg2 = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, arg1, arg2, i0, arg2);
        return;
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) o0).finish();
                case 2:
                    i0 = ((api.Z4.k) self).$parent$v();
                    return i0;
            }
        }
    }

    /** z()Lz/e; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.e.PrivateBrowserOnboardingScreen;
        return o0;
    }
}
